/**
 * Unit tests for learning.ts — AI-powered learning content generation.
 */

// ── Mock setup ──────────────────────────────────────────────────────────

// Create a proper HttpsError mock class we can use
class MockHttpsError extends Error {
  code: string;
  constructor(code: string, message: string) {
    super(message);
    this.code = code;
    this.name = "HttpsError";
  }
}

const mockReserveProviderAllowance = jest.fn();
jest.mock("../providerAllowance.js", () => ({
  reserveProviderAllowance: mockReserveProviderAllowance,
}));

const mockFetch = jest.fn();
jest.mock("node-fetch", () => ({
  __esModule: true,
  default: mockFetch,
}));

// Mock rate limiting
const mockEnforceRateLimit = jest.fn();
const mockValidateGenAiConfig = jest.fn();
const mockUpdateKey = jest.fn();
const mockRef = {collection: () => mockRef, doc: jest.fn((): any => mockRef)};

jest.mock("../helpers.js", () => ({
  getFirestore: () => ({
    ...mockRef,
    runTransaction: (fn: any) => fn({get: async () => ({data: () => ({historyCount: 30})}), update: mockUpdateKey}),
  }),
  requireAuth: jest.fn((auth: any) => {
    if (!auth) throw new MockHttpsError("unauthenticated", "Login required.");
    return auth;
  }),
  requireString: jest.fn((value: any, name: string) => {
    const str = String(value ?? "").trim();
    if (!str) {
      throw new MockHttpsError("invalid-argument", `${name} is required`);
    }
    return str;
  }),
  enforceRateLimit: mockEnforceRateLimit,
  validateGenAiConfig: mockValidateGenAiConfig,
  GENAI_BASE_URL: {value: () => "https://test.openai.azure.com"},
  GENAI_API_VERSION: {value: () => "2023-05-15"},
  GENAI_API_KEY: {value: () => "test-api-key"},
}));

jest.mock("../logger.js", () => ({
  logger: {
    info: jest.fn(),
    error: jest.fn(),
    warn: jest.fn(),
  },
}));

// Mock onCall to extract the handler
jest.mock("firebase-functions/v2/https", () => {
  return {
    HttpsError: MockHttpsError,
    onCall: jest.fn((opts: any, handler?: any) => {
      const fn = handler || opts;
      return fn;
    }),
  };
});

// ── Import after mocks ────────────────────────────────────────────────

import {generateLearningContent} from "../learning.js";

// ── Tests ─────────────────────────────────────────────────────────────

describe("generateLearningContent", () => {
  const validData = {
    deployment: "gpt-4o",
    prompt: "Generate a vocabulary exercise for English-Chinese translation",
  };

  beforeEach(() => {
    jest.clearAllMocks();
    mockReserveProviderAllowance.mockReset();
    mockEnforceRateLimit.mockResolvedValue(undefined);
    mockValidateGenAiConfig.mockReturnValue({
      baseUrl: "https://test.openai.azure.com",
      apiVersion: "2023-05-15",
      apiKey: "test-api-key",
    });
  });

  it("records the provider answer key against the Android quiz version", async () => {
    const prompt = "You are generating ONLY a quiz.\n\nTesting language: zh-HK\nExplain / question language: en\nContext:";
    const content = JSON.stringify({questions: Array(10).fill({question: "Q", options: ["A", "B", "C", "D"], correctIndex: 2})});
    mockFetch.mockResolvedValueOnce({ok: true, text: async () => JSON.stringify({choices: [{message: {content}}]})});
    await (generateLearningContent as any)({auth: {uid: "u1"}, data: {...validData, prompt}});
    expect(mockRef.doc).toHaveBeenCalledWith("en__zh-HK");
    expect(mockUpdateKey).toHaveBeenCalledWith(mockRef, {answerVersion: 30, answerKey: Array(10).fill(2)});
  });

  it("rejects unauthenticated requests", async () => {
    await expect(
      (generateLearningContent as any)({auth: null, data: validData})
    ).rejects.toThrow("Login required.");
  });

  it("rejects missing deployment", async () => {
    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: {...validData, deployment: ""}})
    ).rejects.toThrow("deployment is required");
  });

  it("rejects missing prompt", async () => {
    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: {...validData, prompt: ""}})
    ).rejects.toThrow("prompt is required");
  });

  it("enforces rate limiting before making API call", async () => {
    mockEnforceRateLimit.mockRejectedValue(
      new MockHttpsError("resource-exhausted", "Rate limit exceeded")
    );

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("Rate limit exceeded");

    expect(mockEnforceRateLimit).toHaveBeenCalledWith("u1");
    expect(mockFetch).not.toHaveBeenCalled();
  });

  it("handles GenAI config validation failure", async () => {
    mockValidateGenAiConfig.mockImplementation(() => {
      throw new MockHttpsError("failed-precondition", "Invalid configuration");
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("Invalid configuration");
  });

  it("handles network errors gracefully", async () => {
    mockFetch.mockRejectedValue(new Error("Network error"));

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("Unable to reach AI service");
  });

  it("handles 401 authentication errors", async () => {
    mockFetch.mockResolvedValue({
      ok: false,
      status: 401,
      statusText: "Unauthorized",
      text: jest.fn().mockResolvedValue("Unauthorized"),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("AI service authentication failed");
  });

  it("handles 403 authorization errors", async () => {
    mockFetch.mockResolvedValue({
      ok: false,
      status: 403,
      statusText: "Forbidden",
      text: jest.fn().mockResolvedValue("Forbidden"),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("AI service authentication failed");
  });

  it("handles 429 rate limit errors from Azure", async () => {
    mockFetch.mockResolvedValue({
      ok: false,
      status: 429,
      statusText: "Too Many Requests",
      text: jest.fn().mockResolvedValue("Rate limit exceeded"),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("AI service rate limit exceeded");
  });

  it("handles 404 deployment not found errors", async () => {
    mockFetch.mockResolvedValue({
      ok: false,
      status: 404,
      statusText: "Not Found",
      text: jest.fn().mockResolvedValue("Deployment not found"),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("AI model configuration not found");
  });

  it("handles 5xx server errors", async () => {
    mockFetch.mockResolvedValue({
      ok: false,
      status: 500,
      statusText: "Internal Server Error",
      text: jest.fn().mockResolvedValue("Server error"),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("AI service is temporarily unavailable");
  });

  it("handles malformed base URL when building Azure endpoint", async () => {
    mockValidateGenAiConfig.mockReturnValue({
      baseUrl: "http://[::1",
      apiVersion: "2023-05-15",
      apiKey: "test-api-key",
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("AI service URL is misconfigured");
  });

  it("handles non-mapped API status codes with generic failure", async () => {
    mockFetch.mockResolvedValue({
      ok: false,
      status: 418,
      statusText: "I'm a teapot",
      text: jest.fn().mockResolvedValue("teapot"),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("AI content generation failed");
  });

  it("wraps unexpected non-HttpsError failures", async () => {
    mockEnforceRateLimit.mockRejectedValue(new Error("transaction exploded"));

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("Generation failed");
  });

  it("handles invalid JSON response", async () => {
    mockFetch.mockResolvedValue({
      ok: true,
      text: jest.fn().mockResolvedValue("not valid json"),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("Invalid response from AI service");
  });

  it("handles empty content response", async () => {
    mockFetch.mockResolvedValue({
      ok: true,
      text: jest.fn().mockResolvedValue(JSON.stringify({choices: []})),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("No content generated");
  });

  it("handles missing message content", async () => {
    mockFetch.mockResolvedValue({
      ok: true,
      text: jest.fn().mockResolvedValue(JSON.stringify({
        choices: [{message: {}}],
      })),
    });

    await expect(
      (generateLearningContent as any)({auth: {uid: "u1"}, data: validData})
    ).rejects.toThrow("No content generated");
  });

  it("successfully generates learning content", async () => {
    const generatedContent = "Here is your vocabulary exercise...";
    mockFetch.mockResolvedValue({
      ok: true,
      text: jest.fn().mockResolvedValue(JSON.stringify({
        choices: [{message: {content: generatedContent}}],
      })),
    });

    const result = await (generateLearningContent as any)({
      auth: {uid: "u1"},
      data: validData,
    });

    expect(result).toEqual({content: generatedContent});
    expect(mockFetch).toHaveBeenCalledWith(
      expect.stringContaining("gpt-4o"),
      expect.objectContaining({
        method: "POST",
        headers: expect.objectContaining({
          "Content-Type": "application/json",
          "api-key": "test-api-key",
        }),
      })
    );
  });

  it("sends correct request body format", async () => {
    mockFetch.mockResolvedValue({
      ok: true,
      text: jest.fn().mockResolvedValue(JSON.stringify({
        choices: [{message: {content: "content"}}],
      })),
    });

    await (generateLearningContent as any)({auth: {uid: "u1"}, data: validData});

    const callArgs = mockFetch.mock.calls[0];
    const body = JSON.parse(callArgs[1].body);
    expect(body).toEqual({
      messages: [
        {role: "system", content: "You are a helpful language learning assistant."},
        {role: "user", content: validData.prompt},
      ],
      temperature: 1,
      max_completion_tokens: 4096,
    });
  });

  it("constructs correct Azure OpenAI URL", async () => {
    mockFetch.mockResolvedValue({
      ok: true,
      text: jest.fn().mockResolvedValue(JSON.stringify({
        choices: [{message: {content: "content"}}],
      })),
    });

    await (generateLearningContent as any)({auth: {uid: "u1"}, data: validData});

    const callArgs = mockFetch.mock.calls[0];
    const url = callArgs[0];
    expect(url).toContain("test.openai.azure.com");
    expect(url).toContain("/openai/deployments/gpt-4o/chat/completions");
    expect(url).toContain("api-version=2023-05-15");
  });

  it.each([
    ["", "gpt-6-luna"],
    ["gpt-5-mini", "gpt-5-mini"],
  ])("routes the installed Android default with config '%s' to %s", async (config, expected) => {
    mockFetch.mockResolvedValue({
      ok: true,
      text: jest.fn().mockResolvedValue(JSON.stringify({
        model: `${expected}-2026-09-22`,
        choices: [{message: {content: "content"}}],
      })),
    });

    const env = jest.replaceProperty(process, "env", {
      ...process.env,
      GENAI_DEFAULT_DEPLOYMENT: config,
    });
    try {
      const result = await (generateLearningContent as any)({
        auth: {uid: "u1"},
        data: {...validData, deployment: "gpt-5-mini"},
      });

      expect(result).toEqual({content: "content", model: `${expected}-2026-09-22`});
      const url = new URL(mockFetch.mock.calls[0][0]);
      expect(url.pathname).toBe(`/openai/deployments/${expected}/chat/completions`);
    } finally {
      env.restore();
    }
  });
});


it("bounds learning output and rejects a request when the allowance is unavailable", async () => {
  jest.clearAllMocks();
  mockEnforceRateLimit.mockResolvedValue(undefined);
  mockValidateGenAiConfig.mockReturnValue({
    baseUrl: "https://test.openai.azure.com",
    apiVersion: "2024-10-01-preview",
    apiKey: "test",
  });
  mockReserveProviderAllowance.mockRejectedValueOnce(new MockHttpsError("resource-exhausted", "Monthly allowance"));
  const request = {auth: {uid: "u1"}, data: {deployment: "gpt-5-mini", prompt: "hello", requestId: "test-request-123456"}};
  await expect((generateLearningContent as any)(request)).rejects.toMatchObject({code: "resource-exhausted"});
  expect(mockFetch).not.toHaveBeenCalled();
  mockFetch.mockResolvedValueOnce({ok: true, text: async () => JSON.stringify({choices: [{message: {content: "Hi"}}]})});
  await expect((generateLearningContent as any)(request)).resolves.toEqual({content: "Hi"});
  expect(JSON.parse(mockFetch.mock.calls[0][1].body)).toMatchObject({max_completion_tokens: 4096});
});
