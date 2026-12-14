const assert = require("node:assert/strict");
const fs = require("node:fs");
const {after, before, test} = require("node:test");
const {assertFails, initializeTestEnvironment} = require("@firebase/rules-unit-testing");
const {initializeApp} = require("firebase-admin/app");
const {getFirestore} = require("firebase-admin/firestore");

const projectId = "demo-talknlearn";
if (!/^127\.0\.0\.1:\d+$/.test(process.env.FIRESTORE_EMULATOR_HOST ?? "")) {
  throw new Error("Run these tests through the loopback Firestore emulator.");
}

let environment;
let app;
let reserve;
const document = "users/owner/profile/settings";
const month = new Date().toISOString().slice(0, 7);
const policy = "provider_allowances/" + month;

before(async () => {
  environment = await initializeTestEnvironment({
    projectId,
    firestore: {rules: fs.readFileSync("../firestore.rules", "utf8")},
  });
  app = initializeApp({projectId});
  ({reserveProviderAllowance: reserve} = require("../lib/providerAllowance.js"));
});

after(async () => {
  await environment?.cleanup();
  await app?.delete();
});

test("friendship needs recipient acceptance, counters are scoped and receipts are recipient-only", async () => {
  const a = environment.authenticatedContext("alice").firestore();
  const b = environment.authenticatedContext("bob").firestore();
  const stranger = environment.authenticatedContext("stranger").firestore();
  const path = "friend_requests/req";
  const profile = a.doc("users/alice/profile/public");
  await profile.set({username: "Alice", isDiscoverable: false});
  const sender = (await profile.get()).data();
  assert.equal(sender.username, "Alice");
  await assertFails(b.doc("users/alice/profile/public").get());
  await a.doc(path).set({fromUsername: sender.username, fromUserId: "alice", toUserId: "bob", status: "PENDING"});
  const edge = {friendId: "alice", requestId: "req"};
  await assertFails(a.doc("users/bob/friends/alice").set(edge));
  await assertFails(b.doc("users/bob/friends/alice").set(edge));
  const batch = b.batch();
  batch.update(b.doc(path), {status: "ACCEPTED"});
  batch.set(b.doc("users/bob/friends/alice"), edge);
  batch.set(b.doc("users/alice/friends/bob"), {friendId: "bob", requestId: "req"});
  await batch.commit();
  const badge = {totalUnreadMessages: 1, unreadPerFriend: {alice: 1}};
  await assertFails(stranger.doc("users/bob").set(badge));
  await a.doc("users/bob").set(badge);
  await assertFails(a.doc("users/bob").update({totalUnreadMessages: 9}));
  const msg = "chats/alice_bob/messages/msg";
  await a.doc(msg).set({senderId: "alice", content: "hello", isRead: false});
  await assertFails(a.doc(msg).update({isRead: true}));
  await assertFails(b.doc(msg).update({isRead: "yes"}));
  await b.doc(msg).update({isRead: true});
  const item = "users/bob/shared_inbox/sheet";
  const share = a.batch();
  share.set(a.doc(item), {fromUserId: "alice", toUserId: "bob", fromUsername: "Alice",
    itemId: "sheet", status: "PENDING", type: "LEARNING_SHEET", createdAt: new Date(),
    content: {materialId: "en", title: "Study", description: ""}});
  share.set(a.doc(item + "/content/body"), {fromUserId: "alice", fullContent: "study"});
  await share.commit();
  await b.doc(item).update({status: "ACCEPTED"});
  await assertFails(a.doc(item + "2/content/body").set({fromUserId: "alice", fullContent: "orphan"}));
  await b.doc("users/bob/blocked_users/alice").set({});
  await assertFails(a.doc("chats/alice_bob/messages/blocked").set({senderId: "alice", content: "hello"}));
});

test("private profiles and unknown collections stay protected", async () => {
  const owner = environment.authenticatedContext("private").firestore();
  const other = environment.authenticatedContext("viewer").firestore();
  await assertFails(owner.doc("users/private/unknown/id").set({}));
  for (const path of ["users/private/profile/public", "user_search/private"]) {
    await owner.doc(path).set({username: "Alice", isDiscoverable: false});
    await assertFails(other.doc(path).get());
    await assertFails(owner.doc(path).update({username: "?", isDiscoverable: true}));
    await owner.doc(path).update({username_lowercase: "alice", isDiscoverable: true});
    await other.doc(path).get();
  }
  await other.collection("user_search").where("isDiscoverable", "==", true).get();
});

test("owner can create and read valid settings", async () => {
  const ref = environment.authenticatedContext("owner").firestore().doc(document);
  await ref.set({historyViewLimit: 30, fontSizeScale: 1.2});
  assert.equal((await ref.get()).data().fontSizeScale, 1.2);
});

test("other accounts cannot read or write owner settings", async () => {
  const ref = environment.authenticatedContext("other").firestore().doc(document);
  await assertFails(ref.get());
  await assertFails(ref.set({historyViewLimit: 45}));
});

test("owner cannot write out-of-range settings", async () => {
  const ref = environment.authenticatedContext("owner").firestore().doc(document);
  await assertFails(ref.set({historyViewLimit: 61}));
});

test("only the server can write purchase entitlements", async () => {
  const ref = environment.authenticatedContext("owner").firestore().doc(document);
  await assertFails(ref.update({historyViewLimit: 45}));
  await assertFails(ref.update({unlockedPalettes: ["default", "ocean"]}));
  await assertFails(ref.update({colorPaletteId: "ocean"}));
  await assertFails(ref.delete());

  await getFirestore(app).doc(document).set({
    historyViewLimit: 45,
    unlockedPalettes: ["default", "ocean"],
  }, {merge: true});
  await ref.update({colorPaletteId: "ocean", fontSizeScale: 1.3});
  const settings = (await ref.get()).data();
  assert.equal(settings.historyViewLimit, 45);
  assert.equal(settings.colorPaletteId, "ocean");
  assert.equal(settings.fontSizeScale, 1.3);
});

test("clients cannot read or write allowance, usage, claim or rate-limit documents", async () => {
  const db = environment.authenticatedContext("owner").firestore();
  for (const path of [policy, "provider_usage/" + month, "provider_requests/claim", "rate_limits/owner"]) {
    await assertFails(db.doc(path).get());
    await assertFails(db.doc(path).set({reservedNanodollars: 0}));
  }
});

test("shared monthly reservation remains atomic across users and duplicate retries", async () => {
  const db = getFirestore(app);
  await db.doc(policy).set({
    budgetNanodollars: 100,
    translatorCharacters: {maxUnits: 100, nanodollarsPerUnit: 1},
  });
  const spend = (uid) => reserve({
    operation: "translateText",
    uid,
    requestId: "synthetic-request-id",
    charges: [{unit: "translatorCharacters", quantity: 100}],
  });
  const accounts = ["first", "second"];
  const results = await Promise.allSettled(accounts.map(spend));
  const succeeded = results.findIndex((item) => item.status === "fulfilled");
  assert.notEqual(succeeded, -1);
  assert.equal(results[1 - succeeded].reason.code, "resource-exhausted");
  await assert.rejects(spend(accounts[succeeded]), {code: "already-exists"});
  assert.deepEqual((await db.doc("provider_usage/" + month).get()).data(), {
    reservedNanodollars: 100,
    translatorCharacters: 100,
  });
});
