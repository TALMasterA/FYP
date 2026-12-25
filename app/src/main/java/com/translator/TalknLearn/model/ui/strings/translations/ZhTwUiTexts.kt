package com.translator.TalknLearn.model.ui

/**
 * Traditional Chinese (Taiwan) UI text map.
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val ZhTwUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "辨識",
    UiTextKey.CopyButton to "複製",
    UiTextKey.SpeakScriptButton to "朗讀原文",
    UiTextKey.TranslateButton to "翻譯",
    UiTextKey.CopyTranslationButton to "複製翻譯",
    UiTextKey.SpeakTranslationButton to "朗讀翻譯",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "介面語言",
    UiTextKey.DetectLanguageLabel to "偵測語言",
    UiTextKey.TranslateToLabel to "翻譯至",

    // Language names
    UiTextKey.LangEnUs to "英語",
    UiTextKey.LangZhHk to "粵語",
    UiTextKey.LangJaJp to "日語",
    UiTextKey.LangZhCn to "簡體中文",
    UiTextKey.LangFrFr to "法語",
    UiTextKey.LangDeDe to "德語",
    UiTextKey.LangKoKr to "韓語",
    UiTextKey.LangEsEs to "西班牙語",
    UiTextKey.LangIdId to "印尼語",
    UiTextKey.LangViVn to "越南語",
    UiTextKey.LangThTh to "泰語",
    UiTextKey.LangFilPh to "菲律賓語",
    UiTextKey.LangMsMy to "馬來語",
    UiTextKey.LangPtBr to "葡萄牙語",
    UiTextKey.LangItIt to "義大利語",
    UiTextKey.LangRuRu to "俄語",

    // Navigation
    UiTextKey.NavHistory to "歷史紀錄",
    UiTextKey.NavLogin to "登入",
    UiTextKey.NavLogout to "登出",
    UiTextKey.NavBack to "返回",
    UiTextKey.ActionCancel to "取消",
    UiTextKey.ActionDelete to "刪除",
    UiTextKey.ActionOpen to "開啟",
    UiTextKey.ActionName to "命名",
    UiTextKey.ActionSave to "儲存",
    UiTextKey.ActionConfirm to "確認",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "在此輸入或使用麥克風...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "上一頁",
    UiTextKey.PaginationNextLabel to "下一頁",
    UiTextKey.PaginationPageLabelTemplate to "第 {page} / {total} 頁",

    // Toast
    UiTextKey.DisableText to "需要登入以使用翻譯功能及儲存翻譯紀錄。",

    // Error
    UiTextKey.ErrorRetryButton to "重試",

    // Shop
    UiTextKey.ShopTitle to "商店",
    UiTextKey.ShopCoinBalance to "您的硬幣",
    UiTextKey.ShopHistoryExpansionTitle to "擴充歷史紀錄上限",
    UiTextKey.ShopHistoryExpansionDesc to "擴充歷史紀錄查看上限，以查看更多近期翻譯紀錄。",
    UiTextKey.ShopCurrentLimit to "目前上限：{limit} 筆",
    UiTextKey.ShopMaxLimit to "最高上限：",
    UiTextKey.ShopBuyHistoryExpansion to "購買 (+{increment} 筆，{cost} 枚硬幣)",
    UiTextKey.ShopInsufficientCoins to "硬幣不足",
    UiTextKey.ShopMaxLimitReached to "已達最高上限",
    UiTextKey.ShopHistoryExpandedTitle to "擴充成功！",
    UiTextKey.ShopHistoryExpandedMessage to "您的歷史紀錄上限已擴充至 {limit} 筆，現在可以查看更多翻譯紀錄了！",
    UiTextKey.ShopColorPaletteTitle to "色彩主題",
    UiTextKey.ShopColorPaletteDesc to "選擇您的應用程式色彩主題，每個新主題 10 枚硬幣",
    UiTextKey.ShopEntry to "商店",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "語音設定",
    UiTextKey.VoiceSettingsDesc to "為每種語言選擇文字轉語音的語音。",

    // Instructions
    UiTextKey.SpeechInstructions to "點擊麥克風按鈕開始語音辨識，完成後點擊翻譯。若切換文字或語言後自動偵測看起來未更新，請點右上角重新整理再試一次。",
    UiTextKey.HomeInstructions to "選擇功能開始使用。",
    UiTextKey.ContinuousInstructions to "選擇兩種語言並開始對話模式。",

    // Home
    UiTextKey.HomeTitle to "即時翻譯",
    UiTextKey.HelpTitle to "說明",
    UiTextKey.SpeechTitle to "快速翻譯",
    UiTextKey.HomeStartButton to "開始翻譯",

    // Help
    UiTextKey.HelpCurrentTitle to "目前功能",
    UiTextKey.HelpCautionTitle to "注意事項",
    UiTextKey.HelpCurrentFeatures to "目前功能：\n" +
            "  • 快速翻譯：語音辨識後翻譯\n" +
            "  • 即時對話：雙向語音翻譯\n" +
            "  • 歷史紀錄：檢視翻譯紀錄\n" +
            "  • 學習教材：從紀錄生成詞彙和測驗\n\n" +
            "翻譯：\n" +
            "  • 使用 Azure AI 語音辨識\n" +
            "  • 使用 Azure 翻譯服務\n",
    UiTextKey.HelpCaution to "注意事項：\n" +
            "  • 語音辨識需要網路連線\n" +
            "  • 本地翻譯快取在離線時可用\n" +
            "  • 重要翻譯請以專業服務驗證\n\n" +
            "帳號與資料：\n" +
            "  • 歷史紀錄、學習和硬幣功能需要登入\n" +
            "  • 用戶資料安全儲存於 Firebase Firestore\n\n" +
            "疑難排解：\n" +
            "  • 若完成所需步驟後某個功能仍無法操作，請重新啟動 App 後再試一次\n",
    UiTextKey.HelpNotesTitle to "備註",
    UiTextKey.HelpNotes to "💡 使用技巧與疑難排解：\n\n" +
            "獲得最佳翻譯效果：\n" +
            "  • 清晰且速度適中地說話\n" +
            "  • 減少背景噪音以提升辨識準確度\n" +
            "  • 快速翻譯模式以簡短句子效果最佳\n\n" +
            "介面語言：\n" +
            "  • 基礎語言為英語；其他介面語言為 AI 翻譯\n" +
            "  • 繁體中文版本為手動翻譯，準確度更高\n" +
            "更新與回饋：\n" +
            "  • 應用程式版本顯示於設定 → 關於\n" +
            "  • 請在設定 → 回饋提交意見，或在 GitHub 回報問題\n",

    // Feedback
    UiTextKey.FeedbackTitle to "回饋",
    UiTextKey.FeedbackDesc to "感謝您的回饋！請分享您的建議、錯誤回報或對應用程式的評論。",
    UiTextKey.FeedbackMessagePlaceholder to "請在此輸入您的回饋...",
    UiTextKey.FeedbackSubmitButton to "提交回饋",
    UiTextKey.FeedbackSubmitting to "提交中...",
    UiTextKey.FeedbackSuccessTitle to "感謝您！",
    UiTextKey.FeedbackSuccessMessage to "您的回饋已成功提交，感謝您的寶貴意見！",
    UiTextKey.FeedbackErrorTitle to "提交失敗",
    UiTextKey.FeedbackErrorMessage to "提交回饋失敗，請檢查您的網路連線並再試一次。",
    UiTextKey.FeedbackMessageRequired to "請輸入您的回饋內容。",

    // Continuous mode
    UiTextKey.ContinuousTitle to "即時對話",
    UiTextKey.ContinuousStartButton to "開始對話",
    UiTextKey.ContinuousStopButton to "停止聆聽",
    UiTextKey.ContinuousStartScreenButton to "即時對話",
    UiTextKey.ContinuousPersonALabel to "A 說話中",
    UiTextKey.ContinuousPersonBLabel to "B 說話中",
    UiTextKey.ContinuousCurrentStringLabel to "目前文字：",
    UiTextKey.ContinuousSpeakerAName to "人物 A",
    UiTextKey.ContinuousSpeakerBName to "人物 B",
    UiTextKey.ContinuousTranslationSuffix to "・翻譯",
    UiTextKey.ContinuousPreparingMicText to "準備麥克風中...（請勿說話）",
    UiTextKey.ContinuousTranslatingText to "翻譯中...",

    // History
    UiTextKey.HistoryTitle to "歷史紀錄",
    UiTextKey.HistoryTabDiscrete to "快速翻譯",
    UiTextKey.HistoryTabContinuous to "即時對話",
    UiTextKey.HistoryNoContinuousSessions to "尚無對話紀錄。",
    UiTextKey.HistoryNoDiscreteRecords to "尚無翻譯紀錄。",
    UiTextKey.DialogDeleteRecordTitle to "刪除紀錄？",
    UiTextKey.DialogDeleteRecordMessage to "此操作無法復原。",
    UiTextKey.DialogDeleteSessionTitle to "刪除對話？",
    UiTextKey.DialogDeleteSessionMessage to "此對話中的所有紀錄將被刪除，此操作無法復原。",
    UiTextKey.HistoryDeleteSessionButton to "刪除",
    UiTextKey.HistoryNameSessionTitle to "命名",
    UiTextKey.HistorySessionNameLabel to "對話名稱",
    UiTextKey.HistorySessionTitleTemplate to "對話 {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} 筆紀錄",

    // Filter
    UiTextKey.FilterDropdownDefault to "所有語言",
    UiTextKey.FilterTitle to "篩選歷史紀錄",
    UiTextKey.FilterLangDrop to "語言",
    UiTextKey.FilterKeyword to "關鍵字",
    UiTextKey.FilterApply to "套用",
    UiTextKey.FilterCancel to "取消",
    UiTextKey.FilterClear to "清除",
    UiTextKey.FilterHistoryScreenTitle to "篩選",

    // Auth
    UiTextKey.AuthLoginTitle to "登入",
    UiTextKey.AuthRegisterTitle to "註冊（已停用）",
    UiTextKey.AuthLoginHint to "請使用您的已登記電子郵件和密碼。",
    UiTextKey.AuthRegisterRules to "開發階段停用註冊功能。\n注意：如使用不存在的電子郵件，將無法重設密碼。\n" +
            "註冊規則：\n" +
            "• 電子郵件格式需正確（例如 name@example.com）\n" +
            "• 密碼至少 8 個字元\n" +
            "• 確認密碼需與密碼相符",
    UiTextKey.AuthEmailLabel to "電子郵件",
    UiTextKey.AuthPasswordLabel to "密碼",
    UiTextKey.AuthConfirmPasswordLabel to "確認密碼",
        UiTextKey.AuthLoginButton to "登入",
        UiTextKey.AuthGoogleSignInButton to "使用 Google 登入",
    UiTextKey.AuthRegisterButton to "註冊",
    UiTextKey.AuthToggleToRegister to "沒有帳號？註冊（已停用）",
    UiTextKey.AuthToggleToLogin to "已有帳號？登入",
    UiTextKey.AuthErrorPasswordsMismatch to "密碼不相符。",
    UiTextKey.AuthErrorPasswordTooShort to "密碼至少需要 8 個字元。",
    UiTextKey.AuthRegistrationDisabled to "開發期間停用註冊功能。",
    UiTextKey.AuthResetEmailSent to "重設電子郵件已發送（如電子郵件真實存在）。請檢查您的收件匣。",

    // Password reset
    UiTextKey.ForgotPwText to "忘記密碼？在此重設",
    UiTextKey.ResetPwTitle to "重設密碼",
    UiTextKey.ResetPwText to "輸入您的帳號電子郵件，將傳送重設連結。\n請確認該電子郵件已於應用程式中登記，否則不會傳送郵件。\n",
    UiTextKey.ResetSendingText to "傳送中...",
    UiTextKey.ResetSendText to "傳送重設郵件",

    // Settings
    UiTextKey.SettingsTitle to "設定",
    UiTextKey.SettingsPrimaryLanguageTitle to "主要語言",
    UiTextKey.SettingsPrimaryLanguageDesc to "用於學習說明和建議",
    UiTextKey.SettingsPrimaryLanguageLabel to "主要語言",
    UiTextKey.SettingsFontSizeTitle to "字體大小",
    UiTextKey.SettingsFontSizeDesc to "調整文字大小以提升閱讀體驗（跨裝置同步）",
    UiTextKey.SettingsScaleTemplate to "縮放：{pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} 枚硬幣",
    UiTextKey.SettingsColorSelectButton to "選擇",
    UiTextKey.SettingsColorInUse to "使用中",
    UiTextKey.SettingsPreviewHeadline to "標題：大文字預覽",
    UiTextKey.SettingsPreviewBody to "內文：一般文字預覽",
    UiTextKey.SettingsPreviewLabel to "標籤：小文字預覽",
    UiTextKey.SettingsAboutTitle to "關於",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "登入後，您的設定會自動儲存並同步至帳號。",
    UiTextKey.SettingsThemeTitle to "主題",
    UiTextKey.SettingsThemeSystem to "跟隨系統",
    UiTextKey.SettingsThemeLight to "淺色",
    UiTextKey.SettingsThemeDark to "深色",
    UiTextKey.SettingsThemeScheduled to "排程",
    UiTextKey.SettingsResetPW to "在此重設密碼",
    UiTextKey.SettingsNotLoggedInWarning to "請先登入以使用帳號設定。您仍可更改應用程式語言。",
    UiTextKey.SettingsVoiceLanguageLabel to "語言",
    UiTextKey.SettingsVoiceSelectLabel to "語音",
    UiTextKey.SettingsVoiceDefault to "預設",

    // Learning
    UiTextKey.LearningTitle to "學習",
    UiTextKey.LearningHintCount to "(*) 次數 = 包含此語言的歷史翻譯紀錄數量。",
    UiTextKey.LearningErrorTemplate to "錯誤：%s",
    UiTextKey.LearningGenerate to "生成",
    UiTextKey.LearningRegenerate to "重新生成",
    UiTextKey.LearningGenerating to "生成中...",
    UiTextKey.LearningSheetTitleTemplate to "{speclanguage} 學習表",
    UiTextKey.LearningSheetPrimaryTemplate to "主要語言：{speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "目前紀錄數：{nowCount}（生成時：{savedCount}）",
    UiTextKey.LearningSheetNoContent to "尚無學習表內容。",
    UiTextKey.LearningSheetRegenerate to "重新生成",
    UiTextKey.LearningSheetGenerating to "生成中...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 這是什麼？",
    UiTextKey.LearningSheetWhatIsThisDesc to "這份是依據您的翻譯紀錄量身生成的學習表，包含詞彙、意思、例句與文法重點，協助您複習。想測試自己，可點選「測驗」按鈕。",
    UiTextKey.LearningRegenBlockedTitle to "目前無法重新生成",
    UiTextKey.LearningRegenBlockedMessage to "重新生成需要比上次生成多至少 5 筆紀錄，您目前還需要 {needed} 筆。",
    UiTextKey.LearningRegenInfoTitle to "重新生成規則",
    UiTextKey.LearningRegenInfoMessage to "要重新生成學習教材：\n\n• 首次生成：隨時可生成\n• 重新生成：需比上次生成多至少 5 筆翻譯紀錄\n\n當您有足夠的新紀錄時，按鈕將啟用（藍色）。若按鈕為停用（灰色），請繼續翻譯以解鎖重新生成！\n\n💡 提示：若翻譯後數量未更新，請重啟應用程式以重新整理。",

    // Quiz
    UiTextKey.QuizTitleTemplate to "測驗：{language}",
    UiTextKey.QuizGenerateButton to "🔄 生成測驗",
    UiTextKey.QuizGenerating to "⏳ 生成中...",
    UiTextKey.QuizBlocked to "🚫 已封鎖",
    UiTextKey.QuizWait to "⏳ 等待...",
    UiTextKey.QuizCanEarnCoins to "🪙 可獲得硬幣！",
    UiTextKey.QuizCancelButton to "取消",
    UiTextKey.QuizPreviousButton to "上一題",
    UiTextKey.QuizNextButton to "下一題",
    UiTextKey.QuizSubmitButton to "提交",
    UiTextKey.QuizRetakeButton to "重新測驗",
    UiTextKey.QuizBackButton to "返回",
    UiTextKey.QuizLoadingText to "載入測驗中...",
    UiTextKey.QuizGeneratingText to "生成測驗中...",
    UiTextKey.QuizNoMaterialsTitle to "找不到學習教材",
    UiTextKey.QuizNoMaterialsMessage to "請返回並先生成學習教材，再查看測驗。",
    UiTextKey.QuizErrorTitle to "⚠️ 測驗錯誤",
    UiTextKey.QuizErrorSuggestion to "建議：使用上方按鈕生成測驗。",
    UiTextKey.QuizCompletedTitle to "測驗完成！",
    UiTextKey.QuizAnswerReviewTitle to "答案回顧",
    UiTextKey.QuizYourAnswerTemplate to "您的答案：{Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "正確答案：{Answer}",
    UiTextKey.QuizQuestionTemplate to "第 {current} 題，共 {total} 題",
    UiTextKey.QuizAnotherGenInProgress to "⏳ 另一個生成任務進行中，請稍後。",
    UiTextKey.QuizCoinRulesTitle to "🪙 硬幣獲取規則",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ 如何獲取：",
    UiTextKey.QuizCoinRulesRequirements to "條件：",
    UiTextKey.QuizCoinRulesCurrentStatus to "目前狀態：",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ 下次測驗可獲得硬幣！",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• 需再 {count} 筆紀錄才可獲得硬幣",
    UiTextKey.QuizCoinRule1Coin to "• 每題答對獲得 1 枚硬幣",
    UiTextKey.QuizCoinRuleFirstAttempt to "• 每個測驗版本僅第一次作答有效",
    UiTextKey.QuizCoinRuleMatchMaterials to "• 測驗需與教材版本相符",
    UiTextKey.QuizCoinRulePlus10 to "• 需比上次獲得硬幣的測驗多 10 筆以上紀錄",
    UiTextKey.QuizCoinRuleNoDelete to "• 刪除歷史紀錄不可重新獲得硬幣",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• 教材：{count} 筆紀錄",
    UiTextKey.QuizCoinRuleQuizTemplate to "• 測驗：{count} 筆紀錄",
    UiTextKey.QuizCoinRuleGotIt to "明白了！",
    UiTextKey.QuizRegenConfirmTitle to "🔄 生成新測驗？",
    UiTextKey.QuizRegenCanEarnCoins to "✅ 此測驗可獲得硬幣！（僅限首次作答）",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ 此測驗目前無法獲得硬幣。",
    UiTextKey.QuizRegenNeedMoreTemplate to "需再多 {count} 筆翻譯紀錄才符合硬幣資格（比上次獲得硬幣的測驗多至少 10 筆）。",
    UiTextKey.QuizRegenReminder to "提醒：您仍可練習並重做測驗，但硬幣僅於首次作答且有足夠新紀錄時發放。",
    UiTextKey.QuizRegenGenerateButton to "生成",
    UiTextKey.QuizCoinsEarnedTitle to "✨ 獲得硬幣！",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "恭喜！您獲得了 {Coins} 枚硬幣！",
    UiTextKey.QuizCoinsRule1 to "• 僅首次作答每題答對獲得 1 枚硬幣",
    UiTextKey.QuizCoinsRule2 to "• 重做相同測驗不獲得硬幣",
    UiTextKey.QuizCoinsRule3 to "• 新測驗需比上次多 10 筆以上紀錄",
    UiTextKey.QuizCoinsRule4 to "• 測驗需與目前教材版本相符",
    UiTextKey.QuizCoinsRule5 to "• 在歷史紀錄頁面查看總硬幣數",
    UiTextKey.QuizCoinsGreatButton to "太好了！",
    UiTextKey.QuizRecordsLabel to "筆紀錄",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "歷史紀錄說明",
    UiTextKey.HistoryInfoLimitMessage to "歷史紀錄顯示最近 {limit} 筆，可在商店中擴充上限！",
    UiTextKey.HistoryInfoOlderRecordsMessage to "較舊的紀錄仍有儲存，但不會顯示以優化效能。",
    UiTextKey.HistoryInfoFavoritesMessage to "要永久保存重要翻譯，請點擊任何紀錄上的愛心 ❤️ 圖示加入最愛。",
    UiTextKey.HistoryInfoViewFavoritesMessage to "在設定 → 最愛中查看已儲存的最愛紀錄。",
    UiTextKey.HistoryInfoFilterMessage to "使用篩選按鈕在顯示的 {limit} 筆紀錄中搜尋。",
    UiTextKey.HistoryInfoGotItButton to "明白了",

    // Word bank
    UiTextKey.WordBankTitle to "單字庫",
    UiTextKey.WordBankSelectLanguage to "選擇語言以查看或生成單字庫：",
    UiTextKey.WordBankNoHistory to "無翻譯紀錄",
    UiTextKey.WordBankNoHistoryHint to "開始翻譯以建立您的單字庫！",
    UiTextKey.WordBankWordsCount to "個單字",
    UiTextKey.WordBankGenerating to "生成中...",
    UiTextKey.WordBankGenerate to "生成單字庫",
    UiTextKey.WordBankRefresh to "🔄 重新整理單字庫",
    UiTextKey.WordBankEmpty to "尚無單字庫",
    UiTextKey.WordBankEmptyHint to "點擊上方按鈕，從翻譯歷史生成單字庫。",
    UiTextKey.WordBankExample to "例句：",
    UiTextKey.WordBankDifficulty to "難度：",
    UiTextKey.WordBankFilterNoResults to "沒有符合篩選條件的單字",
    UiTextKey.WordBankRegenInfoTitle to "重新整理規則",
    UiTextKey.WordBankRegenInfoMessage to "要重新整理您的單字庫：\n\n• 首次生成：隨時可生成\n• 重新整理：需比上次生成多至少 20 筆翻譯紀錄\n\n當您有足夠的新紀錄時，重新整理按鈕將啟用（藍色）。若按鈕為停用（灰色），請繼續翻譯以解鎖重新整理！\n\n💡 提示：若翻譯後數量未更新，請重啟應用程式以重新整理。",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "登出？",
    UiTextKey.DialogLogoutMessage to "您需要重新登入才能使用翻譯功能 / 儲存和查看歷史紀錄。",
    UiTextKey.DialogGenerateOverwriteTitle to "覆蓋教材？",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "先前的教材將被覆蓋（如存在）。\n為 {speclanguage} 生成教材？",

    // Profile
    UiTextKey.ProfileTitle to "個人資料",
    UiTextKey.ProfileUsernameLabel to "用戶名稱",
    UiTextKey.ProfileUsernameHint to "輸入您的用戶名稱",
    UiTextKey.ProfileUpdateButton to "更新個人資料",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "刪除帳號",
    UiTextKey.AccountDeleteWarning to "⚠️ 此操作永久不可復原！",
    UiTextKey.AccountDeleteConfirmMessage to "您的所有資料，包括歷史紀錄、單字庫、學習教材和設定，將被永久刪除。請輸入密碼確認。",
    UiTextKey.AccountDeletePasswordLabel to "密碼",
        UiTextKey.AccountDeleteButton to "刪除我的帳號與資料",

    // Favorites
    UiTextKey.FavoritesTitle to "最愛",
    UiTextKey.FavoritesEmpty to "尚無最愛紀錄",
    UiTextKey.FavoritesTabRecords to "紀錄",
    UiTextKey.FavoritesTabSessions to "對話",
    UiTextKey.FavoritesSessionsEmpty to "尚無已儲存的對話",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} 則訊息",

    // Custom words
    UiTextKey.CustomWordsTitle to "自訂單字",
    UiTextKey.CustomWordsAdd to "新增單字",
    UiTextKey.CustomWordsEdit to "編輯單字",
    UiTextKey.CustomWordsDelete to "刪除單字",
    UiTextKey.CustomWordsOriginalLabel to "原始單字",
    UiTextKey.CustomWordsTranslatedLabel to "翻譯",
    UiTextKey.CustomWordsPronunciationLabel to "發音（可選）",
    UiTextKey.CustomWordsExampleLabel to "例句（可選）",
    UiTextKey.CustomWordsOriginalLanguageLabel to "原始語言",
    UiTextKey.CustomWordsTranslationLanguageLabel to "翻譯語言",
    UiTextKey.CustomWordsSaveButton to "儲存",
    UiTextKey.CustomWordsCancelButton to "取消",

    // Language detection
    UiTextKey.LanguageDetectAuto to "自動偵測",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "從圖片掃描文字",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ 注意：圖片文字辨識可能不完全準確，請檢查擷取的文字。" +
            "支援拉丁字元（英語等）、中文、日語和韓語。",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "主題將於排程時間自動切換",

    // Offline mode
    UiTextKey.OfflineSyncPending to "連線後將同步變更",

    // Image capture
    UiTextKey.ImageSourceTitle to "選擇圖片來源",
    UiTextKey.ImageSourceCamera to "拍照",
    UiTextKey.ImageSourceGallery to "從相簿選擇",
    UiTextKey.ImageSourceCancel to "取消",
    UiTextKey.CameraCaptureContentDesc to "拍攝",

    // Friends
    UiTextKey.FriendsTitle to "好友",
    UiTextKey.FriendsSearchTitle to "搜尋用戶",
    UiTextKey.FriendsSearchPlaceholder to "輸入用戶名稱或用戶 ID...",
    UiTextKey.FriendsSearchNoResults to "找不到用戶",
    UiTextKey.FriendsRequestsSection to "好友請求（{count}）",
    UiTextKey.FriendsSectionTitle to "好友（{count}）",
    UiTextKey.FriendsAcceptButton to "接受",
    UiTextKey.FriendsRejectButton to "拒絕",
    UiTextKey.FriendsSendRequestButton to "新增",
    UiTextKey.FriendsCloseButton to "關閉",
    UiTextKey.FriendsCancelButton to "取消",
    UiTextKey.FriendsRemoveConfirm to "移除",
    UiTextKey.FriendsNewRequestsTemplate to "您有 {count} 個新好友請求！",
    UiTextKey.FriendsSentRequestsSection to "已送出的請求（{count}）",
    UiTextKey.FriendsPendingStatus to "待處理",
    UiTextKey.FriendsCancelRequestButton to "取消請求",
    UiTextKey.FriendsDeleteModeButton to "刪除好友",
    UiTextKey.FriendsDeleteMultipleTitle to "移除好友",
    UiTextKey.FriendsDeleteMultipleMessage to "移除所選 {count} 位好友？",
    UiTextKey.FriendsSearchMinChars3 to "請輸入至少 3 個字元以按用戶名稱搜尋",
    UiTextKey.FriendsSearchByUserIdHint to "或輸入完整用戶 ID 進行精確查詢",
    UiTextKey.FriendsStatusAlreadyFriends to "已是好友",
    UiTextKey.FriendsStatusRequestSent to "請求已發送 — 等待回覆",
    UiTextKey.FriendsStatusRequestReceived to "此用戶已向你發送請求",

    // Chat
    UiTextKey.ChatTitle to "與 {username} 聊天",
    UiTextKey.ChatInputPlaceholder to "輸入訊息...",
    UiTextKey.ChatSendButton to "傳送",
    UiTextKey.ChatEmpty to "尚無訊息，開始對話吧！",
    UiTextKey.ChatUnreadBadge to "{count} 則未讀",
    UiTextKey.ChatTranslateButton to "翻譯",
    UiTextKey.ChatTranslateDialogTitle to "翻譯對話",
    UiTextKey.ChatTranslateDialogMessage to "將好友的訊息翻譯成您的偏好語言？系統將偵測每則訊息的語言並進行翻譯。",
    UiTextKey.ChatTranslateConfirm to "全部翻譯",
    UiTextKey.ChatShowOriginal to "顯示原文",
    UiTextKey.ChatShowTranslation to "顯示翻譯",
    UiTextKey.ChatTranslatedLabel to "已翻譯",

    // Sharing
    UiTextKey.ShareInboxTitle to "共享收件匣",
    UiTextKey.ShareInboxEmpty to "尚無共享項目，好友可以與您分享單字和學習教材！",
    UiTextKey.ShareWordButton to "分享單字",
    UiTextKey.ShareMaterialButton to "分享教材",
    UiTextKey.ShareSelectFriendTitle to "選擇好友",
    UiTextKey.ShareSelectFriendMessage to "選擇要分享的好友：",
    UiTextKey.ShareSuccess to "分享成功！",
    UiTextKey.ShareDismissButton to "忽略",
    UiTextKey.ShareTypeWord to "單字",
    UiTextKey.ShareTypeLearningSheet to "學習表",
    UiTextKey.ShareReceivedFrom to "來自：{username}",
    UiTextKey.ShareNewItemsTemplate to "收到 {count} 個新項目！",
    UiTextKey.ShareViewFullMaterial to "點擊「查看」以閱讀完整教材",
    UiTextKey.ShareDeleteItemTitle to "刪除項目",
    UiTextKey.ShareDeleteItemMessage to "確定要刪除此共享項目？此操作無法復原。",
    UiTextKey.ShareDeleteButton to "刪除",
    UiTextKey.ShareViewButton to "查看",
    UiTextKey.ShareItemNotFound to "找不到項目。",
    UiTextKey.ShareNoContent to "此教材無可用內容。",
    UiTextKey.ShareSaveToSelf to "儲存到自己的收件匣",
    UiTextKey.ShareSavedToSelf to "已儲存到您的收件匣！",

    // My profile
    UiTextKey.MyProfileTitle to "我的個人資料",
    UiTextKey.MyProfileUserId to "用戶 ID",
    UiTextKey.MyProfileUsername to "用戶名稱",
    UiTextKey.MyProfileCopyUserId to "複製用戶 ID",
    UiTextKey.MyProfileCopyUsername to "複製用戶名稱",
    UiTextKey.MyProfileShare to "分享個人資料",
    UiTextKey.MyProfileCopied to "已複製到剪貼簿！",
    UiTextKey.MyProfilePrimaryLanguage to "主要語言",
    UiTextKey.MyProfileLearningLanguages to "學習語言",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "好友頁面說明",
    UiTextKey.FriendsInfoMessage to "• 下拉以手動重新整理好友名單、請求和好友狀態。\n" +
            "• 點擊好友卡片以開啟聊天。\n" +
            "• 好友卡片上的紅點（●）表示有未讀訊息，點擊 ✓✓ 可一次全部標記已讀。\n" +
            "• 使用 📥 收件匣圖示查看共享教材，點擊旁邊的 ✓✓ 可消除紅點。\n" +
            "• 使用好友卡片上的 🚫 圖示封鎖該用戶——對方將從您的名單中移除，且無法再聯繫您。\n" +
            "• 封鎖用戶後，您與對方的聊天紀錄也將被清除。\n" +
            "• 使用垃圾桶圖示進入刪除模式以移除好友。\n" +
            "• 移除好友後，您們之間的所有聊天訊息也將被刪除。\n" +
            "• 使用搜尋按鈕透過用戶名稱或用戶 ID 尋找並新增新好友。\n" +
            "• 推播通知預設為關閉——可在通知設定中開啟。\n",
    UiTextKey.FriendsEmptyTitle to "尚無好友",
    UiTextKey.FriendsEmptyMessage to "使用「新增好友」按鈕，透過用戶名稱或用戶 ID 搜尋好友。\n",
    UiTextKey.FriendsInfoGotItButton to "明白了",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "學習頁面說明",
    UiTextKey.LearningInfoMessage to "• 下拉以手動重新整理您的語言紀錄數量。\n" +
            "• 每張卡片顯示一種語言及您擁有的翻譯紀錄數量。\n" +
            "• 按「生成」以建立學習表（首次生成免費）。\n" +
            "• 重新生成需要比上次多至少 5 筆紀錄。\n" +
            "• 按學習表按鈕以開啟並學習您生成的教材。\n" +
            "• 生成學習表後可進行測驗。",
    UiTextKey.LearningEmptyMessage to "開始翻譯以建立歷史紀錄。\n" +
            "學習表從您的翻譯歷史生成。\n" +
            "翻譯後下拉以重新整理。",
    UiTextKey.LearningInfoGotItButton to "明白了",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "單字庫頁面說明",
    UiTextKey.WordBankInfoMessage to "• 下拉以手動重新整理您的單字庫語言清單。\n" +
            "• 選擇語言以查看或生成其單字庫。\n" +
            "• 單字庫從您的翻譯歷史生成。\n" +
            "• 重新整理單字庫需要比上次多至少 20 筆紀錄。\n" +
            "• 使用自訂單字功能手動新增您的詞彙。\n" +
            "• 您可以與好友分享單字庫中的單字。",
    UiTextKey.WordBankInfoGotItButton to "明白了",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "共享收件匣說明",
    UiTextKey.ShareInboxInfoMessage to "• 下拉以手動重新整理您的共享收件匣。\n" +
            "• 好友分享的項目會顯示在這裡。\n" +
            "• 單字可以接受加入您的單字庫，或忽略。\n" +
            "• 學習表和測驗可以點擊「查看」以閱讀詳細內容。\n" +
            "• 紅點（●）表示有新的/未讀項目。\n" +
            "• 忽略共享單字前會要求確認。",
    UiTextKey.ShareInboxInfoGotItButton to "明白了",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "個人資料可見性",
    UiTextKey.MyProfileVisibilityPublic to "公開",
    UiTextKey.MyProfileVisibilityPrivate to "私人",
    UiTextKey.MyProfileVisibilityDescription to "公開：任何人均可搜尋並加您為好友。\n私人：搜尋時將無法找到您。",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "忽略單字",
    UiTextKey.ShareDismissWordMessage to "確定要忽略此共享單字？此操作無法復原。",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "忽略",
    UiTextKey.AccessibilityWordBankExists to "單字庫已存在",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "T.回饋",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "通知設定",
    UiTextKey.FriendsNotifSettingsTitle to "通知偏好設定",
    UiTextKey.FriendsNotifNewMessages to "新聊天訊息",
    UiTextKey.FriendsNotifFriendRequests to "收到好友請求",
    UiTextKey.FriendsNotifRequestAccepted to "好友請求已接受",
    UiTextKey.FriendsNotifSharedInbox to "新共享收件匣項目",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "應用程式內徽章（紅點）",
    UiTextKey.InAppBadgeMessages to "未讀聊天訊息徽章",
    UiTextKey.InAppBadgeFriendRequests to "待處理好友請求徽章",
    UiTextKey.InAppBadgeSharedInbox to "未讀共享收件匣徽章",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "還需 {needed} 筆翻譯才能生成教材",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "切換至即時對話 →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "清除對話",
    UiTextKey.ChatClearConversationMessage to "隱藏此對話中的所有訊息？即使您離開並重新進入聊天室，訊息仍將對您永久隱藏。對方不受影響。",
    UiTextKey.ChatClearConversationConfirm to "全部清除",
    UiTextKey.ChatClearConversationSuccess to "對話已清除",

    // Block user
    UiTextKey.BlockUserButton to "封鎖",
    UiTextKey.BlockUserTitle to "封鎖用戶？",
    UiTextKey.BlockUserMessage to "封鎖 {username}？對方將從您的好友名單中移除，且無法再聯繫您。",
    UiTextKey.BlockUserConfirm to "封鎖",
    UiTextKey.BlockedUsersTitle to "已封鎖用戶",
    UiTextKey.BlockedUsersEmpty to "沒有已封鎖的用戶。",
    UiTextKey.UnblockUserButton to "解除封鎖",
    UiTextKey.UnblockUserTitle to "解除封鎖？",
    UiTextKey.UnblockUserMessage to "解除封鎖 {username}？對方將可以再次發送好友請求。",
    UiTextKey.BlockedUsersManageButton to "管理已封鎖用戶",

    // Friend request note (new)
    UiTextKey.FriendsRequestNoteLabel to "請求備註（可選）",
    UiTextKey.FriendsRequestNotePlaceholder to "新增一個簡短備註...",

    // Generation banners (new)
    UiTextKey.GenerationBannerSheet to "學習表已就緒！點擊開啟。",
    UiTextKey.GenerationBannerWordBank to "單字庫已就緒！點擊查看。",
    UiTextKey.GenerationBannerQuiz to "測驗已就緒！點擊開始。",

    // Notification settings quick link (new)

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "繁體中文",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "好友系統",
    UiTextKey.HelpFriendSystemBody to "• 透過用戶名或用戶 ID 搜尋並新增好友\n" +
            "• 發送、接受或拒絕好友請求\n" +
            "• 與好友即時聊天並翻譯對話\n" +
            "• 與好友分享單字和學習教材\n" +
            "• 共享收件匣可接收和管理好友傳送的項目\n" +
            "• 好友卡片或收件匣上的紅點 (●) 表示有未讀訊息或新項目\n" +
            "• 向下拉動以重新整理好友名單和請求",
    UiTextKey.HelpProfileVisibilityTitle to "個人資料可見度",
    UiTextKey.HelpProfileVisibilityBody to "• 您可以在「我的個人資料」設定中將個人資料設為公開或私人\n" +
            "• 公開：任何用戶均可搜尋您並發送好友請求\n" +
            "• 私人：您的個人資料不會出現在搜尋結果中\n" +
            "• 即使設為私人，仍可透過分享用戶 ID 新增好友",
    UiTextKey.HelpColorPalettesTitle to "色彩主題與硬幣",
    UiTextKey.HelpColorPalettesBody to "• 1 個免費主題：天藍（預設）\n" +
            "• 10 個可解鎖主題，每個需 10 枚硬幣\n" +
            "• 完成測驗即可獲得硬幣\n" +
            "• 硬幣可用於解鎖色彩主題或擴充歷史紀錄上限\n" +
            "• 自動主題：早上 6 點至下午 6 點為淺色模式，下午 6 點至早上 6 點為深色模式",
    UiTextKey.HelpPrivacyTitle to "隱私與資料",
    UiTextKey.HelpPrivacyBody to "• 音訊僅用於語音辨識，不會永久儲存\n" +
            "• OCR 處理在裝置端進行（隱私優先）\n" +
            "• 您可以隨時刪除帳號及所有資料\n" +
            "• 將個人資料設為私人可防止他人透過搜尋找到您\n" +
            "• 所有資料透過 Firebase 安全同步",
    UiTextKey.HelpAppVersionTitle to "應用程式版本",
    UiTextKey.HelpAppVersionNotes to "• 歷史紀錄上限為 30–60 筆（可使用硬幣擴充）\n" +
            "• 用戶名必須唯一——更改後舊名稱即釋出\n" +
            "• 應用程式版本更新時將自動登出以確保安全\n" +
            "• 所有翻譯由 Azure AI 服務提供支援",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "即時翻譯",
    UiTextKey.OnboardingPage1Desc to "快速翻譯適合短句，即時對話適合多輪對話。",
    UiTextKey.OnboardingPage2Title to "學習詞彙",
    UiTextKey.OnboardingPage2Desc to "根據您的翻譯歷史生成詞彙表和測驗。",
    UiTextKey.OnboardingPage3Title to "與好友連結",
    UiTextKey.OnboardingPage3Desc to "聊天、分享詞彙，一起學習。",
    UiTextKey.OnboardingSkipButton to "跳過",
    UiTextKey.OnboardingNextButton to "下一步",
    UiTextKey.OnboardingGetStartedButton to "開始使用",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 歡迎回來，{name}！",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "用戶名：",
    UiTextKey.ChatUserIdLabel to "用戶 ID：",
    UiTextKey.ChatLearningLabel to "學習語言：",
    UiTextKey.ChatBlockedMessage to "您無法向此用戶發送訊息。",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "搜尋",
    UiTextKey.CustomWordsEmptyState to "尚無自訂單字",
    UiTextKey.CustomWordsEmptyHint to "點擊 + 新增您的單字",
    UiTextKey.CustomWordsNoSearchResults to "無符合搜尋的單字",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} 筆紀錄",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID：{id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "電子郵件：{email}",
    UiTextKey.ProfileUsernameHintFull to "供好友搜尋的用戶名（3-20 個字元，字母/數字/_）",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "此語言沒有可用的語音選項",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "應用程式已更新，請重新登入",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "最愛上限已達",
    UiTextKey.FavoritesLimitMessage to "您最多可以儲存 20 個最愛項目，請先移除部分最愛再新增。",
    UiTextKey.FavoritesLimitGotIt to "好的",
    UiTextKey.FavoritesInfoTitle to "關於最愛",
    UiTextKey.FavoritesInfoMessage to "您可以儲存最多 20 個最愛項目（包括紀錄和對話），此限制有助於減少資料庫讀取並維持應用程式的流暢度。如需新增更多，請先移除現有的最愛。",
    UiTextKey.FavoritesInfoGotIt to "明白了",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "無法變更語言",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "主要語言每 30 天只能變更一次。請在 {days} 天後再試。",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "主要語言每 30 天只能變更一次。請在 {hours} 小時後再試。",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "確認變更語言",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "變更主要語言後，需等待 30 天才能再次變更。是否繼續？",

    // Bottom navigation
    UiTextKey.NavHome to "首頁",
    UiTextKey.NavTranslate to "翻譯",
    UiTextKey.NavLearn to "學習",
    UiTextKey.NavFriends to "好友",
    UiTextKey.NavSettings to "設定",

    // Permissions
    UiTextKey.CameraPermissionTitle to "需要相機權限",
    UiTextKey.CameraPermissionMessage to "此功能需要相機存取權限以拍攝影像進行文字辨識，請授予相機權限以繼續。",
    UiTextKey.CameraPermissionGrant to "授予權限",
    UiTextKey.MicPermissionMessage to "需要麥克風權限以進行語音辨識，請授予權限。",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "刪除 {count} 個已選項目？此操作無法復原。",
    UiTextKey.WordBankDeleteConfirm to "確定要刪除「{word}」嗎？",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "全部接受",
    UiTextKey.FriendsRejectAllButton to "全部拒絕",
    UiTextKey.ChatBlockedCannotSend to "無法傳送訊息",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "解鎖 {name}？",
    UiTextKey.ShopUnlockCost to "費用：{cost} 枚硬幣",
    UiTextKey.ShopYourCoins to "您的硬幣：{coins}",
    UiTextKey.ShopUnlockButton to "解鎖",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "主要語言",
    UiTextKey.HelpPrimaryLanguageBody to "• 主要語言用於學習表的說明和建議\n" +
            "• 每 30 天只能變更一次以維持學習一致性\n" +
            "• 您可以在設定中變更主要語言\n" +
            "• 主要語言設定為全域設定，適用於所有畫面",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 提示：為獲得最佳辨識效果，請將「來源語言」設定為您掃描的文字語言。",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "無法變更用戶名",
    UiTextKey.SettingsUsernameCooldownMessage to "用戶名每 30 天只能變更一次。請在 {days} 天後再試。",
    UiTextKey.SettingsUsernameCooldownMessageHours to "用戶名每 30 天只能變更一次。請在 {hours} 小時後再試。",
    UiTextKey.SettingsUsernameConfirmTitle to "確認變更用戶名",
    UiTextKey.SettingsUsernameConfirmMessage to "變更用戶名後，需等待 30 天才能再次變更。是否繼續？",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "密碼由 Google 管理",
    UiTextKey.SpeechListeningLabel to "聆聽中… 請說話",
    UiTextKey.QuizLeaveTitle to "要離開測驗嗎？",
    UiTextKey.QuizLeaveMessage to "你的答案將會遺失。",
    UiTextKey.QuizLeaveConfirm to "離開",
    UiTextKey.QuizLeaveStay to "留下",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "加入最愛",
    UiTextKey.A11yRemoveFavorite to "從最愛移除",
    UiTextKey.A11yViewFriendProfile to "查看好友個人檔案",
    UiTextKey.A11yRefreshAutoDetect to "重新自動偵測",
    UiTextKey.A11yInstructions to "使用說明",
    UiTextKey.A11yClearText to "清除文字",
    UiTextKey.A11yAddCustomWords to "新增自訂單字",
    UiTextKey.A11ySpeakOriginal to "朗讀原文",
    UiTextKey.A11ySpeakTranslation to "朗讀翻譯",
    UiTextKey.A11ySpeakExample to "朗讀例句",
    UiTextKey.A11yCoinRules to "硬幣規則",
    UiTextKey.StatusWaiting to "等待中…",
    UiTextKey.ErrorNotLoggedIn to "尚未登入",
    UiTextKey.HistoryErrorDeleteFailed to "刪除失敗，請再試一次。",
    UiTextKey.HistoryErrorRenameFailed to "重新命名失敗，請再試一次。",
    UiTextKey.HistoryErrorDeleteSessionFailed to "無法刪除此對話，請再試一次。",
    UiTextKey.HistoryErrorLoadMoreFailed to "無法載入更多紀錄。",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "無法從最愛移除。",
    UiTextKey.HistoryErrorAddFavoriteFailed to "無法加入最愛。",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "無法將對話儲存至最愛。",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "無法將對話從最愛移除。",
    UiTextKey.TtsSpeaking to "朗讀中…",
    UiTextKey.TtsSpeakingTranslation to "正在朗讀翻譯…",
    UiTextKey.TtsSpoken to "✓ 已朗讀",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "辨識錯誤：{detail}",
    UiTextKey.SpeechStatusAutoDetecting to "正在自動偵測語言…",
    UiTextKey.SpeechStatusDetected to "偵測到：{language}",
    UiTextKey.SpeechStatusDetectedConfidence to "偵測到：{language}（信心度 {confidence}%）",
    UiTextKey.SpeechStatusEnterText to "請輸入或說出要翻譯的文字。",
    UiTextKey.SpeechStatusLoginRequired to "需要登入才能使用翻譯。",
    UiTextKey.SpeechStatusDetectFailed to "無法偵測來源語言，請手動選擇。",
    UiTextKey.SpeechStatusTranslationError to "翻譯錯誤：{detail}",
    UiTextKey.SpeechStatusScanningImage to "正在掃描圖片中的文字…",
    UiTextKey.SpeechStatusTextExtracted to "已成功擷取文字",
    UiTextKey.SpeechStatusOcrError to "圖片掃描錯誤：{detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "請先輸入或說出文字。",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "無法偵測語音的來源語言，請選擇來源語言。",
    UiTextKey.SpeechStatusRefreshed to "已重新整理。下次翻譯或朗讀時會再次自動偵測。",
    UiTextKey.ContinuousStatusLoginRequired to "請登入以使用連續翻譯。",
    UiTextKey.ContinuousStatusPreparingMic to "正在準備麥克風…",
    UiTextKey.ContinuousStatusTranslationError to "連續翻譯錯誤：{detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} 為避免重複失敗，連續模式已停止。",
    UiTextKey.ContinuousStatusRecognitionError to "連續辨識錯誤：{detail}",
    UiTextKey.ContinuousStatusStartError to "無法啟動連續模式：{detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "發生錯誤，請再試一次。",
    UiTextKey.ErrNoInternet to "沒有網路連線，請檢查網路後再試一次。",
    UiTextKey.ErrPermissionDenied to "您沒有執行此操作的權限。",
    UiTextKey.ErrSessionExpired to "您的登入已過期，請重新登入。",
    UiTextKey.ErrItemNotFound to "找不到所要求的項目，它可能已被刪除。",
    UiTextKey.ErrAccessDenied to "存取被拒。",
    UiTextKey.ErrAlreadyFriends to "您已經是此用戶的好友。",
    UiTextKey.ErrUserMaybeBlocked to "無法完成此操作，該用戶可能已被封鎖。",
    UiTextKey.ErrRequestGone to "此好友邀請已不存在。",
    UiTextKey.ErrRequestHandled to "此邀請已由其他人處理。",
    UiTextKey.ErrNotAuthorized to "您無權執行此操作。",
    UiTextKey.ErrTooManyRequests to "請求過於頻繁，請稍候再試。",
    UiTextKey.ErrInvalidInput to "輸入無效，請檢查後再試一次。",
    UiTextKey.ErrCannotCompleteNow to "目前無法完成此操作。",
    UiTextKey.ErrTimedOut to "操作逾時，請再試一次。",
    UiTextKey.FriendsMsgRemoved to "已成功移除好友。",
    UiTextKey.FriendsMsgRemoveFailed to "無法移除好友，請檢查網路連線後再試一次。",
    UiTextKey.FriendsMsgRemovedMany to "已移除好友。",
    UiTextKey.FriendsMsgNeedUsername to "管理好友邀請前，請先在個人檔案中設定用戶名稱。",
    UiTextKey.FriendsMsgMaxPending to "您已達到 {limit} 個待處理好友邀請的上限。請等待部分邀請被接受，或先取消一些再傳送。",
    UiTextKey.FriendsMsgRateLimit to "已超過頻率限制。每小時最多可傳送 {limit} 個好友邀請，請約 {minutes} 分鐘後再試。",
    UiTextKey.FriendsMsgNoteTooLong to "備註不可超過 {max} 個字元",
    UiTextKey.FriendsMsgRequestSent to "已傳送好友邀請！對方會收到通知。",
    UiTextKey.FriendsMsgAlreadyFriends to "您已經是此用戶的好友。",
    UiTextKey.FriendsMsgRequestPending to "您已向此用戶傳送待處理的邀請，請等待對方回覆。",
    UiTextKey.FriendsMsgProfileMissing to "找不到該用戶的個人檔案，對方可能已刪除帳戶。",
    UiTextKey.FriendsMsgYouBlocked to "您已封鎖此用戶，請先解除封鎖。",
    UiTextKey.FriendsMsgUnableToSend to "無法傳送好友邀請。",
    UiTextKey.FriendsMsgSendFailed to "傳送好友邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgAccepted to "已接受好友邀請！你們現在是好友了。",
    UiTextKey.FriendsMsgAcceptGone to "此邀請已不存在，可能已被取消。",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "您無權接受此邀請。",
    UiTextKey.FriendsMsgAcceptFailed to "接受邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgDeclined to "已拒絕邀請。",
    UiTextKey.FriendsMsgDeclineGone to "此邀請已不存在。",
    UiTextKey.FriendsMsgDeclineFailed to "拒絕邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgCancelled to "已取消好友邀請。",
    UiTextKey.FriendsMsgCancelGone to "此邀請已不存在，可能已被接受或拒絕。",
    UiTextKey.FriendsMsgCancelFailed to "取消邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgBatchAcceptAll to "已接受全部 {count} 個好友邀請！",
    UiTextKey.FriendsMsgBatchAcceptFailed to "接受邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgBatchAcceptMixed to "{success} 個已接受，{failed} 個失敗。請重試失敗的邀請。",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to "批次接受已在處理 {processed}/{total} 個邀請後取消。",
    UiTextKey.FriendsMsgBatchAcceptStopped to "批次接受已取消。",
    UiTextKey.FriendsMsgBatchDeclined to "已拒絕 {count} 個邀請。",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "批次拒絕已在處理 {processed}/{total} 個邀請後取消。",
    UiTextKey.FriendsMsgBatchDeclineStopped to "批次拒絕已取消。",
    UiTextKey.FriendsMsgBlockedRemoved to "已封鎖用戶並從好友中移除。",
    UiTextKey.FriendsMsgBlockFailed to "封鎖用戶失敗，請再試一次。",
    UiTextKey.FriendsMsgBlocked to "已封鎖用戶。",
    UiTextKey.FriendsMsgUnblocked to "已解除封鎖用戶。",
    UiTextKey.FriendsMsgUnblockFailed to "解除封鎖失敗，請再試一次。",
    UiTextKey.ChatMsgLoadFailed to "載入訊息失敗，請再試一次。",
    UiTextKey.ChatMsgTooLong to "訊息不可超過 {max} 個字元",
    UiTextKey.ChatMsgTooFast to "您傳送訊息太快了，請稍候。",
    UiTextKey.ChatMsgSendFailed to "傳送訊息失敗",
    UiTextKey.ChatMsgTranslateFailed to "翻譯失敗，請再試一次。",
    UiTextKey.MyProfileMsgLoadFailed to "載入個人檔案失敗，請再試一次。",
    UiTextKey.MyProfileMsgNeedUsername to "公開個人檔案前，請先設定用戶名稱。",
    UiTextKey.MyProfileMsgPublic to "個人檔案已設為公開",
    UiTextKey.MyProfileMsgPrivate to "個人檔案已設為私人",
    UiTextKey.MyProfileMsgVisibilityFailed to "更新可見度失敗，請再試一次。",
    UiTextKey.SharedMsgAdded to "已加入您的收藏",
    UiTextKey.SharedMsgDeleted to "已刪除項目",
    UiTextKey.SharedMsgDismissed to "已略過項目",
    UiTextKey.SharedMsgAcceptFailed to "接受項目失敗",
    UiTextKey.SharedMsgDeleteFailed to "刪除項目失敗",
    UiTextKey.SharedMsgDismissFailed to "略過項目失敗",
    UiTextKey.SharedMsgNoItemId to "沒有項目 ID",
    UiTextKey.SharedMsgLoadFailed to "載入分享內容失敗，請再試一次。",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "訊息不能為空",
    UiTextKey.FeedbackMsgTooShort to "意見至少需要 {min} 個字元",
    UiTextKey.FeedbackMsgTooLong to "意見不能超過 {max} 個字元",
    UiTextKey.FeedbackMsgRateLimited to "您最近提交的意見過多，請稍後再試。",
    UiTextKey.FeedbackMsgSubmitFailed to "提交意見失敗，請檢查網路連線。",
    UiTextKey.ShopMsgLoadFailed to "載入商店資料失敗",
    UiTextKey.ShopMsgPurchaseFailed to "購買失敗",
    UiTextKey.ShopMsgHistoryExpanded to "紀錄上限已擴充至 {limit} 筆！",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "調色盤已解鎖",
    UiTextKey.ShopMsgUnlockFailed to "解鎖調色盤失敗",
    UiTextKey.ShopMsgPaletteUnlocked to "調色盤已解鎖！",
    UiTextKey.ShopMsgPaletteSelectFailed to "變更調色盤失敗，請再試一次。",
    UiTextKey.ProfileMsgLoadFailed to "載入個人資料失敗",
    UiTextKey.ProfileMsgUsernameTooShort to "用戶名稱至少需要 {min} 個字元",
    UiTextKey.ProfileMsgUsernameTooLong to "用戶名稱不能超過 {max} 個字元",
    UiTextKey.ProfileMsgUsernameInvalidChars to "用戶名稱只能包含字母、數字和底線",
    UiTextKey.ProfileMsgVerifyFailed to "無法確認帳戶狀態，請再試一次。",
    UiTextKey.ProfileMsgUsernameTaken to "用戶名稱已被使用",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to "用戶名稱已更新。好友列表可能需要一點時間才會更新。",
    UiTextKey.ProfileMsgUsernameUpdated to "用戶名稱更新成功",
    UiTextKey.ProfileMsgUpdateFailed to "更新個人資料失敗",
    UiTextKey.ProfileMsgSetUsernameFailed to "設定用戶名稱失敗",
    UiTextKey.ProfileMsgDeleteFailed to "刪除帳戶失敗",
    UiTextKey.ProfileMsgInvalidPassword to "密碼錯誤，請再試一次。",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Google 重新驗證失敗，請再試一次。",
    UiTextKey.ProfileMsgGoogleNoToken to "Google 登入失敗：沒有 ID 權杖。",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Google 登入失敗，請再試一次。",
    UiTextKey.ProfileGoogleReauthHint to "請使用您的 Google 帳戶重新驗證以確認。",
    UiTextKey.ProfileContinueWithGoogle to "使用 Google 繼續",
    UiTextKey.SettingsMsgLanguageSaveFailed to "儲存語言設定失敗，請再試一次。",
    UiTextKey.SettingsMsgFontSaveFailed to "儲存字型大小失敗，請再試一次。",
    UiTextKey.SettingsMsgThemeSaveFailed to "儲存主題設定失敗，請再試一次。",
    UiTextKey.SettingsMsgAutoThemeFailed to "關閉自動主題失敗，請再試一次。",
    UiTextKey.SettingsMsgVoiceSaveFailed to "儲存語音設定失敗，請再試一次。",
    UiTextKey.SettingsMsgNotificationSaveFailed to "儲存通知設定失敗，請再試一次。",
    UiTextKey.AuthMsgEmailEmpty to "電子郵件不能為空",
    UiTextKey.AuthMsgEmailInvalid to "電子郵件格式無效",
    UiTextKey.AuthMsgTooManyLogins to "登入嘗試次數過多，請稍後再試。",
    UiTextKey.AuthMsgTooManyResets to "重設密碼嘗試次數過多，請稍後再試。",
    UiTextKey.AuthMsgGoogleEmptyToken to "Google 登入失敗：ID 權杖為空。",
    UiTextKey.AuthMsgGoogleNoToken to "Google 登入失敗：未收到 ID 權杖。",
    UiTextKey.AuthMsgGoogleFailedCode to "Google 登入失敗（代碼 {code}）。",
    UiTextKey.AuthMsgGoogleNotConfigured to "此版本未設定 Google 登入。",
    UiTextKey.ErrUnknown to "發生未知錯誤。",
    UiTextKey.ErrNetworkFailed to "網路連線失敗，請檢查網路連線。",
    UiTextKey.ErrOperationTimedOut to "操作逾時，請再試一次。",
    UiTextKey.ErrCancelled to "操作已取消。",
    UiTextKey.ErrUnexpected to "發生意外錯誤，請再試一次。",
    UiTextKey.ErrAuthInvalidEmail to "電子郵件地址格式錯誤。",
    UiTextKey.ErrAuthWrongPassword to "密碼錯誤。",
    UiTextKey.ErrAuthUserNotFound to "找不到使用此電子郵件的帳戶。",
    UiTextKey.ErrAuthUserDisabled to "此帳戶已被停用。",
    UiTextKey.ErrAuthTooManyRequests to "請求過多，請稍後再試。",
    UiTextKey.ErrAuthEmailInUse to "此電子郵件地址已被其他帳戶使用。",
    UiTextKey.ErrAuthFailed to "驗證失敗，請再試一次。",
    UiTextKey.ErrDbPermission to "您沒有存取此資料的權限。",
    UiTextKey.ErrDbUnavailable to "服務目前無法使用，請稍後再試。",
    UiTextKey.ErrDbGeneric to "資料庫錯誤，請再試一次。",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "載入學習教材失敗。",
    UiTextKey.LearningMsgSheetLoadFailed to "載入學習教材失敗。",
    UiTextKey.LearningMsgSheetGenerateCancelled to "已取消生成學習教材。",
    UiTextKey.LearningMsgSheetGenerateFailed to "生成學習教材失敗，請再試一次。",
    UiTextKey.LearningMsgQuizParseIncomplete to "測驗只有 {parsed}/{total} 題，請重新生成。",
    UiTextKey.LearningMsgQuizGenerateCancelled to "已取消生成測驗。",
    UiTextKey.LearningMsgQuizGenerateFailed to "生成測驗失敗，請再試一次。",
    UiTextKey.LearningMsgShareNotReady to "教材內容尚未就緒，請等待載入完成。",
    UiTextKey.QuizMsgNotGenerated to "尚未生成測驗。",
    UiTextKey.QuizMsgCorrupted to "已儲存的測驗已損壞，請重新生成。",
    UiTextKey.QuizMsgLoadFailed to "載入測驗失敗。",
    UiTextKey.QuizMsgSubmitFailed to "提交測驗失敗，請再試一次。",
    UiTextKey.ShareMsgFailed to "分享失敗，請再試一次。",
    UiTextKey.WordBankMsgLoadFailed to "載入單字庫失敗。",
    UiTextKey.WordBankMsgDeleteFailed to "刪除單字失敗，請再試一次。",
    UiTextKey.WordBankMsgNeedMoreRecords to "還需要 {count} 筆記錄才能更新單字庫",
    UiTextKey.WordBankMsgNoHistory to "此語言沒有翻譯記錄",
    UiTextKey.WordBankMsgGenerateFailed to "生成單字庫失敗，請再試一次。",
    UiTextKey.WordBankMsgShareIncomplete to "單字資料不完整，請重新整理後再試。",
    UiTextKey.CustomWordsMsgOriginalRequired to "原始單字為必填",
    UiTextKey.CustomWordsMsgOriginalTooLong to "原始單字不能超過 {max} 個字元",
    UiTextKey.CustomWordsMsgTranslatedRequired to "翻譯為必填",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "翻譯不能超過 {max} 個字元",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "發音不能超過 {max} 個字元",
    UiTextKey.CustomWordsMsgExampleTooLong to "例句不能超過 {max} 個字元",
    UiTextKey.CustomWordsMsgDuplicate to "此單字已存在於您的自訂單字庫",
    UiTextKey.CustomWordsMsgAddFailed to "新增單字失敗",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "語言更新請求無效",
    UiTextKey.CustomWordsMsgTranslateFailed to "翻譯失敗：{detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "更新單字語言失敗",
    UiTextKey.CustomWordsMsgLoadFailed to "載入自訂單字失敗",
    UiTextKey.FavoritesMsgLoadFailed to "載入最愛失敗",
    UiTextKey.FavoritesMsgLoadMoreFailed to "載入更多最愛失敗",
    UiTextKey.FavoritesMsgRefreshFailed to "重新整理最愛失敗",
    UiTextKey.FavoritesMsgRemoveFailed to "移除最愛失敗",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "刪除所選項目失敗",
    UiTextKey.FavoritesLoadMore to "載入更多",
    UiTextKey.A11yConfirmDelete to "確認刪除",
    UiTextKey.A11yDeleteMode to "刪除模式",
    UiTextKey.A11yExpand to "展開",
    UiTextKey.A11yCollapse to "收合",
    UiTextKey.EmptyNoHistoryTitle to "尚無紀錄",
    UiTextKey.EmptyNoFavoritesTitle to "尚無最愛",
    UiTextKey.EmptyNoLearningTitle to "尚無學習教材",
    UiTextKey.EmptySharedItemsMessage to "尚無與您分享的項目",
    UiTextKey.SharedMaterialLoadingContent to "正在載入內容...",
    UiTextKey.HelpVersionTemplate to "版本：{version}",
    UiTextKey.NavSignInToUse to "登入後才能使用{feature}。",
    UiTextKey.NavSignInAction to "登入",
    UiTextKey.NavTabLocked to "已鎖定",
    UiTextKey.HomeRecentTitle to "最近翻譯",
    UiTextKey.HomeRecentEmpty to "你最新的翻譯會顯示在這裡。",
    UiTextKey.HomeSeeAll to "查看全部",
    UiTextKey.HomeQuickActionsTitle to "開始翻譯",
    UiTextKey.HomeGuestTitle to "登入解鎖更多功能",
    UiTextKey.TranslateSwapLanguages to "互換語言",
    UiTextKey.TranslateShare to "分享",
    UiTextKey.TranslateSaveFavorite to "加入收藏",
    UiTextKey.TranslateAddToWords to "加入我的詞彙",
    UiTextKey.TranslateCopied to "已複製",
    UiTextKey.TranslateSavedFavorite to "已加入收藏",
    UiTextKey.TranslateAlreadyFavorite to "已在收藏中",
    UiTextKey.TranslateAddedToWords to "已加入我的詞彙",
    UiTextKey.TranslateFavoritesFull to "收藏已滿，請先刪除一項再儲存。",
    UiTextKey.TranslateAutoTranslate to "說完後自動翻譯",
    UiTextKey.FavoritesAddNote to "新增備註",
    UiTextKey.FavoritesEditNote to "編輯備註",
    UiTextKey.FavoritesNoteLabel to "備註",
    UiTextKey.FavoritesNoteSaved to "備註已儲存",
    UiTextKey.FavoritesNoteSaveFailed to "無法儲存備註，請再試一次。",
    UiTextKey.FavoritesFilterAll to "全部",
    UiTextKey.QuizFeedbackCorrect to "答對了！",
    UiTextKey.QuizFeedbackWrong to "不太對",
    UiTextKey.QuizStateCorrectAnswer to "正確答案",
    UiTextKey.QuizStateWrongAnswer to "錯誤答案",
    UiTextKey.QuizUnansweredTitle to "有些題目還沒作答",
    UiTextKey.QuizUnansweredMessage to "有 {count} 題還沒作答，將算作答錯。",
    UiTextKey.QuizSubmitAnyway to "仍然提交",
    UiTextKey.QuizGoToUnanswered to "去作答",
    UiTextKey.QuizResultExcellent to "表現優秀！",
    UiTextKey.QuizResultGood to "做得不錯！",
    UiTextKey.QuizResultKeepPractising to "繼續練習！",
    UiTextKey.QuizPracticeWrong to "練習答錯的題目",
    UiTextKey.QuizPracticeNoCoins to "練習回合：不會獲得硬幣。",
    UiTextKey.LearningSheetStartQuiz to "開始測驗",
    UiTextKey.LearningCardCountTemplate to "{count} 筆翻譯",
    UiTextKey.LearningCardWaitOther to "正在生成另一份學習表，請稍候。",
    UiTextKey.LearningCardReadyFirst to "可以生成你的第一份學習表。",
    UiTextKey.LearningCardReadyRegen to "新翻譯已足夠生成新的學習表。",
    UiTextKey.LearningCardOpenSheet to "打開學習表",
    UiTextKey.ReviewTitle to "複習",
    UiTextKey.ReviewShowAnswer to "顯示答案",
    UiTextKey.ReviewGradeAgain to "再來",
    UiTextKey.ReviewGradeHard to "困難",
    UiTextKey.ReviewGradeGood to "良好",
    UiTextKey.ReviewGradeEasy to "簡單",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} 天",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "新",
    UiTextKey.ReviewTapToFlip to "點擊卡片查看答案",
    UiTextKey.ReviewListen to "聆聽",
    UiTextKey.ReviewEmptyTitle to "還沒有可複習的單字",
    UiTextKey.ReviewEmptyMessage to "請先生成單字庫或加入你自己的單字。",
    UiTextKey.ReviewOpenWordBank to "打開單字庫",
    UiTextKey.ReviewCaughtUpTitle to "全部完成！",
    UiTextKey.ReviewCaughtUpTomorrow to "明天再來進行下一次複習。",
    UiTextKey.ReviewCaughtUpTemplate to "下一次複習在 {days} 天後。",
    UiTextKey.ReviewFinishedTitle to "複習完成",
    UiTextKey.ReviewFinishedTemplate to "已複習卡片：{count}",
    UiTextKey.ReviewLoadError to "無法載入你的單字。請檢查網路連線後再試一次。",
    UiTextKey.ReviewDoneButton to "完成",
    UiTextKey.LearningCardReview to "複習單字",
    UiTextKey.ReviewAnswerLabel to "意思",
    UiTextKey.ReviewGradePrompt to "你記得多清楚？",
    UiTextKey.StatsTitle to "你的進度",
    UiTextKey.StatsCurrentStreak to "目前連續天數",
    UiTextKey.StatsBestStreak to "最長連續天數",
    UiTextKey.StatsToday to "今天",
    UiTextKey.StatsDaysUnit to "天",
    UiTextKey.StatsDailyGoalTitle to "每日目標",
    UiTextKey.StatsDailyGoalHint to "每次翻譯、每張複習卡和每個測驗答案都計為 1。",
    UiTextKey.StatsWeekTitle to "最近 7 天",
    UiTextKey.StatsWeekSummaryTemplate to "最近 7 天共 {count} 次",
    UiTextKey.StatsCalendarTitle to "最近 12 週",
    UiTextKey.StatsCalendarSummaryTemplate to "最近 84 天中有 {count} 天在學習",
    UiTextKey.StatsCalendarLess to "少",
    UiTextKey.StatsCalendarMore to "多",
    UiTextKey.StatsQuizTitle to "測驗分數",
    UiTextKey.StatsQuizEmpty to "完成一次測驗即可在這裡看到分數。",
    UiTextKey.StatsQuizSummaryTemplate to "最近分數 {latest}%，平均 {average}%",
    UiTextKey.StatsLanguagesTitle to "依語言統計的翻譯",
    UiTextKey.StatsLanguagesEmpty to "還沒有翻譯。",
    UiTextKey.HomeTodayTitle to "今日目標",
    UiTextKey.HomeGoalTemplate to "已完成 {done} / {goal}",
    UiTextKey.HomeGoalReached to "目標達成，做得好！",
    UiTextKey.HomeStreakTemplate to "連續天數：{days}",
    UiTextKey.HomeSeeProgress to "查看你的進度",
    UiTextKey.WordBankSearchHint to "搜尋單字",
    UiTextKey.WordBankClearSearch to "清除搜尋",
    UiTextKey.WordBankFilterAll to "全部",
    UiTextKey.WordBankLevelBeginner to "初級",
    UiTextKey.WordBankLevelIntermediate to "中級",
    UiTextKey.WordBankLevelAdvanced to "高級",
    UiTextKey.WordBankShowingTemplate to "{total} 個單字中的 {shown} 個",
    UiTextKey.WordBankClearFilters to "清除篩選",
    UiTextKey.ChatDateToday to "今天",
    UiTextKey.ChatDateYesterday to "昨天",
    UiTextKey.ChatHideOriginal to "隱藏原文",
    UiTextKey.ChatJumpToLatest to "前往最新訊息",
    UiTextKey.ChatEmptyHint to "提示：點選「翻譯」即可用你的語言閱讀好友的訊息。",
    UiTextKey.ShareNewLabel to "新",
    UiTextKey.ShareAddToMyWords to "加入我的單字",
    UiTextKey.FriendsSearchHint to "依使用者名稱尋找",
    UiTextKey.FriendsMoreOptions to "{username} 的更多選項",
    UiTextKey.FriendsRemoveSelectedTemplate to "移除（{count}）",
    UiTextKey.ShareSendToFriend to "傳送給好友",
    UiTextKey.ShareSentTemplate to "已傳送給 {username}",
    UiTextKey.SettingsAccountTitle to "帳戶",
    UiTextKey.SettingsAppearanceTitle to "外觀",
    UiTextKey.SettingsLearningTitle to "學習",
    UiTextKey.SettingsAppearanceGuestDesc to "僅儲存在此裝置上。登入後可保存在你的帳戶中。",
    UiTextKey.A11yShowPassword to "顯示密碼",
    UiTextKey.A11yHidePassword to "隱藏密碼",
    UiTextKey.A11yLoading to "載入中",
    UiTextKey.PermissionOpenSettings to "開啟設定",
    UiTextKey.PermissionBlockedMessage to "此權限已關閉。請開啟「設定」，前往「權限」並允許。",
    UiTextKey.MicPermissionTitle to "使用麥克風",
    UiTextKey.NotifPermissionTitle to "要開啟通知嗎？",
    UiTextKey.NotifPermissionMessage to "好友傳送訊息、好友邀請或分享內容給你時通知你。你可以隨時在手機設定中關閉。",
    UiTextKey.ActionNotNow to "稍後再說",
    UiTextKey.OnboardingLanguageTitle to "選擇你的語言",
    UiTextKey.OnboardingLanguageDesc to "App 會以這個語言顯示文字。你之後可以在「設定」中更改。",
    UiTextKey.OnboardingPageIndicator to "第 {current} 頁，共 {total} 頁",
    UiTextKey.ShopCoinsHowTitle to "如何賺取硬幣",
    UiTextKey.ShopCoinsSpendLine to "• 在這裡用硬幣擴充歷史紀錄或解鎖新的色彩主題",
    UiTextKey.ErrSpeechTimedOut to "辨識逾時，請再試一次。",
    UiTextKey.ErrSpeechNoMatch to "未偵測到語音，請清楚說話後再試一次。",
    UiTextKey.ErrSpeechBadRequest to "請求無效，請檢查設定。",
    UiTextKey.ErrSpeechFailed to "語音辨識失敗，請再試一次。",
    UiTextKey.ErrTranslationTimedOut to "翻譯逾時，請再試一次。",
    UiTextKey.ErrServiceBusy to "服務暫時無法使用，請稍後再試。",
    UiTextKey.ErrTranslationUnavailable to "翻譯服務無法使用，請重新啟動應用程式後再試一次。",
    UiTextKey.ErrTranslationInvalidInput to "輸入無效，請檢查文字後再試一次。",
    UiTextKey.ErrTranslationFailed to "翻譯失敗，請再試一次。",
    UiTextKey.ErrLanguageNotSupported to "不支援所選的語言。",
    UiTextKey.ErrOcrNoText to "圖片中未偵測到文字，請改用更清晰的圖片。",
    UiTextKey.ErrOcrLoadFailed to "無法載入圖片，請再試一次。",
    UiTextKey.ErrOcrFailed to "圖片辨識失敗，請再試一次。",
    UiTextKey.ErrTtsFailed to "語音合成失敗，請再試一次。",
    UiTextKey.ErrTtsNoText to "沒有可朗讀的文字。",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "離線語言",
    UiTextKey.OfflineLanguagesRowDesc to "沒有網路也能翻譯輸入的文字",
    UiTextKey.OfflineLanguagesIntro to "下載語言後，沒有網路也能翻譯輸入的文字。語音與朗讀仍需要網路。",
    UiTextKey.OfflineLangChinese to "中文（粵語、繁體、簡體）",
    UiTextKey.OfflineLangEnglishNote to "所有離線語言都需要",
    UiTextKey.OfflinePackSize to "約 {size} MB",
    UiTextKey.OfflinePackDownload to "下載",
    UiTextKey.OfflinePackDownloading to "下載中…",
    UiTextKey.OfflinePackWaitingWifi to "等待 Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "已下載",
    UiTextKey.OfflinePackFailed to "下載失敗",
    UiTextKey.OfflinePackDeleteTitle to "刪除{language}？",
    UiTextKey.OfflinePackDeleteMessage to "之後可以再次下載。",
    UiTextKey.OfflinePackDeleteFailed to "無法刪除語言，請再試一次。",
    UiTextKey.OfflineWifiOnly to "僅透過 Wi-Fi 下載",
    UiTextKey.OfflineCantoneseNote to "沒有網路時，粵語會輸出香港用字的標準書面中文，而不是粵語書面語。",
    UiTextKey.OfflineByGoogle to "離線翻譯由 Google 提供",
    UiTextKey.OfflineNeedsInternet to "需要網路",
    UiTextKey.OfflinePackMissing to "若要在沒有網路時翻譯這組語言，請在「離線語言」下載所需語言。",
    UiTextKey.OfflineNeedSourceLanguage to "沒有網路時，請選擇來源語言。",
    UiTextKey.OfflineLanguageNotAvailable to "沒有網路時，只能翻譯英文、中文和日文。",
    UiTextKey.OfflineTranslationFailed to "離線翻譯失敗，請再試一次。",
    UiTextKey.HelpOfflineBody to "在「設定 > 離線語言」下載語言後，沒有網路也能翻譯輸入的文字。離線結果較不準確，粵語會輸出標準書面中文。語音與朗讀仍需要網路。離線翻譯由 Google 提供。",
    UiTextKey.OfflineWifiOnlyActiveNote to "已開始的下載會保持原有設定；變更僅適用於新的下載。",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "照片翻譯",
    UiTextKey.PhotoReading to "正在讀取文字…",
    UiTextKey.PhotoTranslating to "正在翻譯…",
    UiTextKey.PhotoShowTranslated to "譯文",
    UiTextKey.PhotoShowOriginal to "原文",
    UiTextKey.PhotoTextList to "文字清單",
    UiTextKey.PhotoShowPhoto to "顯示照片",
    UiTextKey.PhotoTapHint to "點一段文字即可複製、朗讀或儲存。",
    UiTextKey.PhotoTranslationLabel to "翻譯",
    UiTextKey.PhotoUseAllText to "將全部文字用於翻譯",
    UiTextKey.PhotoUseInTranslate to "用於翻譯",
    UiTextKey.PhotoSaveToHistory to "儲存到紀錄",
    UiTextKey.PhotoSavedToHistory to "已儲存到紀錄",
    UiTextKey.PhotoSaveFailed to "無法儲存，請再試一次。",
    UiTextKey.PhotoSaveNeedsLanguage to "請先選擇「從」語言才能儲存。",
    UiTextKey.PhotoTranslateFailed to "無法翻譯這張照片，請再試一次。",
    UiTextKey.HelpPhotoBody to "在翻譯頁拍照或選擇照片，就能直接在照片上看到翻譯。可切換譯文與原文、雙指縮放，點一段文字即可複製、朗讀、儲存或用於翻譯。文字清單會以文字顯示每一段。彎曲或背景複雜的文字可能無法整齊覆蓋。",
)
