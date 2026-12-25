package com.translator.TalknLearn.model.ui

/**
 * Filipino (fil-PH) UI text map — Mga teksto sa Filipino.
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val FilPhUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "Gamitin ang mikropono",
    UiTextKey.CopyButton to "Kopyahin",
    UiTextKey.SpeakScriptButton to "Basahin ang orihinal",
    UiTextKey.TranslateButton to "Isalin",
    UiTextKey.CopyTranslationButton to "Kopyahin ang salin",
    UiTextKey.SpeakTranslationButton to "Basahin ang salin",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "Wika ng app",
    UiTextKey.DetectLanguageLabel to "Tukuyin ang wika",
    UiTextKey.TranslateToLabel to "Isalin sa",

    // Language names
    UiTextKey.LangEnUs to "Ingles",
    UiTextKey.LangZhHk to "Cantonese",
    UiTextKey.LangJaJp to "Hapon",
    UiTextKey.LangZhCn to "Tsino (Simplified)",
    UiTextKey.LangFrFr to "Pranses",
    UiTextKey.LangDeDe to "Aleman",
    UiTextKey.LangKoKr to "Koreano",
    UiTextKey.LangEsEs to "Espanyol",
    UiTextKey.LangIdId to "Indonesian",
    UiTextKey.LangViVn to "Vietnamese",
    UiTextKey.LangThTh to "Thai",
    UiTextKey.LangFilPh to "Filipino",
    UiTextKey.LangMsMy to "Malay",
    UiTextKey.LangPtBr to "Portuges",
    UiTextKey.LangItIt to "Italyano",
    UiTextKey.LangRuRu to "Ruso",

    // Navigation
    UiTextKey.NavHistory to "Kasaysayan",
    UiTextKey.NavLogin to "Mag-log in",
    UiTextKey.NavLogout to "Mag-log out",
    UiTextKey.NavBack to "Bumalik",
    UiTextKey.ActionCancel to "Kanselahin",
    UiTextKey.ActionDelete to "Burahin",
    UiTextKey.ActionOpen to "Buksan",
    UiTextKey.ActionName to "Pangalanan",
    UiTextKey.ActionSave to "I-save",
    UiTextKey.ActionConfirm to "Kumpirmahin",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "Mag-type dito o gamitin ang mikropono...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "Nakaraan",
    UiTextKey.PaginationNextLabel to "Susunod",
    UiTextKey.PaginationPageLabelTemplate to "Pahina {page} / {total}",

    // Toast
    UiTextKey.DisableText to "Mag-log in para magsalin at mag-save ng kasaysayan",

    // Error
    UiTextKey.ErrorRetryButton to "Subukang muli",

    // Shop
    UiTextKey.ShopTitle to "Tindahan",
    UiTextKey.ShopCoinBalance to "Mga barya ko",
    UiTextKey.ShopHistoryExpansionTitle to "Palawakin ang kasaysayan",
    UiTextKey.ShopHistoryExpansionDesc to "Dagdagan ang kasaysayan para makita ang mas maraming salin",
    UiTextKey.ShopCurrentLimit to "Kasalukuyang bilang: {limit} na talaan",
    UiTextKey.ShopMaxLimit to "Pinakamataas na bilang:",
    UiTextKey.ShopBuyHistoryExpansion to "Bumili (+{increment} talaan, {cost} barya)",
    UiTextKey.ShopInsufficientCoins to "Hindi sapat ang barya",
    UiTextKey.ShopMaxLimitReached to "Naabot na ang pinakamataas na bilang",
    UiTextKey.ShopHistoryExpandedTitle to "Matagumpay na napalawak!",
    UiTextKey.ShopHistoryExpandedMessage to "Ang kasaysayan mo ngayon ay {limit} na talaan! Makakakita ka na ng mas maraming salin!",
    UiTextKey.ShopColorPaletteTitle to "Mga tema ng kulay",
    UiTextKey.ShopColorPaletteDesc to "Pumili ng tema ng kulay. 10 barya bawat tema",
    UiTextKey.ShopEntry to "Tindahan",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "Setting ng boses",
    UiTextKey.VoiceSettingsDesc to "Pumili ng boses para sa bawat wika",

    // Instructions
    UiTextKey.SpeechInstructions to "Pindutin ang mikropono para sa pagkilala ng boses. Kung ang auto-detect ay hindi nag-update matapos lumipat, pindutin ang refresh sa kanang itaas",
    UiTextKey.HomeInstructions to "Pumili ng feature para magsimula",
    UiTextKey.ContinuousInstructions to "Pumili ng dalawang wika at simulan ang usapan",

    // Home
    UiTextKey.HomeTitle to "Agarang Salin",
    UiTextKey.HelpTitle to "Tulong",
    UiTextKey.SpeechTitle to "Mabilisang Salin",
    UiTextKey.HomeStartButton to "Simulan ang pagsasalin",

    // Help
    UiTextKey.HelpCurrentTitle to "Kasalukuyang mga feature",
    UiTextKey.HelpCautionTitle to "Pag-iingat",
    UiTextKey.HelpCurrentFeatures to "Kasalukuyang mga feature:\n" +
            "  • Mabilisang Salin: pagkilala ng boses at pagsasalin\n" +
            "  • Tuloy-tuloy na Usapan: dalawang-daang pagsasalin ng boses\n" +
            "  • Kasaysayan: tingnan ang nakaraang salin\n" +
            "  • Mga Materyal sa Pag-aaral: lumikha ng bokabularyo at pagsusulit\n\n" +
            "Pagsasalin:\n" +
            "  • Azure AI pagkilala ng boses\n" +
            "  • Azure Translation Service\n",
    UiTextKey.HelpCaution to "Pag-iingat:\n" +
            "  • Kailangan ng internet ang pagkilala ng boses\n" +
            "  • Gumagana ang naka-cache na salin offline\n" +
            "  • I-verify ang mga mahahalagang salin sa eksperto\n\n" +
            "Account at data:\n" +
            "  • Kailangan mag-log in para sa kasaysayan, pag-aaral, at barya\n" +
            "  • Ligtas na naka-store sa Firebase Firestore\n\n" +
            "Troubleshooting:\n" +
            "  • Kung hindi gumagana, i-restart ang app\n",
    UiTextKey.HelpNotesTitle to "Mga tip",
    UiTextKey.HelpNotes to "💡 Mga tip sa paggamit:\n\n" +
            "Para sa mas magandang salin:\n" +
            "  • Magsalita nang malinaw sa normal na bilis\n" +
            "  • Bawasan ang ingay para sa mas magandang pagkilala\n" +
            "  • Mabilisang salin para sa mga maikling pangungusap\n\n" +
            "Wika ng app:\n" +
            "  • Default: Ingles, iba sa pamamagitan ng AI\n" +
            "  • Manu-manong salin para sa Cantonese\n" +
            "Mga update at feedback:\n" +
            "  • Bersyon ng app sa Settings → About\n" +
            "  • Mag-iwan ng feedback sa Settings → Feedback\n",

    // Feedback
    UiTextKey.FeedbackTitle to "Feedback",
    UiTextKey.FeedbackDesc to "Salamat sa feedback! Ibahagi ang iyong mungkahi, bug, o rating",
    UiTextKey.FeedbackMessagePlaceholder to "I-type ang feedback...",
    UiTextKey.FeedbackSubmitButton to "Ipadala",
    UiTextKey.FeedbackSubmitting to "Ipinapadala...",
    UiTextKey.FeedbackSuccessTitle to "Salamat!",
    UiTextKey.FeedbackSuccessMessage to "Matagumpay na naipadala ang feedback. Salamat!",
    UiTextKey.FeedbackErrorTitle to "Hindi naipadala",
    UiTextKey.FeedbackErrorMessage to "Hindi naipadala. Suriin ang koneksyon at subukan ulit",
    UiTextKey.FeedbackMessageRequired to "Kailangan ng mensahe ng feedback",

    // Continuous mode
    UiTextKey.ContinuousTitle to "Tuloy-tuloy na Usapan",
    UiTextKey.ContinuousStartButton to "Simulan ang usapan",
    UiTextKey.ContinuousStopButton to "Itigil ang pag-record",
    UiTextKey.ContinuousStartScreenButton to "Tuloy-tuloy na Usapan",
    UiTextKey.ContinuousPersonALabel to "Nagsasalita si A",
    UiTextKey.ContinuousPersonBLabel to "Nagsasalita si B",
    UiTextKey.ContinuousCurrentStringLabel to "Kasalukuyang teksto:",
    UiTextKey.ContinuousSpeakerAName to "Tao A",
    UiTextKey.ContinuousSpeakerBName to "Tao B",
    UiTextKey.ContinuousTranslationSuffix to " · Salin",
    UiTextKey.ContinuousPreparingMicText to "Inihahanda ang mikropono...(huwag munang magsalita)",
    UiTextKey.ContinuousTranslatingText to "Nagsasalin...",

    // History
    UiTextKey.HistoryTitle to "Kasaysayan",
    UiTextKey.HistoryTabDiscrete to "Mabilisang Salin",
    UiTextKey.HistoryTabContinuous to "Tuloy-tuloy na Usapan",
    UiTextKey.HistoryNoContinuousSessions to "Wala pang session ng usapan",
    UiTextKey.HistoryNoDiscreteRecords to "Wala pang salin",
    UiTextKey.DialogDeleteRecordTitle to "Burahin ang talaan?",
    UiTextKey.DialogDeleteRecordMessage to "Hindi ito maaaring ibalik",
    UiTextKey.DialogDeleteSessionTitle to "Burahin ang session?",
    UiTextKey.DialogDeleteSessionMessage to "Lahat ng talaan sa session na ito ay mabubura. Hindi maaaring ibalik",
    UiTextKey.HistoryDeleteSessionButton to "Burahin",
    UiTextKey.HistoryNameSessionTitle to "Pangalanan",
    UiTextKey.HistorySessionNameLabel to "Pangalan ng session",
    UiTextKey.HistorySessionTitleTemplate to "Session {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} na talaan",

    // Filter
    UiTextKey.FilterDropdownDefault to "Lahat ng wika",
    UiTextKey.FilterTitle to "I-filter ang kasaysayan",
    UiTextKey.FilterLangDrop to "Wika",
    UiTextKey.FilterKeyword to "Keyword",
    UiTextKey.FilterApply to "Ilapat",
    UiTextKey.FilterCancel to "Kanselahin",
    UiTextKey.FilterClear to "I-clear ang filter",
    UiTextKey.FilterHistoryScreenTitle to "Filter",

    // Auth
    UiTextKey.AuthLoginTitle to "Mag-log in",
    UiTextKey.AuthRegisterTitle to "Magrehistro (Naka-pause)",
    UiTextKey.AuthLoginHint to "Gamitin ang narehistrong email at password",
    UiTextKey.AuthRegisterRules to "Ang pagrehistro ay naka-pause habang nasa development\nPaalala: Hindi maaaring ma-recover ang password kung mali ang email\n" +
            "Mga patakaran sa pagrehistro:\n" +
            "• Tamang format ng email (hal. name@example.com)\n" +
            "• Hindi bababa sa 8 na karakter ang password\n" +
            "• Dapat magkatugma ang kumpirmasyon ng password",
    UiTextKey.AuthEmailLabel to "Email",
    UiTextKey.AuthPasswordLabel to "Password",
    UiTextKey.AuthConfirmPasswordLabel to "Kumpirmahin ang password",
        UiTextKey.AuthLoginButton to "Mag-log in",
        UiTextKey.AuthGoogleSignInButton to "Mag-sign in gamit ang Google",
    UiTextKey.AuthRegisterButton to "Magrehistro",
    UiTextKey.AuthToggleToRegister to "Walang account? Magrehistro (Naka-pause)",
    UiTextKey.AuthToggleToLogin to "May account na? Mag-log in",
    UiTextKey.AuthErrorPasswordsMismatch to "Hindi magkatugma ang password",
    UiTextKey.AuthErrorPasswordTooShort to "Hindi bababa sa 8 na karakter ang password",
    UiTextKey.AuthRegistrationDisabled to "Ang pagrehistro ay naka-pause habang nasa development",
    UiTextKey.AuthResetEmailSent to "Naipadala na ang reset email (kung may account). Suriin ang inbox",

    // Password reset
    UiTextKey.ForgotPwText to "Nakalimutan ang password?",
    UiTextKey.ResetPwTitle to "I-reset ang password",
    UiTextKey.ResetPwText to "Ilagay ang email ng account. Magpapadala kami ng reset link\nSiguraduhing nakarehistro ang email\n",
    UiTextKey.ResetSendingText to "Ipinapadala...",
    UiTextKey.ResetSendText to "Ipadala ang reset email",

    // Settings
    UiTextKey.SettingsTitle to "Settings",
    UiTextKey.SettingsPrimaryLanguageTitle to "Pangunahing wika",
    UiTextKey.SettingsPrimaryLanguageDesc to "Ginagamit para sa paliwanag at mga gabay sa pag-aaral",
    UiTextKey.SettingsPrimaryLanguageLabel to "Pangunahing wika",
    UiTextKey.SettingsFontSizeTitle to "Laki ng font",
    UiTextKey.SettingsFontSizeDesc to "I-adjust ang laki ng font (naka-sync sa mga device)",
    UiTextKey.SettingsScaleTemplate to "Scale: {pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} barya",
    UiTextKey.SettingsColorSelectButton to "Piliin",
    UiTextKey.SettingsColorInUse to "Ginagamit",
    UiTextKey.SettingsPreviewHeadline to "Headline: Malaking teksto",
    UiTextKey.SettingsPreviewBody to "Body: Karaniwang teksto",
    UiTextKey.SettingsPreviewLabel to "Label: Maliit na teksto",
    UiTextKey.SettingsAboutTitle to "Tungkol sa",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "Naka-log in. Awtomatikong naka-save at naka-sync ang settings",
    UiTextKey.SettingsThemeTitle to "Tema",
    UiTextKey.SettingsThemeSystem to "System",
    UiTextKey.SettingsThemeLight to "Maliwanag",
    UiTextKey.SettingsThemeDark to "Madilim",
    UiTextKey.SettingsThemeScheduled to "Naka-schedule",
    UiTextKey.SettingsResetPW to "I-reset ang password",
    UiTextKey.SettingsNotLoggedInWarning to "Mag-log in para makita ang account settings. Maaaring baguhin ang wika ng app nang hindi naka-log in",
    UiTextKey.SettingsVoiceLanguageLabel to "Wika",
    UiTextKey.SettingsVoiceSelectLabel to "Boses",
    UiTextKey.SettingsVoiceDefault to "Default",

    // Learning
    UiTextKey.LearningTitle to "Pag-aaral",
    UiTextKey.LearningHintCount to "(*) Bilang = mga salin na may wikang ito",
    UiTextKey.LearningErrorTemplate to "Error: %s",
    UiTextKey.LearningGenerate to "Lumikha",
    UiTextKey.LearningRegenerate to "Muling lumikha",
    UiTextKey.LearningGenerating to "Lumilikha...",
    UiTextKey.LearningSheetTitleTemplate to "Materyal sa pag-aaral {speclanguage}",
    UiTextKey.LearningSheetPrimaryTemplate to "Pangunahing wika: {speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "Kasalukuyang bilang: {nowCount} (noong lumikha: {savedCount})",
    UiTextKey.LearningSheetNoContent to "Walang nilalaman",
    UiTextKey.LearningSheetRegenerate to "Muling lumikha",
    UiTextKey.LearningSheetGenerating to "Lumilikha...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 Ano ito?",
    UiTextKey.LearningSheetWhatIsThisDesc to "Ang mga materyal sa pag-aaral ay nalilikha mula sa kasaysayan ng pagsasalin. May mga bokabularyo, depinisyon, halimbawa, at tala sa grammar. Subukan ang iyong kaalaman sa pagsusulit!",
    UiTextKey.LearningRegenBlockedTitle to "Hindi maaaring muling lumikha",
    UiTextKey.LearningRegenBlockedMessage to "Kailangan ng hindi bababa sa 5 na karagdagang talaan para muling lumikha. Kailangan pa ng {needed}",
    UiTextKey.LearningRegenInfoTitle to "Mga patakaran sa muling paglikha",
    UiTextKey.LearningRegenInfoMessage to "Muling lumikha ng materyal:\n\n• Unang beses: kahit kailan\n• Muling lumikha: kailangan ng 5 pa na talaan\n\nMagiging berde ang button kapag handa na. Kung kulay abo, magsalin pa!\n\n💡 Tip: Kung hindi nag-update ang bilang, i-restart ang app",

    // Quiz
    UiTextKey.QuizTitleTemplate to "Pagsusulit: {language}",
    UiTextKey.QuizGenerateButton to "🔄 Lumikha ng pagsusulit",
    UiTextKey.QuizGenerating to "⏳ Lumilikha...",
    UiTextKey.QuizBlocked to "🚫 Na-block",
    UiTextKey.QuizWait to "⏳ Maghintay...",
    UiTextKey.QuizCanEarnCoins to "🪙 Maaaring kumita ng barya!",
    UiTextKey.QuizCancelButton to "Kanselahin",
    UiTextKey.QuizPreviousButton to "Nakaraan",
    UiTextKey.QuizNextButton to "Susunod",
    UiTextKey.QuizSubmitButton to "Ipasa",
    UiTextKey.QuizRetakeButton to "Ulitin",
    UiTextKey.QuizBackButton to "Bumalik",
    UiTextKey.QuizLoadingText to "Naglo-load ng pagsusulit...",
    UiTextKey.QuizGeneratingText to "Lumilikha ng pagsusulit...",
    UiTextKey.QuizNoMaterialsTitle to "Walang nahanap na materyal",
    UiTextKey.QuizNoMaterialsMessage to "Lumikha muna ng materyal sa pag-aaral bago subukan ang pagsusulit",
    UiTextKey.QuizErrorTitle to "⚠️ Error sa pagsusulit",
    UiTextKey.QuizErrorSuggestion to "Mungkahi: Gamitin ang button sa itaas para lumikha ng pagsusulit",
    UiTextKey.QuizCompletedTitle to "Tapos na ang pagsusulit!",
    UiTextKey.QuizAnswerReviewTitle to "Suriin ang mga sagot",
    UiTextKey.QuizYourAnswerTemplate to "Sagot mo: {Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "Tamang sagot: {Answer}",
    UiTextKey.QuizQuestionTemplate to "Tanong {current} / {total}",
    UiTextKey.QuizAnotherGenInProgress to "⏳ May ibang paglikha na nagaganap. Maghintay",
    UiTextKey.QuizCoinRulesTitle to "🪙 Mga patakaran sa barya",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ Paano kumita:",
    UiTextKey.QuizCoinRulesRequirements to "Mga kinakailangan:",
    UiTextKey.QuizCoinRulesCurrentStatus to "Kasalukuyang status:",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ Maaari kang kumita ng barya sa susunod na pagsusulit!",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• Kailangan pa ng {count} para sa barya",
    UiTextKey.QuizCoinRule1Coin to "• 1 barya bawat tamang sagot",
    UiTextKey.QuizCoinRuleFirstAttempt to "• Unang pagsubok lamang ang binibilang",
    UiTextKey.QuizCoinRuleMatchMaterials to "• Dapat tumugma ang pagsusulit sa materyal",
    UiTextKey.QuizCoinRulePlus10 to "• Hindi bababa sa 10 karagdagang talaan mula sa huling gantimpala",
    UiTextKey.QuizCoinRuleNoDelete to "• Hindi ibabalik ang barya kapag nabura ang talaan",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• Materyal: {count} talaan",
    UiTextKey.QuizCoinRuleQuizTemplate to "• Pagsusulit: {count} talaan",
    UiTextKey.QuizCoinRuleGotIt to "Naintindihan ko!",
    UiTextKey.QuizRegenConfirmTitle to "🔄 Muling lumikha ng pagsusulit?",
    UiTextKey.QuizRegenCanEarnCoins to "✅ Maaaring kumita ng barya sa pagsusulit na ito! (unang pagsubok lamang)",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ Hindi maaaring kumita ng barya sa pagsusulit na ito",
    UiTextKey.QuizRegenNeedMoreTemplate to "Kailangan pa ng {count} na salin para maging karapat-dapat (10 higit pa sa huling gantimpala)",
    UiTextKey.QuizRegenReminder to "Tip: Puwedeng mag-practice at ulitin, pero barya lang sa unang pagsubok na may sapat na talaan",
    UiTextKey.QuizRegenGenerateButton to "Lumikha",
    UiTextKey.QuizCoinsEarnedTitle to "✨ Nakakuha ng barya!",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "Congratulations! Nakakuha ka ng {Coins} barya!",
    UiTextKey.QuizCoinsRule1 to "• 1 barya bawat tamang sagot sa unang pagsubok",
    UiTextKey.QuizCoinsRule2 to "• Walang barya sa mga susunod na pagsubok",
    UiTextKey.QuizCoinsRule3 to "• Ang bagong pagsusulit ay nangangailangan ng 10 karagdagang talaan",
    UiTextKey.QuizCoinsRule4 to "• Dapat tumugma ang pagsusulit sa materyal",
    UiTextKey.QuizCoinsRule5 to "• Ang mga barya ay bahagi ng kasaysayan",
    UiTextKey.QuizCoinsGreatButton to "Mahusay!",
    UiTextKey.QuizRecordsLabel to "Mga talaan",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "Impormasyon ng kasaysayan",
    UiTextKey.HistoryInfoLimitMessage to "Ang kasaysayan ay nagpapakita ng {limit} na pinakabagong talaan. Palawakin sa tindahan!",
    UiTextKey.HistoryInfoOlderRecordsMessage to "Ang mas lumang talaan ay naka-store pero nakatago para sa performance",
    UiTextKey.HistoryInfoFavoritesMessage to "Kung gusto mong itago ang isang salin, pindutin ang ❤️ para i-save sa mga paborito",
    UiTextKey.HistoryInfoViewFavoritesMessage to "Tingnan ang mga na-save sa Settings → Mga Paborito",
    UiTextKey.HistoryInfoFilterMessage to "Gamitin ang filter para maghanap sa {limit} na ipinapakitang talaan",
    UiTextKey.HistoryInfoGotItButton to "Naintindihan ko",

    // Word bank
    UiTextKey.WordBankTitle to "Bangko ng salita",
    UiTextKey.WordBankSelectLanguage to "Pumili ng wika para tingnan o lumikha ng bangko ng salita:",
    UiTextKey.WordBankNoHistory to "Wala pang kasaysayan ng pagsasalin",
    UiTextKey.WordBankNoHistoryHint to "Magsimulang magsalin para lumikha ng bangko ng salita!",
    UiTextKey.WordBankWordsCount to "Mga salita",
    UiTextKey.WordBankGenerating to "Lumilikha...",
    UiTextKey.WordBankGenerate to "Lumikha ng bangko ng salita",
    UiTextKey.WordBankRefresh to "🔄 I-refresh ang bangko",
    UiTextKey.WordBankEmpty to "Walang laman ang bangko ng salita",
    UiTextKey.WordBankEmptyHint to "Pindutin sa itaas para lumikha mula sa kasaysayan",
    UiTextKey.WordBankExample to "Halimbawa:",
    UiTextKey.WordBankDifficulty to "Antas:",
    UiTextKey.WordBankFilterNoResults to "Walang salitang tumutugma sa filter",
    UiTextKey.WordBankRegenInfoTitle to "Mga patakaran sa pag-update",
    UiTextKey.WordBankRegenInfoMessage to "I-update ang bangko ng salita:\n\n• Unang beses: kahit kailan\n• Update: kailangan ng 20 karagdagang talaan\n\nMagiging berde ang button kapag handa na. Kung kulay abo, magsalin pa!\n\n💡 Tip: Kung hindi nag-update ang bilang, i-restart ang app",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "Mag-log out?",
    UiTextKey.DialogLogoutMessage to "Kailangan mag-log in ulit para magsalin at makita ang kasaysayan",
    UiTextKey.DialogGenerateOverwriteTitle to "I-overwrite ang materyal?",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "Ang kasalukuyang materyal ay mao-overwrite\nLumikha ng materyal para sa {speclanguage}?",

    // Profile
    UiTextKey.ProfileTitle to "Profile",
    UiTextKey.ProfileUsernameLabel to "Username",
    UiTextKey.ProfileUsernameHint to "Ilagay ang username",
    UiTextKey.ProfileUpdateButton to "I-update ang profile",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "Burahin ang account",
    UiTextKey.AccountDeleteWarning to "⚠️ Permanente at hindi na maaaring ibalik!",
    UiTextKey.AccountDeleteConfirmMessage to "Lahat ng data ay permanenteng mabubura: kasaysayan, bangko ng salita, materyal, settings. Ilagay ang password para kumpirmahin",
    UiTextKey.AccountDeletePasswordLabel to "Password",
        UiTextKey.AccountDeleteButton to "Burahin ang aking account at data",

    // Favorites
    UiTextKey.FavoritesTitle to "Mga Paborito",
    UiTextKey.FavoritesEmpty to "Wala pang paborito",
    UiTextKey.FavoritesTabRecords to "Mga talaan",
    UiTextKey.FavoritesTabSessions to "Mga session",
    UiTextKey.FavoritesSessionsEmpty to "Wala pang paboritong session",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} na mensahe",

    // Custom words
    UiTextKey.CustomWordsTitle to "Mga custom na salita",
    UiTextKey.CustomWordsAdd to "Magdagdag ng salita",
    UiTextKey.CustomWordsEdit to "I-edit ang salita",
    UiTextKey.CustomWordsDelete to "Burahin ang salita",
    UiTextKey.CustomWordsOriginalLabel to "Orihinal",
    UiTextKey.CustomWordsTranslatedLabel to "Salin",
    UiTextKey.CustomWordsPronunciationLabel to "Pagbigkas (opsyonal)",
    UiTextKey.CustomWordsExampleLabel to "Halimbawa (opsyonal)",
    UiTextKey.CustomWordsOriginalLanguageLabel to "Wikang pinagmulan",
    UiTextKey.CustomWordsTranslationLanguageLabel to "Wikang pagsasalin",
    UiTextKey.CustomWordsSaveButton to "I-save",
    UiTextKey.CustomWordsCancelButton to "Kanselahin",

    // Language detection
    UiTextKey.LanguageDetectAuto to "Auto-detect",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "I-scan ang teksto mula sa larawan",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ Babala: Ang pagkilala ng teksto ay maaaring hindi ganap na tumpak. Suriin ulit ang nakilalang teksto. " +
            "Sinusuportahan ang Latin (Ingles, atbp.), Tsino, Hapon, at Koreano",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "Awtomatikong magpapalit ng tema batay sa oras na itinakda",

    // Offline mode
    UiTextKey.OfflineSyncPending to "Ang mga pagbabago ay isi-sync kapag online na",

    // Image capture
    UiTextKey.ImageSourceTitle to "Pumili ng source ng larawan",
    UiTextKey.ImageSourceCamera to "Kumuha ng litrato",
    UiTextKey.ImageSourceGallery to "Pumili mula sa gallery",
    UiTextKey.ImageSourceCancel to "Kanselahin",
    UiTextKey.CameraCaptureContentDesc to "Kumuha ng litrato",

    // Friends
    UiTextKey.FriendsTitle to "Mga Kaibigan",
    UiTextKey.FriendsSearchTitle to "Maghanap ng gumagamit",
    UiTextKey.FriendsSearchPlaceholder to "Username o ID...",
    UiTextKey.FriendsSearchNoResults to "Walang nahanap na gumagamit",
    UiTextKey.FriendsRequestsSection to "Mga kahilingan ({count})",
    UiTextKey.FriendsSectionTitle to "Mga Kaibigan ({count})",
    UiTextKey.FriendsAcceptButton to "Tanggapin",
    UiTextKey.FriendsRejectButton to "Tanggihan",
    UiTextKey.FriendsSendRequestButton to "Idagdag",
    UiTextKey.FriendsCloseButton to "Isara",
    UiTextKey.FriendsCancelButton to "Kanselahin",
    UiTextKey.FriendsRemoveConfirm to "Alisin",
    UiTextKey.FriendsNewRequestsTemplate to "May {count} bagong kahilingan!",
    UiTextKey.FriendsSentRequestsSection to "Mga naipadala ({count})",
    UiTextKey.FriendsPendingStatus to "Naghihintay",
    UiTextKey.FriendsCancelRequestButton to "Kanselahin ang kahilingan",
    UiTextKey.FriendsDeleteModeButton to "Burahin ang kaibigan",
    UiTextKey.FriendsDeleteMultipleTitle to "Burahin ang kaibigan",
    UiTextKey.FriendsDeleteMultipleMessage to "Burahin ang {count} na napiling kaibigan?",
    UiTextKey.FriendsSearchMinChars3 to "Maglagay ng hindi bababa sa 3 karakter para sa pangalan",
    UiTextKey.FriendsSearchByUserIdHint to "O maghanap nang eksakto gamit ang User ID",
    UiTextKey.FriendsStatusAlreadyFriends to "Magkaibigan na",
    UiTextKey.FriendsStatusRequestSent to "Naipadala na — naghihintay ng tugon",
    UiTextKey.FriendsStatusRequestReceived to "Ang gumagamit na ito ay nagpadala ng kahilingan sa iyo",

    // Chat
    UiTextKey.ChatTitle to "Chat kay {username}",
    UiTextKey.ChatInputPlaceholder to "Mag-type ng mensahe...",
    UiTextKey.ChatSendButton to "Ipadala",
    UiTextKey.ChatEmpty to "Wala pang mensahe. Magsimula na ng usapan!",
    UiTextKey.ChatUnreadBadge to "{count} hindi pa nabasa",
    UiTextKey.ChatTranslateButton to "Isalin",
    UiTextKey.ChatTranslateDialogTitle to "Isalin ang chat",
    UiTextKey.ChatTranslateDialogMessage to "Isalin ang mga mensahe ng kaibigan sa wika mo? Awtomatikong matutukoy at maisasalin ang bawat mensahe",
    UiTextKey.ChatTranslateConfirm to "Isalin lahat",
    UiTextKey.ChatShowOriginal to "Ipakita ang orihinal",
    UiTextKey.ChatShowTranslation to "Ipakita ang salin",
    UiTextKey.ChatTranslatedLabel to "Naisalin",

    // Sharing
    UiTextKey.ShareInboxTitle to "Inbox ng ibinahagi",
    UiTextKey.ShareInboxEmpty to "Wala pang ibinahagi. Maaaring magbahagi ng salita at materyal ang mga kaibigan!",
    UiTextKey.ShareWordButton to "Ibahagi ang salita",
    UiTextKey.ShareMaterialButton to "Ibahagi ang materyal",
    UiTextKey.ShareSelectFriendTitle to "Pumili ng kaibigan",
    UiTextKey.ShareSelectFriendMessage to "Pumili ng kaibigan na pagbabahagian:",
    UiTextKey.ShareSuccess to "Matagumpay na naibahagi!",
    UiTextKey.ShareDismissButton to "I-dismiss",
    UiTextKey.ShareTypeWord to "Salita",
    UiTextKey.ShareTypeLearningSheet to "Materyal sa pag-aaral",
    UiTextKey.ShareReceivedFrom to "Mula kay: {username}",
    UiTextKey.ShareNewItemsTemplate to "{count} bagong item!",
    UiTextKey.ShareViewFullMaterial to "Pindutin ang \"Tingnan\" para makita ang buong materyal",
    UiTextKey.ShareDeleteItemTitle to "Burahin ang item",
    UiTextKey.ShareDeleteItemMessage to "Burahin ang ibinahaging item na ito? Hindi na maibabalik",
    UiTextKey.ShareDeleteButton to "Burahin",
    UiTextKey.ShareViewButton to "Tingnan",
    UiTextKey.ShareItemNotFound to "Hindi nahanap ang item",
    UiTextKey.ShareNoContent to "Walang nilalaman sa materyal",
    UiTextKey.ShareSaveToSelf to "I-save sa sariling inbox",
    UiTextKey.ShareSavedToSelf to "Na-save na sa inbox mo!",

    // My profile
    UiTextKey.MyProfileTitle to "Profile ko",
    UiTextKey.MyProfileUserId to "User ID",
    UiTextKey.MyProfileUsername to "Username",
    UiTextKey.MyProfileCopyUserId to "Kopyahin ang ID",
    UiTextKey.MyProfileCopyUsername to "Kopyahin ang username",
    UiTextKey.MyProfileShare to "Ibahagi ang profile",
    UiTextKey.MyProfileCopied to "Nakopya na!",
    UiTextKey.MyProfilePrimaryLanguage to "Pangunahing wika",
    UiTextKey.MyProfileLearningLanguages to "Mga wikang pinag-aaralan",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "Pahina ng mga kaibigan",
    UiTextKey.FriendsInfoMessage to "• Mag-pull down para i-refresh ang listahan, kahilingan, at status\n" +
            "• Pindutin ang card para magbukas ng chat\n" +
            "• Pulang tuldok (●) para sa hindi pa nababasang mensahe; ✓✓ para sa nabasa lahat\n" +
            "• 📥 para sa inbox ng ibinahagi; ✓✓ para i-clear ang badge\n" +
            "• 🚫 para mag-block — maaalis ang kaibigan at hindi na maaaring makipag-ugnayan\n" +
            "• Ang pag-block ay nagbubura rin ng kasaysayan ng chat\n" +
            "• Trash icon para sa delete mode\n" +
            "• Ang pag-alis ng kaibigan ay nagbubura ng lahat ng mensahe\n" +
            "• Search icon para maghanap sa pamamagitan ng pangalan o ID\n" +
            "• Naka-off ang notipikasyon bilang default — i-on sa Settings\n",
    UiTextKey.FriendsEmptyTitle to "Wala pang kaibigan",
    UiTextKey.FriendsEmptyMessage to "Pindutin ang \"Magdagdag ng kaibigan\" para maghanap sa pamamagitan ng pangalan o ID\n",
    UiTextKey.FriendsInfoGotItButton to "Naintindihan ko",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "Pahina ng pag-aaral",
    UiTextKey.LearningInfoMessage to "• Mag-pull para i-refresh ang listahan\n" +
            "• Bawat card ay nagpapakita ng wika at bilang\n" +
            "• \"Lumikha\" para sa materyal (libre ang unang beses)\n" +
            "• Muling lumikha kailangan ng 5 karagdagang talaan\n" +
            "• Button ng materyal para buksan ang nilikha\n" +
            "• Matapos lumikha ng materyal, maaari nang mag-pagsusulit",
    UiTextKey.LearningEmptyMessage to "Magsimulang magsalin para lumikha ng talaan\n" +
            "Ang materyal ay gawa mula sa kasaysayan\n" +
            "Pagkatapos magsalin, mag-pull para i-refresh",
    UiTextKey.LearningInfoGotItButton to "Naintindihan ko",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "Pahina ng bangko ng salita",
    UiTextKey.WordBankInfoMessage to "• Mag-pull para i-refresh ang listahan ng wika\n" +
            "• Pumili ng wika para tingnan o lumikha\n" +
            "• Bangko ng salita ay gawa mula sa kasaysayan\n" +
            "• Update kailangan ng 20 karagdagang talaan\n" +
            "• Magdagdag ng mga custom na salita nang manu-mano\n" +
            "• Ibahagi ang mga salita sa kaibigan",
    UiTextKey.WordBankInfoGotItButton to "Naintindihan ko",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "Inbox ng ibinahagi",
    UiTextKey.ShareInboxInfoMessage to "• Mag-pull para i-refresh ang inbox\n" +
            "• Ang mga ibinahagi ng kaibigan ay lalabas dito\n" +
            "• Tanggapin o i-dismiss ang mga salita\n" +
            "• \"Tingnan\" para sa materyal at pagsusulit\n" +
            "• Pulang tuldok (●) para sa bago/hindi pa nababasang item\n" +
            "• Kumpirmasyon bago i-dismiss ang ibinahaging salita",
    UiTextKey.ShareInboxInfoGotItButton to "Naintindihan ko",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "Visibility ng profile",
    UiTextKey.MyProfileVisibilityPublic to "Pampubliko",
    UiTextKey.MyProfileVisibilityPrivate to "Pribado",
    UiTextKey.MyProfileVisibilityDescription to "Pampubliko: Mahahanap at maidaragdag ng sinuman\nPribado: Hindi lalabas sa paghahanap",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "I-dismiss ang salita",
    UiTextKey.ShareDismissWordMessage to "I-dismiss ang ibinahaging salita? Hindi na maibabalik",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "I-dismiss",
    UiTextKey.AccessibilityWordBankExists to "May bangko na ng salita",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "PH.Feedback",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "Setting ng notipikasyon",
    UiTextKey.FriendsNotifSettingsTitle to "Setting ng notipikasyon",
    UiTextKey.FriendsNotifNewMessages to "Bagong mensahe sa chat",
    UiTextKey.FriendsNotifFriendRequests to "Mga natanggap na kahilingan",
    UiTextKey.FriendsNotifRequestAccepted to "Mga tinanggap na kahilingan",
    UiTextKey.FriendsNotifSharedInbox to "Bagong ibinahaging item",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "In-app badge (pulang tuldok)",
    UiTextKey.InAppBadgeMessages to "Badge ng hindi pa nababasang mensahe",
    UiTextKey.InAppBadgeFriendRequests to "Badge ng kahilingan ng kaibigan",
    UiTextKey.InAppBadgeSharedInbox to "Badge ng inbox na hindi pa nababasa",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "Kailangan pa ng {needed} na salin para lumikha ng materyal",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "Lumipat sa tuloy-tuloy na usapan →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "I-clear ang chat",
    UiTextKey.ChatClearConversationMessage to "Itago ang lahat ng mensahe? Mananatiling nakatago kapag binuksan ulit. Hindi apektado ang iba",
    UiTextKey.ChatClearConversationConfirm to "I-clear lahat",
    UiTextKey.ChatClearConversationSuccess to "Na-clear na ang chat",

    // Block user
    UiTextKey.BlockUserButton to "I-block",
    UiTextKey.BlockUserTitle to "I-block ang gumagamit na ito?",
    UiTextKey.BlockUserMessage to "I-block si {username}? Maaalis sa listahan at hindi na maaaring makipag-ugnayan",
    UiTextKey.BlockUserConfirm to "I-block",
    UiTextKey.BlockedUsersTitle to "Mga na-block na gumagamit",
    UiTextKey.BlockedUsersEmpty to "Walang na-block na gumagamit",
    UiTextKey.UnblockUserButton to "I-unblock",
    UiTextKey.UnblockUserTitle to "I-unblock?",
    UiTextKey.UnblockUserMessage to "I-unblock si {username}? Maaari na silang magpadala ng kahilingan ulit",
    UiTextKey.BlockedUsersManageButton to "Pamahalaan ang mga na-block",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "Tala ng kahilingan (opsyonal)",
    UiTextKey.FriendsRequestNotePlaceholder to "Magdagdag ng maikling tala...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "Handa na ang materyal! Pindutin para buksan",
    UiTextKey.GenerationBannerWordBank to "Handa na ang bangko ng salita! Pindutin para tingnan",
    UiTextKey.GenerationBannerQuiz to "Handa na ang pagsusulit! Pindutin para simulan",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "Tsino (Traditional)",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "Sistema ng kaibigan",
    UiTextKey.HelpFriendSystemBody to "• Maghanap ng kaibigan gamit ang pangalan o ID\n" +
            "• Magpadala, tumanggap, o tumanggi ng kahilingan\n" +
            "• Direktang chat na may pagsasalin\n" +
            "• Magbahagi ng salita at materyal sa pag-aaral\n" +
            "• Pamahalaan ang ibinahaging nilalaman sa inbox\n" +
            "• Pulang tuldok (●) para sa bagong/hindi pa nababasang nilalaman\n" +
            "• Mag-pull down para i-refresh",
    UiTextKey.HelpProfileVisibilityTitle to "Visibility ng profile",
    UiTextKey.HelpProfileVisibilityBody to "• Itakda ang profile bilang pampubliko o pribado sa Settings\n" +
            "• Pampubliko: Mahahanap ng sinuman\n" +
            "• Pribado: Hindi lalabas sa paghahanap\n" +
            "• Gamitin ang pribado: ibahagi ang ID para madagdag",
    UiTextKey.HelpColorPalettesTitle to "Mga tema at barya",
    UiTextKey.HelpColorPalettesBody to "• 1 libreng tema: Sky Blue (default)\n" +
            "• 10 tema na naa-unlock sa 10 barya bawat isa\n" +
            "• Kumita ng barya mula sa pagsusulit\n" +
            "• Gamitin ang barya para sa tema at pagpapalawak ng kasaysayan\n" +
            "• Awtomatikong tema: maliwanag 6-18, madilim 18-6",
    UiTextKey.HelpPrivacyTitle to "Privacy at data",
    UiTextKey.HelpPrivacyBody to "• Ginagamit lang ang boses para sa pagkilala, hindi permanenteng naka-store\n" +
            "• Naka-process ang OCR sa device (ligtas)\n" +
            "• Maaaring burahin ang account at data kahit kailan\n" +
            "• Pribadong mode: hindi lalabas sa paghahanap\n" +
            "• Lahat ng data ay ligtas na naka-sync sa Firebase",
    UiTextKey.HelpAppVersionTitle to "Bersyon ng app",
    UiTextKey.HelpAppVersionNotes to "• Limitasyon ng kasaysayan: 30 hanggang 60 talaan (palawakin gamit ang barya)\n" +
            "• Natatanging username — palitan ang pangalan para mapalaya ang luma\n" +
            "• Awtomatikong log-out kapag may security update\n" +
            "• Lahat ng salin ay sa pamamagitan ng Azure AI",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "Agarang Pagsasalin",
    UiTextKey.OnboardingPage1Desc to "Mabilisang salin para sa maikling pangungusap. Tuloy-tuloy na usapan para sa dalawang-daang pag-uusap",
    UiTextKey.OnboardingPage2Title to "Mag-aral ng bokabularyo",
    UiTextKey.OnboardingPage2Desc to "Lumikha ng mga listahan ng salita at pagsusulit mula sa kasaysayan",
    UiTextKey.OnboardingPage3Title to "Makipag-ugnayan sa kaibigan",
    UiTextKey.OnboardingPage3Desc to "Mag-chat, magbahagi ng salita, at mag-aral nang magkasama",
    UiTextKey.OnboardingSkipButton to "Laktawan",
    UiTextKey.OnboardingNextButton to "Susunod",
    UiTextKey.OnboardingGetStartedButton to "Simulan na",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 Maligayang pagbabalik, {name}!",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "User:",
    UiTextKey.ChatUserIdLabel to "User ID:",
    UiTextKey.ChatLearningLabel to "Nag-aaral ng:",
    UiTextKey.ChatBlockedMessage to "Hindi makapagpadala ng mensahe sa gumagamit na ito",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "Maghanap",
    UiTextKey.CustomWordsEmptyState to "Wala pang custom na salita",
    UiTextKey.CustomWordsEmptyHint to "Pindutin ang + para magdagdag ng salita",
    UiTextKey.CustomWordsNoSearchResults to "Walang tumutugmang salita",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} na talaan",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID: {id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "Email: {email}",
    UiTextKey.ProfileUsernameHintFull to "Username para sa mga kaibigan (3–20 karakter, letters/numbers/_)",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "Walang pagpipilian ng boses para sa wikang ito",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "Na-update ang app. Mag-log in ulit",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "Naabot na ang limitasyon ng paborito",
    UiTextKey.FavoritesLimitMessage to "Hanggang 20 paborito lang. Burahin ang iba para makadagdag",
    UiTextKey.FavoritesLimitGotIt to "Naintindihan ko",
    UiTextKey.FavoritesInfoTitle to "Impormasyon ng paborito",
    UiTextKey.FavoritesInfoMessage to "Hanggang 20 paborito (talaan at session). Limitado para sa database load. Burahin para makadagdag ng bago",
    UiTextKey.FavoritesInfoGotIt to "Naintindihan ko",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "Hindi maaaring baguhin",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "Maaaring baguhin ang pangunahing wika tuwing 30 araw. Natitira pang {days} araw",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "Maaaring baguhin ang pangunahing wika tuwing 30 araw. Natitira pang {hours} oras",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "Kumpirmahin ang pagpapalit ng wika",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "Ang pagpapalit ng pangunahing wika ay hindi na mababago sa loob ng 30 araw. Magpatuloy?",

    // Bottom navigation
    UiTextKey.NavHome to "Home",
    UiTextKey.NavTranslate to "Isalin",
    UiTextKey.NavLearn to "Mag-aral",
    UiTextKey.NavFriends to "Mga Kaibigan",
    UiTextKey.NavSettings to "Settings",

    // Permissions
    UiTextKey.CameraPermissionTitle to "Kailangan ng pahintulot sa camera",
    UiTextKey.CameraPermissionMessage to "Payagan ang camera para sa pagkilala ng teksto",
    UiTextKey.CameraPermissionGrant to "Payagan",
    UiTextKey.MicPermissionMessage to "Kailangan ng pahintulot sa mikropono para sa pagkilala ng boses",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "Burahin ang {count} napiling item? Hindi na maibabalik",
    UiTextKey.WordBankDeleteConfirm to "Burahin ang \"{word}\"?",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "Tanggapin lahat",
    UiTextKey.FriendsRejectAllButton to "Tanggihan lahat",
    UiTextKey.ChatBlockedCannotSend to "Hindi makapagpadala ng mensahe",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "I-unlock ang {name}?",
    UiTextKey.ShopUnlockCost to "Halaga: {cost} barya",
    UiTextKey.ShopYourCoins to "Mga barya ko: {coins}",
    UiTextKey.ShopUnlockButton to "I-unlock",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "Pangunahing wika",
    UiTextKey.HelpPrimaryLanguageBody to "• Ginagamit ang pangunahing wika para sa paliwanag sa pag-aaral\n" +
            "• Maaaring baguhin tuwing 30 araw para sa pagkakapare-pareho\n" +
            "• Baguhin sa Settings\n" +
            "• Naka-apply ang setting sa lahat ng pahina",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 Tip: Para sa mas magandang pagkilala, itakda ang \"Source Language\" sa wika ng teksto na isi-scan",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "Hindi maaaring baguhin",
    UiTextKey.SettingsUsernameCooldownMessage to "Maaaring baguhin ang username tuwing 30 araw. Natitira pang {days} araw",
    UiTextKey.SettingsUsernameCooldownMessageHours to "Maaaring baguhin ang username tuwing 30 araw. Natitira pang {hours} oras",
    UiTextKey.SettingsUsernameConfirmTitle to "Kumpirmahin ang pagpapalit ng username",
    UiTextKey.SettingsUsernameConfirmMessage to "Ang pagpapalit ng username ay hindi na mababago sa loob ng 30 araw. Magpatuloy?",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "Ang password ay pinamamahalaan ng Google",
    UiTextKey.SpeechListeningLabel to "Nakikinig… magsalita na",
    UiTextKey.QuizLeaveTitle to "Umalis sa quiz?",
    UiTextKey.QuizLeaveMessage to "Mawawala ang iyong mga sagot.",
    UiTextKey.QuizLeaveConfirm to "Umalis",
    UiTextKey.QuizLeaveStay to "Manatili",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "Idagdag sa mga paborito",
    UiTextKey.A11yRemoveFavorite to "Alisin sa mga paborito",
    UiTextKey.A11yViewFriendProfile to "Tingnan ang profile ng kaibigan",
    UiTextKey.A11yRefreshAutoDetect to "I-refresh ang auto-detect",
    UiTextKey.A11yInstructions to "Mga tagubilin",
    UiTextKey.A11yClearText to "I-clear ang text",
    UiTextKey.A11yAddCustomWords to "Magdagdag ng sariling salita",
    UiTextKey.A11ySpeakOriginal to "Bigkasin ang orihinal",
    UiTextKey.A11ySpeakTranslation to "Bigkasin ang salin",
    UiTextKey.A11ySpeakExample to "Bigkasin ang halimbawa",
    UiTextKey.A11yCoinRules to "Mga patakaran sa coin",
    UiTextKey.StatusWaiting to "Naghihintay…",
    UiTextKey.ErrorNotLoggedIn to "Hindi naka-log in",
    UiTextKey.HistoryErrorDeleteFailed to "Hindi nabura. Pakisubukang muli.",
    UiTextKey.HistoryErrorRenameFailed to "Hindi napalitan ang pangalan. Pakisubukang muli.",
    UiTextKey.HistoryErrorDeleteSessionFailed to "Hindi mabura ang session. Pakisubukang muli.",
    UiTextKey.HistoryErrorLoadMoreFailed to "Hindi ma-load ang iba pang record.",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "Hindi maalis sa mga paborito.",
    UiTextKey.HistoryErrorAddFavoriteFailed to "Hindi maidagdag sa mga paborito.",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "Hindi ma-save ang session sa mga paborito.",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "Hindi maalis ang session sa mga paborito.",
    UiTextKey.TtsSpeaking to "Binibigkas…",
    UiTextKey.TtsSpeakingTranslation to "Binibigkas ang salin…",
    UiTextKey.TtsSpoken to "✓ Nabigkas na",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "Error sa pagkilala: {detail}",
    UiTextKey.SpeechStatusAutoDetecting to "Awtomatikong tinutukoy ang wika…",
    UiTextKey.SpeechStatusDetected to "Natukoy: {language}",
    UiTextKey.SpeechStatusDetectedConfidence to "Natukoy: {language} ({confidence}% kumpiyansa)",
    UiTextKey.SpeechStatusEnterText to "Mag-type o magsalita ng text na isasalin.",
    UiTextKey.SpeechStatusLoginRequired to "Kailangang mag-log in para magamit ang pagsasalin.",
    UiTextKey.SpeechStatusDetectFailed to "Hindi natukoy ang source na wika. Pumili nang mano-mano.",
    UiTextKey.SpeechStatusTranslationError to "Error sa pagsasalin: {detail}",
    UiTextKey.SpeechStatusScanningImage to "Ini-scan ang text sa larawan…",
    UiTextKey.SpeechStatusTextExtracted to "Matagumpay na nakuha ang text",
    UiTextKey.SpeechStatusOcrError to "Error sa pag-scan ng larawan: {detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "Mag-type o magsalita muna ng text.",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "Hindi natukoy ang source na wika para sa pagbigkas. Pumili ng source na wika.",
    UiTextKey.SpeechStatusRefreshed to "Na-refresh. Tatakbo muli ang auto-detect sa susunod na pagsasalin o pagbigkas.",
    UiTextKey.ContinuousStatusLoginRequired to "Mag-log in para magamit ang tuloy-tuloy na pagsasalin.",
    UiTextKey.ContinuousStatusPreparingMic to "Inihahanda ang mikropono…",
    UiTextKey.ContinuousStatusTranslationError to "Error sa tuloy-tuloy na pagsasalin: {detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} Itinigil ang tuloy-tuloy na mode para maiwasan ang paulit-ulit na pagkabigo.",
    UiTextKey.ContinuousStatusRecognitionError to "Error sa tuloy-tuloy na pagkilala: {detail}",
    UiTextKey.ContinuousStatusStartError to "Hindi masimulan ang tuloy-tuloy na mode: {detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "May nangyaring mali. Pakisubukang muli.",
    UiTextKey.ErrNoInternet to "Walang koneksyon sa internet. Pakisuri ang iyong network at subukang muli.",
    UiTextKey.ErrPermissionDenied to "Wala kang pahintulot na gawin ang aksyong ito.",
    UiTextKey.ErrSessionExpired to "Nag-expire na ang iyong session. Mag-sign in muli.",
    UiTextKey.ErrItemNotFound to "Hindi nahanap ang hinihinging item. Maaaring nabura na ito.",
    UiTextKey.ErrAccessDenied to "Tinanggihan ang access.",
    UiTextKey.ErrAlreadyFriends to "Magkaibigan na kayo ng user na ito.",
    UiTextKey.ErrUserMaybeBlocked to "Hindi makumpleto ang aksyong ito. Maaaring naka-block ang user.",
    UiTextKey.ErrRequestGone to "Wala na ang friend request na ito.",
    UiTextKey.ErrRequestHandled to "Naasikaso na ng iba ang request na ito.",
    UiTextKey.ErrNotAuthorized to "Hindi ka awtorisadong gawin ang aksyong ito.",
    UiTextKey.ErrTooManyRequests to "Masyadong maraming request. Maghintay sandali at subukang muli.",
    UiTextKey.ErrInvalidInput to "Hindi wastong input. Pakisuri at subukang muli.",
    UiTextKey.ErrCannotCompleteNow to "Hindi makumpleto ang operasyon sa ngayon.",
    UiTextKey.ErrTimedOut to "Nag-time out ang operasyon. Pakisubukang muli.",
    UiTextKey.FriendsMsgRemoved to "Matagumpay na naalis ang kaibigan.",
    UiTextKey.FriendsMsgRemoveFailed to "Hindi maalis ang kaibigan. Pakisuri ang iyong koneksyon at subukang muli.",
    UiTextKey.FriendsMsgRemovedMany to "Naalis ang (mga) kaibigan.",
    UiTextKey.FriendsMsgNeedUsername to
        "Magtakda muna ng username sa iyong profile bago pamahalaan ang mga friend request.",
    UiTextKey.FriendsMsgMaxPending to
        "Naabot mo na ang maximum na {limit} nakabinbing friend request. Hintaying matanggap ang ilan o " +
            "kanselahin ang ilan bago magpadala ng higit pa.",
    UiTextKey.FriendsMsgRateLimit to
        "Lumampas sa limitasyon. Hanggang {limit} friend request lang ang maipapadala bawat oras. Subukang muli " +
            "pagkalipas ng mga {minutes} minuto.",
    UiTextKey.FriendsMsgNoteTooLong to "Hindi dapat lumampas sa {max} character ang tala",
    UiTextKey.FriendsMsgRequestSent to "Naipadala ang friend request! Aabisuhan sila.",
    UiTextKey.FriendsMsgAlreadyFriends to "Magkaibigan na kayo ng user na ito.",
    UiTextKey.FriendsMsgRequestPending to "May nakabinbin ka nang request sa user na ito. Hintayin ang kanilang sagot.",
    UiTextKey.FriendsMsgProfileMissing to
        "Hindi mahanap ang profile ng user. Maaaring binura na nila ang kanilang account.",
    UiTextKey.FriendsMsgYouBlocked to "Na-block mo ang user na ito. I-unblock muna sila.",
    UiTextKey.FriendsMsgUnableToSend to "Hindi maipadala ang friend request.",
    UiTextKey.FriendsMsgSendFailed to "Nabigong ipadala ang friend request. Pakisubukang muli.",
    UiTextKey.FriendsMsgAccepted to "Tinanggap ang friend request! Magkaibigan na kayo.",
    UiTextKey.FriendsMsgAcceptGone to "Wala na ang request na ito — maaaring nakansela na ito.",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "Hindi ka awtorisadong tanggapin ang request na ito.",
    UiTextKey.FriendsMsgAcceptFailed to "Nabigong tanggapin ang request. Pakisubukang muli.",
    UiTextKey.FriendsMsgDeclined to "Tinanggihan ang request.",
    UiTextKey.FriendsMsgDeclineGone to "Wala na ang request na ito.",
    UiTextKey.FriendsMsgDeclineFailed to "Nabigong tanggihan ang request. Pakisubukang muli.",
    UiTextKey.FriendsMsgCancelled to "Nakansela ang friend request.",
    UiTextKey.FriendsMsgCancelGone to "Wala na ang request na ito — maaaring natanggap o natanggihan na ito.",
    UiTextKey.FriendsMsgCancelFailed to "Nabigong kanselahin ang request. Pakisubukang muli.",
    UiTextKey.FriendsMsgBatchAcceptAll to "Natanggap ang lahat ng {count} friend request!",
    UiTextKey.FriendsMsgBatchAcceptFailed to "Nabigong tanggapin ang mga request. Pakisubukang muli.",
    UiTextKey.FriendsMsgBatchAcceptMixed to
        "{success} ang natanggap, {failed} ang nabigo. Subukang muli ang mga nabigo.",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to
        "Kinansela ang maramihang pagtanggap pagkatapos ng {processed}/{total} request.",
    UiTextKey.FriendsMsgBatchAcceptStopped to "Kinansela ang maramihang pagtanggap.",
    UiTextKey.FriendsMsgBatchDeclined to "Tinanggihan ang {count} request.",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to
        "Kinansela ang maramihang pagtanggi pagkatapos ng {processed}/{total} request.",
    UiTextKey.FriendsMsgBatchDeclineStopped to "Kinansela ang maramihang pagtanggi.",
    UiTextKey.FriendsMsgBlockedRemoved to "Na-block ang user at inalis sa mga kaibigan.",
    UiTextKey.FriendsMsgBlockFailed to "Nabigong i-block ang user. Pakisubukang muli.",
    UiTextKey.FriendsMsgBlocked to "Na-block ang user.",
    UiTextKey.FriendsMsgUnblocked to "Na-unblock ang user.",
    UiTextKey.FriendsMsgUnblockFailed to "Nabigong i-unblock ang user. Pakisubukang muli.",
    UiTextKey.ChatMsgLoadFailed to "Nabigong i-load ang mga mensahe. Pakisubukang muli.",
    UiTextKey.ChatMsgTooLong to "Hindi dapat lumampas sa {max} character ang mensahe",
    UiTextKey.ChatMsgTooFast to "Masyadong mabilis ang pagpapadala mo ng mensahe. Maghintay sandali.",
    UiTextKey.ChatMsgSendFailed to "Nabigong ipadala ang mensahe",
    UiTextKey.ChatMsgTranslateFailed to "Nabigo ang pagsasalin. Pakisubukang muli.",
    UiTextKey.MyProfileMsgLoadFailed to "Nabigong i-load ang profile. Pakisubukang muli.",
    UiTextKey.MyProfileMsgNeedUsername to "Magtakda muna ng username bago gawing pampubliko ang iyong profile.",
    UiTextKey.MyProfileMsgPublic to "Ginawang Pampubliko ang profile",
    UiTextKey.MyProfileMsgPrivate to "Ginawang Pribado ang profile",
    UiTextKey.MyProfileMsgVisibilityFailed to "Nabigong i-update ang visibility. Pakisubukang muli.",
    UiTextKey.SharedMsgAdded to "Naidagdag sa iyong koleksyon",
    UiTextKey.SharedMsgDeleted to "Nabura ang item",
    UiTextKey.SharedMsgDismissed to "Na-dismiss ang item",
    UiTextKey.SharedMsgAcceptFailed to "Nabigong tanggapin ang item",
    UiTextKey.SharedMsgDeleteFailed to "Nabigong burahin ang item",
    UiTextKey.SharedMsgDismissFailed to "Nabigong i-dismiss ang item",
    UiTextKey.SharedMsgNoItemId to "Walang item ID",
    UiTextKey.SharedMsgLoadFailed to "Nabigong i-load ang ibinahaging materyal. Pakisubukang muli.",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "Hindi puwedeng walang laman ang mensahe",
    UiTextKey.FeedbackMsgTooShort to "Dapat hindi bababa sa {min} na character ang feedback",
    UiTextKey.FeedbackMsgTooLong to "Hindi dapat lumampas sa {max} na character ang feedback",
    UiTextKey.FeedbackMsgRateLimited to
        "Masyado kang maraming naipadalang feedback kamakailan. Pakisubukang muli mamaya.",
    UiTextKey.FeedbackMsgSubmitFailed to "Hindi naipadala ang feedback. Pakisuri ang iyong koneksyon sa internet.",
    UiTextKey.ShopMsgLoadFailed to "Hindi na-load ang data ng shop",
    UiTextKey.ShopMsgPurchaseFailed to "Nabigo ang pagbili",
    UiTextKey.ShopMsgHistoryExpanded to "Napalawak ang limitasyon ng history sa {limit} na record!",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "Naka-unlock na ang palette",
    UiTextKey.ShopMsgUnlockFailed to "Hindi na-unlock ang palette",
    UiTextKey.ShopMsgPaletteUnlocked to "Na-unlock ang palette!",
    UiTextKey.ShopMsgPaletteSelectFailed to "Hindi napalitan ang color palette. Pakisubukang muli.",
    UiTextKey.ProfileMsgLoadFailed to "Hindi na-load ang profile",
    UiTextKey.ProfileMsgUsernameTooShort to "Dapat hindi bababa sa {min} na character ang username",
    UiTextKey.ProfileMsgUsernameTooLong to "Hindi dapat lumampas sa {max} na character ang username",
    UiTextKey.ProfileMsgUsernameInvalidChars to "Mga titik, numero, at underscore lang ang puwede sa username",
    UiTextKey.ProfileMsgVerifyFailed to "Hindi ma-verify ang status ng account. Pakisubukang muli.",
    UiTextKey.ProfileMsgUsernameTaken to "May gumagamit na ng username na ito",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to
        "Na-update ang username. Maaaring matagalan nang kaunti bago ma-refresh ang listahan ng iyong mga kaibigan.",
    UiTextKey.ProfileMsgUsernameUpdated to "Matagumpay na na-update ang username",
    UiTextKey.ProfileMsgUpdateFailed to "Hindi na-update ang profile",
    UiTextKey.ProfileMsgSetUsernameFailed to "Hindi naitakda ang username",
    UiTextKey.ProfileMsgDeleteFailed to "Hindi na-delete ang account",
    UiTextKey.ProfileMsgInvalidPassword to "Mali ang password. Pakisubukang muli.",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Nabigo ang muling pag-authenticate sa Google. Pakisubukang muli.",
    UiTextKey.ProfileMsgGoogleNoToken to "Nabigo ang pag-sign in sa Google: walang ID token.",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Nabigo ang pag-sign in sa Google. Pakisubukang muli.",
    UiTextKey.ProfileGoogleReauthHint to "Mag-authenticate muli gamit ang iyong Google account para kumpirmahin.",
    UiTextKey.ProfileContinueWithGoogle to "Magpatuloy gamit ang Google",
    UiTextKey.SettingsMsgLanguageSaveFailed to "Hindi na-save ang setting ng wika. Pakisubukang muli.",
    UiTextKey.SettingsMsgFontSaveFailed to "Hindi na-save ang laki ng font. Pakisubukang muli.",
    UiTextKey.SettingsMsgThemeSaveFailed to "Hindi na-save ang setting ng tema. Pakisubukang muli.",
    UiTextKey.SettingsMsgAutoThemeFailed to "Hindi na-off ang awtomatikong tema. Pakisubukang muli.",
    UiTextKey.SettingsMsgVoiceSaveFailed to "Hindi na-save ang setting ng boses. Pakisubukang muli.",
    UiTextKey.SettingsMsgNotificationSaveFailed to "Hindi na-save ang setting ng notification. Pakisubukang muli.",
    UiTextKey.AuthMsgEmailEmpty to "Hindi puwedeng walang laman ang email",
    UiTextKey.AuthMsgEmailInvalid to "Hindi wastong format ng email",
    UiTextKey.AuthMsgTooManyLogins to "Masyadong maraming pagsubok na mag-login. Pakisubukang muli mamaya.",
    UiTextKey.AuthMsgTooManyResets to "Masyadong maraming pagsubok na i-reset ang password. Pakisubukang muli mamaya.",
    UiTextKey.AuthMsgGoogleEmptyToken to "Nabigo ang pag-sign in sa Google: walang laman ang ID token.",
    UiTextKey.AuthMsgGoogleNoToken to "Nabigo ang pag-sign in sa Google: walang natanggap na ID token.",
    UiTextKey.AuthMsgGoogleFailedCode to "Nabigo ang pag-sign in sa Google (code {code}).",
    UiTextKey.AuthMsgGoogleNotConfigured to "Hindi naka-configure ang pag-sign in sa Google sa build na ito.",
    UiTextKey.ErrUnknown to "May hindi kilalang error na nangyari.",
    UiTextKey.ErrNetworkFailed to "Nabigo ang koneksyon sa network. Pakisuri ang iyong koneksyon sa internet.",
    UiTextKey.ErrOperationTimedOut to "Nag-time out ang operasyon. Pakisubukang muli.",
    UiTextKey.ErrCancelled to "Kinansela ang operasyon.",
    UiTextKey.ErrUnexpected to "May hindi inaasahang error na nangyari. Pakisubukang muli.",
    UiTextKey.ErrAuthInvalidEmail to "Mali ang format ng email address.",
    UiTextKey.ErrAuthWrongPassword to "Mali ang password.",
    UiTextKey.ErrAuthUserNotFound to "Walang account na may ganitong email.",
    UiTextKey.ErrAuthUserDisabled to "Na-disable ang account na ito.",
    UiTextKey.ErrAuthTooManyRequests to "Masyadong maraming request. Pakisubukang muli mamaya.",
    UiTextKey.ErrAuthEmailInUse to "May ibang account na gumagamit na ng email address na ito.",
    UiTextKey.ErrAuthFailed to "Nabigo ang authentication. Pakisubukang muli.",
    UiTextKey.ErrDbPermission to "Wala kang pahintulot na i-access ang data na ito.",
    UiTextKey.ErrDbUnavailable to "Hindi available ang serbisyo ngayon. Pakisubukang muli mamaya.",
    UiTextKey.ErrDbGeneric to "Error sa database. Pakisubukang muli.",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "Hindi na-load ang mga learning sheet.",
    UiTextKey.LearningMsgSheetLoadFailed to "Hindi na-load ang learning sheet.",
    UiTextKey.LearningMsgSheetGenerateCancelled to "Kinansela ang paggawa ng learning sheet.",
    UiTextKey.LearningMsgSheetGenerateFailed to "Hindi nagawa ang learning sheet. Pakisubukang muli.",
    UiTextKey.LearningMsgQuizParseIncomplete to
        "{parsed} lang sa {total} na tanong ang nasa quiz. Pakigawa itong muli.",
    UiTextKey.LearningMsgQuizGenerateCancelled to "Kinansela ang paggawa ng quiz.",
    UiTextKey.LearningMsgQuizGenerateFailed to "Hindi nagawa ang quiz. Pakisubukang muli.",
    UiTextKey.LearningMsgShareNotReady to
        "Hindi pa handa ang nilalaman ng sheet. Pakihintay na matapos itong mag-load.",
    UiTextKey.QuizMsgNotGenerated to "Wala pang nagawang quiz.",
    UiTextKey.QuizMsgCorrupted to "Sira ang naka-save na quiz. Pakigawa itong muli.",
    UiTextKey.QuizMsgLoadFailed to "Hindi na-load ang quiz.",
    UiTextKey.QuizMsgSubmitFailed to "Hindi naipasa ang quiz. Pakisubukang muli.",
    UiTextKey.ShareMsgFailed to "Hindi naibahagi. Pakisubukang muli.",
    UiTextKey.WordBankMsgLoadFailed to "Hindi na-load ang word bank.",
    UiTextKey.WordBankMsgDeleteFailed to "Hindi nabura ang salita. Pakisubukang muli.",
    UiTextKey.WordBankMsgNeedMoreRecords to "Kailangan pa ng {count} na record para ma-refresh ang word bank",
    UiTextKey.WordBankMsgNoHistory to "Walang history ng pagsasalin para sa wikang ito",
    UiTextKey.WordBankMsgGenerateFailed to "Hindi nagawa ang word bank. Pakisubukang muli.",
    UiTextKey.WordBankMsgShareIncomplete to "Kulang ang datos ng salita. Mag-refresh at subukang muli.",
    UiTextKey.CustomWordsMsgOriginalRequired to "Kailangan ang orihinal na salita",
    UiTextKey.CustomWordsMsgOriginalTooLong to "Hindi dapat lumampas sa {max} na character ang orihinal na salita",
    UiTextKey.CustomWordsMsgTranslatedRequired to "Kailangan ang isinaling salita",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "Hindi dapat lumampas sa {max} na character ang isinaling salita",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "Hindi dapat lumampas sa {max} na character ang bigkas",
    UiTextKey.CustomWordsMsgExampleTooLong to "Hindi dapat lumampas sa {max} na character ang halimbawa",
    UiTextKey.CustomWordsMsgDuplicate to "Nasa custom word bank mo na ang salitang ito",
    UiTextKey.CustomWordsMsgAddFailed to "Hindi naidagdag ang salita",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "Hindi wastong kahilingan sa pag-update ng wika",
    UiTextKey.CustomWordsMsgTranslateFailed to "Nabigo ang pagsasalin: {detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "Hindi na-update ang wika ng salita",
    UiTextKey.CustomWordsMsgLoadFailed to "Hindi na-load ang mga custom na salita",
    UiTextKey.FavoritesMsgLoadFailed to "Hindi na-load ang mga paborito",
    UiTextKey.FavoritesMsgLoadMoreFailed to "Hindi na-load ang iba pang paborito",
    UiTextKey.FavoritesMsgRefreshFailed to "Hindi na-refresh ang mga paborito",
    UiTextKey.FavoritesMsgRemoveFailed to "Hindi naalis ang paborito",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "Hindi nabura ang mga napiling item",
    UiTextKey.FavoritesLoadMore to "Mag-load Pa",
    UiTextKey.A11yConfirmDelete to "Kumpirmahin ang pagbura",
    UiTextKey.A11yDeleteMode to "Delete mode",
    UiTextKey.A11yExpand to "Palawakin",
    UiTextKey.A11yCollapse to "Itiklop",
    UiTextKey.EmptyNoHistoryTitle to "Wala Pang History",
    UiTextKey.EmptyNoFavoritesTitle to "Walang Paborito",
    UiTextKey.EmptyNoLearningTitle to "Walang Learning Material",
    UiTextKey.EmptySharedItemsMessage to "Wala pang item na ibinahagi sa iyo",
    UiTextKey.SharedMaterialLoadingContent to "Nilo-load ang nilalaman...",
    UiTextKey.HelpVersionTemplate to "Bersyon: {version}",
    UiTextKey.NavSignInToUse to "Mag-log in para magamit ang {feature}.",
    UiTextKey.NavSignInAction to "Mag-log in",
    UiTextKey.NavTabLocked to "Naka-lock",
    UiTextKey.HomeRecentTitle to "Mga kamakailang salin",
    UiTextKey.HomeRecentEmpty to "Dito lalabas ang iyong pinakabagong mga salin.",
    UiTextKey.HomeSeeAll to "Tingnan lahat",
    UiTextKey.HomeQuickActionsTitle to "Magsimulang magsalin",
    UiTextKey.HomeGuestTitle to "Mag-log in para sa higit pa",
    UiTextKey.TranslateSwapLanguages to "Pagpalitin ang mga wika",
    UiTextKey.TranslateShare to "Ibahagi",
    UiTextKey.TranslateSaveFavorite to "I-save sa mga paborito",
    UiTextKey.TranslateAddToWords to "Idagdag sa aking mga salita",
    UiTextKey.TranslateCopied to "Nakopya",
    UiTextKey.TranslateSavedFavorite to "Na-save sa mga paborito",
    UiTextKey.TranslateAlreadyFavorite to "Nasa mga paborito mo na",
    UiTextKey.TranslateAddedToWords to "Naidagdag sa aking mga salita",
    UiTextKey.TranslateFavoritesFull to "Puno na ang mga paborito. Mag-alis ng isa para makapag-save ng bago.",
    UiTextKey.TranslateAutoTranslate to "Isalin pagkatapos magsalita",
    UiTextKey.FavoritesAddNote to "Magdagdag ng tala",
    UiTextKey.FavoritesEditNote to "I-edit ang tala",
    UiTextKey.FavoritesNoteLabel to "Tala",
    UiTextKey.FavoritesNoteSaved to "Na-save ang tala",
    UiTextKey.FavoritesNoteSaveFailed to "Hindi ma-save ang tala. Pakisubukang muli.",
    UiTextKey.FavoritesFilterAll to "Lahat",
    UiTextKey.QuizFeedbackCorrect to "Tama!",
    UiTextKey.QuizFeedbackWrong to "Hindi pa tama",
    UiTextKey.QuizStateCorrectAnswer to "Tamang sagot",
    UiTextKey.QuizStateWrongAnswer to "Maling sagot",
    UiTextKey.QuizUnansweredTitle to "May mga tanong na walang sagot",
    UiTextKey.QuizUnansweredMessage to "{count} tanong ang walang sagot. Ituturing itong mali.",
    UiTextKey.QuizSubmitAnyway to "Ipasa pa rin",
    UiTextKey.QuizGoToUnanswered to "Sagutin",
    UiTextKey.QuizResultExcellent to "Napakahusay!",
    UiTextKey.QuizResultGood to "Magaling!",
    UiTextKey.QuizResultKeepPractising to "Patuloy na magsanay!",
    UiTextKey.QuizPracticeWrong to "Sanayin ang maling sagot",
    UiTextKey.QuizPracticeNoCoins to "Practice round: walang ibibigay na coin.",
    UiTextKey.LearningSheetStartQuiz to "Simulan ang quiz",
    UiTextKey.LearningCardCountTemplate to "{count} pagsasalin",
    UiTextKey.LearningCardWaitOther to "May ibang sheet na ginagawa. Pakihintay.",
    UiTextKey.LearningCardReadyFirst to "Handa nang gawin ang una mong sheet.",
    UiTextKey.LearningCardReadyRegen to "Sapat na ang bagong pagsasalin para sa bagong sheet.",
    UiTextKey.LearningCardOpenSheet to "Buksan ang sheet",
    UiTextKey.ReviewTitle to "Repaso",
    UiTextKey.ReviewShowAnswer to "Ipakita ang sagot",
    UiTextKey.ReviewGradeAgain to "Ulitin",
    UiTextKey.ReviewGradeHard to "Mahirap",
    UiTextKey.ReviewGradeGood to "Mabuti",
    UiTextKey.ReviewGradeEasy to "Madali",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} araw",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "Bago",
    UiTextKey.ReviewTapToFlip to "I-tap ang card para makita ang sagot",
    UiTextKey.ReviewListen to "Pakinggan",
    UiTextKey.ReviewEmptyTitle to "Wala pang salitang ire-repaso",
    UiTextKey.ReviewEmptyMessage to "Gumawa muna ng bangko ng salita o magdagdag ng sarili mong salita.",
    UiTextKey.ReviewOpenWordBank to "Buksan ang bangko ng salita",
    UiTextKey.ReviewCaughtUpTitle to "Tapos na lahat!",
    UiTextKey.ReviewCaughtUpTomorrow to "Bumalik bukas para sa susunod na repaso.",
    UiTextKey.ReviewCaughtUpTemplate to "Ang susunod na repaso ay sa loob ng {days} araw.",
    UiTextKey.ReviewFinishedTitle to "Tapos na ang session",
    UiTextKey.ReviewFinishedTemplate to "Mga card na na-repaso: {count}",
    UiTextKey.ReviewLoadError to "Hindi ma-load ang mga salita mo. Suriin ang koneksyon at subukang muli.",
    UiTextKey.ReviewDoneButton to "Tapos",
    UiTextKey.LearningCardReview to "Mag-repaso ng salita",
    UiTextKey.ReviewAnswerLabel to "Kahulugan",
    UiTextKey.ReviewGradePrompt to "Gaano mo ito natandaan?",
    UiTextKey.StatsTitle to "Iyong progreso",
    UiTextKey.StatsCurrentStreak to "Kasalukuyang sunod-sunod",
    UiTextKey.StatsBestStreak to "Pinakamahabang sunod-sunod",
    UiTextKey.StatsToday to "Ngayon",
    UiTextKey.StatsDaysUnit to "araw",
    UiTextKey.StatsDailyGoalTitle to "Pang-araw-araw na layunin",
    UiTextKey.StatsDailyGoalHint to "Bawat salin, review card at sagot sa quiz ay bilang na 1.",
    UiTextKey.StatsWeekTitle to "Huling 7 araw",
    UiTextKey.StatsWeekSummaryTemplate to "{count} gawain sa huling 7 araw",
    UiTextKey.StatsCalendarTitle to "Huling 12 linggo",
    UiTextKey.StatsCalendarSummaryTemplate to "Aktibo sa {count} sa huling 84 na araw",
    UiTextKey.StatsCalendarLess to "Kaunti",
    UiTextKey.StatsCalendarMore to "Marami",
    UiTextKey.StatsQuizTitle to "Mga marka sa quiz",
    UiTextKey.StatsQuizEmpty to "Tapusin ang isang quiz para makita rito ang iyong mga marka.",
    UiTextKey.StatsQuizSummaryTemplate to "Pinakabagong marka {latest}%, average {average}%",
    UiTextKey.StatsLanguagesTitle to "Mga salin ayon sa wika",
    UiTextKey.StatsLanguagesEmpty to "Wala pang salin.",
    UiTextKey.HomeTodayTitle to "Layunin ngayong araw",
    UiTextKey.HomeGoalTemplate to "{done} sa {goal} ang tapos",
    UiTextKey.HomeGoalReached to "Naabot ang layunin. Magaling!",
    UiTextKey.HomeStreakTemplate to "Sunod-sunod na araw: {days}",
    UiTextKey.HomeSeeProgress to "Tingnan ang iyong progreso",
    UiTextKey.WordBankSearchHint to "Maghanap ng salita",
    UiTextKey.WordBankClearSearch to "I-clear ang paghahanap",
    UiTextKey.WordBankFilterAll to "Lahat",
    UiTextKey.WordBankLevelBeginner to "Baguhan",
    UiTextKey.WordBankLevelIntermediate to "Katamtaman",
    UiTextKey.WordBankLevelAdvanced to "Mataas",
    UiTextKey.WordBankShowingTemplate to "{shown} sa {total} na salita",
    UiTextKey.WordBankClearFilters to "I-clear ang mga filter",
    UiTextKey.ChatDateToday to "Ngayon",
    UiTextKey.ChatDateYesterday to "Kahapon",
    UiTextKey.ChatHideOriginal to "Itago ang orihinal",
    UiTextKey.ChatJumpToLatest to "Pumunta sa pinakabagong mensahe",
    UiTextKey.ChatEmptyHint to "Tip: i-tap ang Isalin para mabasa ang mga mensahe ng kaibigan mo sa iyong wika.",
    UiTextKey.ShareNewLabel to "Bago",
    UiTextKey.ShareAddToMyWords to "Idagdag sa mga salita ko",
    UiTextKey.FriendsSearchHint to "Maghanap ng tao ayon sa username",
    UiTextKey.FriendsMoreOptions to "Iba pang opsyon para kay {username}",
    UiTextKey.FriendsRemoveSelectedTemplate to "Alisin ({count})",
    UiTextKey.ShareSendToFriend to "Ipadala sa kaibigan",
    UiTextKey.ShareSentTemplate to "Naipadala kay {username}",
    UiTextKey.SettingsAccountTitle to "Account",
    UiTextKey.SettingsAppearanceTitle to "Hitsura",
    UiTextKey.SettingsLearningTitle to "Pag-aaral",
    UiTextKey.SettingsAppearanceGuestDesc to "Sa device na ito lang naka-save. Mag-sign in para manatili ito sa iyong account.",
    UiTextKey.A11yShowPassword to "Ipakita ang password",
    UiTextKey.A11yHidePassword to "Itago ang password",
    UiTextKey.A11yLoading to "Naglo-load",
    UiTextKey.PermissionOpenSettings to "Buksan ang settings",
    UiTextKey.PermissionBlockedMessage to "Naka-off ang pahintulot na ito. Buksan ang Settings, pumunta sa Permissions at payagan ito.",
    UiTextKey.MicPermissionTitle to "Gamitin ang mikropono",
    UiTextKey.NotifPermissionTitle to "I-on ang mga notification?",
    UiTextKey.NotifPermissionMessage to "Makatanggap ng abiso kapag pinadalhan ka ng kaibigan ng mensahe, friend request o " +
            "ibinahaging item. Maaari mo itong i-off anumang oras sa settings ng iyong telepono.",
    UiTextKey.ActionNotNow to "Hindi ngayon",
    UiTextKey.OnboardingLanguageTitle to "Piliin ang iyong wika",
    UiTextKey.OnboardingLanguageDesc to "Ipapakita ng app ang mga teksto nito sa wikang ito. Maaari mo itong palitan mamaya sa Settings.",
    UiTextKey.OnboardingPageIndicator to "Pahina {current} ng {total}",
    UiTextKey.ShopCoinsHowTitle to "Paano kumita ng barya",
    UiTextKey.ShopCoinsSpendLine to "• Gamitin ang barya dito para sa mas maraming tala ng history at mga bagong tema ng kulay",
    UiTextKey.ErrSpeechTimedOut to "Nag-time out ang pagkilala. Pakisubukang muli.",
    UiTextKey.ErrSpeechNoMatch to "Walang narinig na pagsasalita. Magsalita nang malinaw at subukang muli.",
    UiTextKey.ErrSpeechBadRequest to "Hindi wastong request. Pakisuri ang iyong mga setting.",
    UiTextKey.ErrSpeechFailed to "Nabigo ang pagkilala sa pagsasalita. Pakisubukang muli.",
    UiTextKey.ErrTranslationTimedOut to "Nag-time out ang pagsasalin. Pakisubukang muli.",
    UiTextKey.ErrServiceBusy to "Pansamantalang hindi available ang serbisyo. Pakisubukang muli mamaya.",
    UiTextKey.ErrTranslationUnavailable to "Hindi available ang serbisyo ng pagsasalin. I-restart ang app at subukang muli.",
    UiTextKey.ErrTranslationInvalidInput to "Hindi wastong input. Pakisuri ang iyong teksto at subukang muli.",
    UiTextKey.ErrTranslationFailed to "Nabigo ang pagsasalin. Pakisubukang muli.",
    UiTextKey.ErrLanguageNotSupported to "Hindi suportado ang napiling wika.",
    UiTextKey.ErrOcrNoText to "Walang nakitang teksto sa larawan. Subukan ang mas malinaw na larawan.",
    UiTextKey.ErrOcrLoadFailed to "Hindi ma-load ang larawan. Pakisubukang muli.",
    UiTextKey.ErrOcrFailed to "Nabigo ang pagkilala sa larawan. Pakisubukang muli.",
    UiTextKey.ErrTtsFailed to "Nabigo ang speech synthesis. Pakisubukang muli.",
    UiTextKey.ErrTtsNoText to "Walang tekstong babasahin.",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "Mga offline na wika",
    UiTextKey.OfflineLanguagesRowDesc to "Isalin ang tinipang teksto nang walang internet",
    UiTextKey.OfflineLanguagesIntro to "Mag-download ng wika para maisalin ang tinipang teksto nang walang internet. Kailangan pa " +
        "rin ng internet ang boses at pagbasa nang malakas.",
    UiTextKey.OfflineLangChinese to "Chinese (Cantonese, Traditional, Simplified)",
    UiTextKey.OfflineLangEnglishNote to "Kailangan ng lahat ng offline na wika",
    UiTextKey.OfflinePackSize to "Mga {size} MB",
    UiTextKey.OfflinePackDownload to "I-download",
    UiTextKey.OfflinePackDownloading to "Nagda-download…",
    UiTextKey.OfflinePackWaitingWifi to "Naghihintay ng Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "Na-download",
    UiTextKey.OfflinePackFailed to "Hindi na-download",
    UiTextKey.OfflinePackDeleteTitle to "Burahin ang {language}?",
    UiTextKey.OfflinePackDeleteMessage to "Puwede mo itong i-download ulit mamaya.",
    UiTextKey.OfflinePackDeleteFailed to "Hindi mabura ang wika. Pakisubukan ulit.",
    UiTextKey.OfflineWifiOnly to "Mag-download gamit lang ang Wi-Fi",
    UiTextKey.OfflineCantoneseNote to "Kapag walang internet, ang Cantonese ay nagiging karaniwang nakasulat na Chinese sa mga " +
        "titik ng Hong Kong, hindi nakasulat na Cantonese.",
    UiTextKey.OfflineByGoogle to "Offline na pagsasalin ng Google",
    UiTextKey.OfflineNeedsInternet to "Kailangan ng internet",
    UiTextKey.OfflinePackMissing to "Para maisalin ang pares na ito nang walang internet, i-download ang mga wika nito sa Mga " +
        "offline na wika.",
    UiTextKey.OfflineNeedSourceLanguage to "Kapag walang internet, pakipili ang wikang pinagmulan.",
    UiTextKey.OfflineLanguageNotAvailable to "Kapag walang internet, English, Chinese at Japanese lang ang maisasalin.",
    UiTextKey.OfflineTranslationFailed to "Hindi gumana ang offline na pagsasalin. Pakisubukan ulit.",
    UiTextKey.HelpOfflineBody to "Maisasalin ang tinipang teksto nang walang internet kapag na-download mo ang mga wika " +
        "nito sa Settings > Mga offline na wika. Hindi gaanong tumpak ang mga offline na resulta, " +
        "at ang Cantonese ay nagiging karaniwang nakasulat na Chinese. Kailangan pa rin ng " +
        "internet ang boses at pagbasa nang malakas. Offline na pagsasalin ng Google.",
    UiTextKey.OfflineWifiOnlyActiveNote to "Mananatili ang setting ng mga nasimulan nang download; " +
        "para sa mga bagong download ang mga pagbabago.",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "Pagsasalin ng larawan",
    UiTextKey.PhotoReading to "Binabasa ang teksto…",
    UiTextKey.PhotoTranslating to "Isinasalin…",
    UiTextKey.PhotoShowTranslated to "Salin",
    UiTextKey.PhotoShowOriginal to "Orihinal",
    UiTextKey.PhotoTextList to "Listahan ng teksto",
    UiTextKey.PhotoShowPhoto to "Ipakita ang larawan",
    UiTextKey.PhotoTapHint to "I-tap ang isang block para kopyahin, pakinggan o i-save ito.",
    UiTextKey.PhotoTranslationLabel to "Salin",
    UiTextKey.PhotoUseAllText to "Gamitin ang lahat ng teksto sa Isalin",
    UiTextKey.PhotoUseInTranslate to "Gamitin sa Isalin",
    UiTextKey.PhotoSaveToHistory to "I-save sa history",
    UiTextKey.PhotoSavedToHistory to "Na-save sa history",
    UiTextKey.PhotoSaveFailed to "Hindi ma-save. Pakisubukan ulit.",
    UiTextKey.PhotoSaveNeedsLanguage to "Piliin ang wikang pinagmulan para ma-save ito.",
    UiTextKey.PhotoTranslateFailed to "Hindi maisalin ang larawang ito. Pakisubukan ulit.",
    UiTextKey.HelpPhotoBody to
        "Kumuha o pumili ng larawan sa Isalin para makita ang salin " +
        "mismo sa larawan. Lumipat sa pagitan ng Salin at Orihinal, " +
        "mag-pinch para mag-zoom, at i-tap ang isang block para " +
        "kopyahin, pakinggan, i-save o gamitin ito. Ipinapakita ng " +
        "Listahan ng teksto ang bawat block bilang teksto. Maaaring " +
        "hindi maayos na matakpan ang tekstong nasa kurbado o " +
        "magulong background.",
)
