package com.translator.TalknLearn.model.ui

/**
 * Simplified Chinese (zh-CN) UI text map — 简体中文界面文字。
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val ZhCnUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "使用麦克风",
    UiTextKey.CopyButton to "复制",
    UiTextKey.SpeakScriptButton to "朗读原文",
    UiTextKey.TranslateButton to "翻译",
    UiTextKey.CopyTranslationButton to "复制翻译",
    UiTextKey.SpeakTranslationButton to "朗读翻译",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "界面语言",
    UiTextKey.DetectLanguageLabel to "检测语言",
    UiTextKey.TranslateToLabel to "翻译至",

    // Language names
    UiTextKey.LangEnUs to "英语",
    UiTextKey.LangZhHk to "粤语",
    UiTextKey.LangJaJp to "日语",
    UiTextKey.LangZhCn to "简体中文",
    UiTextKey.LangFrFr to "法语",
    UiTextKey.LangDeDe to "德语",
    UiTextKey.LangKoKr to "韩语",
    UiTextKey.LangEsEs to "西班牙语",
    UiTextKey.LangIdId to "印尼语",
    UiTextKey.LangViVn to "越南语",
    UiTextKey.LangThTh to "泰语",
    UiTextKey.LangFilPh to "菲律宾语",
    UiTextKey.LangMsMy to "马来语",
    UiTextKey.LangPtBr to "葡萄牙语",
    UiTextKey.LangItIt to "意大利语",
    UiTextKey.LangRuRu to "俄语",

    // Navigation
    UiTextKey.NavHistory to "历史记录",
    UiTextKey.NavLogin to "登录",
    UiTextKey.NavLogout to "退出",
    UiTextKey.NavBack to "返回",
    UiTextKey.ActionCancel to "取消",
    UiTextKey.ActionDelete to "删除",
    UiTextKey.ActionOpen to "打开",
    UiTextKey.ActionName to "命名",
    UiTextKey.ActionSave to "保存",
    UiTextKey.ActionConfirm to "确认",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "在此输入或使用麦克风...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "上一页",
    UiTextKey.PaginationNextLabel to "下一页",
    UiTextKey.PaginationPageLabelTemplate to "第 {page} / {total} 页",

    // Toast
    UiTextKey.DisableText to "需要登录后才能使用翻译功能和保存翻译记录。",

    // Error
    UiTextKey.ErrorRetryButton to "重试",

    // Shop
    UiTextKey.ShopTitle to "商店",
    UiTextKey.ShopCoinBalance to "您的金币",
    UiTextKey.ShopHistoryExpansionTitle to "扩展历史记录上限",
    UiTextKey.ShopHistoryExpansionDesc to "扩展历史记录查看上限，查看更多近期翻译记录。",
    UiTextKey.ShopCurrentLimit to "当前上限：{limit} 条",
    UiTextKey.ShopMaxLimit to "最高上限：",
    UiTextKey.ShopBuyHistoryExpansion to "购买（+{increment} 条，{cost} 枚金币）",
    UiTextKey.ShopInsufficientCoins to "金币不足",
    UiTextKey.ShopMaxLimitReached to "已达最高上限",
    UiTextKey.ShopHistoryExpandedTitle to "扩展成功！",
    UiTextKey.ShopHistoryExpandedMessage to "历史记录上限已扩展至 {limit} 条！现在可以查看更多翻译记录了！",
    UiTextKey.ShopColorPaletteTitle to "颜色主题",
    UiTextKey.ShopColorPaletteDesc to "选择应用程序颜色主题，每个新主题 10 枚金币",
    UiTextKey.ShopEntry to "商店",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "语音设置",
    UiTextKey.VoiceSettingsDesc to "为每种语言选择文字转语音的声音。",

    // Instructions
    UiTextKey.SpeechInstructions to "点击麦克风按钮开始语音识别，完成后点击翻译。如果修改文字或语言后自动检测似乎未更新，请点击右上角刷新再试一次。",
    UiTextKey.HomeInstructions to "选择功能开始使用。",
    UiTextKey.ContinuousInstructions to "选择两种语言，然后开始对话模式。",

    // Home
    UiTextKey.HomeTitle to "即时翻译",
    UiTextKey.HelpTitle to "帮助",
    UiTextKey.SpeechTitle to "快速翻译",
    UiTextKey.HomeStartButton to "开始翻译",

    // Help
    UiTextKey.HelpCurrentTitle to "当前功能",
    UiTextKey.HelpCautionTitle to "注意事项",
    UiTextKey.HelpCurrentFeatures to "当前功能：\n" +
            "  • 快速翻译：语音识别后翻译\n" +
            "  • 实时对话：双向语音翻译\n" +
            "  • 历史记录：查看翻译记录\n" +
            "  • 学习材料：从记录生成词汇和测验\n\n" +
            "翻译：\n" +
            "  • 使用 Azure AI 语音识别\n" +
            "  • 使用 Azure 翻译服务\n",
    UiTextKey.HelpCaution to "注意事项：\n" +
            "  • 语音识别需要网络连接\n" +
            "  • 本地翻译缓存在离线时也可使用\n" +
            "  • 重要翻译请用专业服务核实\n\n" +
            "账号和数据：\n" +
            "  • 历史记录、学习和金币功能需要登录\n" +
            "  • 用户数据安全存储在 Firebase Firestore\n\n" +
            "排除故障：\n" +
            "  • 如果完成所有步骤后某个功能仍无法使用，请重启应用再试\n",
    UiTextKey.HelpNotesTitle to "备注",
    UiTextKey.HelpNotes to "💡 使用技巧和排除故障：\n\n" +
            "获得最佳翻译效果：\n" +
            "  • 清晰、适中的语速讲话\n" +
            "  • 减少背景噪音以提高识别准确度\n" +
            "  • 快速翻译模式适合短句翻译\n\n" +
            "界面语言：\n" +
            "  • 基础语言为英语；其他界面语言为 AI 翻译\n" +
            "  • 粤语版本为手动翻译，准确度更高\n" +
            "更新和反馈：\n" +
            "  • 应用版本显示在设置 → 关于\n" +
            "  • 请在设置 → 反馈中提交意见，或在 GitHub 上报告问题\n",

    // Feedback
    UiTextKey.FeedbackTitle to "反馈",
    UiTextKey.FeedbackDesc to "感谢您的反馈！请分享您的建议、错误报告或对应用的评价。",
    UiTextKey.FeedbackMessagePlaceholder to "请在此输入您的反馈...",
    UiTextKey.FeedbackSubmitButton to "提交反馈",
    UiTextKey.FeedbackSubmitting to "提交中...",
    UiTextKey.FeedbackSuccessTitle to "谢谢您！",
    UiTextKey.FeedbackSuccessMessage to "您的反馈已成功提交，感谢您的宝贵意见！",
    UiTextKey.FeedbackErrorTitle to "提交失败",
    UiTextKey.FeedbackErrorMessage to "提交反馈失败，请检查网络连接后再试。",
    UiTextKey.FeedbackMessageRequired to "请输入反馈内容。",

    // Continuous mode
    UiTextKey.ContinuousTitle to "实时对话",
    UiTextKey.ContinuousStartButton to "开始对话",
    UiTextKey.ContinuousStopButton to "停止录音",
    UiTextKey.ContinuousStartScreenButton to "实时对话",
    UiTextKey.ContinuousPersonALabel to "A 在讲话",
    UiTextKey.ContinuousPersonBLabel to "B 在讲话",
    UiTextKey.ContinuousCurrentStringLabel to "当前文字：",
    UiTextKey.ContinuousSpeakerAName to "人物 A",
    UiTextKey.ContinuousSpeakerBName to "人物 B",
    UiTextKey.ContinuousTranslationSuffix to "·翻译",
    UiTextKey.ContinuousPreparingMicText to "正在准备麦克风...（请勿讲话）",
    UiTextKey.ContinuousTranslatingText to "翻译中...",

    // History
    UiTextKey.HistoryTitle to "历史记录",
    UiTextKey.HistoryTabDiscrete to "快速翻译",
    UiTextKey.HistoryTabContinuous to "实时对话",
    UiTextKey.HistoryNoContinuousSessions to "暂无对话记录。",
    UiTextKey.HistoryNoDiscreteRecords to "暂无翻译记录。",
    UiTextKey.DialogDeleteRecordTitle to "删除记录？",
    UiTextKey.DialogDeleteRecordMessage to "此操作无法撤销。",
    UiTextKey.DialogDeleteSessionTitle to "删除对话？",
    UiTextKey.DialogDeleteSessionMessage to "此对话中所有记录将被删除，操作无法撤销。",
    UiTextKey.HistoryDeleteSessionButton to "删除",
    UiTextKey.HistoryNameSessionTitle to "命名",
    UiTextKey.HistorySessionNameLabel to "对话名称",
    UiTextKey.HistorySessionTitleTemplate to "对话 {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} 条记录",

    // Filter
    UiTextKey.FilterDropdownDefault to "所有语言",
    UiTextKey.FilterTitle to "筛选历史记录",
    UiTextKey.FilterLangDrop to "语言",
    UiTextKey.FilterKeyword to "关键词",
    UiTextKey.FilterApply to "应用",
    UiTextKey.FilterCancel to "取消",
    UiTextKey.FilterClear to "清除",
    UiTextKey.FilterHistoryScreenTitle to "筛选",

    // Auth
    UiTextKey.AuthLoginTitle to "登录",
    UiTextKey.AuthRegisterTitle to "注册（已停用）",
    UiTextKey.AuthLoginHint to "请使用您已注册的邮箱和密码。",
    UiTextKey.AuthRegisterRules to "开发阶段已停用注册功能。\n注意：如果使用不存在的邮箱，将无法重置密码。\n" +
            "注册规则：\n" +
            "• 邮箱格式需正确（例如 name@example.com）\n" +
            "• 密码至少 8 个字符\n" +
            "• 确认密码需与密码一致",
    UiTextKey.AuthEmailLabel to "邮箱",
    UiTextKey.AuthPasswordLabel to "密码",
    UiTextKey.AuthConfirmPasswordLabel to "确认密码",
        UiTextKey.AuthLoginButton to "登录",
        UiTextKey.AuthGoogleSignInButton to "使用 Google 登录",
    UiTextKey.AuthRegisterButton to "注册",
    UiTextKey.AuthToggleToRegister to "没有账号？注册（已停用）",
    UiTextKey.AuthToggleToLogin to "已有账号？登录",
    UiTextKey.AuthErrorPasswordsMismatch to "密码不一致。",
    UiTextKey.AuthErrorPasswordTooShort to "密码至少需要 8 个字符。",
    UiTextKey.AuthRegistrationDisabled to "开发阶段已停用注册功能。",
    UiTextKey.AuthResetEmailSent to "重置邮件已发送（如果邮箱真实存在）。请查收您的收件箱。",

    // Password reset
    UiTextKey.ForgotPwText to "忘记密码？点此重置",
    UiTextKey.ResetPwTitle to "重置密码",
    UiTextKey.ResetPwText to "输入您账号的邮箱，我们将发送重置链接。\n请确保该邮箱已在应用中注册，否则不会收到邮件。\n",
    UiTextKey.ResetSendingText to "发送中...",
    UiTextKey.ResetSendText to "发送重置邮件",

    // Settings
    UiTextKey.SettingsTitle to "设置",
    UiTextKey.SettingsPrimaryLanguageTitle to "主要语言",
    UiTextKey.SettingsPrimaryLanguageDesc to "用于学习说明和建议",
    UiTextKey.SettingsPrimaryLanguageLabel to "主要语言",
    UiTextKey.SettingsFontSizeTitle to "字体大小",
    UiTextKey.SettingsFontSizeDesc to "调整文字大小以提升阅读体验（跨设备同步）",
    UiTextKey.SettingsScaleTemplate to "缩放：{pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} 枚金币",
    UiTextKey.SettingsColorSelectButton to "选择",
    UiTextKey.SettingsColorInUse to "使用中",
    UiTextKey.SettingsPreviewHeadline to "标题：大字预览",
    UiTextKey.SettingsPreviewBody to "正文：普通文字预览",
    UiTextKey.SettingsPreviewLabel to "标签：小字预览",
    UiTextKey.SettingsAboutTitle to "关于",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "登录后，您的设置会自动保存并同步到账号。",
    UiTextKey.SettingsThemeTitle to "主题",
    UiTextKey.SettingsThemeSystem to "跟随系统",
    UiTextKey.SettingsThemeLight to "浅色",
    UiTextKey.SettingsThemeDark to "深色",
    UiTextKey.SettingsThemeScheduled to "定时",
    UiTextKey.SettingsResetPW to "点此重置密码",
    UiTextKey.SettingsNotLoggedInWarning to "请先登录以使用账号设置。您仍然可以更改应用语言。",
    UiTextKey.SettingsVoiceLanguageLabel to "语言",
    UiTextKey.SettingsVoiceSelectLabel to "声音",
    UiTextKey.SettingsVoiceDefault to "默认",

    // Learning
    UiTextKey.LearningTitle to "学习",
    UiTextKey.LearningHintCount to "(*) 次数 = 包含该语言的历史翻译记录数。",
    UiTextKey.LearningErrorTemplate to "错误：%s",
    UiTextKey.LearningGenerate to "生成",
    UiTextKey.LearningRegenerate to "重新生成",
    UiTextKey.LearningGenerating to "生成中...",
    UiTextKey.LearningSheetTitleTemplate to "{speclanguage} 学习表",
    UiTextKey.LearningSheetPrimaryTemplate to "主要语言：{speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "当前记录数：{nowCount}（生成时：{savedCount}）",
    UiTextKey.LearningSheetNoContent to "暂无学习表内容。",
    UiTextKey.LearningSheetRegenerate to "重新生成",
    UiTextKey.LearningSheetGenerating to "生成中...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 这是什么？",
    UiTextKey.LearningSheetWhatIsThisDesc to "这是根据您的翻译记录量身生成的学习表，包含词汇、含义、例句和语法要点，帮助您学习。点击下方的测验按钮来测试您的知识！",
    UiTextKey.LearningRegenBlockedTitle to "目前无法重新生成",
    UiTextKey.LearningRegenBlockedMessage to "重新生成需要比上次生成多至少 5 条记录，您还需要 {needed} 条。",
    UiTextKey.LearningRegenInfoTitle to "重新生成规则",
    UiTextKey.LearningRegenInfoMessage to "要重新生成学习材料：\n\n• 首次生成：随时可以\n• 重新生成：需比上次多至少 5 条翻译记录\n\n当您有足够的新记录时，按钮会启用（蓝色）。若按钮为灰色，请继续翻译以解锁重新生成！\n\n💡 提示：翻译后如果数量未更新，请重启应用刷新。",

    // Quiz
    UiTextKey.QuizTitleTemplate to "测验：{language}",
    UiTextKey.QuizGenerateButton to "🔄 生成测验",
    UiTextKey.QuizGenerating to "⏳ 生成中...",
    UiTextKey.QuizBlocked to "🚫 已阻止",
    UiTextKey.QuizWait to "⏳ 请等待...",
    UiTextKey.QuizCanEarnCoins to "🪙 可以获得金币！",
    UiTextKey.QuizCancelButton to "取消",
    UiTextKey.QuizPreviousButton to "上一题",
    UiTextKey.QuizNextButton to "下一题",
    UiTextKey.QuizSubmitButton to "提交",
    UiTextKey.QuizRetakeButton to "重新测验",
    UiTextKey.QuizBackButton to "返回",
    UiTextKey.QuizLoadingText to "加载测验中...",
    UiTextKey.QuizGeneratingText to "生成测验中...",
    UiTextKey.QuizNoMaterialsTitle to "未找到学习材料",
    UiTextKey.QuizNoMaterialsMessage to "请返回先生成学习材料，再查看测验。",
    UiTextKey.QuizErrorTitle to "⚠️ 测验错误",
    UiTextKey.QuizErrorSuggestion to "建议：使用上方按钮生成测验。",
    UiTextKey.QuizCompletedTitle to "测验完成！",
    UiTextKey.QuizAnswerReviewTitle to "答案回顾",
    UiTextKey.QuizYourAnswerTemplate to "您的答案：{Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "正确答案：{Answer}",
    UiTextKey.QuizQuestionTemplate to "第 {current} 题，共 {total} 题",
    UiTextKey.QuizAnotherGenInProgress to "⏳ 另一个生成任务进行中，请稍等。",
    UiTextKey.QuizCoinRulesTitle to "🪙 金币获取规则",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ 如何获取：",
    UiTextKey.QuizCoinRulesRequirements to "条件：",
    UiTextKey.QuizCoinRulesCurrentStatus to "当前状态：",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ 下次测验可以获得金币！",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• 还需 {count} 条记录才能获得金币",
    UiTextKey.QuizCoinRule1Coin to "• 每题答对获得 1 枚金币",
    UiTextKey.QuizCoinRuleFirstAttempt to "• 每个测验版本仅首次作答有效",
    UiTextKey.QuizCoinRuleMatchMaterials to "• 测验需与材料版本匹配",
    UiTextKey.QuizCoinRulePlus10 to "• 需比上次获得金币的测验多 10 条以上记录",
    UiTextKey.QuizCoinRuleNoDelete to "• 删除历史记录不能重新获得金币",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• 材料：{count} 条记录",
    UiTextKey.QuizCoinRuleQuizTemplate to "• 测验：{count} 条记录",
    UiTextKey.QuizCoinRuleGotIt to "明白了！",
    UiTextKey.QuizRegenConfirmTitle to "🔄 生成新测验？",
    UiTextKey.QuizRegenCanEarnCoins to "✅ 此测验可以获得金币！（仅限首次作答）",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ 此测验目前无法获得金币。",
    UiTextKey.QuizRegenNeedMoreTemplate to "还需 {count} 条翻译记录才符合金币资格（比上次获得金币的测验多至少 10 条）。",
    UiTextKey.QuizRegenReminder to "提示：您仍然可以练习和重做测验，但金币仅在首次作答且有足够新记录时发放。",
    UiTextKey.QuizRegenGenerateButton to "生成",
    UiTextKey.QuizCoinsEarnedTitle to "✨ 获得金币！",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "恭喜！您获得了 {Coins} 枚金币！",
    UiTextKey.QuizCoinsRule1 to "• 仅首次作答每题答对获得 1 枚金币",
    UiTextKey.QuizCoinsRule2 to "• 重做相同测验不获得金币",
    UiTextKey.QuizCoinsRule3 to "• 新测验需比上次多 10 条以上记录",
    UiTextKey.QuizCoinsRule4 to "• 测验需与当前材料版本匹配",
    UiTextKey.QuizCoinsRule5 to "• 在历史记录页面查看总金币数",
    UiTextKey.QuizCoinsGreatButton to "太好了！",
    UiTextKey.QuizRecordsLabel to "条记录",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "历史记录说明",
    UiTextKey.HistoryInfoLimitMessage to "历史记录显示最近 {limit} 条，可以在商店扩展上限！",
    UiTextKey.HistoryInfoOlderRecordsMessage to "较早的记录仍然保存，但不显示以优化性能。",
    UiTextKey.HistoryInfoFavoritesMessage to "要永久保存重要翻译，请点击任意记录上的爱心 ❤️ 图标添加到收藏夹。",
    UiTextKey.HistoryInfoViewFavoritesMessage to "在设置 → 收藏夹中查看已保存的收藏记录。",
    UiTextKey.HistoryInfoFilterMessage to "使用筛选按钮在显示的 {limit} 条记录中搜索。",
    UiTextKey.HistoryInfoGotItButton to "明白了",

    // Word bank
    UiTextKey.WordBankTitle to "词库",
    UiTextKey.WordBankSelectLanguage to "选择语言以查看或生成词库：",
    UiTextKey.WordBankNoHistory to "无翻译记录",
    UiTextKey.WordBankNoHistoryHint to "开始翻译以建立您的词库！",
    UiTextKey.WordBankWordsCount to "个单词",
    UiTextKey.WordBankGenerating to "生成中...",
    UiTextKey.WordBankGenerate to "生成词库",
    UiTextKey.WordBankRefresh to "🔄 刷新词库",
    UiTextKey.WordBankEmpty to "暂无词库",
    UiTextKey.WordBankEmptyHint to "点击上方按钮，从翻译历史生成词库。",
    UiTextKey.WordBankExample to "例句：",
    UiTextKey.WordBankDifficulty to "难度：",
    UiTextKey.WordBankFilterNoResults to "没有符合筛选条件的单词",
    UiTextKey.WordBankRegenInfoTitle to "刷新规则",
    UiTextKey.WordBankRegenInfoMessage to "要刷新您的词库：\n\n• 首次生成：随时可以\n• 刷新：需比上次生成多至少 20 条翻译记录\n\n当您有足够的新记录时，刷新按钮会启用（蓝色）。若按钮为灰色，请继续翻译以解锁刷新！\n\n💡 提示：翻译后如果数量未更新，请重启应用刷新。",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "退出登录？",
    UiTextKey.DialogLogoutMessage to "您需要重新登录才能使用翻译功能 / 保存和查看历史记录。",
    UiTextKey.DialogGenerateOverwriteTitle to "覆盖材料？",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "之前的材料将被覆盖（如果存在）。\n为 {speclanguage} 生成材料？",

    // Profile
    UiTextKey.ProfileTitle to "个人资料",
    UiTextKey.ProfileUsernameLabel to "用户名",
    UiTextKey.ProfileUsernameHint to "输入您的用户名",
    UiTextKey.ProfileUpdateButton to "更新个人资料",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "删除账号",
    UiTextKey.AccountDeleteWarning to "⚠️ 此操作永久不可撤销！",
    UiTextKey.AccountDeleteConfirmMessage to "您所有的数据，包括历史记录、词库、学习材料和设置，将被永久删除。请输入密码确认。",
    UiTextKey.AccountDeletePasswordLabel to "密码",
        UiTextKey.AccountDeleteButton to "删除我的账号和数据",

    // Favorites
    UiTextKey.FavoritesTitle to "收藏夹",
    UiTextKey.FavoritesEmpty to "暂无收藏",
    UiTextKey.FavoritesTabRecords to "记录",
    UiTextKey.FavoritesTabSessions to "对话",
    UiTextKey.FavoritesSessionsEmpty to "暂无已保存的对话",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} 条消息",

    // Custom words
    UiTextKey.CustomWordsTitle to "自定义单词",
    UiTextKey.CustomWordsAdd to "添加单词",
    UiTextKey.CustomWordsEdit to "编辑单词",
    UiTextKey.CustomWordsDelete to "删除单词",
    UiTextKey.CustomWordsOriginalLabel to "原词",
    UiTextKey.CustomWordsTranslatedLabel to "翻译",
    UiTextKey.CustomWordsPronunciationLabel to "发音（可选）",
    UiTextKey.CustomWordsExampleLabel to "例句（可选）",
    UiTextKey.CustomWordsOriginalLanguageLabel to "原语言",
    UiTextKey.CustomWordsTranslationLanguageLabel to "翻译语言",
    UiTextKey.CustomWordsSaveButton to "保存",
    UiTextKey.CustomWordsCancelButton to "取消",

    // Language detection
    UiTextKey.LanguageDetectAuto to "自动检测",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "从图片扫描文字",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ 注意：图片文字识别可能不完全准确，请检查提取的文字。" +
            "支持拉丁字符（英语等）、中文、日文和韩文。",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "主题将在预定时间自动切换",

    // Offline mode
    UiTextKey.OfflineSyncPending to "联网后将同步更改",

    // Image capture
    UiTextKey.ImageSourceTitle to "选择图片来源",
    UiTextKey.ImageSourceCamera to "拍照",
    UiTextKey.ImageSourceGallery to "从相册选择",
    UiTextKey.ImageSourceCancel to "取消",
    UiTextKey.CameraCaptureContentDesc to "拍摄",

    // Friends
    UiTextKey.FriendsTitle to "好友",
    UiTextKey.FriendsSearchTitle to "搜索用户",
    UiTextKey.FriendsSearchPlaceholder to "输入用户名或用户 ID...",
    UiTextKey.FriendsSearchNoResults to "未找到用户",
    UiTextKey.FriendsRequestsSection to "好友请求（{count}）",
    UiTextKey.FriendsSectionTitle to "好友（{count}）",
    UiTextKey.FriendsAcceptButton to "接受",
    UiTextKey.FriendsRejectButton to "拒绝",
    UiTextKey.FriendsSendRequestButton to "添加",
    UiTextKey.FriendsCloseButton to "关闭",
    UiTextKey.FriendsCancelButton to "取消",
    UiTextKey.FriendsRemoveConfirm to "移除",
    UiTextKey.FriendsNewRequestsTemplate to "您有 {count} 个新好友请求！",
    UiTextKey.FriendsSentRequestsSection to "已发送的请求（{count}）",
    UiTextKey.FriendsPendingStatus to "等待处理",
    UiTextKey.FriendsCancelRequestButton to "取消请求",
    UiTextKey.FriendsDeleteModeButton to "删除好友",
    UiTextKey.FriendsDeleteMultipleTitle to "移除好友",
    UiTextKey.FriendsDeleteMultipleMessage to "移除所选 {count} 位好友？",
    UiTextKey.FriendsSearchMinChars3 to "请输入至少 3 个字符以按用户名搜索",
    UiTextKey.FriendsSearchByUserIdHint to "或输入完整用户 ID 进行精确查询",
    UiTextKey.FriendsStatusAlreadyFriends to "已经是好友",
    UiTextKey.FriendsStatusRequestSent to "请求已发送 — 等待回复",
    UiTextKey.FriendsStatusRequestReceived to "该用户已向您发送请求",

    // Chat
    UiTextKey.ChatTitle to "与 {username} 聊天",
    UiTextKey.ChatInputPlaceholder to "输入消息...",
    UiTextKey.ChatSendButton to "发送",
    UiTextKey.ChatEmpty to "暂无消息，开始聊天吧！",
    UiTextKey.ChatUnreadBadge to "{count} 条未读",
    UiTextKey.ChatTranslateButton to "翻译",
    UiTextKey.ChatTranslateDialogTitle to "翻译对话",
    UiTextKey.ChatTranslateDialogMessage to "将好友的消息翻译成您的偏好语言？系统会检测每条消息的语言并进行翻译。",
    UiTextKey.ChatTranslateConfirm to "全部翻译",
    UiTextKey.ChatShowOriginal to "显示原文",
    UiTextKey.ChatShowTranslation to "显示翻译",
    UiTextKey.ChatTranslatedLabel to "已翻译",

    // Sharing
    UiTextKey.ShareInboxTitle to "共享收件箱",
    UiTextKey.ShareInboxEmpty to "暂无共享项目，好友可以与您分享单词和学习材料！",
    UiTextKey.ShareWordButton to "分享单词",
    UiTextKey.ShareMaterialButton to "分享材料",
    UiTextKey.ShareSelectFriendTitle to "选择好友",
    UiTextKey.ShareSelectFriendMessage to "选择要分享的好友：",
    UiTextKey.ShareSuccess to "分享成功！",
    UiTextKey.ShareDismissButton to "忽略",
    UiTextKey.ShareTypeWord to "单词",
    UiTextKey.ShareTypeLearningSheet to "学习表",
    UiTextKey.ShareReceivedFrom to "来自：{username}",
    UiTextKey.ShareNewItemsTemplate to "收到 {count} 个新项目！",
    UiTextKey.ShareViewFullMaterial to "点击「查看」以阅读完整材料",
    UiTextKey.ShareDeleteItemTitle to "删除项目",
    UiTextKey.ShareDeleteItemMessage to "确定要删除此共享项目？操作无法撤销。",
    UiTextKey.ShareDeleteButton to "删除",
    UiTextKey.ShareViewButton to "查看",
    UiTextKey.ShareItemNotFound to "未找到项目。",
    UiTextKey.ShareNoContent to "此材料没有可用内容。",
    UiTextKey.ShareSaveToSelf to "保存到自己的收件箱",
    UiTextKey.ShareSavedToSelf to "已保存到您的收件箱！",

    // My profile
    UiTextKey.MyProfileTitle to "我的个人资料",
    UiTextKey.MyProfileUserId to "用户 ID",
    UiTextKey.MyProfileUsername to "用户名",
    UiTextKey.MyProfileCopyUserId to "复制用户 ID",
    UiTextKey.MyProfileCopyUsername to "复制用户名",
    UiTextKey.MyProfileShare to "分享个人资料",
    UiTextKey.MyProfileCopied to "已复制到剪贴板！",
    UiTextKey.MyProfilePrimaryLanguage to "主要语言",
    UiTextKey.MyProfileLearningLanguages to "学习语言",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "好友页面说明",
    UiTextKey.FriendsInfoMessage to "• 下拉以手动刷新好友列表、请求和好友状态。\n" +
            "• 点击好友卡片以打开聊天。\n" +
            "• 好友卡片上的红点（●）表示有未读消息，点击 ✓✓ 可一次全部标记为已读。\n" +
            "• 使用 📥 收件箱图标查看共享材料，点击旁边的 ✓✓ 可消除红点。\n" +
            "• 使用好友卡片上的 🚫 图标拉黑该用户——对方将从您的列表中移除，且无法再联系您。\n" +
            "• 拉黑用户后，您与对方的聊天记录也会被清除。\n" +
            "• 使用垃圾桶图标进入删除模式以移除好友。\n" +
            "• 移除好友后，你们之间的所有聊天消息也会被删除。\n" +
            "• 使用搜索按钮通过用户名或用户 ID 查找和添加新好友。\n" +
            "• 推送通知默认关闭——可在通知设置中开启。\n",
    UiTextKey.FriendsEmptyTitle to "暂无好友",
    UiTextKey.FriendsEmptyMessage to "使用「添加好友」按钮，通过用户名或用户 ID 查找好友。\n",
    UiTextKey.FriendsInfoGotItButton to "明白了",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "学习页面说明",
    UiTextKey.LearningInfoMessage to "• 下拉以手动刷新您的语言记录数。\n" +
            "• 每张卡片显示一种语言和您拥有的翻译记录数。\n" +
            "• 点击「生成」以创建学习表（首次生成免费）。\n" +
            "• 重新生成需要比上次多至少 5 条记录。\n" +
            "• 点击学习表按钮以打开和学习您生成的材料。\n" +
            "• 生成学习表后可以进行测验。",
    UiTextKey.LearningEmptyMessage to "开始翻译以建立历史记录。\n" +
            "学习表从您的翻译历史生成。\n" +
            "翻译后下拉刷新。",
    UiTextKey.LearningInfoGotItButton to "明白了",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "词库页面说明",
    UiTextKey.WordBankInfoMessage to "• 下拉以手动刷新您的词库语言列表。\n" +
            "• 选择语言以查看或生成其词库。\n" +
            "• 词库从您的翻译历史生成。\n" +
            "• 刷新词库需要比上次多至少 20 条记录。\n" +
            "• 使用自定义单词功能手动添加您的词汇。\n" +
            "• 您可以与好友分享词库中的单词。",
    UiTextKey.WordBankInfoGotItButton to "明白了",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "共享收件箱说明",
    UiTextKey.ShareInboxInfoMessage to "• 下拉以手动刷新您的共享收件箱。\n" +
            "• 好友分享的项目会显示在此。\n" +
            "• 单词可以接受添加到您的词库，或忽略。\n" +
            "• 学习表和测验可以点击「查看」阅读详细内容。\n" +
            "• 红点（●）表示有新的/未读项目。\n" +
            "• 忽略共享单词前会要求确认。",
    UiTextKey.ShareInboxInfoGotItButton to "明白了",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "个人资料可见性",
    UiTextKey.MyProfileVisibilityPublic to "公开",
    UiTextKey.MyProfileVisibilityPrivate to "私密",
    UiTextKey.MyProfileVisibilityDescription to "公开：任何人都可以搜索并添加您为好友。\n私密：搜索时无法找到您。",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "忽略单词",
    UiTextKey.ShareDismissWordMessage to "确定要忽略此共享单词？操作无法撤销。",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "忽略",
    UiTextKey.AccessibilityWordBankExists to "词库已存在",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "T.反馈",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "通知设置",
    UiTextKey.FriendsNotifSettingsTitle to "通知偏好设置",
    UiTextKey.FriendsNotifNewMessages to "新聊天消息",
    UiTextKey.FriendsNotifFriendRequests to "收到好友请求",
    UiTextKey.FriendsNotifRequestAccepted to "好友请求已接受",
    UiTextKey.FriendsNotifSharedInbox to "新共享收件箱项目",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "应用内徽章（红点）",
    UiTextKey.InAppBadgeMessages to "未读聊天消息徽章",
    UiTextKey.InAppBadgeFriendRequests to "待处理好友请求徽章",
    UiTextKey.InAppBadgeSharedInbox to "未读共享收件箱徽章",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "还需 {needed} 条翻译才能生成材料",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "切换到实时对话 →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "清除对话",
    UiTextKey.ChatClearConversationMessage to "隐藏此对话中所有消息？即使您离开再返回，消息仍将对您永久隐藏。对方不受影响。",
    UiTextKey.ChatClearConversationConfirm to "全部清除",
    UiTextKey.ChatClearConversationSuccess to "对话已清除",

    // Block user
    UiTextKey.BlockUserButton to "拉黑",
    UiTextKey.BlockUserTitle to "拉黑用户？",
    UiTextKey.BlockUserMessage to "拉黑 {username}？对方将从您的好友列表中移除，且无法再联系您。",
    UiTextKey.BlockUserConfirm to "拉黑",
    UiTextKey.BlockedUsersTitle to "已拉黑用户",
    UiTextKey.BlockedUsersEmpty to "没有已拉黑的用户。",
    UiTextKey.UnblockUserButton to "取消拉黑",
    UiTextKey.UnblockUserTitle to "取消拉黑？",
    UiTextKey.UnblockUserMessage to "取消拉黑 {username}？对方将可以再次发送好友请求。",
    UiTextKey.BlockedUsersManageButton to "管理已拉黑用户",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "请求备注（可选）",
    UiTextKey.FriendsRequestNotePlaceholder to "添加一段短备注...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "学习表已就绪！点击打开。",
    UiTextKey.GenerationBannerWordBank to "词库已就绪！点击查看。",
    UiTextKey.GenerationBannerQuiz to "测验已就绪！点击开始。",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "繁体中文",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "好友系统",
    UiTextKey.HelpFriendSystemBody to "• 通过用户名或用户 ID 查找好友\n" +
            "• 发送、接受或拒绝好友请求\n" +
            "• 与好友实时聊天，还可以翻译对话\n" +
            "• 与好友分享单词和学习材料\n" +
            "• 共享收件箱可接收和管理好友发送的内容\n" +
            "• 好友卡片或收件箱上的红点（●）表示有未读消息或新内容\n" +
            "• 下拉刷新好友列表和请求",
    UiTextKey.HelpProfileVisibilityTitle to "个人资料可见性",
    UiTextKey.HelpProfileVisibilityBody to "• 您可以在「我的个人资料」设置中将资料设为公开或私密\n" +
            "• 公开：任何人都可以搜索到您并发送好友请求\n" +
            "• 私密：您的资料不会出现在搜索结果中\n" +
            "• 即使设为私密，仍可以分享用户 ID 来添加好友",
    UiTextKey.HelpColorPalettesTitle to "颜色主题和金币",
    UiTextKey.HelpColorPalettesBody to "• 1 个免费主题：天蓝（默认）\n" +
            "• 10 个可解锁主题，每个需 10 枚金币\n" +
            "• 完成测验即可获得金币\n" +
            "• 金币可用于解锁颜色主题或扩展历史记录上限\n" +
            "• 自动主题：早上 6 点至下午 6 点浅色模式，下午 6 点至早上 6 点深色模式",
    UiTextKey.HelpPrivacyTitle to "隐私和数据",
    UiTextKey.HelpPrivacyBody to "• 音频仅用于语音识别，不会永久存储\n" +
            "• OCR 在设备上处理（隐私优先）\n" +
            "• 您可以随时删除账号和所有数据\n" +
            "• 将个人资料设为私密可防止他人通过搜索找到您\n" +
            "• 所有数据通过 Firebase 安全同步",
    UiTextKey.HelpAppVersionTitle to "应用版本",
    UiTextKey.HelpAppVersionNotes to "• 历史记录上限为 30-60 条（可用金币扩展）\n" +
            "• 用户名必须唯一——更改后旧名会释放\n" +
            "• 应用版本更新时会自动退出以保障安全\n" +
            "• 所有翻译由 Azure AI 服务提供",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "实时翻译",
    UiTextKey.OnboardingPage1Desc to "快速翻译适合短句，实时对话适合多轮对话。",
    UiTextKey.OnboardingPage2Title to "学习词汇",
    UiTextKey.OnboardingPage2Desc to "根据您的翻译历史生成词汇表和测验。",
    UiTextKey.OnboardingPage3Title to "与好友联系",
    UiTextKey.OnboardingPage3Desc to "聊天、分享词汇，一起学习。",
    UiTextKey.OnboardingSkipButton to "跳过",
    UiTextKey.OnboardingNextButton to "下一步",
    UiTextKey.OnboardingGetStartedButton to "开始使用",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 欢迎回来，{name}！",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "用户名：",
    UiTextKey.ChatUserIdLabel to "用户 ID：",
    UiTextKey.ChatLearningLabel to "正在学习：",
    UiTextKey.ChatBlockedMessage to "您无法向此用户发送消息。",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "搜索",
    UiTextKey.CustomWordsEmptyState to "暂无自定义单词",
    UiTextKey.CustomWordsEmptyHint to "点击 + 添加您的单词",
    UiTextKey.CustomWordsNoSearchResults to "没有匹配搜索的单词",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} 条记录",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID：{id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "邮箱：{email}",
    UiTextKey.ProfileUsernameHintFull to "供好友搜索的用户名（3-20 个字符，字母/数字/_）",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "此语言没有可用的语音选项",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "应用已更新，请重新登录",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "收藏夹上限已达",
    UiTextKey.FavoritesLimitMessage to "您最多可以保存 20 个收藏项目，请先移除部分收藏后再添加新的。",
    UiTextKey.FavoritesLimitGotIt to "好",
    UiTextKey.FavoritesInfoTitle to "关于收藏夹",
    UiTextKey.FavoritesInfoMessage to "您可以保存最多 20 个收藏项目（包括记录和对话），此限制有助于减少数据库读取，保持应用流畅运行。要添加更多，请先移除现有收藏。",
    UiTextKey.FavoritesInfoGotIt to "明白了",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "无法更改语言",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "主要语言每 30 天只能更改一次。请在 {days} 天后再试。",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "主要语言每 30 天只能更改一次。请在 {hours} 小时后再试。",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "确认更改语言",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "更改主要语言后，需要等 30 天才能再次更改。继续？",

    // Bottom navigation
    UiTextKey.NavHome to "主页",
    UiTextKey.NavTranslate to "翻译",
    UiTextKey.NavLearn to "学习",
    UiTextKey.NavFriends to "好友",
    UiTextKey.NavSettings to "设置",

    // Permissions
    UiTextKey.CameraPermissionTitle to "需要相机权限",
    UiTextKey.CameraPermissionMessage to "此功能需要相机权限来拍照识别文字，请授予相机权限以继续。",
    UiTextKey.CameraPermissionGrant to "授权",
    UiTextKey.MicPermissionMessage to "需要麦克风权限进行语音识别，请授权。",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "删除 {count} 个已选项目？此操作无法撤销。",
    UiTextKey.WordBankDeleteConfirm to "确定要删除「{word}」？",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "全部接受",
    UiTextKey.FriendsRejectAllButton to "全部拒绝",
    UiTextKey.ChatBlockedCannotSend to "无法发送消息",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "解锁 {name}？",
    UiTextKey.ShopUnlockCost to "费用：{cost} 枚金币",
    UiTextKey.ShopYourCoins to "您的金币：{coins}",
    UiTextKey.ShopUnlockButton to "解锁",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "主要语言",
    UiTextKey.HelpPrimaryLanguageBody to "• 主要语言用于学习表的解释和建议\n" +
            "• 每 30 天只能更改一次以保持学习一致性\n" +
            "• 您可以在设置中更改主要语言\n" +
            "• 主要语言设置为全局设置，适用于所有页面",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 提示：为了更准确的识别效果，请将「来源语言」设置为您扫描的文字语言。",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "无法更改用户名",
    UiTextKey.SettingsUsernameCooldownMessage to "用户名每 30 天只能更改一次。请在 {days} 天后再试。",
    UiTextKey.SettingsUsernameCooldownMessageHours to "用户名每 30 天只能更改一次。请在 {hours} 小时后再试。",
    UiTextKey.SettingsUsernameConfirmTitle to "确认更改用户名",
    UiTextKey.SettingsUsernameConfirmMessage to "更改用户名后，需要等 30 天才能再次更改。继续？",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "密码由 Google 管理",
    UiTextKey.SpeechListeningLabel to "正在聆听… 请说话",
    UiTextKey.QuizLeaveTitle to "要离开测验吗？",
    UiTextKey.QuizLeaveMessage to "你的答案将会丢失。",
    UiTextKey.QuizLeaveConfirm to "离开",
    UiTextKey.QuizLeaveStay to "留下",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "添加到收藏",
    UiTextKey.A11yRemoveFavorite to "从收藏中移除",
    UiTextKey.A11yViewFriendProfile to "查看好友资料",
    UiTextKey.A11yRefreshAutoDetect to "重新自动检测",
    UiTextKey.A11yInstructions to "使用说明",
    UiTextKey.A11yClearText to "清除文字",
    UiTextKey.A11yAddCustomWords to "添加自定义单词",
    UiTextKey.A11ySpeakOriginal to "朗读原文",
    UiTextKey.A11ySpeakTranslation to "朗读译文",
    UiTextKey.A11ySpeakExample to "朗读例句",
    UiTextKey.A11yCoinRules to "金币规则",
    UiTextKey.StatusWaiting to "等待中…",
    UiTextKey.ErrorNotLoggedIn to "未登录",
    UiTextKey.HistoryErrorDeleteFailed to "删除失败，请重试。",
    UiTextKey.HistoryErrorRenameFailed to "重命名失败，请重试。",
    UiTextKey.HistoryErrorDeleteSessionFailed to "无法删除此会话，请重试。",
    UiTextKey.HistoryErrorLoadMoreFailed to "无法加载更多记录。",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "无法从收藏中移除。",
    UiTextKey.HistoryErrorAddFavoriteFailed to "无法添加到收藏。",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "无法将会话保存到收藏。",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "无法将会话从收藏中移除。",
    UiTextKey.TtsSpeaking to "朗读中…",
    UiTextKey.TtsSpeakingTranslation to "正在朗读译文…",
    UiTextKey.TtsSpoken to "✓ 已朗读",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "识别错误：{detail}",
    UiTextKey.SpeechStatusAutoDetecting to "正在自动检测语言…",
    UiTextKey.SpeechStatusDetected to "检测到：{language}",
    UiTextKey.SpeechStatusDetectedConfidence to "检测到：{language}（置信度 {confidence}%）",
    UiTextKey.SpeechStatusEnterText to "请输入或说出要翻译的文字。",
    UiTextKey.SpeechStatusLoginRequired to "需要登录才能使用翻译。",
    UiTextKey.SpeechStatusDetectFailed to "无法检测源语言，请手动选择。",
    UiTextKey.SpeechStatusTranslationError to "翻译错误：{detail}",
    UiTextKey.SpeechStatusScanningImage to "正在扫描图片中的文字…",
    UiTextKey.SpeechStatusTextExtracted to "已成功提取文字",
    UiTextKey.SpeechStatusOcrError to "图片扫描错误：{detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "请先输入或说出文字。",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "无法检测语音的源语言，请选择源语言。",
    UiTextKey.SpeechStatusRefreshed to "已刷新。下次翻译或朗读时将再次自动检测。",
    UiTextKey.ContinuousStatusLoginRequired to "请登录以使用连续翻译。",
    UiTextKey.ContinuousStatusPreparingMic to "正在准备麦克风…",
    UiTextKey.ContinuousStatusTranslationError to "连续翻译错误：{detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} 为避免重复失败，连续模式已停止。",
    UiTextKey.ContinuousStatusRecognitionError to "连续识别错误：{detail}",
    UiTextKey.ContinuousStatusStartError to "无法启动连续模式：{detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "出错了，请重试。",
    UiTextKey.ErrNoInternet to "没有网络连接，请检查网络后重试。",
    UiTextKey.ErrPermissionDenied to "您没有执行此操作的权限。",
    UiTextKey.ErrSessionExpired to "您的登录已过期，请重新登录。",
    UiTextKey.ErrItemNotFound to "找不到所请求的项目，它可能已被删除。",
    UiTextKey.ErrAccessDenied to "访问被拒绝。",
    UiTextKey.ErrAlreadyFriends to "您已经是该用户的好友。",
    UiTextKey.ErrUserMaybeBlocked to "无法完成此操作，该用户可能已被屏蔽。",
    UiTextKey.ErrRequestGone to "此好友请求已不存在。",
    UiTextKey.ErrRequestHandled to "此请求已由其他人处理。",
    UiTextKey.ErrNotAuthorized to "您无权执行此操作。",
    UiTextKey.ErrTooManyRequests to "请求过于频繁，请稍后重试。",
    UiTextKey.ErrInvalidInput to "输入无效，请检查后重试。",
    UiTextKey.ErrCannotCompleteNow to "当前无法完成此操作。",
    UiTextKey.ErrTimedOut to "操作超时，请重试。",
    UiTextKey.FriendsMsgRemoved to "已成功删除好友。",
    UiTextKey.FriendsMsgRemoveFailed to "无法删除好友，请检查网络连接后重试。",
    UiTextKey.FriendsMsgRemovedMany to "已删除好友。",
    UiTextKey.FriendsMsgNeedUsername to "管理好友请求前，请先在个人资料中设置用户名。",
    UiTextKey.FriendsMsgMaxPending to "您已达到 {limit} 个待处理好友请求的上限。请等待部分请求被接受，或先取消一些再发送。",
    UiTextKey.FriendsMsgRateLimit to "已超出频率限制。每小时最多可发送 {limit} 个好友请求，请约 {minutes} 分钟后重试。",
    UiTextKey.FriendsMsgNoteTooLong to "备注不能超过 {max} 个字符",
    UiTextKey.FriendsMsgRequestSent to "好友请求已发送！对方会收到通知。",
    UiTextKey.FriendsMsgAlreadyFriends to "您已经是该用户的好友。",
    UiTextKey.FriendsMsgRequestPending to "您已向该用户发送了待处理的请求，请等待对方回复。",
    UiTextKey.FriendsMsgProfileMissing to "找不到该用户的资料，对方可能已删除账户。",
    UiTextKey.FriendsMsgYouBlocked to "您已屏蔽该用户，请先解除屏蔽。",
    UiTextKey.FriendsMsgUnableToSend to "无法发送好友请求。",
    UiTextKey.FriendsMsgSendFailed to "发送好友请求失败，请重试。",
    UiTextKey.FriendsMsgAccepted to "已接受好友请求！你们现在是好友了。",
    UiTextKey.FriendsMsgAcceptGone to "此请求已不存在，可能已被取消。",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "您无权接受此请求。",
    UiTextKey.FriendsMsgAcceptFailed to "接受请求失败，请重试。",
    UiTextKey.FriendsMsgDeclined to "已拒绝请求。",
    UiTextKey.FriendsMsgDeclineGone to "此请求已不存在。",
    UiTextKey.FriendsMsgDeclineFailed to "拒绝请求失败，请重试。",
    UiTextKey.FriendsMsgCancelled to "已取消好友请求。",
    UiTextKey.FriendsMsgCancelGone to "此请求已不存在，可能已被接受或拒绝。",
    UiTextKey.FriendsMsgCancelFailed to "取消请求失败，请重试。",
    UiTextKey.FriendsMsgBatchAcceptAll to "已接受全部 {count} 个好友请求！",
    UiTextKey.FriendsMsgBatchAcceptFailed to "接受请求失败，请重试。",
    UiTextKey.FriendsMsgBatchAcceptMixed to "{success} 个已接受，{failed} 个失败。请重试失败的请求。",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to "批量接受已在处理 {processed}/{total} 个请求后取消。",
    UiTextKey.FriendsMsgBatchAcceptStopped to "批量接受已取消。",
    UiTextKey.FriendsMsgBatchDeclined to "已拒绝 {count} 个请求。",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "批量拒绝已在处理 {processed}/{total} 个请求后取消。",
    UiTextKey.FriendsMsgBatchDeclineStopped to "批量拒绝已取消。",
    UiTextKey.FriendsMsgBlockedRemoved to "已屏蔽用户并从好友中删除。",
    UiTextKey.FriendsMsgBlockFailed to "屏蔽用户失败，请重试。",
    UiTextKey.FriendsMsgBlocked to "已屏蔽用户。",
    UiTextKey.FriendsMsgUnblocked to "已解除屏蔽用户。",
    UiTextKey.FriendsMsgUnblockFailed to "解除屏蔽失败，请重试。",
    UiTextKey.ChatMsgLoadFailed to "加载消息失败，请重试。",
    UiTextKey.ChatMsgTooLong to "消息不能超过 {max} 个字符",
    UiTextKey.ChatMsgTooFast to "您发送消息太快了，请稍候。",
    UiTextKey.ChatMsgSendFailed to "发送消息失败",
    UiTextKey.ChatMsgTranslateFailed to "翻译失败，请重试。",
    UiTextKey.MyProfileMsgLoadFailed to "加载个人资料失败，请重试。",
    UiTextKey.MyProfileMsgNeedUsername to "公开个人资料前，请先设置用户名。",
    UiTextKey.MyProfileMsgPublic to "个人资料已设为公开",
    UiTextKey.MyProfileMsgPrivate to "个人资料已设为私密",
    UiTextKey.MyProfileMsgVisibilityFailed to "更新可见性失败，请重试。",
    UiTextKey.SharedMsgAdded to "已添加到您的收藏",
    UiTextKey.SharedMsgDeleted to "项目已删除",
    UiTextKey.SharedMsgDismissed to "项目已忽略",
    UiTextKey.SharedMsgAcceptFailed to "接受项目失败",
    UiTextKey.SharedMsgDeleteFailed to "删除项目失败",
    UiTextKey.SharedMsgDismissFailed to "忽略项目失败",
    UiTextKey.SharedMsgNoItemId to "没有项目 ID",
    UiTextKey.SharedMsgLoadFailed to "加载分享内容失败，请重试。",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "消息不能为空",
    UiTextKey.FeedbackMsgTooShort to "反馈至少需要 {min} 个字符",
    UiTextKey.FeedbackMsgTooLong to "反馈不能超过 {max} 个字符",
    UiTextKey.FeedbackMsgRateLimited to "您最近提交的反馈过多，请稍后再试。",
    UiTextKey.FeedbackMsgSubmitFailed to "提交反馈失败，请检查网络连接。",
    UiTextKey.ShopMsgLoadFailed to "加载商店数据失败",
    UiTextKey.ShopMsgPurchaseFailed to "购买失败",
    UiTextKey.ShopMsgHistoryExpanded to "记录上限已扩展到 {limit} 条！",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "调色板已解锁",
    UiTextKey.ShopMsgUnlockFailed to "解锁调色板失败",
    UiTextKey.ShopMsgPaletteUnlocked to "调色板已解锁！",
    UiTextKey.ShopMsgPaletteSelectFailed to "更改调色板失败，请重试。",
    UiTextKey.ProfileMsgLoadFailed to "加载个人资料失败",
    UiTextKey.ProfileMsgUsernameTooShort to "用户名至少需要 {min} 个字符",
    UiTextKey.ProfileMsgUsernameTooLong to "用户名不能超过 {max} 个字符",
    UiTextKey.ProfileMsgUsernameInvalidChars to "用户名只能包含字母、数字和下划线",
    UiTextKey.ProfileMsgVerifyFailed to "无法验证账户状态，请重试。",
    UiTextKey.ProfileMsgUsernameTaken to "用户名已被占用",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to "用户名已更新。好友列表可能需要一点时间才会刷新。",
    UiTextKey.ProfileMsgUsernameUpdated to "用户名更新成功",
    UiTextKey.ProfileMsgUpdateFailed to "更新个人资料失败",
    UiTextKey.ProfileMsgSetUsernameFailed to "设置用户名失败",
    UiTextKey.ProfileMsgDeleteFailed to "删除账户失败",
    UiTextKey.ProfileMsgInvalidPassword to "密码错误，请重试。",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Google 重新验证失败，请重试。",
    UiTextKey.ProfileMsgGoogleNoToken to "Google 登录失败：没有 ID 令牌。",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Google 登录失败，请重试。",
    UiTextKey.ProfileGoogleReauthHint to "请使用您的 Google 账户重新验证以确认。",
    UiTextKey.ProfileContinueWithGoogle to "使用 Google 继续",
    UiTextKey.SettingsMsgLanguageSaveFailed to "保存语言设置失败，请重试。",
    UiTextKey.SettingsMsgFontSaveFailed to "保存字体大小失败，请重试。",
    UiTextKey.SettingsMsgThemeSaveFailed to "保存主题设置失败，请重试。",
    UiTextKey.SettingsMsgAutoThemeFailed to "关闭自动主题失败，请重试。",
    UiTextKey.SettingsMsgVoiceSaveFailed to "保存语音设置失败，请重试。",
    UiTextKey.SettingsMsgNotificationSaveFailed to "保存通知设置失败，请重试。",
    UiTextKey.AuthMsgEmailEmpty to "邮箱不能为空",
    UiTextKey.AuthMsgEmailInvalid to "邮箱格式无效",
    UiTextKey.AuthMsgTooManyLogins to "登录尝试次数过多，请稍后再试。",
    UiTextKey.AuthMsgTooManyResets to "重置密码尝试次数过多，请稍后再试。",
    UiTextKey.AuthMsgGoogleEmptyToken to "Google 登录失败：ID 令牌为空。",
    UiTextKey.AuthMsgGoogleNoToken to "Google 登录失败：未返回 ID 令牌。",
    UiTextKey.AuthMsgGoogleFailedCode to "Google 登录失败（代码 {code}）。",
    UiTextKey.AuthMsgGoogleNotConfigured to "此版本未配置 Google 登录。",
    UiTextKey.ErrUnknown to "发生未知错误。",
    UiTextKey.ErrNetworkFailed to "网络连接失败，请检查您的网络连接。",
    UiTextKey.ErrOperationTimedOut to "操作超时，请重试。",
    UiTextKey.ErrCancelled to "操作已取消。",
    UiTextKey.ErrUnexpected to "发生意外错误，请重试。",
    UiTextKey.ErrAuthInvalidEmail to "邮箱地址格式不正确。",
    UiTextKey.ErrAuthWrongPassword to "密码错误。",
    UiTextKey.ErrAuthUserNotFound to "找不到使用此邮箱的账户。",
    UiTextKey.ErrAuthUserDisabled to "此账户已被停用。",
    UiTextKey.ErrAuthTooManyRequests to "请求过多，请稍后再试。",
    UiTextKey.ErrAuthEmailInUse to "此邮箱地址已被其他账户使用。",
    UiTextKey.ErrAuthFailed to "身份验证失败，请重试。",
    UiTextKey.ErrDbPermission to "您没有访问此数据的权限。",
    UiTextKey.ErrDbUnavailable to "服务当前不可用，请稍后再试。",
    UiTextKey.ErrDbGeneric to "数据库错误，请重试。",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "加载学习材料失败。",
    UiTextKey.LearningMsgSheetLoadFailed to "加载学习材料失败。",
    UiTextKey.LearningMsgSheetGenerateCancelled to "已取消生成学习材料。",
    UiTextKey.LearningMsgSheetGenerateFailed to "生成学习材料失败，请重试。",
    UiTextKey.LearningMsgQuizParseIncomplete to "测验只有 {parsed}/{total} 道题，请重新生成。",
    UiTextKey.LearningMsgQuizGenerateCancelled to "已取消生成测验。",
    UiTextKey.LearningMsgQuizGenerateFailed to "生成测验失败，请重试。",
    UiTextKey.LearningMsgShareNotReady to "材料内容尚未就绪，请等待加载完成。",
    UiTextKey.QuizMsgNotGenerated to "尚未生成测验。",
    UiTextKey.QuizMsgCorrupted to "已保存的测验已损坏，请重新生成。",
    UiTextKey.QuizMsgLoadFailed to "加载测验失败。",
    UiTextKey.QuizMsgSubmitFailed to "提交测验失败，请重试。",
    UiTextKey.ShareMsgFailed to "分享失败，请重试。",
    UiTextKey.WordBankMsgLoadFailed to "加载单词库失败。",
    UiTextKey.WordBankMsgDeleteFailed to "删除单词失败，请重试。",
    UiTextKey.WordBankMsgNeedMoreRecords to "还需要 {count} 条记录才能更新单词库",
    UiTextKey.WordBankMsgNoHistory to "此语言没有翻译记录",
    UiTextKey.WordBankMsgGenerateFailed to "生成单词库失败，请重试。",
    UiTextKey.WordBankMsgShareIncomplete to "单词数据不完整，请刷新后重试。",
    UiTextKey.CustomWordsMsgOriginalRequired to "原始单词为必填项",
    UiTextKey.CustomWordsMsgOriginalTooLong to "原始单词不能超过 {max} 个字符",
    UiTextKey.CustomWordsMsgTranslatedRequired to "翻译为必填项",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "翻译不能超过 {max} 个字符",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "发音不能超过 {max} 个字符",
    UiTextKey.CustomWordsMsgExampleTooLong to "例句不能超过 {max} 个字符",
    UiTextKey.CustomWordsMsgDuplicate to "该单词已存在于您的自定义单词库中",
    UiTextKey.CustomWordsMsgAddFailed to "添加单词失败",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "语言更新请求无效",
    UiTextKey.CustomWordsMsgTranslateFailed to "翻译失败：{detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "更新单词语言失败",
    UiTextKey.CustomWordsMsgLoadFailed to "加载自定义单词失败",
    UiTextKey.FavoritesMsgLoadFailed to "加载收藏失败",
    UiTextKey.FavoritesMsgLoadMoreFailed to "加载更多收藏失败",
    UiTextKey.FavoritesMsgRefreshFailed to "刷新收藏失败",
    UiTextKey.FavoritesMsgRemoveFailed to "移除收藏失败",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "删除所选项目失败",
    UiTextKey.FavoritesLoadMore to "加载更多",
    UiTextKey.A11yConfirmDelete to "确认删除",
    UiTextKey.A11yDeleteMode to "删除模式",
    UiTextKey.A11yExpand to "展开",
    UiTextKey.A11yCollapse to "收起",
    UiTextKey.EmptyNoHistoryTitle to "暂无记录",
    UiTextKey.EmptyNoFavoritesTitle to "暂无收藏",
    UiTextKey.EmptyNoLearningTitle to "暂无学习材料",
    UiTextKey.EmptySharedItemsMessage to "暂无与您分享的项目",
    UiTextKey.SharedMaterialLoadingContent to "正在加载内容...",
    UiTextKey.HelpVersionTemplate to "版本：{version}",
    UiTextKey.NavSignInToUse to "登录后才能使用{feature}。",
    UiTextKey.NavSignInAction to "登录",
    UiTextKey.NavTabLocked to "已锁定",
    UiTextKey.HomeRecentTitle to "最近翻译",
    UiTextKey.HomeRecentEmpty to "你最新的翻译会显示在这里。",
    UiTextKey.HomeSeeAll to "查看全部",
    UiTextKey.HomeQuickActionsTitle to "开始翻译",
    UiTextKey.HomeGuestTitle to "登录解锁更多功能",
    UiTextKey.TranslateSwapLanguages to "互换语言",
    UiTextKey.TranslateShare to "分享",
    UiTextKey.TranslateSaveFavorite to "加入收藏",
    UiTextKey.TranslateAddToWords to "加入我的词汇",
    UiTextKey.TranslateCopied to "已复制",
    UiTextKey.TranslateSavedFavorite to "已加入收藏",
    UiTextKey.TranslateAlreadyFavorite to "已在收藏中",
    UiTextKey.TranslateAddedToWords to "已加入我的词汇",
    UiTextKey.TranslateFavoritesFull to "收藏已满，请先删除一项再保存。",
    UiTextKey.TranslateAutoTranslate to "说完后自动翻译",
    UiTextKey.FavoritesAddNote to "添加备注",
    UiTextKey.FavoritesEditNote to "编辑备注",
    UiTextKey.FavoritesNoteLabel to "备注",
    UiTextKey.FavoritesNoteSaved to "备注已保存",
    UiTextKey.FavoritesNoteSaveFailed to "无法保存备注，请重试。",
    UiTextKey.FavoritesFilterAll to "全部",
    UiTextKey.QuizFeedbackCorrect to "答对了！",
    UiTextKey.QuizFeedbackWrong to "不太对",
    UiTextKey.QuizStateCorrectAnswer to "正确答案",
    UiTextKey.QuizStateWrongAnswer to "错误答案",
    UiTextKey.QuizUnansweredTitle to "有些题目还没作答",
    UiTextKey.QuizUnansweredMessage to "有 {count} 题还没作答，将算作答错。",
    UiTextKey.QuizSubmitAnyway to "仍然提交",
    UiTextKey.QuizGoToUnanswered to "去作答",
    UiTextKey.QuizResultExcellent to "表现优秀！",
    UiTextKey.QuizResultGood to "做得不错！",
    UiTextKey.QuizResultKeepPractising to "继续练习！",
    UiTextKey.QuizPracticeWrong to "练习答错的题目",
    UiTextKey.QuizPracticeNoCoins to "练习回合：不会获得金币。",
    UiTextKey.LearningSheetStartQuiz to "开始测验",
    UiTextKey.LearningCardCountTemplate to "{count} 条翻译",
    UiTextKey.LearningCardWaitOther to "正在生成另一份学习表，请稍候。",
    UiTextKey.LearningCardReadyFirst to "可以生成你的第一份学习表。",
    UiTextKey.LearningCardReadyRegen to "新翻译已足够生成新的学习表。",
    UiTextKey.LearningCardOpenSheet to "打开学习表",
    UiTextKey.ReviewTitle to "复习",
    UiTextKey.ReviewShowAnswer to "显示答案",
    UiTextKey.ReviewGradeAgain to "重来",
    UiTextKey.ReviewGradeHard to "困难",
    UiTextKey.ReviewGradeGood to "良好",
    UiTextKey.ReviewGradeEasy to "简单",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} 天",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "新",
    UiTextKey.ReviewTapToFlip to "点击卡片查看答案",
    UiTextKey.ReviewListen to "收听",
    UiTextKey.ReviewEmptyTitle to "还没有可复习的单词",
    UiTextKey.ReviewEmptyMessage to "请先生成词库或添加你自己的单词。",
    UiTextKey.ReviewOpenWordBank to "打开词库",
    UiTextKey.ReviewCaughtUpTitle to "全部完成！",
    UiTextKey.ReviewCaughtUpTomorrow to "明天再来进行下一次复习。",
    UiTextKey.ReviewCaughtUpTemplate to "下一次复习在 {days} 天后。",
    UiTextKey.ReviewFinishedTitle to "复习完成",
    UiTextKey.ReviewFinishedTemplate to "已复习卡片：{count}",
    UiTextKey.ReviewLoadError to "无法加载你的单词。请检查网络连接后再试一次。",
    UiTextKey.ReviewDoneButton to "完成",
    UiTextKey.LearningCardReview to "复习单词",
    UiTextKey.ReviewAnswerLabel to "意思",
    UiTextKey.ReviewGradePrompt to "你记得多清楚？",
    UiTextKey.StatsTitle to "你的进度",
    UiTextKey.StatsCurrentStreak to "当前连续天数",
    UiTextKey.StatsBestStreak to "最长连续天数",
    UiTextKey.StatsToday to "今天",
    UiTextKey.StatsDaysUnit to "天",
    UiTextKey.StatsDailyGoalTitle to "每日目标",
    UiTextKey.StatsDailyGoalHint to "每次翻译、每张复习卡和每个测验答案都计为 1。",
    UiTextKey.StatsWeekTitle to "最近 7 天",
    UiTextKey.StatsWeekSummaryTemplate to "最近 7 天共 {count} 次",
    UiTextKey.StatsCalendarTitle to "最近 12 周",
    UiTextKey.StatsCalendarSummaryTemplate to "最近 84 天中有 {count} 天在学习",
    UiTextKey.StatsCalendarLess to "少",
    UiTextKey.StatsCalendarMore to "多",
    UiTextKey.StatsQuizTitle to "测验分数",
    UiTextKey.StatsQuizEmpty to "完成一次测验即可在这里看到分数。",
    UiTextKey.StatsQuizSummaryTemplate to "最近分数 {latest}%，平均 {average}%",
    UiTextKey.StatsLanguagesTitle to "按语言统计的翻译",
    UiTextKey.StatsLanguagesEmpty to "还没有翻译。",
    UiTextKey.HomeTodayTitle to "今日目标",
    UiTextKey.HomeGoalTemplate to "已完成 {done} / {goal}",
    UiTextKey.HomeGoalReached to "目标达成，做得好！",
    UiTextKey.HomeStreakTemplate to "连续天数：{days}",
    UiTextKey.HomeSeeProgress to "查看你的进度",
    UiTextKey.WordBankSearchHint to "搜索单词",
    UiTextKey.WordBankClearSearch to "清除搜索",
    UiTextKey.WordBankFilterAll to "全部",
    UiTextKey.WordBankLevelBeginner to "初级",
    UiTextKey.WordBankLevelIntermediate to "中级",
    UiTextKey.WordBankLevelAdvanced to "高级",
    UiTextKey.WordBankShowingTemplate to "{total} 个单词中的 {shown} 个",
    UiTextKey.WordBankClearFilters to "清除筛选",
    UiTextKey.ChatDateToday to "今天",
    UiTextKey.ChatDateYesterday to "昨天",
    UiTextKey.ChatHideOriginal to "隐藏原文",
    UiTextKey.ChatJumpToLatest to "前往最新消息",
    UiTextKey.ChatEmptyHint to "提示：点按“翻译”即可用你的语言阅读好友的消息。",
    UiTextKey.ShareNewLabel to "新",
    UiTextKey.ShareAddToMyWords to "添加到我的单词",
    UiTextKey.FriendsSearchHint to "按用户名查找",
    UiTextKey.FriendsMoreOptions to "{username} 的更多选项",
    UiTextKey.FriendsRemoveSelectedTemplate to "移除（{count}）",
    UiTextKey.ShareSendToFriend to "发送给好友",
    UiTextKey.ShareSentTemplate to "已发送给 {username}",
    UiTextKey.SettingsAccountTitle to "账户",
    UiTextKey.SettingsAppearanceTitle to "外观",
    UiTextKey.SettingsLearningTitle to "学习",
    UiTextKey.SettingsAppearanceGuestDesc to "仅保存在此设备上。登录后可保存在你的账户中。",
    UiTextKey.A11yShowPassword to "显示密码",
    UiTextKey.A11yHidePassword to "隐藏密码",
    UiTextKey.A11yLoading to "正在加载",
    UiTextKey.PermissionOpenSettings to "打开设置",
    UiTextKey.PermissionBlockedMessage to "此权限已关闭。请打开“设置”，进入“权限”并允许。",
    UiTextKey.MicPermissionTitle to "使用麦克风",
    UiTextKey.NotifPermissionTitle to "要开启通知吗？",
    UiTextKey.NotifPermissionMessage to "好友向你发送消息、好友请求或分享内容时通知你。你可以随时在手机设置中关闭。",
    UiTextKey.ActionNotNow to "以后再说",
    UiTextKey.OnboardingLanguageTitle to "选择你的语言",
    UiTextKey.OnboardingLanguageDesc to "应用将以此语言显示文字。你之后可以在“设置”中更改。",
    UiTextKey.OnboardingPageIndicator to "第 {current} 页，共 {total} 页",
    UiTextKey.ShopCoinsHowTitle to "如何赚取金币",
    UiTextKey.ShopCoinsSpendLine to "• 在这里用金币扩充历史记录或解锁新的颜色主题",
    UiTextKey.ErrSpeechTimedOut to "识别超时，请重试。",
    UiTextKey.ErrSpeechNoMatch to "未检测到语音，请清晰地说话后重试。",
    UiTextKey.ErrSpeechBadRequest to "请求无效，请检查设置。",
    UiTextKey.ErrSpeechFailed to "语音识别失败，请重试。",
    UiTextKey.ErrTranslationTimedOut to "翻译超时，请重试。",
    UiTextKey.ErrServiceBusy to "服务暂时不可用，请稍后重试。",
    UiTextKey.ErrTranslationUnavailable to "翻译服务不可用，请重启应用后重试。",
    UiTextKey.ErrTranslationInvalidInput to "输入无效，请检查文本后重试。",
    UiTextKey.ErrTranslationFailed to "翻译失败，请重试。",
    UiTextKey.ErrLanguageNotSupported to "不支持所选语言。",
    UiTextKey.ErrOcrNoText to "图片中未检测到文字，请换一张更清晰的图片。",
    UiTextKey.ErrOcrLoadFailed to "无法加载图片，请重试。",
    UiTextKey.ErrOcrFailed to "图片识别失败，请重试。",
    UiTextKey.ErrTtsFailed to "语音合成失败，请重试。",
    UiTextKey.ErrTtsNoText to "没有可朗读的文本。",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "离线语言",
    UiTextKey.OfflineLanguagesRowDesc to "没有网络也能翻译输入的文字",
    UiTextKey.OfflineLanguagesIntro to "下载语言后，没有网络也能翻译输入的文字。语音和朗读仍需要网络。",
    UiTextKey.OfflineLangChinese to "中文（粤语、繁体、简体）",
    UiTextKey.OfflineLangEnglishNote to "所有离线语言都需要",
    UiTextKey.OfflinePackSize to "约 {size} MB",
    UiTextKey.OfflinePackDownload to "下载",
    UiTextKey.OfflinePackDownloading to "正在下载…",
    UiTextKey.OfflinePackWaitingWifi to "正在等待 Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "已下载",
    UiTextKey.OfflinePackFailed to "下载失败",
    UiTextKey.OfflinePackDeleteTitle to "删除{language}？",
    UiTextKey.OfflinePackDeleteMessage to "之后可以再次下载。",
    UiTextKey.OfflinePackDeleteFailed to "无法删除语言，请重试。",
    UiTextKey.OfflineWifiOnly to "仅通过 Wi-Fi 下载",
    UiTextKey.OfflineCantoneseNote to "没有网络时，粤语会输出香港用字的标准书面中文，而不是粤语书面语。",
    UiTextKey.OfflineByGoogle to "离线翻译由 Google 提供",
    UiTextKey.OfflineNeedsInternet to "需要网络",
    UiTextKey.OfflinePackMissing to "要在没有网络时翻译这组语言，请在“离线语言”中下载所需语言。",
    UiTextKey.OfflineNeedSourceLanguage to "没有网络时，请选择源语言。",
    UiTextKey.OfflineLanguageNotAvailable to "没有网络时，只能翻译英语、中文和日语。",
    UiTextKey.OfflineTranslationFailed to "离线翻译失败，请重试。",
    UiTextKey.HelpOfflineBody to "在“设置 > 离线语言”下载语言后，没有网络也能翻译输入的文字。离线结果准确度较低，粤语会输出标准书面中文。语音和朗读仍需要网络。离线翻译由 Google 提供。",
    UiTextKey.OfflineWifiOnlyActiveNote to "已开始的下载会保持原有设置；更改仅适用于新的下载。",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "照片翻译",
    UiTextKey.PhotoReading to "正在读取文字…",
    UiTextKey.PhotoTranslating to "正在翻译…",
    UiTextKey.PhotoShowTranslated to "译文",
    UiTextKey.PhotoShowOriginal to "原文",
    UiTextKey.PhotoTextList to "文字列表",
    UiTextKey.PhotoShowPhoto to "显示照片",
    UiTextKey.PhotoTapHint to "点一段文字即可复制、朗读或保存。",
    UiTextKey.PhotoTranslationLabel to "翻译",
    UiTextKey.PhotoUseAllText to "将全部文字用于翻译",
    UiTextKey.PhotoUseInTranslate to "用于翻译",
    UiTextKey.PhotoSaveToHistory to "保存到记录",
    UiTextKey.PhotoSavedToHistory to "已保存到记录",
    UiTextKey.PhotoSaveFailed to "无法保存，请重试。",
    UiTextKey.PhotoSaveNeedsLanguage to "请先选择“从”语言才能保存。",
    UiTextKey.PhotoTranslateFailed to "无法翻译这张照片，请重试。",
    UiTextKey.HelpPhotoBody to "在翻译页拍照或选择照片，就能直接在照片上看到翻译。可切换译文和原文、双指缩放，点一段文字即可复制、朗读、保存或用于翻译。文字列表会以文字显示每一段。弯曲或背景复杂的文字可能无法整齐覆盖。",
)
