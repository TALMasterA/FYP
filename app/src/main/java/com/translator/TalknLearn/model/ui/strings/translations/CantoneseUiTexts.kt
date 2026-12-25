package com.translator.TalknLearn.model.ui

/**
 * Cantonese (Hong Kong) UI text map — 廣東話介面文字。
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val CantoneseUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "收音",
    UiTextKey.CopyButton to "複製",
    UiTextKey.SpeakScriptButton to "朗讀原文",
    UiTextKey.TranslateButton to "翻譯",
    UiTextKey.CopyTranslationButton to "複製翻譯",
    UiTextKey.SpeakTranslationButton to "朗讀翻譯",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "介面語言",
    UiTextKey.DetectLanguageLabel to "偵測語言",
    UiTextKey.TranslateToLabel to "翻譯去",

    // Language names
    UiTextKey.LangEnUs to "英文",
    UiTextKey.LangZhHk to "廣東話",
    UiTextKey.LangJaJp to "日文",
    UiTextKey.LangZhCn to "簡體中文",
    UiTextKey.LangFrFr to "法文",
    UiTextKey.LangDeDe to "德文",
    UiTextKey.LangKoKr to "韓文",
    UiTextKey.LangEsEs to "西班牙文",
    UiTextKey.LangIdId to "印尼文",
    UiTextKey.LangViVn to "越南文",
    UiTextKey.LangThTh to "泰文",
    UiTextKey.LangFilPh to "菲律賓文",
    UiTextKey.LangMsMy to "馬來文",
    UiTextKey.LangPtBr to "葡萄牙文",
    UiTextKey.LangItIt to "意大利文",
    UiTextKey.LangRuRu to "俄文",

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
    UiTextKey.SpeechInputPlaceholder to "喺度輸入或使用麥克風...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "上一頁",
    UiTextKey.PaginationNextLabel to "下一頁",
    UiTextKey.PaginationPageLabelTemplate to "第 {page} / {total} 頁",

    // Toast
    UiTextKey.DisableText to "需要登入先可以使用翻譯功能同儲存翻譯紀錄。",

    // Error
    UiTextKey.ErrorRetryButton to "重試",

    // Shop
    UiTextKey.ShopTitle to "商店",
    UiTextKey.ShopCoinBalance to "你嘅金幣",
    UiTextKey.ShopHistoryExpansionTitle to "擴充歷史紀錄上限",
    UiTextKey.ShopHistoryExpansionDesc to "擴充歷史紀錄查看上限，睇多啲近期翻譯紀錄。",
    UiTextKey.ShopCurrentLimit to "目前上限：{limit} 條",
    UiTextKey.ShopMaxLimit to "最高上限：",
    UiTextKey.ShopBuyHistoryExpansion to "購買 (+{increment} 條，{cost} 個金幣)",
    UiTextKey.ShopInsufficientCoins to "金幣唔夠",
    UiTextKey.ShopMaxLimitReached to "已達最高上限",
    UiTextKey.ShopHistoryExpandedTitle to "擴充成功！",
    UiTextKey.ShopHistoryExpandedMessage to "歷史紀錄上限已擴充至 {limit} 條！而家可以睇多啲翻譯紀錄喇！",
    UiTextKey.ShopColorPaletteTitle to "顏色主題",
    UiTextKey.ShopColorPaletteDesc to "揀你嘅應用程式顏色主題，每個新主題 10 個金幣",
    UiTextKey.ShopEntry to "商店",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "語音設定",
    UiTextKey.VoiceSettingsDesc to "為每種語言揀文字轉語音嘅聲線。",

    // Instructions
    UiTextKey.SpeechInstructions to "撳麥克風掣開始語音辨認，完成後撳翻譯。如果你改咗文字或語言後自動偵測好似未更新，請撳右上角重新整理再試一次。",
    UiTextKey.HomeInstructions to "揀功能開始使用。",
    UiTextKey.ContinuousInstructions to "揀兩種語言，然後開始對話模式。",

    // Home
    UiTextKey.HomeTitle to "即時翻譯",
    UiTextKey.HelpTitle to "幫助",
    UiTextKey.SpeechTitle to "快速翻譯",
    UiTextKey.HomeStartButton to "開始翻譯",

    // Help
    UiTextKey.HelpCurrentTitle to "目前功能",
    UiTextKey.HelpCautionTitle to "注意事項",
    UiTextKey.HelpCurrentFeatures to "目前功能：\n" +
            "  • 快速翻譯：語音辨認後翻譯\n" +
            "  • 即時對話：雙向語音翻譯\n" +
            "  • 歷史紀錄：睇翻譯紀錄\n" +
            "  • 學習材料：從紀錄生成詞彙同測驗\n\n" +
            "翻譯：\n" +
            "  • 使用 Azure AI 語音辨認\n" +
            "  • 使用 Azure 翻譯服務\n",
    UiTextKey.HelpCaution to "注意事項：\n" +
            "  • 語音辨認需要網絡連線\n" +
            "  • 本地翻譯快取喺離線時都可以用\n" +
            "  • 重要翻譯請用專業服務核實\n\n" +
            "帳號同資料：\n" +
            "  • 歷史紀錄、學習同金幣功能需要登入\n" +
            "  • 用戶資料安全儲存喺 Firebase Firestore\n\n" +
            "排解問題：\n" +
            "  • 如果做咗所有需要步驟之後某個功能仲係用唔到，請重新開 App 再試一次\n",
    UiTextKey.HelpNotesTitle to "備註",
    UiTextKey.HelpNotes to "💡 使用技巧同排解問題：\n\n" +
            "攞到最佳翻譯效果：\n" +
            "  • 清晰同速度適中噉講嘢\n" +
            "  • 減少背景噪音以提升辨認準確度\n" +
            "  • 快速翻譯模式以短句效果最好\n\n" +
            "介面語言：\n" +
            "  • 基礎語言係英語；其他介面語言係 AI 翻譯\n" +
            "  • 廣東話版本係手動翻譯，準確度更高\n" +
            "更新同回饋：\n" +
            "  • 應用程式版本顯示喺設定 → 關於\n" +
            "  • 請喺設定 → 回饋提交意見，或者喺 GitHub 回報問題\n",

    // Feedback
    UiTextKey.FeedbackTitle to "回饋",
    UiTextKey.FeedbackDesc to "多謝你嘅回饋！請分享你嘅建議、錯誤回報或對應用程式嘅評論。",
    UiTextKey.FeedbackMessagePlaceholder to "請喺度輸入你嘅回饋...",
    UiTextKey.FeedbackSubmitButton to "提交回饋",
    UiTextKey.FeedbackSubmitting to "提交緊...",
    UiTextKey.FeedbackSuccessTitle to "多謝你！",
    UiTextKey.FeedbackSuccessMessage to "你嘅回饋已成功提交，多謝你嘅寶貴意見！",
    UiTextKey.FeedbackErrorTitle to "提交失敗",
    UiTextKey.FeedbackErrorMessage to "提交回饋失敗，請檢查你嘅網絡連線再試過。",
    UiTextKey.FeedbackMessageRequired to "請輸入你嘅回饋內容。",

    // Continuous mode
    UiTextKey.ContinuousTitle to "即時對話",
    UiTextKey.ContinuousStartButton to "開始對話",
    UiTextKey.ContinuousStopButton to "停止收音",
    UiTextKey.ContinuousStartScreenButton to "即時對話",
    UiTextKey.ContinuousPersonALabel to "A 講緊嘢",
    UiTextKey.ContinuousPersonBLabel to "B 講緊嘢",
    UiTextKey.ContinuousCurrentStringLabel to "目前文字：",
    UiTextKey.ContinuousSpeakerAName to "人物 A",
    UiTextKey.ContinuousSpeakerBName to "人物 B",
    UiTextKey.ContinuousTranslationSuffix to "・翻譯",
    UiTextKey.ContinuousPreparingMicText to "準備緊麥克風...（唔好講嘢）",
    UiTextKey.ContinuousTranslatingText to "翻譯緊...",

    // History
    UiTextKey.HistoryTitle to "歷史紀錄",
    UiTextKey.HistoryTabDiscrete to "快速翻譯",
    UiTextKey.HistoryTabContinuous to "即時對話",
    UiTextKey.HistoryNoContinuousSessions to "未有對話紀錄。",
    UiTextKey.HistoryNoDiscreteRecords to "未有翻譯紀錄。",
    UiTextKey.DialogDeleteRecordTitle to "刪除紀錄？",
    UiTextKey.DialogDeleteRecordMessage to "呢個操作無法還原。",
    UiTextKey.DialogDeleteSessionTitle to "刪除對話？",
    UiTextKey.DialogDeleteSessionMessage to "呢個對話入面所有紀錄都會刪除，操作無法還原。",
    UiTextKey.HistoryDeleteSessionButton to "刪除",
    UiTextKey.HistoryNameSessionTitle to "命名",
    UiTextKey.HistorySessionNameLabel to "對話名稱",
    UiTextKey.HistorySessionTitleTemplate to "對話 {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} 條紀錄",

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
    UiTextKey.AuthRegisterTitle to "註冊（停用中）",
    UiTextKey.AuthLoginHint to "請用你已登記嘅電郵同密碼。",
    UiTextKey.AuthRegisterRules to "開發期間停用註冊功能。\n注意：如果用唔存在嘅電郵，就唔可以重設密碼。\n" +
            "註冊規則：\n" +
            "• 電郵格式需正確（例如 name@example.com）\n" +
            "• 密碼最少 8 個字元\n" +
            "• 確認密碼需同密碼一樣",
    UiTextKey.AuthEmailLabel to "電郵",
    UiTextKey.AuthPasswordLabel to "密碼",
    UiTextKey.AuthConfirmPasswordLabel to "確認密碼",
        UiTextKey.AuthLoginButton to "登入",
        UiTextKey.AuthGoogleSignInButton to "用 Google 登入",
    UiTextKey.AuthRegisterButton to "註冊",
    UiTextKey.AuthToggleToRegister to "未有帳號？註冊（停用中）",
    UiTextKey.AuthToggleToLogin to "已有帳號？登入",
    UiTextKey.AuthErrorPasswordsMismatch to "密碼唔一樣。",
    UiTextKey.AuthErrorPasswordTooShort to "密碼最少需要 8 個字元。",
    UiTextKey.AuthRegistrationDisabled to "開發期間停用註冊功能。",
    UiTextKey.AuthResetEmailSent to "重設電郵已發出（如果電郵真實存在）。請查收你嘅收件箱。",

    // Password reset
    UiTextKey.ForgotPwText to "唔記得密碼？喺度重設",
    UiTextKey.ResetPwTitle to "重設密碼",
    UiTextKey.ResetPwText to "輸入你帳號嘅電郵，會發送重設連結。\n請確認該電郵已喺應用程式登記，否則唔會發郵件。\n",
    UiTextKey.ResetSendingText to "發送緊...",
    UiTextKey.ResetSendText to "發送重設郵件",

    // Settings
    UiTextKey.SettingsTitle to "設定",
    UiTextKey.SettingsPrimaryLanguageTitle to "主要語言",
    UiTextKey.SettingsPrimaryLanguageDesc to "用於學習說明同建議",
    UiTextKey.SettingsPrimaryLanguageLabel to "主要語言",
    UiTextKey.SettingsFontSizeTitle to "字體大小",
    UiTextKey.SettingsFontSizeDesc to "調整文字大小以提升閱讀體驗（跨裝置同步）",
    UiTextKey.SettingsScaleTemplate to "縮放：{pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} 個金幣",
    UiTextKey.SettingsColorSelectButton to "揀",
    UiTextKey.SettingsColorInUse to "使用緊",
    UiTextKey.SettingsPreviewHeadline to "標題：大文字預覽",
    UiTextKey.SettingsPreviewBody to "內文：一般文字預覽",
    UiTextKey.SettingsPreviewLabel to "標籤：細文字預覽",
    UiTextKey.SettingsAboutTitle to "關於",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "登入後，你嘅設定會自動儲存同同步到帳號。",
    UiTextKey.SettingsThemeTitle to "主題",
    UiTextKey.SettingsThemeSystem to "跟隨系統",
    UiTextKey.SettingsThemeLight to "淺色",
    UiTextKey.SettingsThemeDark to "深色",
    UiTextKey.SettingsThemeScheduled to "排程",
    UiTextKey.SettingsResetPW to "喺度重設密碼",
    UiTextKey.SettingsNotLoggedInWarning to "請先登入先可使用帳號設定。你仍然可以更改應用程式語言。",
    UiTextKey.SettingsVoiceLanguageLabel to "語言",
    UiTextKey.SettingsVoiceSelectLabel to "聲線",
    UiTextKey.SettingsVoiceDefault to "預設",

    // Learning
    UiTextKey.LearningTitle to "學習",
    UiTextKey.LearningHintCount to "(*) 次數 = 包含此語言嘅歷史翻譯紀錄數目。",
    UiTextKey.LearningErrorTemplate to "錯誤：%s",
    UiTextKey.LearningGenerate to "生成",
    UiTextKey.LearningRegenerate to "重新生成",
    UiTextKey.LearningGenerating to "生成緊...",
    UiTextKey.LearningSheetTitleTemplate to "{speclanguage} 學習表",
    UiTextKey.LearningSheetPrimaryTemplate to "主要語言：{speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "目前紀錄數：{nowCount}（生成時：{savedCount}）",
    UiTextKey.LearningSheetNoContent to "未有學習表內容。",
    UiTextKey.LearningSheetRegenerate to "重新生成",
    UiTextKey.LearningSheetGenerating to "生成緊...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 呢個係乜？",
    UiTextKey.LearningSheetWhatIsThisDesc to "呢份係根據你翻譯紀錄度身生成嘅學習表，包含詞彙、意思、例句同文法重點，幫你溫習。想測試自己，可以撳「測驗」按鈕。",
    UiTextKey.LearningRegenBlockedTitle to "目前無法重新生成",
    UiTextKey.LearningRegenBlockedMessage to "重新生成需要比上次生成多最少 5 條紀錄，你仲需要 {needed} 條。",
    UiTextKey.LearningRegenInfoTitle to "重新生成規則",
    UiTextKey.LearningRegenInfoMessage to "要重新生成學習材料：\n\n• 首次生成：隨時都可以生成\n• 重新生成：需比上次多最少 5 條翻譯紀錄\n\n當你有足夠新紀錄，掣就會啟用（藍色）。若掣係停用（灰色），請繼續翻譯以解鎖重新生成！\n\n💡 提示：若翻譯後數目未更新，請重啟應用程式以重新整理。",

    // Quiz
    UiTextKey.QuizTitleTemplate to "測驗：{language}",
    UiTextKey.QuizGenerateButton to "🔄 生成測驗",
    UiTextKey.QuizGenerating to "⏳ 生成緊...",
    UiTextKey.QuizBlocked to "🚫 已封鎖",
    UiTextKey.QuizWait to "⏳ 等緊...",
    UiTextKey.QuizCanEarnCoins to "🪙 可以攞金幣！",
    UiTextKey.QuizCancelButton to "取消",
    UiTextKey.QuizPreviousButton to "上一題",
    UiTextKey.QuizNextButton to "下一題",
    UiTextKey.QuizSubmitButton to "提交",
    UiTextKey.QuizRetakeButton to "重新測驗",
    UiTextKey.QuizBackButton to "返回",
    UiTextKey.QuizLoadingText to "載入測驗中...",
    UiTextKey.QuizGeneratingText to "生成測驗緊...",
    UiTextKey.QuizNoMaterialsTitle to "搵唔到學習材料",
    UiTextKey.QuizNoMaterialsMessage to "請返回先生成學習材料，再睇測驗。",
    UiTextKey.QuizErrorTitle to "⚠️ 測驗錯誤",
    UiTextKey.QuizErrorSuggestion to "建議：用上面嘅掣生成測驗。",
    UiTextKey.QuizCompletedTitle to "測驗完成！",
    UiTextKey.QuizAnswerReviewTitle to "答案回顧",
    UiTextKey.QuizYourAnswerTemplate to "你嘅答案：{Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "正確答案：{Answer}",
    UiTextKey.QuizQuestionTemplate to "第 {current} 題，共 {total} 題",
    UiTextKey.QuizAnotherGenInProgress to "⏳ 另一個生成任務進行緊，請等一等。",
    UiTextKey.QuizCoinRulesTitle to "🪙 金幣攞取規則",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ 點樣攞：",
    UiTextKey.QuizCoinRulesRequirements to "條件：",
    UiTextKey.QuizCoinRulesCurrentStatus to "目前狀態：",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ 下次測驗可以攞金幣！",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• 仲需 {count} 條紀錄先可以攞金幣",
    UiTextKey.QuizCoinRule1Coin to "• 每題答啱攞 1 個金幣",
    UiTextKey.QuizCoinRuleFirstAttempt to "• 每個測驗版本只係第一次作答有效",
    UiTextKey.QuizCoinRuleMatchMaterials to "• 測驗需同材料版本相符",
    UiTextKey.QuizCoinRulePlus10 to "• 需比上次攞金幣嘅測驗多 10 條以上紀錄",
    UiTextKey.QuizCoinRuleNoDelete to "• 刪除歷史紀錄唔可以重新攞金幣",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• 材料：{count} 條紀錄",
    UiTextKey.QuizCoinRuleQuizTemplate to "• 測驗：{count} 條紀錄",
    UiTextKey.QuizCoinRuleGotIt to "明白喇！",
    UiTextKey.QuizRegenConfirmTitle to "🔄 生成新測驗？",
    UiTextKey.QuizRegenCanEarnCoins to "✅ 呢個測驗可以攞金幣！（只限第一次作答）",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ 呢個測驗目前無法攞金幣。",
    UiTextKey.QuizRegenNeedMoreTemplate to "仲需多 {count} 條翻譯紀錄先符合金幣資格（比上次攞金幣嘅測驗多最少 10 條）。",
    UiTextKey.QuizRegenReminder to "提示：你仍然可以練習同重做測驗，但金幣只係第一次作答且有足夠新紀錄時先發放。",
    UiTextKey.QuizRegenGenerateButton to "生成",
    UiTextKey.QuizCoinsEarnedTitle to "✨ 攞到金幣！",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "恭喜！你攞到咗 {Coins} 個金幣！",
    UiTextKey.QuizCoinsRule1 to "• 只係第一次作答每題答啱攞 1 個金幣",
    UiTextKey.QuizCoinsRule2 to "• 重做相同測驗唔攞金幣",
    UiTextKey.QuizCoinsRule3 to "• 新測驗需比上次多 10 條以上紀錄",
    UiTextKey.QuizCoinsRule4 to "• 測驗需同目前材料版本相符",
    UiTextKey.QuizCoinsRule5 to "• 喺歷史紀錄頁面睇總金幣數",
    UiTextKey.QuizCoinsGreatButton to "正喎！",
    UiTextKey.QuizRecordsLabel to "條紀錄",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "歷史紀錄說明",
    UiTextKey.HistoryInfoLimitMessage to "歷史紀錄顯示最近 {limit} 條，可以喺商店擴充上限！",
    UiTextKey.HistoryInfoOlderRecordsMessage to "舊啲嘅紀錄仍然儲存緊，但唔顯示以優化效能。",
    UiTextKey.HistoryInfoFavoritesMessage to "要永久儲存重要翻譯，請撳任何紀錄上嘅愛心 ❤️ 圖示加入最愛。",
    UiTextKey.HistoryInfoViewFavoritesMessage to "喺設定 → 最愛中睇已儲存嘅最愛紀錄。",
    UiTextKey.HistoryInfoFilterMessage to "用篩選掣喺顯示嘅 {limit} 條紀錄中搜尋。",
    UiTextKey.HistoryInfoGotItButton to "明白喇",

    // Word bank
    UiTextKey.WordBankTitle to "生字庫",
    UiTextKey.WordBankSelectLanguage to "揀語言以睇或生成生字庫：",
    UiTextKey.WordBankNoHistory to "無翻譯紀錄",
    UiTextKey.WordBankNoHistoryHint to "開始翻譯以建立你嘅生字庫！",
    UiTextKey.WordBankWordsCount to "個生字",
    UiTextKey.WordBankGenerating to "生成緊...",
    UiTextKey.WordBankGenerate to "生成生字庫",
    UiTextKey.WordBankRefresh to "🔄 重新整理生字庫",
    UiTextKey.WordBankEmpty to "未有生字庫",
    UiTextKey.WordBankEmptyHint to "撳上面嘅掣，從翻譯歷史生成生字庫。",
    UiTextKey.WordBankExample to "例句：",
    UiTextKey.WordBankDifficulty to "難度：",
    UiTextKey.WordBankFilterNoResults to "冇符合篩選條件嘅生字",
    UiTextKey.WordBankRegenInfoTitle to "重新整理規則",
    UiTextKey.WordBankRegenInfoMessage to "要重新整理你嘅生字庫：\n\n• 首次生成：隨時都可以生成\n• 重新整理：需比上次生成多最少 20 條翻譯紀錄\n\n當你有足夠新紀錄，重新整理掣就會啟用（藍色）。若掣係停用（灰色），請繼續翻譯以解鎖重新整理！\n\n💡 提示：若翻譯後數目未更新，請重啟應用程式以重新整理。",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "登出？",
    UiTextKey.DialogLogoutMessage to "你需要重新登入先可以用翻譯功能 / 儲存同查看歷史紀錄。",
    UiTextKey.DialogGenerateOverwriteTitle to "覆蓋材料？",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "之前嘅材料將被覆蓋（如存在）。\n為 {speclanguage} 生成材料？",

    // Profile
    UiTextKey.ProfileTitle to "個人資料",
    UiTextKey.ProfileUsernameLabel to "用戶名",
    UiTextKey.ProfileUsernameHint to "輸入你嘅用戶名",
    UiTextKey.ProfileUpdateButton to "更新個人資料",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "刪除帳號",
    UiTextKey.AccountDeleteWarning to "⚠️ 呢個操作永久無法還原！",
    UiTextKey.AccountDeleteConfirmMessage to "你所有嘅資料，包括歷史紀錄、生字庫、學習材料同設定，將會永久刪除。請輸入密碼確認。",
    UiTextKey.AccountDeletePasswordLabel to "密碼",
        UiTextKey.AccountDeleteButton to "刪除我嘅帳號同資料",

    // Favorites
    UiTextKey.FavoritesTitle to "最愛",
    UiTextKey.FavoritesEmpty to "未有最愛紀錄",
    UiTextKey.FavoritesTabRecords to "紀錄",
    UiTextKey.FavoritesTabSessions to "對話",
    UiTextKey.FavoritesSessionsEmpty to "未有已儲存嘅對話",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} 條訊息",

    // Custom words
    UiTextKey.CustomWordsTitle to "自訂生字",
    UiTextKey.CustomWordsAdd to "加生字",
    UiTextKey.CustomWordsEdit to "編輯生字",
    UiTextKey.CustomWordsDelete to "刪除生字",
    UiTextKey.CustomWordsOriginalLabel to "原本生字",
    UiTextKey.CustomWordsTranslatedLabel to "翻譯",
    UiTextKey.CustomWordsPronunciationLabel to "發音（可選）",
    UiTextKey.CustomWordsExampleLabel to "例句（可選）",
    UiTextKey.CustomWordsOriginalLanguageLabel to "原本語言",
    UiTextKey.CustomWordsTranslationLanguageLabel to "翻譯語言",
    UiTextKey.CustomWordsSaveButton to "儲存",
    UiTextKey.CustomWordsCancelButton to "取消",

    // Language detection
    UiTextKey.LanguageDetectAuto to "自動偵測",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "從圖片掃描文字",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ 注意：圖片文字辨認可能唔係完全準確，請檢查擷取嘅文字。" +
            "支援拉丁字元（英語等）、中文、日文同韓文。",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "主題會喺排程時間自動切換",

    // Offline mode
    UiTextKey.OfflineSyncPending to "連線後將同步更改",

    // Image capture
    UiTextKey.ImageSourceTitle to "揀圖片來源",
    UiTextKey.ImageSourceCamera to "影相",
    UiTextKey.ImageSourceGallery to "從相簿揀",
    UiTextKey.ImageSourceCancel to "取消",
    UiTextKey.CameraCaptureContentDesc to "拍攝",

    // Friends
    UiTextKey.FriendsTitle to "朋友",
    UiTextKey.FriendsSearchTitle to "搜尋用戶",
    UiTextKey.FriendsSearchPlaceholder to "輸入用戶名或用戶 ID...",
    UiTextKey.FriendsSearchNoResults to "搵唔到用戶",
    UiTextKey.FriendsRequestsSection to "朋友請求（{count}）",
    UiTextKey.FriendsSectionTitle to "朋友（{count}）",
    UiTextKey.FriendsAcceptButton to "接受",
    UiTextKey.FriendsRejectButton to "拒絕",
    UiTextKey.FriendsSendRequestButton to "加",
    UiTextKey.FriendsCloseButton to "關閉",
    UiTextKey.FriendsCancelButton to "取消",
    UiTextKey.FriendsRemoveConfirm to "移除",
    UiTextKey.FriendsNewRequestsTemplate to "你有 {count} 個新朋友請求！",
    UiTextKey.FriendsSentRequestsSection to "已送出嘅請求（{count}）",
    UiTextKey.FriendsPendingStatus to "等緊處理",
    UiTextKey.FriendsCancelRequestButton to "取消請求",
    UiTextKey.FriendsDeleteModeButton to "刪除朋友",
    UiTextKey.FriendsDeleteMultipleTitle to "移除朋友",
    UiTextKey.FriendsDeleteMultipleMessage to "移除所選 {count} 位朋友？",
    UiTextKey.FriendsSearchMinChars3 to "請輸入最少 3 個字元以按用戶名搜尋",
    UiTextKey.FriendsSearchByUserIdHint to "或輸入完整用戶 ID 進行精確查詢",
    UiTextKey.FriendsStatusAlreadyFriends to "已經係朋友",
    UiTextKey.FriendsStatusRequestSent to "請求已發送 — 等緊回覆",
    UiTextKey.FriendsStatusRequestReceived to "呢位用戶已經發送咗請求畀你",

    // Chat
    UiTextKey.ChatTitle to "同 {username} 傾偈",
    UiTextKey.ChatInputPlaceholder to "輸入訊息...",
    UiTextKey.ChatSendButton to "發送",
    UiTextKey.ChatEmpty to "未有訊息，開始傾偈啦！",
    UiTextKey.ChatUnreadBadge to "{count} 條未讀",
    UiTextKey.ChatTranslateButton to "翻譯",
    UiTextKey.ChatTranslateDialogTitle to "翻譯對話",
    UiTextKey.ChatTranslateDialogMessage to "將朋友嘅訊息翻譯成你嘅偏好語言？系統會偵測每條訊息嘅語言並進行翻譯。",
    UiTextKey.ChatTranslateConfirm to "全部翻譯",
    UiTextKey.ChatShowOriginal to "顯示原文",
    UiTextKey.ChatShowTranslation to "顯示翻譯",
    UiTextKey.ChatTranslatedLabel to "已翻譯",

    // Sharing
    UiTextKey.ShareInboxTitle to "共享收件箱",
    UiTextKey.ShareInboxEmpty to "未有共享項目，朋友可以同你分享生字同學習材料！",
    UiTextKey.ShareWordButton to "分享生字",
    UiTextKey.ShareMaterialButton to "分享材料",
    UiTextKey.ShareSelectFriendTitle to "揀朋友",
    UiTextKey.ShareSelectFriendMessage to "揀要分享嘅朋友：",
    UiTextKey.ShareSuccess to "分享成功！",
    UiTextKey.ShareDismissButton to "忽略",
    UiTextKey.ShareTypeWord to "生字",
    UiTextKey.ShareTypeLearningSheet to "學習表",
    UiTextKey.ShareReceivedFrom to "來自：{username}",
    UiTextKey.ShareNewItemsTemplate to "收到 {count} 個新項目！",
    UiTextKey.ShareViewFullMaterial to "撳「查看」以閱讀完整材料",
    UiTextKey.ShareDeleteItemTitle to "刪除項目",
    UiTextKey.ShareDeleteItemMessage to "確定要刪除呢個共享項目？操作無法還原。",
    UiTextKey.ShareDeleteButton to "刪除",
    UiTextKey.ShareViewButton to "查看",
    UiTextKey.ShareItemNotFound to "搵唔到項目。",
    UiTextKey.ShareNoContent to "呢個材料冇可用內容。",
    UiTextKey.ShareSaveToSelf to "儲存俾自己嘅收件箱",
    UiTextKey.ShareSavedToSelf to "已儲存到你嘅收件箱！",

    // My profile
    UiTextKey.MyProfileTitle to "我嘅個人資料",
    UiTextKey.MyProfileUserId to "用戶 ID",
    UiTextKey.MyProfileUsername to "用戶名",
    UiTextKey.MyProfileCopyUserId to "複製用戶 ID",
    UiTextKey.MyProfileCopyUsername to "複製用戶名",
    UiTextKey.MyProfileShare to "分享個人資料",
    UiTextKey.MyProfileCopied to "已複製到剪貼板！",
    UiTextKey.MyProfilePrimaryLanguage to "主要語言",
    UiTextKey.MyProfileLearningLanguages to "學習語言",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "朋友頁面說明",
    UiTextKey.FriendsInfoMessage to "• 向下拉以手動重新整理朋友名單、請求同朋友狀態。\n" +
            "• 撳朋友卡片以開啟傾偈。\n" +
            "• 朋友卡片上嘅紅點（●）表示有未讀訊息，撳 ✓✓ 可以一次全部標記已讀。\n" +
            "• 用 📥 收件箱圖示睇共享材料，撳旁邊嘅 ✓✓ 可以消除紅點。\n" +
            "• 用朋友卡片上嘅 🚫 圖示封鎖該用戶——對方將從你嘅名單中移除，且無法再聯繫你。\n" +
            "• 封鎖用戶後，你同對方嘅傾偈紀錄也會被清除。\n" +
            "• 用垃圾桶圖示進入刪除模式以移除朋友。\n" +
            "• 移除朋友後，你哋之間嘅所有傾偈訊息也會被刪除。\n" +
            "• 用搜尋掣透過用戶名或用戶 ID 搵同加新朋友。\n" +
            "• 推送通知預設為關閉——可以喺通知設定中開啟。\n",
    UiTextKey.FriendsEmptyTitle to "未有朋友",
    UiTextKey.FriendsEmptyMessage to "用「加朋友」掣，透過用戶名或用戶 ID 搵朋友。\n",
    UiTextKey.FriendsInfoGotItButton to "明白喇",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "學習頁面說明",
    UiTextKey.LearningInfoMessage to "• 向下拉以手動重新整理你嘅語言紀錄數目。\n" +
            "• 每張卡片顯示一種語言同你擁有嘅翻譯紀錄數目。\n" +
            "• 撳「生成」以建立學習表（首次生成免費）。\n" +
            "• 重新生成需要比上次多最少 5 條紀錄。\n" +
            "• 撳學習表掣以開啟同學習你生成嘅材料。\n" +
            "• 生成學習表後可以進行測驗。",
    UiTextKey.LearningEmptyMessage to "開始翻譯以建立歷史紀錄。\n" +
            "學習表從你嘅翻譯歷史生成。\n" +
            "翻譯後向下拉以重新整理。",
    UiTextKey.LearningInfoGotItButton to "明白喇",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "生字庫頁面說明",
    UiTextKey.WordBankInfoMessage to "• 向下拉以手動重新整理你嘅生字庫語言清單。\n" +
            "• 揀語言以睇或生成其生字庫。\n" +
            "• 生字庫從你嘅翻譯歷史生成。\n" +
            "• 重新整理生字庫需要比上次多最少 20 條紀錄。\n" +
            "• 用自訂生字功能手動加你嘅詞彙。\n" +
            "• 你可以同朋友分享生字庫入面嘅生字。",
    UiTextKey.WordBankInfoGotItButton to "明白喇",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "共享收件箱說明",
    UiTextKey.ShareInboxInfoMessage to "• 向下拉以手動重新整理你嘅共享收件箱。\n" +
            "• 朋友分享嘅項目會顯示喺度。\n" +
            "• 生字可以接受加入你嘅生字庫，或者忽略。\n" +
            "• 學習表同測驗可以撳「查看」以閱讀詳細內容。\n" +
            "• 紅點（●）表示有新嘅/未讀項目。\n" +
            "• 忽略共享生字前會要求確認。",
    UiTextKey.ShareInboxInfoGotItButton to "明白喇",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "個人資料可見性",
    UiTextKey.MyProfileVisibilityPublic to "公開",
    UiTextKey.MyProfileVisibilityPrivate to "私人",
    UiTextKey.MyProfileVisibilityDescription to "公開：任何人都可以搜尋同加你為朋友。\n私人：搜尋時搵唔到你。",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "忽略生字",
    UiTextKey.ShareDismissWordMessage to "確定要忽略呢個共享生字？操作無法還原。",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "忽略",
    UiTextKey.AccessibilityWordBankExists to "生字庫已存在",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "T.回饋",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "通知設定",
    UiTextKey.FriendsNotifSettingsTitle to "通知偏好設定",
    UiTextKey.FriendsNotifNewMessages to "新傾偈訊息",
    UiTextKey.FriendsNotifFriendRequests to "收到朋友請求",
    UiTextKey.FriendsNotifRequestAccepted to "朋友請求已接受",
    UiTextKey.FriendsNotifSharedInbox to "新共享收件箱項目",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "應用程式內徽章（紅點）",
    UiTextKey.InAppBadgeMessages to "未讀傾偈訊息徽章",
    UiTextKey.InAppBadgeFriendRequests to "等待中朋友請求徽章",
    UiTextKey.InAppBadgeSharedInbox to "未讀共享收件箱徽章",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "仲需 {needed} 條翻譯先可以生成材料",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "切換去即時對話 →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "清除對話",
    UiTextKey.ChatClearConversationMessage to "隱藏呢個對話入面所有訊息？即使你離開再返嚟，訊息仍然會對你永久隱藏。對方唔受影響。",
    UiTextKey.ChatClearConversationConfirm to "全部清除",
    UiTextKey.ChatClearConversationSuccess to "對話已清除",

    // Block user
    UiTextKey.BlockUserButton to "封鎖",
    UiTextKey.BlockUserTitle to "封鎖用戶？",
    UiTextKey.BlockUserMessage to "封鎖 {username}？對方將從你嘅朋友名單中移除，仲無法再聯繫你。",
    UiTextKey.BlockUserConfirm to "封鎖",
    UiTextKey.BlockedUsersTitle to "已封鎖用戶",
    UiTextKey.BlockedUsersEmpty to "冇已封鎖嘅用戶。",
    UiTextKey.UnblockUserButton to "解除封鎖",
    UiTextKey.UnblockUserTitle to "解除封鎖？",
    UiTextKey.UnblockUserMessage to "解除封鎖 {username}？對方將可以再次發送朋友請求。",
    UiTextKey.BlockedUsersManageButton to "管理已封鎖用戶",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "請求備註（可選）",
    UiTextKey.FriendsRequestNotePlaceholder to "加一個短備註...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "學習表已就緒！撳嚟開啟。",
    UiTextKey.GenerationBannerWordBank to "生字庫已就緒！撳嚟查看。",
    UiTextKey.GenerationBannerQuiz to "測驗已就緒！撳嚟開始。",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "繁體中文",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "朋友系統",
    UiTextKey.HelpFriendSystemBody to "• 透過用戶名或用戶 ID 搵朋友\n" +
            "• 發送、接受或拒絕朋友請求\n" +
            "• 同朋友即時傾偈，仲可以翻譯對話\n" +
            "• 同朋友分享生字同學習資料\n" +
            "• 共享收件匣可收到並管理朋友傳嚟嘅嘢\n" +
            "• 朋友卡片或收件匣上嘅紅點 (●) 表示有未讀訊息或新嘢\n" +
            "• 向下掹嚟重新整理朋友名單同請求",
    UiTextKey.HelpProfileVisibilityTitle to "個人資料可見度",
    UiTextKey.HelpProfileVisibilityBody to "• 你可以喺「我嘅個人資料」設定度將個人資料設為公開或私人\n" +
            "• 公開：任何人都可以搵到你同發送朋友請求\n" +
            "• 私人：你嘅資料唔會喺搜尋結果中出現\n" +
            "• 即使設為私人，仲可以分享用戶 ID 嚟加朋友",
    UiTextKey.HelpColorPalettesTitle to "色彩主題同金幣",
    UiTextKey.HelpColorPalettesBody to "• 1 個免費主題：天藍（預設）\n" +
            "• 10 個可解鎖主題，每個要 10 枚金幣\n" +
            "• 完成測驗就可以攞金幣\n" +
            "• 金幣可以用嚟解鎖色彩主題或擴充歷史紀錄上限\n" +
            "• 自動主題：早上 6 點至下午 6 點淺色模式，下午 6 點至早上 6 點深色模式",
    UiTextKey.HelpPrivacyTitle to "私隱同資料",
    UiTextKey.HelpPrivacyBody to "• 聲音只係用嚟辨識語音，唔會永久儲存\n" +
            "• OCR 喺裝置上處理（私隱優先）\n" +
            "• 你可以隨時刪除帳號同所有資料\n" +
            "• 將個人資料設為私人可以防止其他人透過搜尋搵到你\n" +
            "• 所有資料透過 Firebase 安全同步",
    UiTextKey.HelpAppVersionTitle to "應用程式版本",
    UiTextKey.HelpAppVersionNotes to "• 歷史紀錄上限係 30–60 條（可以用金幣擴充）\n" +
            "• 用戶名必須唯一——改名後舊名就釋出\n" +
            "• 應用程式版本更新時會自動登出保障安全\n" +
            "• 所有翻譯由 Azure AI 服務提供",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "即時翻譯",
    UiTextKey.OnboardingPage1Desc to "快速翻譯適合短句，即時對話適合多輪傾偈。",
    UiTextKey.OnboardingPage2Title to "學習詞彙",
    UiTextKey.OnboardingPage2Desc to "根據你嘅翻譯歷史生成詞彙表同測驗。",
    UiTextKey.OnboardingPage3Title to "同朋友聯繫",
    UiTextKey.OnboardingPage3Desc to "傾偈、分享詞彙，一齊學習。",
    UiTextKey.OnboardingSkipButton to "跳過",
    UiTextKey.OnboardingNextButton to "下一步",
    UiTextKey.OnboardingGetStartedButton to "開始啦",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 歡迎返嚟，{name}！",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "用戶名：",
    UiTextKey.ChatUserIdLabel to "用戶 ID：",
    UiTextKey.ChatLearningLabel to "學緊：",
    UiTextKey.ChatBlockedMessage to "你唔可以向呢個用戶發送訊息。",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "搜尋",
    UiTextKey.CustomWordsEmptyState to "未有自訂生字",
    UiTextKey.CustomWordsEmptyHint to "撳 + 嚟加你嘅生字",
    UiTextKey.CustomWordsNoSearchResults to "冇符合搜尋嘅生字",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} 筆紀錄",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID：{id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "電郵：{email}",
    UiTextKey.ProfileUsernameHintFull to "供朋友搜尋嘅用戶名（3-20 個字，字母/數字/_）",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "呢個語言冇可用嘅語音選項",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "應用程式已更新，請重新登入",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "最愛上限已到",
    UiTextKey.FavoritesLimitMessage to "你最多可以儲存 20 個最愛項目，請先移除部分最愛再新增。",
    UiTextKey.FavoritesLimitGotIt to "好",
    UiTextKey.FavoritesInfoTitle to "關於最愛",
    UiTextKey.FavoritesInfoMessage to "你可以儲存最多 20 個最愛項目（包括紀錄同對話），呢個限制有助減少資料庫讀取，保持應用流暢。要加更多就先移除現有嘅最愛。",
    UiTextKey.FavoritesInfoGotIt to "明白喇",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "無法更改語言",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "主要語言每 30 日只可以更改一次。請喺 {days} 日後再試。",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "主要語言每 30 日只可以更改一次。請喺 {hours} 小時後再試。",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "確認更改語言",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "更改主要語言後，需要等 30 日先可以再改。繼續？",

    // Bottom navigation
    UiTextKey.NavHome to "主頁",
    UiTextKey.NavTranslate to "翻譯",
    UiTextKey.NavLearn to "學習",
    UiTextKey.NavFriends to "朋友",
    UiTextKey.NavSettings to "設定",

    // Permissions
    UiTextKey.CameraPermissionTitle to "需要相機權限",
    UiTextKey.CameraPermissionMessage to "呢個功能需要相機權限嚟影相辨認文字，請授權相機權限先可以繼續。",
    UiTextKey.CameraPermissionGrant to "授權",
    UiTextKey.MicPermissionMessage to "需要麥克風權限嚟進行語音辨識，請授權。",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "刪除 {count} 個已選項目？呢個操作無法還原。",
    UiTextKey.WordBankDeleteConfirm to "確定要刪除「{word}」？",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "全部接受",
    UiTextKey.FriendsRejectAllButton to "全部拒絕",
    UiTextKey.ChatBlockedCannotSend to "無法發送訊息",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "解鎖 {name}？",
    UiTextKey.ShopUnlockCost to "費用：{cost} 枚金幣",
    UiTextKey.ShopYourCoins to "你嘅金幣：{coins}",
    UiTextKey.ShopUnlockButton to "解鎖",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "主要語言",
    UiTextKey.HelpPrimaryLanguageBody to "• 主要語言用於學習表嘅解釋同建議\n" +
            "• 每 30 日只可以更改一次以保持學習一致性\n" +
            "• 你可以喺設定中更改主要語言\n" +
            "• 主要語言設定係全域性嘅，適用於所有畫面",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 提示：為咗更準確嘅辨識效果，請將「來源語言」設定為你掃描嘅文字語言。",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "無法更改用戶名",
    UiTextKey.SettingsUsernameCooldownMessage to "用戶名每 30 日只可以更改一次。請喺 {days} 日後再試。",
    UiTextKey.SettingsUsernameCooldownMessageHours to "用戶名每 30 日只可以更改一次。請喺 {hours} 小時後再試。",
    UiTextKey.SettingsUsernameConfirmTitle to "確認更改用戶名",
    UiTextKey.SettingsUsernameConfirmMessage to "更改用戶名後，需要等 30 日先可以再改。繼續？",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "密碼由 Google 管理",
    UiTextKey.SpeechListeningLabel to "聆聽緊… 請講嘢",
    UiTextKey.QuizLeaveTitle to "離開測驗？",
    UiTextKey.QuizLeaveMessage to "你嘅答案會冇咗。",
    UiTextKey.QuizLeaveConfirm to "離開",
    UiTextKey.QuizLeaveStay to "留低",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "加入最愛",
    UiTextKey.A11yRemoveFavorite to "從最愛移除",
    UiTextKey.A11yViewFriendProfile to "查看好友個人檔案",
    UiTextKey.A11yRefreshAutoDetect to "重新自動偵測",
    UiTextKey.A11yInstructions to "使用說明",
    UiTextKey.A11yClearText to "清除文字",
    UiTextKey.A11yAddCustomWords to "加入自訂字詞",
    UiTextKey.A11ySpeakOriginal to "讀出原文",
    UiTextKey.A11ySpeakTranslation to "讀出翻譯",
    UiTextKey.A11ySpeakExample to "讀出例句",
    UiTextKey.A11yCoinRules to "金幣規則",
    UiTextKey.StatusWaiting to "等緊…",
    UiTextKey.ErrorNotLoggedIn to "未登入",
    UiTextKey.HistoryErrorDeleteFailed to "刪除失敗，請再試一次。",
    UiTextKey.HistoryErrorRenameFailed to "改名失敗，請再試一次。",
    UiTextKey.HistoryErrorDeleteSessionFailed to "刪除唔到呢個對話，請再試一次。",
    UiTextKey.HistoryErrorLoadMoreFailed to "載入唔到更多紀錄。",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "從最愛移除唔到。",
    UiTextKey.HistoryErrorAddFavoriteFailed to "加入最愛唔到。",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "儲存唔到對話去最愛。",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "從最愛移除唔到對話。",
    UiTextKey.TtsSpeaking to "讀緊…",
    UiTextKey.TtsSpeakingTranslation to "讀緊翻譯…",
    UiTextKey.TtsSpoken to "✓ 讀完",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "辨識錯誤：{detail}",
    UiTextKey.SpeechStatusAutoDetecting to "自動偵測緊語言…",
    UiTextKey.SpeechStatusDetected to "偵測到：{language}",
    UiTextKey.SpeechStatusDetectedConfidence to "偵測到：{language}（信心度 {confidence}%）",
    UiTextKey.SpeechStatusEnterText to "請輸入或講出要翻譯嘅文字。",
    UiTextKey.SpeechStatusLoginRequired to "需要登入先可以用翻譯。",
    UiTextKey.SpeechStatusDetectFailed to "偵測唔到來源語言，請手動揀選。",
    UiTextKey.SpeechStatusTranslationError to "翻譯錯誤：{detail}",
    UiTextKey.SpeechStatusScanningImage to "掃描緊圖片入面嘅文字…",
    UiTextKey.SpeechStatusTextExtracted to "成功擷取文字",
    UiTextKey.SpeechStatusOcrError to "圖片掃描錯誤：{detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "請先輸入或講出文字。",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "偵測唔到語音嘅來源語言，請揀選來源語言。",
    UiTextKey.SpeechStatusRefreshed to "已重新整理。下次翻譯或朗讀時會再自動偵測。",
    UiTextKey.ContinuousStatusLoginRequired to "請登入先可以用連續翻譯。",
    UiTextKey.ContinuousStatusPreparingMic to "準備緊咪高峰…",
    UiTextKey.ContinuousStatusTranslationError to "連續翻譯錯誤：{detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} 為咗避免重複失敗，連續模式已停止。",
    UiTextKey.ContinuousStatusRecognitionError to "連續辨識錯誤：{detail}",
    UiTextKey.ContinuousStatusStartError to "開始唔到連續模式：{detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "出咗啲問題，請再試一次。",
    UiTextKey.ErrNoInternet to "冇網絡連線，請檢查網絡之後再試一次。",
    UiTextKey.ErrPermissionDenied to "你冇權限做呢個操作。",
    UiTextKey.ErrSessionExpired to "你嘅登入已經過期，請重新登入。",
    UiTextKey.ErrItemNotFound to "搵唔到你要嘅項目，可能已經被刪除咗。",
    UiTextKey.ErrAccessDenied to "存取被拒。",
    UiTextKey.ErrAlreadyFriends to "你哋已經係好友。",
    UiTextKey.ErrUserMaybeBlocked to "做唔到呢個操作，對方可能已經被封鎖。",
    UiTextKey.ErrRequestGone to "呢個好友邀請已經唔存在。",
    UiTextKey.ErrRequestHandled to "呢個邀請已經有其他人處理咗。",
    UiTextKey.ErrNotAuthorized to "你冇權做呢個操作。",
    UiTextKey.ErrTooManyRequests to "請求太頻繁，請等一陣再試。",
    UiTextKey.ErrInvalidInput to "輸入無效，請檢查之後再試一次。",
    UiTextKey.ErrCannotCompleteNow to "而家做唔到呢個操作。",
    UiTextKey.ErrTimedOut to "操作逾時，請再試一次。",
    UiTextKey.FriendsMsgRemoved to "已成功移除好友。",
    UiTextKey.FriendsMsgRemoveFailed to "移除唔到好友，請檢查網絡連線之後再試一次。",
    UiTextKey.FriendsMsgRemovedMany to "已移除好友。",
    UiTextKey.FriendsMsgNeedUsername to "管理好友邀請之前，請先喺個人檔案設定用戶名。",
    UiTextKey.FriendsMsgMaxPending to "你已經到咗 {limit} 個待處理好友邀請嘅上限。請等部分邀請被接受，或者取消一啲先再發送。",
    UiTextKey.FriendsMsgRateLimit to "超出頻率限制。每個鐘最多可以發送 {limit} 個好友邀請，請大約 {minutes} 分鐘後再試。",
    UiTextKey.FriendsMsgNoteTooLong to "備註唔可以超過 {max} 個字元",
    UiTextKey.FriendsMsgRequestSent to "好友邀請已發送！對方會收到通知。",
    UiTextKey.FriendsMsgAlreadyFriends to "你哋已經係好友。",
    UiTextKey.FriendsMsgRequestPending to "你已經向呢個用戶發送咗邀請，請等對方回覆。",
    UiTextKey.FriendsMsgProfileMissing to "搵唔到對方嘅個人檔案，佢可能已經刪除咗帳戶。",
    UiTextKey.FriendsMsgYouBlocked to "你已經封鎖咗呢個用戶，請先解除封鎖。",
    UiTextKey.FriendsMsgUnableToSend to "發送唔到好友邀請。",
    UiTextKey.FriendsMsgSendFailed to "發送好友邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgAccepted to "已接受好友邀請！你哋而家係好友。",
    UiTextKey.FriendsMsgAcceptGone to "呢個邀請已經唔存在，可能已經被取消。",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "你冇權接受呢個邀請。",
    UiTextKey.FriendsMsgAcceptFailed to "接受邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgDeclined to "已拒絕邀請。",
    UiTextKey.FriendsMsgDeclineGone to "呢個邀請已經唔存在。",
    UiTextKey.FriendsMsgDeclineFailed to "拒絕邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgCancelled to "已取消好友邀請。",
    UiTextKey.FriendsMsgCancelGone to "呢個邀請已經唔存在，可能已經被接受或者拒絕。",
    UiTextKey.FriendsMsgCancelFailed to "取消邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgBatchAcceptAll to "已接受全部 {count} 個好友邀請！",
    UiTextKey.FriendsMsgBatchAcceptFailed to "接受邀請失敗，請再試一次。",
    UiTextKey.FriendsMsgBatchAcceptMixed to "{success} 個已接受，{failed} 個失敗。請重試失敗嘅邀請。",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to "批量接受喺處理咗 {processed}/{total} 個邀請之後取消咗。",
    UiTextKey.FriendsMsgBatchAcceptStopped to "批量接受已取消。",
    UiTextKey.FriendsMsgBatchDeclined to "已拒絕 {count} 個邀請。",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "批量拒絕喺處理咗 {processed}/{total} 個邀請之後取消咗。",
    UiTextKey.FriendsMsgBatchDeclineStopped to "批量拒絕已取消。",
    UiTextKey.FriendsMsgBlockedRemoved to "已封鎖用戶並從好友移除。",
    UiTextKey.FriendsMsgBlockFailed to "封鎖用戶失敗，請再試一次。",
    UiTextKey.FriendsMsgBlocked to "已封鎖用戶。",
    UiTextKey.FriendsMsgUnblocked to "已解除封鎖用戶。",
    UiTextKey.FriendsMsgUnblockFailed to "解除封鎖失敗，請再試一次。",
    UiTextKey.ChatMsgLoadFailed to "載入訊息失敗，請再試一次。",
    UiTextKey.ChatMsgTooLong to "訊息唔可以超過 {max} 個字元",
    UiTextKey.ChatMsgTooFast to "你發訊息太快喇，請等一陣。",
    UiTextKey.ChatMsgSendFailed to "發送訊息失敗",
    UiTextKey.ChatMsgTranslateFailed to "翻譯失敗，請再試一次。",
    UiTextKey.MyProfileMsgLoadFailed to "載入個人檔案失敗，請再試一次。",
    UiTextKey.MyProfileMsgNeedUsername to "公開個人檔案之前，請先設定用戶名。",
    UiTextKey.MyProfileMsgPublic to "個人檔案已設為公開",
    UiTextKey.MyProfileMsgPrivate to "個人檔案已設為私人",
    UiTextKey.MyProfileMsgVisibilityFailed to "更新可見度失敗，請再試一次。",
    UiTextKey.SharedMsgAdded to "已加入你嘅收藏",
    UiTextKey.SharedMsgDeleted to "已刪除項目",
    UiTextKey.SharedMsgDismissed to "已略過項目",
    UiTextKey.SharedMsgAcceptFailed to "接受項目失敗",
    UiTextKey.SharedMsgDeleteFailed to "刪除項目失敗",
    UiTextKey.SharedMsgDismissFailed to "略過項目失敗",
    UiTextKey.SharedMsgNoItemId to "冇項目 ID",
    UiTextKey.SharedMsgLoadFailed to "載入分享內容失敗，請再試一次。",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "訊息唔可以留空",
    UiTextKey.FeedbackMsgTooShort to "意見最少要有 {min} 個字",
    UiTextKey.FeedbackMsgTooLong to "意見唔可以多過 {max} 個字",
    UiTextKey.FeedbackMsgRateLimited to "你最近提交咗太多意見，請稍後再試。",
    UiTextKey.FeedbackMsgSubmitFailed to "提交意見失敗，請檢查網絡連線。",
    UiTextKey.ShopMsgLoadFailed to "載入商店資料失敗",
    UiTextKey.ShopMsgPurchaseFailed to "購買失敗",
    UiTextKey.ShopMsgHistoryExpanded to "記錄上限已經擴展到 {limit} 條！",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "調色板已經解鎖咗",
    UiTextKey.ShopMsgUnlockFailed to "解鎖調色板失敗",
    UiTextKey.ShopMsgPaletteUnlocked to "調色板已解鎖！",
    UiTextKey.ShopMsgPaletteSelectFailed to "更改調色板失敗，請再試一次。",
    UiTextKey.ProfileMsgLoadFailed to "載入個人資料失敗",
    UiTextKey.ProfileMsgUsernameTooShort to "用戶名最少要有 {min} 個字",
    UiTextKey.ProfileMsgUsernameTooLong to "用戶名唔可以多過 {max} 個字",
    UiTextKey.ProfileMsgUsernameInvalidChars to "用戶名只可以用字母、數字同底線",
    UiTextKey.ProfileMsgVerifyFailed to "未能確認帳戶狀態，請再試一次。",
    UiTextKey.ProfileMsgUsernameTaken to "用戶名已經有人用咗",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to "用戶名已更新。朋友列表可能要等一陣先會更新。",
    UiTextKey.ProfileMsgUsernameUpdated to "用戶名更新成功",
    UiTextKey.ProfileMsgUpdateFailed to "更新個人資料失敗",
    UiTextKey.ProfileMsgSetUsernameFailed to "設定用戶名失敗",
    UiTextKey.ProfileMsgDeleteFailed to "刪除帳戶失敗",
    UiTextKey.ProfileMsgInvalidPassword to "密碼唔啱，請再試一次。",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Google 重新驗證失敗，請再試一次。",
    UiTextKey.ProfileMsgGoogleNoToken to "Google 登入失敗：冇 ID 權杖。",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Google 登入失敗，請再試一次。",
    UiTextKey.ProfileGoogleReauthHint to "請用你嘅 Google 帳戶重新驗證以確認。",
    UiTextKey.ProfileContinueWithGoogle to "用 Google 繼續",
    UiTextKey.SettingsMsgLanguageSaveFailed to "儲存語言設定失敗，請再試一次。",
    UiTextKey.SettingsMsgFontSaveFailed to "儲存字體大小失敗，請再試一次。",
    UiTextKey.SettingsMsgThemeSaveFailed to "儲存主題設定失敗，請再試一次。",
    UiTextKey.SettingsMsgAutoThemeFailed to "關閉自動主題失敗，請再試一次。",
    UiTextKey.SettingsMsgVoiceSaveFailed to "儲存語音設定失敗，請再試一次。",
    UiTextKey.SettingsMsgNotificationSaveFailed to "儲存通知設定失敗，請再試一次。",
    UiTextKey.AuthMsgEmailEmpty to "電郵唔可以留空",
    UiTextKey.AuthMsgEmailInvalid to "電郵格式唔啱",
    UiTextKey.AuthMsgTooManyLogins to "登入嘗試次數太多，請稍後再試。",
    UiTextKey.AuthMsgTooManyResets to "重設密碼嘗試次數太多，請稍後再試。",
    UiTextKey.AuthMsgGoogleEmptyToken to "Google 登入失敗：ID 權杖係空嘅。",
    UiTextKey.AuthMsgGoogleNoToken to "Google 登入失敗：冇收到 ID 權杖。",
    UiTextKey.AuthMsgGoogleFailedCode to "Google 登入失敗（代碼 {code}）。",
    UiTextKey.AuthMsgGoogleNotConfigured to "呢個版本未設定 Google 登入。",
    UiTextKey.ErrUnknown to "發生咗未知錯誤。",
    UiTextKey.ErrNetworkFailed to "網絡連線失敗，請檢查網絡連線。",
    UiTextKey.ErrOperationTimedOut to "操作逾時，請再試一次。",
    UiTextKey.ErrCancelled to "操作已取消。",
    UiTextKey.ErrUnexpected to "發生咗意外錯誤，請再試一次。",
    UiTextKey.ErrAuthInvalidEmail to "電郵地址格式唔啱。",
    UiTextKey.ErrAuthWrongPassword to "密碼唔啱。",
    UiTextKey.ErrAuthUserNotFound to "搵唔到用呢個電郵嘅帳戶。",
    UiTextKey.ErrAuthUserDisabled to "呢個帳戶已經被停用。",
    UiTextKey.ErrAuthTooManyRequests to "請求太多，請稍後再試。",
    UiTextKey.ErrAuthEmailInUse to "呢個電郵地址已經俾另一個帳戶用緊。",
    UiTextKey.ErrAuthFailed to "驗證失敗，請再試一次。",
    UiTextKey.ErrDbPermission to "你冇權限存取呢啲資料。",
    UiTextKey.ErrDbUnavailable to "服務暫時用唔到，請稍後再試。",
    UiTextKey.ErrDbGeneric to "資料庫錯誤，請再試一次。",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "載入學習教材失敗。",
    UiTextKey.LearningMsgSheetLoadFailed to "載入學習教材失敗。",
    UiTextKey.LearningMsgSheetGenerateCancelled to "已取消生成學習教材。",
    UiTextKey.LearningMsgSheetGenerateFailed to "生成學習教材失敗，請再試一次。",
    UiTextKey.LearningMsgQuizParseIncomplete to "測驗得 {parsed}/{total} 條題目，請重新生成。",
    UiTextKey.LearningMsgQuizGenerateCancelled to "已取消生成測驗。",
    UiTextKey.LearningMsgQuizGenerateFailed to "生成測驗失敗，請再試一次。",
    UiTextKey.LearningMsgShareNotReady to "教材內容未準備好，請等佢載入完。",
    UiTextKey.QuizMsgNotGenerated to "仲未生成測驗。",
    UiTextKey.QuizMsgCorrupted to "已儲存嘅測驗損壞咗，請重新生成。",
    UiTextKey.QuizMsgLoadFailed to "載入測驗失敗。",
    UiTextKey.QuizMsgSubmitFailed to "提交測驗失敗，請再試一次。",
    UiTextKey.ShareMsgFailed to "分享失敗，請再試一次。",
    UiTextKey.WordBankMsgLoadFailed to "載入單字庫失敗。",
    UiTextKey.WordBankMsgDeleteFailed to "刪除單字失敗，請再試一次。",
    UiTextKey.WordBankMsgNeedMoreRecords to "要多 {count} 條記錄先可以更新單字庫",
    UiTextKey.WordBankMsgNoHistory to "呢個語言冇翻譯記錄",
    UiTextKey.WordBankMsgGenerateFailed to "生成單字庫失敗，請再試一次。",
    UiTextKey.WordBankMsgShareIncomplete to "單字資料唔完整，請重新整理再試。",
    UiTextKey.CustomWordsMsgOriginalRequired to "原始單字唔可以留空",
    UiTextKey.CustomWordsMsgOriginalTooLong to "原始單字唔可以多過 {max} 個字",
    UiTextKey.CustomWordsMsgTranslatedRequired to "翻譯唔可以留空",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "翻譯唔可以多過 {max} 個字",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "發音唔可以多過 {max} 個字",
    UiTextKey.CustomWordsMsgExampleTooLong to "例句唔可以多過 {max} 個字",
    UiTextKey.CustomWordsMsgDuplicate to "呢個單字已經喺你嘅自訂單字庫入面",
    UiTextKey.CustomWordsMsgAddFailed to "新增單字失敗",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "語言更新請求無效",
    UiTextKey.CustomWordsMsgTranslateFailed to "翻譯失敗：{detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "更新單字語言失敗",
    UiTextKey.CustomWordsMsgLoadFailed to "載入自訂單字失敗",
    UiTextKey.FavoritesMsgLoadFailed to "載入最愛失敗",
    UiTextKey.FavoritesMsgLoadMoreFailed to "載入更多最愛失敗",
    UiTextKey.FavoritesMsgRefreshFailed to "重新整理最愛失敗",
    UiTextKey.FavoritesMsgRemoveFailed to "移除最愛失敗",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "刪除已選項目失敗",
    UiTextKey.FavoritesLoadMore to "載入更多",
    UiTextKey.A11yConfirmDelete to "確認刪除",
    UiTextKey.A11yDeleteMode to "刪除模式",
    UiTextKey.A11yExpand to "展開",
    UiTextKey.A11yCollapse to "收埋",
    UiTextKey.EmptyNoHistoryTitle to "仲未有紀錄",
    UiTextKey.EmptyNoFavoritesTitle to "未有最愛",
    UiTextKey.EmptyNoLearningTitle to "未有學習教材",
    UiTextKey.EmptySharedItemsMessage to "仲未有人同你分享項目",
    UiTextKey.SharedMaterialLoadingContent to "載入內容中...",
    UiTextKey.HelpVersionTemplate to "版本：{version}",
    UiTextKey.NavSignInToUse to "登入之後先可以用{feature}。",
    UiTextKey.NavSignInAction to "登入",
    UiTextKey.NavTabLocked to "已鎖定",
    UiTextKey.HomeRecentTitle to "最近翻譯",
    UiTextKey.HomeRecentEmpty to "你最新嘅翻譯會喺呢度顯示。",
    UiTextKey.HomeSeeAll to "睇晒",
    UiTextKey.HomeQuickActionsTitle to "開始翻譯",
    UiTextKey.HomeGuestTitle to "登入解鎖更多功能",
    UiTextKey.TranslateSwapLanguages to "對調語言",
    UiTextKey.TranslateShare to "分享",
    UiTextKey.TranslateSaveFavorite to "加入收藏",
    UiTextKey.TranslateAddToWords to "加入我的詞彙",
    UiTextKey.TranslateCopied to "已複製",
    UiTextKey.TranslateSavedFavorite to "已加入收藏",
    UiTextKey.TranslateAlreadyFavorite to "已經喺收藏入面",
    UiTextKey.TranslateAddedToWords to "已加入我的詞彙",
    UiTextKey.TranslateFavoritesFull to "收藏已滿，請先刪除一項再儲存。",
    UiTextKey.TranslateAutoTranslate to "講完自動翻譯",
    UiTextKey.FavoritesAddNote to "加備註",
    UiTextKey.FavoritesEditNote to "改備註",
    UiTextKey.FavoritesNoteLabel to "備註",
    UiTextKey.FavoritesNoteSaved to "備註已儲存",
    UiTextKey.FavoritesNoteSaveFailed to "儲存唔到備註，請再試一次。",
    UiTextKey.FavoritesFilterAll to "全部",
    UiTextKey.QuizFeedbackCorrect to "答啱咗！",
    UiTextKey.QuizFeedbackWrong to "唔係幾啱",
    UiTextKey.QuizStateCorrectAnswer to "正確答案",
    UiTextKey.QuizStateWrongAnswer to "錯誤答案",
    UiTextKey.QuizUnansweredTitle to "有啲題目未答",
    UiTextKey.QuizUnansweredMessage to "有 {count} 題未答，會當答錯。",
    UiTextKey.QuizSubmitAnyway to "照樣提交",
    UiTextKey.QuizGoToUnanswered to "去作答",
    UiTextKey.QuizResultExcellent to "好叻！",
    UiTextKey.QuizResultGood to "做得唔錯！",
    UiTextKey.QuizResultKeepPractising to "繼續練習！",
    UiTextKey.QuizPracticeWrong to "練習答錯嘅題目",
    UiTextKey.QuizPracticeNoCoins to "練習回合：唔會攞到金幣。",
    UiTextKey.LearningSheetStartQuiz to "開始測驗",
    UiTextKey.LearningCardCountTemplate to "{count} 條翻譯",
    UiTextKey.LearningCardWaitOther to "正在生成另一份學習表，請等等。",
    UiTextKey.LearningCardReadyFirst to "可以生成你第一份學習表。",
    UiTextKey.LearningCardReadyRegen to "新翻譯夠晒，可以生成新嘅學習表。",
    UiTextKey.LearningCardOpenSheet to "打開學習表",
    UiTextKey.ReviewTitle to "溫習",
    UiTextKey.ReviewShowAnswer to "顯示答案",
    UiTextKey.ReviewGradeAgain to "再嚟",
    UiTextKey.ReviewGradeHard to "難",
    UiTextKey.ReviewGradeGood to "好",
    UiTextKey.ReviewGradeEasy to "容易",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} 日",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "新",
    UiTextKey.ReviewTapToFlip to "撳卡睇答案",
    UiTextKey.ReviewListen to "聽",
    UiTextKey.ReviewEmptyTitle to "仲未有字可以溫習",
    UiTextKey.ReviewEmptyMessage to "請先生成生字庫或者加你自己嘅字。",
    UiTextKey.ReviewOpenWordBank to "打開生字庫",
    UiTextKey.ReviewCaughtUpTitle to "全部搞掂！",
    UiTextKey.ReviewCaughtUpTomorrow to "聽日再嚟溫下一次。",
    UiTextKey.ReviewCaughtUpTemplate to "下次溫習喺 {days} 日後。",
    UiTextKey.ReviewFinishedTitle to "溫習完成",
    UiTextKey.ReviewFinishedTemplate to "已溫習卡：{count}",
    UiTextKey.ReviewLoadError to "載入唔到你嘅字。請檢查網絡再試。",
    UiTextKey.ReviewDoneButton to "完成",
    UiTextKey.LearningCardReview to "溫習生字",
    UiTextKey.ReviewAnswerLabel to "意思",
    UiTextKey.ReviewGradePrompt to "你記得幾清楚？",
    UiTextKey.StatsTitle to "你嘅進度",
    UiTextKey.StatsCurrentStreak to "連續日數",
    UiTextKey.StatsBestStreak to "最長連續",
    UiTextKey.StatsToday to "今日",
    UiTextKey.StatsDaysUnit to "日",
    UiTextKey.StatsDailyGoalTitle to "每日目標",
    UiTextKey.StatsDailyGoalHint to "每次翻譯、每張複習卡同每個測驗答案都計 1。",
    UiTextKey.StatsWeekTitle to "最近 7 日",
    UiTextKey.StatsWeekSummaryTemplate to "最近 7 日共 {count} 次",
    UiTextKey.StatsCalendarTitle to "最近 12 個星期",
    UiTextKey.StatsCalendarSummaryTemplate to "最近 84 日入面有 {count} 日有學習",
    UiTextKey.StatsCalendarLess to "少",
    UiTextKey.StatsCalendarMore to "多",
    UiTextKey.StatsQuizTitle to "測驗分數",
    UiTextKey.StatsQuizEmpty to "完成一個測驗就會喺度見到分數。",
    UiTextKey.StatsQuizSummaryTemplate to "最近分數 {latest}%，平均 {average}%",
    UiTextKey.StatsLanguagesTitle to "按語言劃分嘅翻譯",
    UiTextKey.StatsLanguagesEmpty to "仲未有翻譯。",
    UiTextKey.HomeTodayTitle to "今日目標",
    UiTextKey.HomeGoalTemplate to "完成咗 {done} / {goal}",
    UiTextKey.HomeGoalReached to "達成目標，做得好！",
    UiTextKey.HomeStreakTemplate to "連續日數：{days}",
    UiTextKey.HomeSeeProgress to "睇吓你嘅進度",
    UiTextKey.WordBankSearchHint to "搜尋生字",
    UiTextKey.WordBankClearSearch to "清除搜尋",
    UiTextKey.WordBankFilterAll to "全部",
    UiTextKey.WordBankLevelBeginner to "初級",
    UiTextKey.WordBankLevelIntermediate to "中級",
    UiTextKey.WordBankLevelAdvanced to "高級",
    UiTextKey.WordBankShowingTemplate to "{total} 個生字入面顯示緊 {shown} 個",
    UiTextKey.WordBankClearFilters to "清除篩選",
    UiTextKey.ChatDateToday to "今日",
    UiTextKey.ChatDateYesterday to "尋日",
    UiTextKey.ChatHideOriginal to "隱藏原文",
    UiTextKey.ChatJumpToLatest to "去最新訊息",
    UiTextKey.ChatEmptyHint to "提示：撳「翻譯」就可以用你嘅語言睇朋友嘅訊息。",
    UiTextKey.ShareNewLabel to "新",
    UiTextKey.ShareAddToMyWords to "加入我嘅生字",
    UiTextKey.FriendsSearchHint to "用用戶名搵人",
    UiTextKey.FriendsMoreOptions to "{username} 嘅更多選項",
    UiTextKey.FriendsRemoveSelectedTemplate to "移除（{count}）",
    UiTextKey.ShareSendToFriend to "傳送畀朋友",
    UiTextKey.ShareSentTemplate to "已傳送畀 {username}",
    UiTextKey.SettingsAccountTitle to "帳戶",
    UiTextKey.SettingsAppearanceTitle to "外觀",
    UiTextKey.SettingsLearningTitle to "學習",
    UiTextKey.SettingsAppearanceGuestDesc to "只會儲存喺呢部裝置。登入就可以保存喺你嘅帳戶。",
    UiTextKey.A11yShowPassword to "顯示密碼",
    UiTextKey.A11yHidePassword to "隱藏密碼",
    UiTextKey.A11yLoading to "載入緊",
    UiTextKey.PermissionOpenSettings to "打開設定",
    UiTextKey.PermissionBlockedMessage to "呢個權限已經關咗。請打開「設定」，去「權限」度允許佢。",
    UiTextKey.MicPermissionTitle to "用麥克風",
    UiTextKey.NotifPermissionTitle to "要唔要開通知？",
    UiTextKey.NotifPermissionMessage to "朋友傳訊息、好友邀請或者分享內容俾你嗰陣會通知你。你隨時可以喺手機設定度關返。",
    UiTextKey.ActionNotNow to "遲啲先",
    UiTextKey.OnboardingLanguageTitle to "揀你嘅語言",
    UiTextKey.OnboardingLanguageDesc to "App 會用呢個語言顯示文字。你之後可以喺「設定」度改。",
    UiTextKey.OnboardingPageIndicator to "第 {current} 頁，共 {total} 頁",
    UiTextKey.ShopCoinsHowTitle to "點樣賺金幣",
    UiTextKey.ShopCoinsSpendLine to "• 喺呢度用金幣擴充歷史紀錄或者解鎖新嘅顏色主題",
    UiTextKey.ErrSpeechTimedOut to "辨識逾時，請再試一次。",
    UiTextKey.ErrSpeechNoMatch to "聽唔到你講嘢，請講清楚啲再試一次。",
    UiTextKey.ErrSpeechBadRequest to "請求無效，請檢查設定。",
    UiTextKey.ErrSpeechFailed to "語音辨識失敗，請再試一次。",
    UiTextKey.ErrTranslationTimedOut to "翻譯逾時，請再試一次。",
    UiTextKey.ErrServiceBusy to "服務暫時用唔到，請遲啲再試。",
    UiTextKey.ErrTranslationUnavailable to "翻譯服務用唔到，請重新開啟應用程式再試一次。",
    UiTextKey.ErrTranslationInvalidInput to "輸入無效，請檢查文字再試一次。",
    UiTextKey.ErrTranslationFailed to "翻譯失敗，請再試一次。",
    UiTextKey.ErrLanguageNotSupported to "唔支援揀咗嘅語言。",
    UiTextKey.ErrOcrNoText to "圖片入面搵唔到文字，請試下清楚啲嘅圖片。",
    UiTextKey.ErrOcrLoadFailed to "載入唔到圖片，請再試一次。",
    UiTextKey.ErrOcrFailed to "圖片辨識失敗，請再試一次。",
    UiTextKey.ErrTtsFailed to "語音合成失敗，請再試一次。",
    UiTextKey.ErrTtsNoText to "冇文字可以讀出。",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "離線語言",
    UiTextKey.OfflineLanguagesRowDesc to "冇網絡都可以翻譯打出嚟嘅文字",
    UiTextKey.OfflineLanguagesIntro to "下載語言之後，冇網絡都可以翻譯打出嚟嘅文字。語音同朗讀仍然要上網。",
    UiTextKey.OfflineLangChinese to "中文（廣東話、繁體、簡體）",
    UiTextKey.OfflineLangEnglishNote to "所有離線語言都需要",
    UiTextKey.OfflinePackSize to "大約 {size} MB",
    UiTextKey.OfflinePackDownload to "下載",
    UiTextKey.OfflinePackDownloading to "下載緊…",
    UiTextKey.OfflinePackWaitingWifi to "等緊 Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "已下載",
    UiTextKey.OfflinePackFailed to "下載失敗",
    UiTextKey.OfflinePackDeleteTitle to "刪除{language}？",
    UiTextKey.OfflinePackDeleteMessage to "你之後可以再下載。",
    UiTextKey.OfflinePackDeleteFailed to "刪除唔到語言，請再試。",
    UiTextKey.OfflineWifiOnly to "只用 Wi-Fi 下載",
    UiTextKey.OfflineCantoneseNote to "冇網絡嘅時候，廣東話會用香港字體嘅標準書面中文，唔係廣東話書面語。",
    UiTextKey.OfflineByGoogle to "離線翻譯由 Google 提供",
    UiTextKey.OfflineNeedsInternet to "要上網",
    UiTextKey.OfflinePackMissing to "想冇網絡都翻譯呢對語言，請喺「離線語言」下載佢哋。",
    UiTextKey.OfflineNeedSourceLanguage to "冇網絡嘅時候，請揀「由」語言。",
    UiTextKey.OfflineLanguageNotAvailable to "冇網絡嘅時候，只可以翻譯英文、中文同日文。",
    UiTextKey.OfflineTranslationFailed to "離線翻譯失敗，請再試。",
    UiTextKey.HelpOfflineBody to "喺「設定 > 離線語言」下載語言之後，冇網絡都可以翻譯打出嚟嘅文字。離線結果冇咁準，廣東話會用標準書面中文。語音同朗讀仍然要上網。離線翻譯由 Google 提供。",
    UiTextKey.OfflineWifiOnlyActiveNote to "已經開始嘅下載會保留原本設定；更改只適用於新嘅下載。",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "相片翻譯",
    UiTextKey.PhotoReading to "讀緊文字…",
    UiTextKey.PhotoTranslating to "翻譯緊…",
    UiTextKey.PhotoShowTranslated to "譯文",
    UiTextKey.PhotoShowOriginal to "原文",
    UiTextKey.PhotoTextList to "文字列表",
    UiTextKey.PhotoShowPhoto to "顯示相片",
    UiTextKey.PhotoTapHint to "撳一段文字就可以複製、朗讀或者儲存。",
    UiTextKey.PhotoTranslationLabel to "翻譯",
    UiTextKey.PhotoUseAllText to "將全部文字用喺翻譯",
    UiTextKey.PhotoUseInTranslate to "用喺翻譯",
    UiTextKey.PhotoSaveToHistory to "儲存到記錄",
    UiTextKey.PhotoSavedToHistory to "已儲存到記錄",
    UiTextKey.PhotoSaveFailed to "儲存唔到，請再試。",
    UiTextKey.PhotoSaveNeedsLanguage to "請揀「由」語言先可以儲存。",
    UiTextKey.PhotoTranslateFailed to "翻譯唔到呢張相，請再試。",
    UiTextKey.HelpPhotoBody to "喺翻譯頁影相或者揀相，就可以直接喺相上面睇到翻譯。可以切換譯文同原文、用兩隻手指放大，撳一段文字就可以複製、朗讀、儲存或者用喺翻譯。文字列表會用文字顯示每一段。彎曲或者背景太複雜嘅文字未必遮得好整齊。",
)
