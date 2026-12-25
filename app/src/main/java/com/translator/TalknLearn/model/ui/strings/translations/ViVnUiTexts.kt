package com.translator.TalknLearn.model.ui

/**
 * Vietnamese (vi-VN) UI text map — Giao diện tiếng Việt.
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val ViVnUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "Sử dụng micro",
    UiTextKey.CopyButton to "Sao chép",
    UiTextKey.SpeakScriptButton to "Đọc văn bản gốc",
    UiTextKey.TranslateButton to "Dịch",
    UiTextKey.CopyTranslationButton to "Sao chép bản dịch",
    UiTextKey.SpeakTranslationButton to "Đọc bản dịch",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "Ngôn ngữ ứng dụng",
    UiTextKey.DetectLanguageLabel to "Phát hiện ngôn ngữ",
    UiTextKey.TranslateToLabel to "Dịch sang",

    // Language names
    UiTextKey.LangEnUs to "Tiếng Anh",
    UiTextKey.LangZhHk to "Tiếng Quảng Đông",
    UiTextKey.LangJaJp to "Tiếng Nhật",
    UiTextKey.LangZhCn to "Tiếng Trung (Giản thể)",
    UiTextKey.LangFrFr to "Tiếng Pháp",
    UiTextKey.LangDeDe to "Tiếng Đức",
    UiTextKey.LangKoKr to "Tiếng Hàn",
    UiTextKey.LangEsEs to "Tiếng Tây Ban Nha",
    UiTextKey.LangIdId to "Tiếng Indonesia",
    UiTextKey.LangViVn to "Tiếng Việt",
    UiTextKey.LangThTh to "Tiếng Thái",
    UiTextKey.LangFilPh to "Tiếng Filipino",
    UiTextKey.LangMsMy to "Tiếng Mã Lai",
    UiTextKey.LangPtBr to "Tiếng Bồ Đào Nha",
    UiTextKey.LangItIt to "Tiếng Ý",
    UiTextKey.LangRuRu to "Tiếng Nga",

    // Navigation
    UiTextKey.NavHistory to "Lịch sử",
    UiTextKey.NavLogin to "Đăng nhập",
    UiTextKey.NavLogout to "Đăng xuất",
    UiTextKey.NavBack to "Quay lại",
    UiTextKey.ActionCancel to "Hủy",
    UiTextKey.ActionDelete to "Xóa",
    UiTextKey.ActionOpen to "Mở",
    UiTextKey.ActionName to "Đặt tên",
    UiTextKey.ActionSave to "Lưu",
    UiTextKey.ActionConfirm to "Xác nhận",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "Nhập tại đây hoặc sử dụng micro...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "Trang trước",
    UiTextKey.PaginationNextLabel to "Trang sau",
    UiTextKey.PaginationPageLabelTemplate to "Trang {page} / {total}",

    // Toast
    UiTextKey.DisableText to "Đăng nhập để dịch và lưu lịch sử.",

    // Error
    UiTextKey.ErrorRetryButton to "Thử lại",

    // Shop
    UiTextKey.ShopTitle to "Cửa hàng",
    UiTextKey.ShopCoinBalance to "Xu của tôi",
    UiTextKey.ShopHistoryExpansionTitle to "Mở rộng lịch sử",
    UiTextKey.ShopHistoryExpansionDesc to "Mở rộng giới hạn lịch sử để xem thêm bản dịch.",
    UiTextKey.ShopCurrentLimit to "Giới hạn hiện tại: {limit} mục",
    UiTextKey.ShopMaxLimit to "Giới hạn tối đa:",
    UiTextKey.ShopBuyHistoryExpansion to "Mua (+{increment} mục, {cost} xu)",
    UiTextKey.ShopInsufficientCoins to "Không đủ xu",
    UiTextKey.ShopMaxLimitReached to "Đã đạt giới hạn tối đa",
    UiTextKey.ShopHistoryExpandedTitle to "Mở rộng thành công!",
    UiTextKey.ShopHistoryExpandedMessage to "Giới hạn lịch sử của bạn giờ là {limit} mục! Bạn có thể xem thêm bản dịch!",
    UiTextKey.ShopColorPaletteTitle to "Chủ đề màu",
    UiTextKey.ShopColorPaletteDesc to "Chọn chủ đề màu, 10 xu mỗi chủ đề",
    UiTextKey.ShopEntry to "Cửa hàng",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "Cài đặt giọng nói",
    UiTextKey.VoiceSettingsDesc to "Chọn giọng đọc cho từng ngôn ngữ.",

    // Instructions
    UiTextKey.SpeechInstructions to "Nhấn micro để nhận diện giọng nói, rồi dịch. Nếu phát hiện tự động không cập nhật sau khi thay đổi, nhấn làm mới ở góc phải.",
    UiTextKey.HomeInstructions to "Chọn tính năng để bắt đầu.",
    UiTextKey.ContinuousInstructions to "Chọn hai ngôn ngữ và bắt đầu chế độ hội thoại.",

    // Home
    UiTextKey.HomeTitle to "Dịch tức thì",
    UiTextKey.HelpTitle to "Trợ giúp",
    UiTextKey.SpeechTitle to "Dịch nhanh",
    UiTextKey.HomeStartButton to "Bắt đầu dịch",

    // Help
    UiTextKey.HelpCurrentTitle to "Tính năng hiện tại",
    UiTextKey.HelpCautionTitle to "Lưu ý",
    UiTextKey.HelpCurrentFeatures to "Tính năng hiện tại:\n" +
            "  • Dịch nhanh: nhận diện giọng nói và dịch\n" +
            "  • Hội thoại trực tiếp: dịch giọng nói hai chiều\n" +
            "  • Lịch sử: xem các bản dịch trước\n" +
            "  • Tài liệu học: tạo từ vựng và câu đố\n\n" +
            "Dịch thuật:\n" +
            "  • Nhận diện giọng nói Azure AI\n" +
            "  • Dịch vụ dịch thuật Azure\n",
    UiTextKey.HelpCaution to "Lưu ý:\n" +
            "  • Nhận diện giọng nói cần kết nối internet\n" +
            "  • Bộ nhớ đệm dịch cục bộ có sẵn ngoại tuyến\n" +
            "  • Xác minh bản dịch quan trọng với chuyên gia\n\n" +
            "Tài khoản và dữ liệu:\n" +
            "  • Lịch sử, học tập và xu cần đăng nhập\n" +
            "  • Dữ liệu được lưu trữ an toàn trên Firebase Firestore\n\n" +
            "Khắc phục sự cố:\n" +
            "  • Nếu không hoạt động, khởi động lại ứng dụng\n",
    UiTextKey.HelpNotesTitle to "Mẹo",
    UiTextKey.HelpNotes to "💡 Mẹo sử dụng:\n\n" +
            "Để dịch tốt nhất:\n" +
            "  • Nói rõ ràng với tốc độ vừa phải\n" +
            "  • Giảm tiếng ồn để nhận diện tốt hơn\n" +
            "  • Dịch nhanh phù hợp cho câu ngắn\n\n" +
            "Ngôn ngữ ứng dụng:\n" +
            "  • Mặc định: Tiếng Anh, thêm ngôn ngữ bởi AI\n" +
            "  • Phiên bản Quảng Đông được dịch thủ công\n" +
            "Cập nhật và phản hồi:\n" +
            "  • Phiên bản ứng dụng tại Cài đặt → Giới thiệu\n" +
            "  • Gửi phản hồi tại Cài đặt → Phản hồi\n",

    // Feedback
    UiTextKey.FeedbackTitle to "Phản hồi",
    UiTextKey.FeedbackDesc to "Cảm ơn phản hồi của bạn! Chia sẻ đề xuất, lỗi hoặc đánh giá.",
    UiTextKey.FeedbackMessagePlaceholder to "Nhập phản hồi...",
    UiTextKey.FeedbackSubmitButton to "Gửi",
    UiTextKey.FeedbackSubmitting to "Đang gửi...",
    UiTextKey.FeedbackSuccessTitle to "Cảm ơn!",
    UiTextKey.FeedbackSuccessMessage to "Phản hồi của bạn đã được gửi thành công. Cảm ơn!",
    UiTextKey.FeedbackErrorTitle to "Gửi thất bại",
    UiTextKey.FeedbackErrorMessage to "Gửi thất bại. Kiểm tra kết nối và thử lại.",
    UiTextKey.FeedbackMessageRequired to "Vui lòng nhập phản hồi.",

    // Continuous mode
    UiTextKey.ContinuousTitle to "Hội thoại trực tiếp",
    UiTextKey.ContinuousStartButton to "Bắt đầu hội thoại",
    UiTextKey.ContinuousStopButton to "Dừng ghi âm",
    UiTextKey.ContinuousStartScreenButton to "Hội thoại trực tiếp",
    UiTextKey.ContinuousPersonALabel to "A đang nói",
    UiTextKey.ContinuousPersonBLabel to "B đang nói",
    UiTextKey.ContinuousCurrentStringLabel to "Văn bản hiện tại:",
    UiTextKey.ContinuousSpeakerAName to "Người A",
    UiTextKey.ContinuousSpeakerBName to "Người B",
    UiTextKey.ContinuousTranslationSuffix to " · Bản dịch",
    UiTextKey.ContinuousPreparingMicText to "Đang chuẩn bị micro...(chưa nói)",
    UiTextKey.ContinuousTranslatingText to "Đang dịch...",

    // History
    UiTextKey.HistoryTitle to "Lịch sử",
    UiTextKey.HistoryTabDiscrete to "Dịch nhanh",
    UiTextKey.HistoryTabContinuous to "Hội thoại trực tiếp",
    UiTextKey.HistoryNoContinuousSessions to "Chưa có phiên hội thoại nào.",
    UiTextKey.HistoryNoDiscreteRecords to "Chưa có bản dịch nào.",
    UiTextKey.DialogDeleteRecordTitle to "Xóa bản ghi?",
    UiTextKey.DialogDeleteRecordMessage to "Hành động này không thể hoàn tác.",
    UiTextKey.DialogDeleteSessionTitle to "Xóa hội thoại?",
    UiTextKey.DialogDeleteSessionMessage to "Tất cả bản ghi trong hội thoại này sẽ bị xóa. Không thể hoàn tác.",
    UiTextKey.HistoryDeleteSessionButton to "Xóa",
    UiTextKey.HistoryNameSessionTitle to "Đặt tên",
    UiTextKey.HistorySessionNameLabel to "Tên hội thoại",
    UiTextKey.HistorySessionTitleTemplate to "Hội thoại {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} mục",

    // Filter
    UiTextKey.FilterDropdownDefault to "Tất cả ngôn ngữ",
    UiTextKey.FilterTitle to "Lọc lịch sử",
    UiTextKey.FilterLangDrop to "Ngôn ngữ",
    UiTextKey.FilterKeyword to "Từ khóa",
    UiTextKey.FilterApply to "Áp dụng",
    UiTextKey.FilterCancel to "Hủy",
    UiTextKey.FilterClear to "Xóa bộ lọc",
    UiTextKey.FilterHistoryScreenTitle to "Bộ lọc",

    // Auth
    UiTextKey.AuthLoginTitle to "Đăng nhập",
    UiTextKey.AuthRegisterTitle to "Đăng ký (tạm dừng)",
    UiTextKey.AuthLoginHint to "Sử dụng email và mật khẩu đã đăng ký.",
    UiTextKey.AuthRegisterRules to "Đăng ký tạm dừng trong quá trình phát triển.\nLưu ý: Email không hợp lệ sẽ ngăn khôi phục mật khẩu.\n" +
            "Quy tắc đăng ký:\n" +
            "• Định dạng email hợp lệ (vd. ten@vidu.com)\n" +
            "• Mật khẩu tối thiểu 8 ký tự\n" +
            "• Xác nhận phải khớp",
    UiTextKey.AuthEmailLabel to "Email",
    UiTextKey.AuthPasswordLabel to "Mật khẩu",
    UiTextKey.AuthConfirmPasswordLabel to "Xác nhận mật khẩu",
        UiTextKey.AuthLoginButton to "Đăng nhập",
        UiTextKey.AuthGoogleSignInButton to "Đăng nhập bằng Google",
    UiTextKey.AuthRegisterButton to "Đăng ký",
    UiTextKey.AuthToggleToRegister to "Chưa có tài khoản? Đăng ký (tạm dừng)",
    UiTextKey.AuthToggleToLogin to "Đã có tài khoản? Đăng nhập",
    UiTextKey.AuthErrorPasswordsMismatch to "Mật khẩu không khớp.",
    UiTextKey.AuthErrorPasswordTooShort to "Mật khẩu tối thiểu 8 ký tự.",
    UiTextKey.AuthRegistrationDisabled to "Đăng ký tạm dừng trong quá trình phát triển.",
    UiTextKey.AuthResetEmailSent to "Email khôi phục đã gửi (nếu có). Kiểm tra hộp thư.",

    // Password reset
    UiTextKey.ForgotPwText to "Quên mật khẩu?",
    UiTextKey.ResetPwTitle to "Khôi phục mật khẩu",
    UiTextKey.ResetPwText to "Nhập email tài khoản. Chúng tôi sẽ gửi liên kết khôi phục.\nĐảm bảo email đã đăng ký.\n",
    UiTextKey.ResetSendingText to "Đang gửi...",
    UiTextKey.ResetSendText to "Gửi email khôi phục",

    // Settings
    UiTextKey.SettingsTitle to "Cài đặt",
    UiTextKey.SettingsPrimaryLanguageTitle to "Ngôn ngữ chính",
    UiTextKey.SettingsPrimaryLanguageDesc to "Dùng cho giải thích và gợi ý học tập",
    UiTextKey.SettingsPrimaryLanguageLabel to "Ngôn ngữ chính",
    UiTextKey.SettingsFontSizeTitle to "Cỡ chữ",
    UiTextKey.SettingsFontSizeDesc to "Điều chỉnh cỡ chữ (đồng bộ giữa các thiết bị)",
    UiTextKey.SettingsScaleTemplate to "Tỷ lệ: {pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} xu",
    UiTextKey.SettingsColorSelectButton to "Chọn",
    UiTextKey.SettingsColorInUse to "Đang dùng",
    UiTextKey.SettingsPreviewHeadline to "Tiêu đề: Xem trước chữ lớn",
    UiTextKey.SettingsPreviewBody to "Nội dung: Xem trước chữ thường",
    UiTextKey.SettingsPreviewLabel to "Nhãn: Xem trước chữ nhỏ",
    UiTextKey.SettingsAboutTitle to "Giới thiệu",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "Đã đăng nhập, cài đặt được lưu và đồng bộ tự động.",
    UiTextKey.SettingsThemeTitle to "Giao diện",
    UiTextKey.SettingsThemeSystem to "Hệ thống",
    UiTextKey.SettingsThemeLight to "Sáng",
    UiTextKey.SettingsThemeDark to "Tối",
    UiTextKey.SettingsThemeScheduled to "Lên lịch",
    UiTextKey.SettingsResetPW to "Khôi phục mật khẩu",
    UiTextKey.SettingsNotLoggedInWarning to "Đăng nhập để xem cài đặt tài khoản. Ngôn ngữ ứng dụng có thể đổi mà không cần đăng nhập.",
    UiTextKey.SettingsVoiceLanguageLabel to "Ngôn ngữ",
    UiTextKey.SettingsVoiceSelectLabel to "Giọng nói",
    UiTextKey.SettingsVoiceDefault to "Mặc định",

    // Learning
    UiTextKey.LearningTitle to "Học tập",
    UiTextKey.LearningHintCount to "(*) Số lượng = bản dịch có ngôn ngữ này.",
    UiTextKey.LearningErrorTemplate to "Lỗi: %s",
    UiTextKey.LearningGenerate to "Tạo",
    UiTextKey.LearningRegenerate to "Tạo lại",
    UiTextKey.LearningGenerating to "Đang tạo...",
    UiTextKey.LearningSheetTitleTemplate to "Tài liệu học {speclanguage}",
    UiTextKey.LearningSheetPrimaryTemplate to "Ngôn ngữ chính: {speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "Bản ghi hiện tại: {nowCount} (khi tạo: {savedCount})",
    UiTextKey.LearningSheetNoContent to "Không có nội dung.",
    UiTextKey.LearningSheetRegenerate to "Tạo lại",
    UiTextKey.LearningSheetGenerating to "Đang tạo...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 Đây là gì?",
    UiTextKey.LearningSheetWhatIsThisDesc to "Tài liệu học được tạo từ lịch sử dịch. Bao gồm từ vựng, định nghĩa, ví dụ, và ghi chú ngữ pháp. Kiểm tra kiến thức với câu đố!",
    UiTextKey.LearningRegenBlockedTitle to "Không thể tạo lại",
    UiTextKey.LearningRegenBlockedMessage to "Cần tối thiểu 5 bản ghi thêm để tạo lại. Còn thiếu {needed}.",
    UiTextKey.LearningRegenInfoTitle to "Quy tắc tạo lại",
    UiTextKey.LearningRegenInfoMessage to "Tạo lại tài liệu học:\n\n• Lần đầu: bất kỳ lúc nào\n• Tạo lại: tối thiểu 5 bản ghi thêm\n\nNút chuyển xanh khi đủ. Nếu xám, hãy dịch thêm!\n\n💡 Mẹo: Nếu số lượng không cập nhật, khởi động lại ứng dụng.",

    // Quiz
    UiTextKey.QuizTitleTemplate to "Câu đố: {language}",
    UiTextKey.QuizGenerateButton to "🔄 Tạo câu đố",
    UiTextKey.QuizGenerating to "⏳ Đang tạo...",
    UiTextKey.QuizBlocked to "🚫 Bị khóa",
    UiTextKey.QuizWait to "⏳ Chờ...",
    UiTextKey.QuizCanEarnCoins to "🪙 Có thể nhận xu!",
    UiTextKey.QuizCancelButton to "Hủy",
    UiTextKey.QuizPreviousButton to "Câu trước",
    UiTextKey.QuizNextButton to "Câu sau",
    UiTextKey.QuizSubmitButton to "Nộp",
    UiTextKey.QuizRetakeButton to "Làm lại",
    UiTextKey.QuizBackButton to "Quay lại",
    UiTextKey.QuizLoadingText to "Đang tải câu đố...",
    UiTextKey.QuizGeneratingText to "Đang tạo câu đố...",
    UiTextKey.QuizNoMaterialsTitle to "Không tìm thấy tài liệu",
    UiTextKey.QuizNoMaterialsMessage to "Tạo tài liệu học trước, sau đó truy cập câu đố.",
    UiTextKey.QuizErrorTitle to "⚠️ Lỗi câu đố",
    UiTextKey.QuizErrorSuggestion to "Gợi ý: Sử dụng nút ở trên để tạo câu đố.",
    UiTextKey.QuizCompletedTitle to "Hoàn thành câu đố!",
    UiTextKey.QuizAnswerReviewTitle to "Xem lại đáp án",
    UiTextKey.QuizYourAnswerTemplate to "Đáp án của bạn: {Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "Đáp án đúng: {Answer}",
    UiTextKey.QuizQuestionTemplate to "Câu {current} / {total}",
    UiTextKey.QuizAnotherGenInProgress to "⏳ Đang tạo khác. Vui lòng chờ.",
    UiTextKey.QuizCoinRulesTitle to "🪙 Quy tắc xu",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ Cách nhận:",
    UiTextKey.QuizCoinRulesRequirements to "Yêu cầu:",
    UiTextKey.QuizCoinRulesCurrentStatus to "Trạng thái hiện tại:",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ Có thể nhận xu ở câu đố tiếp!",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• Còn {count} nữa cho xu",
    UiTextKey.QuizCoinRule1Coin to "• 1 xu cho mỗi câu đúng",
    UiTextKey.QuizCoinRuleFirstAttempt to "• Chỉ lần thử đầu được tính",
    UiTextKey.QuizCoinRuleMatchMaterials to "• Câu đố phải khớp phiên bản tài liệu",
    UiTextKey.QuizCoinRulePlus10 to "• Tối thiểu 10 bản ghi hơn lần nhận xu cuối",
    UiTextKey.QuizCoinRuleNoDelete to "• Xu không được hoàn khi xóa bản ghi",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• Tài liệu: {count} bản ghi",
    UiTextKey.QuizCoinRuleQuizTemplate to "• Câu đố: {count} bản ghi",
    UiTextKey.QuizCoinRuleGotIt to "Đã hiểu!",
    UiTextKey.QuizRegenConfirmTitle to "🔄 Tạo câu đố mới?",
    UiTextKey.QuizRegenCanEarnCoins to "✅ Có thể nhận xu từ câu đố này! (chỉ lần thử đầu)",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ Không thể nhận xu từ câu đố này.",
    UiTextKey.QuizRegenNeedMoreTemplate to "Cần thêm {count} bản dịch để đủ điều kiện (10 hơn lần nhận xu cuối).",
    UiTextKey.QuizRegenReminder to "Mẹo: Bạn có thể luyện tập và làm lại, nhưng xu chỉ được trao ở lần thử đầu với đủ bản ghi.",
    UiTextKey.QuizRegenGenerateButton to "Tạo",
    UiTextKey.QuizCoinsEarnedTitle to "✨ Nhận xu!",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "Chúc mừng! Bạn đã nhận {Coins} xu!",
    UiTextKey.QuizCoinsRule1 to "• 1 xu cho mỗi câu đúng ở lần thử đầu",
    UiTextKey.QuizCoinsRule2 to "• Không có xu cho các lần thử sau",
    UiTextKey.QuizCoinsRule3 to "• Câu đố mới cần thêm 10 bản ghi",
    UiTextKey.QuizCoinsRule4 to "• Câu đố phải khớp phiên bản tài liệu",
    UiTextKey.QuizCoinsRule5 to "• Tổng xu hiện ở lịch sử",
    UiTextKey.QuizCoinsGreatButton to "Tuyệt!",
    UiTextKey.QuizRecordsLabel to "Bản ghi",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "Thông tin lịch sử",
    UiTextKey.HistoryInfoLimitMessage to "Lịch sử hiển thị {limit} mục gần nhất. Mở rộng giới hạn ở cửa hàng!",
    UiTextKey.HistoryInfoOlderRecordsMessage to "Bản ghi cũ được lưu nhưng ẩn để tối ưu hiệu suất.",
    UiTextKey.HistoryInfoFavoritesMessage to "Để lưu bản dịch vĩnh viễn, nhấn ❤️ để yêu thích trong lịch sử.",
    UiTextKey.HistoryInfoViewFavoritesMessage to "Xem mục đã lưu tại Cài đặt → Yêu thích.",
    UiTextKey.HistoryInfoFilterMessage to "Sử dụng bộ lọc để tìm trong {limit} mục hiển thị.",
    UiTextKey.HistoryInfoGotItButton to "Đã hiểu",

    // Word bank
    UiTextKey.WordBankTitle to "Ngân hàng từ",
    UiTextKey.WordBankSelectLanguage to "Chọn ngôn ngữ để xem hoặc tạo ngân hàng từ:",
    UiTextKey.WordBankNoHistory to "Chưa có lịch sử dịch",
    UiTextKey.WordBankNoHistoryHint to "Bắt đầu dịch để xây dựng ngân hàng từ!",
    UiTextKey.WordBankWordsCount to "Từ",
    UiTextKey.WordBankGenerating to "Đang tạo...",
    UiTextKey.WordBankGenerate to "Tạo ngân hàng từ",
    UiTextKey.WordBankRefresh to "🔄 Làm mới ngân hàng",
    UiTextKey.WordBankEmpty to "Ngân hàng từ trống",
    UiTextKey.WordBankEmptyHint to "Nhấn ở trên để tạo từ lịch sử.",
    UiTextKey.WordBankExample to "Ví dụ:",
    UiTextKey.WordBankDifficulty to "Độ khó:",
    UiTextKey.WordBankFilterNoResults to "Không có từ phù hợp với bộ lọc",
    UiTextKey.WordBankRegenInfoTitle to "Quy tắc cập nhật",
    UiTextKey.WordBankRegenInfoMessage to "Cập nhật ngân hàng từ:\n\n• Lần đầu: bất kỳ lúc nào\n• Cập nhật: tối thiểu 20 bản ghi thêm\n\nNút chuyển xanh khi đủ. Nếu xám, hãy dịch thêm!\n\n💡 Mẹo: Nếu số lượng không cập nhật, khởi động lại ứng dụng.",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "Đăng xuất?",
    UiTextKey.DialogLogoutMessage to "Dịch và truy cập lịch sử cần đăng nhập lại.",
    UiTextKey.DialogGenerateOverwriteTitle to "Ghi đè tài liệu?",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "Tài liệu hiện có sẽ bị ghi đè.\nTạo tài liệu cho {speclanguage}?",

    // Profile
    UiTextKey.ProfileTitle to "Hồ sơ",
    UiTextKey.ProfileUsernameLabel to "Tên người dùng",
    UiTextKey.ProfileUsernameHint to "Nhập tên người dùng",
    UiTextKey.ProfileUpdateButton to "Cập nhật hồ sơ",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "Xóa tài khoản",
    UiTextKey.AccountDeleteWarning to "⚠️ Hành động này vĩnh viễn và không thể hoàn tác!",
    UiTextKey.AccountDeleteConfirmMessage to "Tất cả dữ liệu sẽ bị xóa vĩnh viễn: lịch sử, ngân hàng từ, tài liệu học, cài đặt. Nhập mật khẩu để xác nhận.",
    UiTextKey.AccountDeletePasswordLabel to "Mật khẩu",
        UiTextKey.AccountDeleteButton to "Xóa tài khoản và dữ liệu",

    // Favorites
    UiTextKey.FavoritesTitle to "Yêu thích",
    UiTextKey.FavoritesEmpty to "Chưa có mục yêu thích",
    UiTextKey.FavoritesTabRecords to "Bản ghi",
    UiTextKey.FavoritesTabSessions to "Hội thoại",
    UiTextKey.FavoritesSessionsEmpty to "Chưa có hội thoại yêu thích",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} tin nhắn",

    // Custom words
    UiTextKey.CustomWordsTitle to "Từ tùy chỉnh",
    UiTextKey.CustomWordsAdd to "Thêm từ",
    UiTextKey.CustomWordsEdit to "Sửa từ",
    UiTextKey.CustomWordsDelete to "Xóa từ",
    UiTextKey.CustomWordsOriginalLabel to "Từ gốc",
    UiTextKey.CustomWordsTranslatedLabel to "Bản dịch",
    UiTextKey.CustomWordsPronunciationLabel to "Phát âm (tùy chọn)",
    UiTextKey.CustomWordsExampleLabel to "Ví dụ (tùy chọn)",
    UiTextKey.CustomWordsOriginalLanguageLabel to "Ngôn ngữ gốc",
    UiTextKey.CustomWordsTranslationLanguageLabel to "Ngôn ngữ dịch",
    UiTextKey.CustomWordsSaveButton to "Lưu",
    UiTextKey.CustomWordsCancelButton to "Hủy",

    // Language detection
    UiTextKey.LanguageDetectAuto to "Tự động phát hiện",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "Quét chữ từ ảnh",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ Cảnh báo: Nhận diện chữ có thể không hoàn toàn chính xác. Xác minh lại chữ đã nhận diện." +
            "Hỗ trợ Latin (Tiếng Anh, v.v.), Trung Quốc, Nhật, và Hàn.",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "Giao diện sẽ tự chuyển vào thời gian đã cài đặt",

    // Offline mode
    UiTextKey.OfflineSyncPending to "Thay đổi sẽ được đồng bộ khi trực tuyến",

    // Image capture
    UiTextKey.ImageSourceTitle to "Chọn nguồn ảnh",
    UiTextKey.ImageSourceCamera to "Chụp ảnh",
    UiTextKey.ImageSourceGallery to "Chọn từ thư viện",
    UiTextKey.ImageSourceCancel to "Hủy",
    UiTextKey.CameraCaptureContentDesc to "Chụp ảnh",

    // Friends
    UiTextKey.FriendsTitle to "Bạn bè",
    UiTextKey.FriendsSearchTitle to "Tìm người dùng",
    UiTextKey.FriendsSearchPlaceholder to "Tên người dùng hoặc ID...",
    UiTextKey.FriendsSearchNoResults to "Không tìm thấy người dùng",
    UiTextKey.FriendsRequestsSection to "Lời mời kết bạn ({count})",
    UiTextKey.FriendsSectionTitle to "Bạn bè ({count})",
    UiTextKey.FriendsAcceptButton to "Chấp nhận",
    UiTextKey.FriendsRejectButton to "Từ chối",
    UiTextKey.FriendsSendRequestButton to "Thêm",
    UiTextKey.FriendsCloseButton to "Đóng",
    UiTextKey.FriendsCancelButton to "Hủy",
    UiTextKey.FriendsRemoveConfirm to "Xóa",
    UiTextKey.FriendsNewRequestsTemplate to "Bạn có {count} lời mời kết bạn mới!",
    UiTextKey.FriendsSentRequestsSection to "Lời mời đã gửi ({count})",
    UiTextKey.FriendsPendingStatus to "Đang chờ",
    UiTextKey.FriendsCancelRequestButton to "Hủy lời mời",
    UiTextKey.FriendsDeleteModeButton to "Xóa bạn",
    UiTextKey.FriendsDeleteMultipleTitle to "Xóa bạn bè",
    UiTextKey.FriendsDeleteMultipleMessage to "Xóa {count} bạn đã chọn?",
    UiTextKey.FriendsSearchMinChars3 to "Nhập tối thiểu 3 ký tự cho tên",
    UiTextKey.FriendsSearchByUserIdHint to "Hoặc tìm chính xác theo ID người dùng",
    UiTextKey.FriendsStatusAlreadyFriends to "Đã là bạn bè",
    UiTextKey.FriendsStatusRequestSent to "Đã gửi lời mời — đang chờ phản hồi",
    UiTextKey.FriendsStatusRequestReceived to "Người dùng này đã gửi lời mời cho bạn",

    // Chat
    UiTextKey.ChatTitle to "Chat với {username}",
    UiTextKey.ChatInputPlaceholder to "Nhập tin nhắn...",
    UiTextKey.ChatSendButton to "Gửi",
    UiTextKey.ChatEmpty to "Chưa có tin nhắn. Bắt đầu trò chuyện!",
    UiTextKey.ChatUnreadBadge to "{count} chưa đọc",
    UiTextKey.ChatTranslateButton to "Dịch",
    UiTextKey.ChatTranslateDialogTitle to "Dịch cuộc trò chuyện",
    UiTextKey.ChatTranslateDialogMessage to "Dịch tin nhắn bạn bè sang ngôn ngữ của bạn? Ngôn ngữ mỗi tin nhắn sẽ được phát hiện và dịch.",
    UiTextKey.ChatTranslateConfirm to "Dịch tất cả",
    UiTextKey.ChatShowOriginal to "Hiện bản gốc",
    UiTextKey.ChatShowTranslation to "Hiện bản dịch",
    UiTextKey.ChatTranslatedLabel to "Đã dịch",

    // Sharing
    UiTextKey.ShareInboxTitle to "Hộp chia sẻ",
    UiTextKey.ShareInboxEmpty to "Chưa có nội dung chia sẻ. Bạn bè có thể chia sẻ từ và tài liệu!",
    UiTextKey.ShareWordButton to "Chia sẻ từ",
    UiTextKey.ShareMaterialButton to "Chia sẻ tài liệu",
    UiTextKey.ShareSelectFriendTitle to "Chọn bạn",
    UiTextKey.ShareSelectFriendMessage to "Chọn bạn để chia sẻ:",
    UiTextKey.ShareSuccess to "Chia sẻ thành công!",
    UiTextKey.ShareDismissButton to "Bỏ qua",
    UiTextKey.ShareTypeWord to "Từ",
    UiTextKey.ShareTypeLearningSheet to "Tài liệu học",
    UiTextKey.ShareReceivedFrom to "Từ: {username}",
    UiTextKey.ShareNewItemsTemplate to "{count} mục mới!",
    UiTextKey.ShareViewFullMaterial to "Nhấn \"Xem\" để xem tài liệu đầy đủ",
    UiTextKey.ShareDeleteItemTitle to "Xóa mục",
    UiTextKey.ShareDeleteItemMessage to "Xóa mục chia sẻ này? Không thể hoàn tác.",
    UiTextKey.ShareDeleteButton to "Xóa",
    UiTextKey.ShareViewButton to "Xem",
    UiTextKey.ShareItemNotFound to "Không tìm thấy mục.",
    UiTextKey.ShareNoContent to "Không có nội dung trong tài liệu.",
    UiTextKey.ShareSaveToSelf to "Lưu vào hộp của tôi",
    UiTextKey.ShareSavedToSelf to "Đã lưu vào hộp của bạn!",

    // My profile
    UiTextKey.MyProfileTitle to "Hồ sơ của tôi",
    UiTextKey.MyProfileUserId to "ID người dùng",
    UiTextKey.MyProfileUsername to "Tên người dùng",
    UiTextKey.MyProfileCopyUserId to "Sao chép ID",
    UiTextKey.MyProfileCopyUsername to "Sao chép tên",
    UiTextKey.MyProfileShare to "Chia sẻ hồ sơ",
    UiTextKey.MyProfileCopied to "Đã sao chép!",
    UiTextKey.MyProfilePrimaryLanguage to "Ngôn ngữ chính",
    UiTextKey.MyProfileLearningLanguages to "Ngôn ngữ đang học",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "Trang bạn bè",
    UiTextKey.FriendsInfoMessage to "• Vuốt xuống để làm mới danh sách, lời mời, và trạng thái.\n" +
            "• Nhấn thẻ để mở chat.\n" +
            "• Dấu chấm đỏ (●) cho tin nhắn chưa đọc, ✓✓ để đánh dấu đã đọc.\n" +
            "• 📥 cho hộp chia sẻ, ✓✓ để xóa dấu chấm.\n" +
            "• 🚫 để chặn — bạn bị xóa và không thể liên lạc.\n" +
            "• Chặn cũng xóa lịch sử chat.\n" +
            "• Biểu tượng thùng rác cho chế độ xóa.\n" +
            "• Xóa bạn cũng xóa tất cả tin nhắn.\n" +
            "• Biểu tượng tìm kiếm để tìm theo tên hoặc ID.\n" +
            "• Thông báo đẩy mặc định tắt — bật trong cài đặt.\n",
    UiTextKey.FriendsEmptyTitle to "Chưa có bạn bè",
    UiTextKey.FriendsEmptyMessage to "Nhấn \"Thêm bạn\" để tìm theo tên hoặc ID.\n",
    UiTextKey.FriendsInfoGotItButton to "Đã hiểu",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "Trang học tập",
    UiTextKey.LearningInfoMessage to "• Vuốt để làm mới bản ghi.\n" +
            "• Mỗi thẻ hiển thị ngôn ngữ và số lượng.\n" +
            "• \"Tạo\" cho tài liệu (miễn phí lần đầu).\n" +
            "• Tạo lại cần tối thiểu 5 bản ghi thêm.\n" +
            "• Nút tài liệu mở nội dung đã tạo.\n" +
            "• Sau tài liệu, bạn có thể làm câu đố.",
    UiTextKey.LearningEmptyMessage to "Bắt đầu dịch để tạo bản ghi.\n" +
            "Tài liệu được tạo từ lịch sử.\n" +
            "Sau khi dịch, vuốt để làm mới.",
    UiTextKey.LearningInfoGotItButton to "Đã hiểu",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "Trang ngân hàng từ",
    UiTextKey.WordBankInfoMessage to "• Vuốt để làm mới danh sách ngôn ngữ.\n" +
            "• Chọn ngôn ngữ để xem hoặc tạo.\n" +
            "• Ngân hàng từ được tạo từ lịch sử.\n" +
            "• Cập nhật cần tối thiểu 20 bản ghi thêm.\n" +
            "• Thêm từ tùy chỉnh thủ công.\n" +
            "• Chia sẻ từ với bạn bè.",
    UiTextKey.WordBankInfoGotItButton to "Đã hiểu",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "Hộp chia sẻ",
    UiTextKey.ShareInboxInfoMessage to "• Vuốt để làm mới hộp.\n" +
            "• Mục bạn bè chia sẻ hiện ở đây.\n" +
            "• Chấp nhận hoặc bỏ qua từ.\n" +
            "• \"Xem\" cho tài liệu và câu đố.\n" +
            "• Dấu chấm đỏ (●) cho mục mới/chưa đọc.\n" +
            "• Xác nhận trước khi bỏ qua từ chia sẻ.",
    UiTextKey.ShareInboxInfoGotItButton to "Đã hiểu",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "Hiển thị hồ sơ",
    UiTextKey.MyProfileVisibilityPublic to "Công khai",
    UiTextKey.MyProfileVisibilityPrivate to "Riêng tư",
    UiTextKey.MyProfileVisibilityDescription to "Công khai: Ai cũng có thể tìm và thêm bạn.\nRiêng tư: Không hiện trong tìm kiếm.",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "Bỏ qua từ",
    UiTextKey.ShareDismissWordMessage to "Bỏ qua từ chia sẻ này? Không thể hoàn tác.",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "Đóng",
    UiTextKey.AccessibilityWordBankExists to "Ngân hàng từ tồn tại",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "PH.Phản hồi",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "Cài đặt thông báo",
    UiTextKey.FriendsNotifSettingsTitle to "Cài đặt thông báo",
    UiTextKey.FriendsNotifNewMessages to "Tin nhắn chat mới",
    UiTextKey.FriendsNotifFriendRequests to "Lời mời kết bạn đã nhận",
    UiTextKey.FriendsNotifRequestAccepted to "Lời mời kết bạn được chấp nhận",
    UiTextKey.FriendsNotifSharedInbox to "Mục chia sẻ mới",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "Huy hiệu trong ứng dụng (chấm đỏ)",
    UiTextKey.InAppBadgeMessages to "Huy hiệu tin nhắn chưa đọc",
    UiTextKey.InAppBadgeFriendRequests to "Huy hiệu lời mời kết bạn",
    UiTextKey.InAppBadgeSharedInbox to "Huy hiệu hộp chia sẻ chưa đọc",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "Cần thêm {needed} bản dịch để tạo tài liệu",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "Chuyển sang hội thoại trực tiếp →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "Xóa cuộc trò chuyện",
    UiTextKey.ChatClearConversationMessage to "Ẩn tất cả tin nhắn? Sẽ vẫn ẩn khi mở lại. Người khác không bị ảnh hưởng.",
    UiTextKey.ChatClearConversationConfirm to "Xóa tất cả",
    UiTextKey.ChatClearConversationSuccess to "Đã xóa cuộc trò chuyện",

    // Block user
    UiTextKey.BlockUserButton to "Chặn",
    UiTextKey.BlockUserTitle to "Chặn người dùng này?",
    UiTextKey.BlockUserMessage to "Chặn {username}? Sẽ bị xóa khỏi danh sách và không thể liên lạc.",
    UiTextKey.BlockUserConfirm to "Chặn",
    UiTextKey.BlockedUsersTitle to "Người dùng bị chặn",
    UiTextKey.BlockedUsersEmpty to "Không có người dùng bị chặn.",
    UiTextKey.UnblockUserButton to "Bỏ chặn",
    UiTextKey.UnblockUserTitle to "Bỏ chặn?",
    UiTextKey.UnblockUserMessage to "Bỏ chặn {username}? Có thể gửi lời mời lại.",
    UiTextKey.BlockedUsersManageButton to "Quản lý chặn",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "Ghi chú lời mời (tùy chọn)",
    UiTextKey.FriendsRequestNotePlaceholder to "Thêm ghi chú ngắn...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "Tài liệu sẵn sàng! Nhấn để mở.",
    UiTextKey.GenerationBannerWordBank to "Ngân hàng từ sẵn sàng! Nhấn để xem.",
    UiTextKey.GenerationBannerQuiz to "Câu đố sẵn sàng! Nhấn để bắt đầu.",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "Tiếng Trung (Phồn thể)",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "Hệ thống bạn bè",
    UiTextKey.HelpFriendSystemBody to "• Tìm bạn theo tên hoặc ID\n" +
            "• Gửi, chấp nhận, hoặc từ chối lời mời\n" +
            "• Chat trực tiếp với dịch thuật\n" +
            "• Chia sẻ từ và tài liệu học\n" +
            "• Quản lý nội dung chia sẻ trong hộp\n" +
            "• Dấu chấm đỏ (●) cho nội dung chưa đọc hoặc mới\n" +
            "• Vuốt để làm mới",
    UiTextKey.HelpProfileVisibilityTitle to "Hiển thị hồ sơ",
    UiTextKey.HelpProfileVisibilityBody to "• Hồ sơ công khai hoặc riêng tư trong cài đặt\n" +
            "• Công khai: Ai cũng tìm thấy bạn\n" +
            "• Riêng tư: Không hiện trong tìm kiếm\n" +
            "• Giữ riêng tư: Chia sẻ ID để được thêm",
    UiTextKey.HelpColorPalettesTitle to "Giao diện và xu",
    UiTextKey.HelpColorPalettesBody to "• 1 chủ đề miễn phí: Bầu trời xanh (mặc định)\n" +
            "• 10 chủ đề có thể mở khóa, 10 xu mỗi cái\n" +
            "• Nhận xu từ câu đố\n" +
            "• Xu dùng cho chủ đề và mở rộng lịch sử\n" +
            "• Giao diện tự động: Sáng 6–18, Tối 18–6",
    UiTextKey.HelpPrivacyTitle to "Riêng tư và dữ liệu",
    UiTextKey.HelpPrivacyBody to "• Âm thanh chỉ để nhận diện, không lưu vĩnh viễn\n" +
            "• OCR xử lý trên thiết bị (bảo mật)\n" +
            "• Tài khoản và dữ liệu có thể xóa bất kỳ lúc nào\n" +
            "• Chế độ riêng tư: không hiện trong tìm kiếm\n" +
            "• Tất cả dữ liệu đồng bộ an toàn qua Firebase",
    UiTextKey.HelpAppVersionTitle to "Phiên bản ứng dụng",
    UiTextKey.HelpAppVersionNotes to "• Giới hạn lịch sử: 30 đến 60 mục (mở rộng bằng xu)\n" +
            "• Tên người dùng duy nhất — đổi tên giải phóng tên cũ\n" +
            "• Tự đăng xuất khi cập nhật bảo mật\n" +
            "• Tất cả dịch thuật bởi Azure AI",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "Dịch tức thì",
    UiTextKey.OnboardingPage1Desc to "Dịch nhanh cho câu ngắn, hội thoại trực tiếp cho đối thoại hai chiều.",
    UiTextKey.OnboardingPage2Title to "Học từ vựng",
    UiTextKey.OnboardingPage2Desc to "Tạo bảng từ vựng và câu đố từ lịch sử.",
    UiTextKey.OnboardingPage3Title to "Kết nối với bạn bè",
    UiTextKey.OnboardingPage3Desc to "Chat, chia sẻ từ, và học cùng nhau.",
    UiTextKey.OnboardingSkipButton to "Bỏ qua",
    UiTextKey.OnboardingNextButton to "Tiếp theo",
    UiTextKey.OnboardingGetStartedButton to "Bắt đầu",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 Chào mừng trở lại, {name}!",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "Người dùng:",
    UiTextKey.ChatUserIdLabel to "ID người dùng:",
    UiTextKey.ChatLearningLabel to "Đang học:",
    UiTextKey.ChatBlockedMessage to "Không thể gửi tin nhắn cho người dùng này.",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "Tìm kiếm",
    UiTextKey.CustomWordsEmptyState to "Chưa có từ tùy chỉnh",
    UiTextKey.CustomWordsEmptyHint to "Nhấn + để thêm từ",
    UiTextKey.CustomWordsNoSearchResults to "Không có từ phù hợp",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} bản ghi",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID: {id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "Email: {email}",
    UiTextKey.ProfileUsernameHintFull to "Tên người dùng cho bạn bè (3–20 ký tự, chữ cái/số/_)",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "Không có tùy chọn giọng nói cho ngôn ngữ này",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "Ứng dụng đã cập nhật. Vui lòng đăng nhập lại",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "Đã đạt giới hạn yêu thích",
    UiTextKey.FavoritesLimitMessage to "Tối đa 20 mục yêu thích. Xóa một mục để thêm mới.",
    UiTextKey.FavoritesLimitGotIt to "Đã hiểu",
    UiTextKey.FavoritesInfoTitle to "Thông tin yêu thích",
    UiTextKey.FavoritesInfoMessage to "Tối đa 20 mục yêu thích (bản ghi và hội thoại). Giới hạn giảm tải cơ sở dữ liệu. Xóa một mục để thêm mới.",
    UiTextKey.FavoritesInfoGotIt to "Đã hiểu",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "Không thể thay đổi",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "Ngôn ngữ chính chỉ thay đổi được mỗi 30 ngày. Còn {days} ngày nữa.",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "Ngôn ngữ chính chỉ thay đổi được mỗi 30 ngày. Còn {hours} giờ nữa.",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "Xác nhận thay đổi ngôn ngữ",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "Thay đổi ngôn ngữ chính sẽ ngăn thay đổi trong 30 ngày. Tiếp tục?",

    // Bottom navigation
    UiTextKey.NavHome to "Trang chủ",
    UiTextKey.NavTranslate to "Dịch",
    UiTextKey.NavLearn to "Học",
    UiTextKey.NavFriends to "Bạn bè",
    UiTextKey.NavSettings to "Cài đặt",

    // Permissions
    UiTextKey.CameraPermissionTitle to "Cần quyền camera",
    UiTextKey.CameraPermissionMessage to "Cho phép camera để nhận diện chữ.",
    UiTextKey.CameraPermissionGrant to "Cho phép",
    UiTextKey.MicPermissionMessage to "Cần quyền micro để nhận diện giọng nói.",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "Xóa {count} mục đã chọn? Không thể hoàn tác.",
    UiTextKey.WordBankDeleteConfirm to "Xóa \"{word}\"?",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "Chấp nhận tất cả",
    UiTextKey.FriendsRejectAllButton to "Từ chối tất cả",
    UiTextKey.ChatBlockedCannotSend to "Không thể gửi tin nhắn",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "Mở khóa {name}?",
    UiTextKey.ShopUnlockCost to "Chi phí: {cost} xu",
    UiTextKey.ShopYourCoins to "Xu của tôi: {coins}",
    UiTextKey.ShopUnlockButton to "Mở khóa",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "Ngôn ngữ chính",
    UiTextKey.HelpPrimaryLanguageBody to "• Ngôn ngữ chính dùng cho giải thích học tập\n" +
            "• Chỉ thay đổi được mỗi 30 ngày để nhất quán\n" +
            "• Thay đổi trong cài đặt\n" +
            "• Cài đặt toàn cục cho tất cả trang",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 Mẹo: Để nhận diện tốt hơn, đặt \"Ngôn ngữ nguồn\" sang ngôn ngữ của chữ cần quét.",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "Không thể thay đổi",
    UiTextKey.SettingsUsernameCooldownMessage to "Tên người dùng chỉ thay đổi được mỗi 30 ngày. Còn {days} ngày nữa.",
    UiTextKey.SettingsUsernameCooldownMessageHours to "Tên người dùng chỉ thay đổi được mỗi 30 ngày. Còn {hours} giờ nữa.",
    UiTextKey.SettingsUsernameConfirmTitle to "Xác nhận đổi tên",
    UiTextKey.SettingsUsernameConfirmMessage to "Đổi tên người dùng sẽ ngăn thay đổi trong 30 ngày. Tiếp tục?",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "Mật khẩu do Google quản lý",
    UiTextKey.SpeechListeningLabel to "Đang nghe… hãy nói",
    UiTextKey.QuizLeaveTitle to "Rời khỏi bài kiểm tra?",
    UiTextKey.QuizLeaveMessage to "Câu trả lời của bạn sẽ bị mất.",
    UiTextKey.QuizLeaveConfirm to "Rời đi",
    UiTextKey.QuizLeaveStay to "Ở lại",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "Thêm vào yêu thích",
    UiTextKey.A11yRemoveFavorite to "Xóa khỏi yêu thích",
    UiTextKey.A11yViewFriendProfile to "Xem hồ sơ bạn bè",
    UiTextKey.A11yRefreshAutoDetect to "Làm mới tự phát hiện",
    UiTextKey.A11yInstructions to "Hướng dẫn",
    UiTextKey.A11yClearText to "Xóa văn bản",
    UiTextKey.A11yAddCustomWords to "Thêm từ tùy chỉnh",
    UiTextKey.A11ySpeakOriginal to "Đọc bản gốc",
    UiTextKey.A11ySpeakTranslation to "Đọc bản dịch",
    UiTextKey.A11ySpeakExample to "Đọc ví dụ",
    UiTextKey.A11yCoinRules to "Quy tắc xu",
    UiTextKey.StatusWaiting to "Đang chờ…",
    UiTextKey.ErrorNotLoggedIn to "Chưa đăng nhập",
    UiTextKey.HistoryErrorDeleteFailed to "Xóa không thành công. Vui lòng thử lại.",
    UiTextKey.HistoryErrorRenameFailed to "Đổi tên không thành công. Vui lòng thử lại.",
    UiTextKey.HistoryErrorDeleteSessionFailed to "Không thể xóa phiên. Vui lòng thử lại.",
    UiTextKey.HistoryErrorLoadMoreFailed to "Không thể tải thêm bản ghi.",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "Không thể xóa khỏi yêu thích.",
    UiTextKey.HistoryErrorAddFavoriteFailed to "Không thể thêm vào yêu thích.",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "Không thể lưu phiên vào yêu thích.",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "Không thể xóa phiên khỏi yêu thích.",
    UiTextKey.TtsSpeaking to "Đang đọc…",
    UiTextKey.TtsSpeakingTranslation to "Đang đọc bản dịch…",
    UiTextKey.TtsSpoken to "✓ Đã đọc",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "Lỗi nhận dạng: {detail}",
    UiTextKey.SpeechStatusAutoDetecting to "Đang tự phát hiện ngôn ngữ…",
    UiTextKey.SpeechStatusDetected to "Đã phát hiện: {language}",
    UiTextKey.SpeechStatusDetectedConfidence to "Đã phát hiện: {language} (độ tin cậy {confidence}%)",
    UiTextKey.SpeechStatusEnterText to "Vui lòng nhập hoặc nói văn bản cần dịch.",
    UiTextKey.SpeechStatusLoginRequired to "Cần đăng nhập để sử dụng dịch.",
    UiTextKey.SpeechStatusDetectFailed to "Không phát hiện được ngôn ngữ nguồn. Vui lòng chọn thủ công.",
    UiTextKey.SpeechStatusTranslationError to "Lỗi dịch: {detail}",
    UiTextKey.SpeechStatusScanningImage to "Đang quét văn bản trong ảnh…",
    UiTextKey.SpeechStatusTextExtracted to "Đã trích xuất văn bản thành công",
    UiTextKey.SpeechStatusOcrError to "Lỗi quét ảnh: {detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "Vui lòng nhập hoặc nói văn bản trước.",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "Không phát hiện được ngôn ngữ nguồn để đọc. Vui lòng chọn ngôn ngữ nguồn.",
    UiTextKey.SpeechStatusRefreshed to "Đã làm mới. Tự phát hiện sẽ chạy lại ở lần dịch hoặc đọc tiếp theo.",
    UiTextKey.ContinuousStatusLoginRequired to "Vui lòng đăng nhập để dùng dịch liên tục.",
    UiTextKey.ContinuousStatusPreparingMic to "Đang chuẩn bị micrô…",
    UiTextKey.ContinuousStatusTranslationError to "Lỗi dịch liên tục: {detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} Chế độ liên tục đã dừng để tránh lỗi lặp lại.",
    UiTextKey.ContinuousStatusRecognitionError to "Lỗi nhận dạng liên tục: {detail}",
    UiTextKey.ContinuousStatusStartError to "Không thể bắt đầu chế độ liên tục: {detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "Đã xảy ra lỗi. Vui lòng thử lại.",
    UiTextKey.ErrNoInternet to "Không có kết nối internet. Vui lòng kiểm tra mạng và thử lại.",
    UiTextKey.ErrPermissionDenied to "Bạn không có quyền thực hiện thao tác này.",
    UiTextKey.ErrSessionExpired to "Phiên của bạn đã hết hạn. Vui lòng đăng nhập lại.",
    UiTextKey.ErrItemNotFound to "Không tìm thấy mục được yêu cầu. Có thể mục đã bị xóa.",
    UiTextKey.ErrAccessDenied to "Truy cập bị từ chối.",
    UiTextKey.ErrAlreadyFriends to "Bạn đã là bạn bè với người dùng này.",
    UiTextKey.ErrUserMaybeBlocked to "Không thể hoàn tất thao tác. Người dùng có thể đã bị chặn.",
    UiTextKey.ErrRequestGone to "Lời mời kết bạn này không còn tồn tại.",
    UiTextKey.ErrRequestHandled to "Lời mời này đã được người khác xử lý.",
    UiTextKey.ErrNotAuthorized to "Bạn không được phép thực hiện thao tác này.",
    UiTextKey.ErrTooManyRequests to "Quá nhiều yêu cầu. Vui lòng chờ một lát rồi thử lại.",
    UiTextKey.ErrInvalidInput to "Dữ liệu nhập không hợp lệ. Vui lòng kiểm tra và thử lại.",
    UiTextKey.ErrCannotCompleteNow to "Hiện không thể hoàn tất thao tác.",
    UiTextKey.ErrTimedOut to "Thao tác đã hết thời gian chờ. Vui lòng thử lại.",
    UiTextKey.FriendsMsgRemoved to "Đã xóa bạn bè.",
    UiTextKey.FriendsMsgRemoveFailed to "Không thể xóa bạn bè. Vui lòng kiểm tra kết nối và thử lại.",
    UiTextKey.FriendsMsgRemovedMany to "Đã xóa bạn bè.",
    UiTextKey.FriendsMsgNeedUsername to "Vui lòng đặt tên người dùng trong hồ sơ trước khi quản lý lời mời kết bạn.",
    UiTextKey.FriendsMsgMaxPending to
        "Bạn đã đạt tối đa {limit} lời mời kết bạn đang chờ. Hãy chờ một số lời mời được chấp nhận hoặc hủy bớt " +
            "trước khi gửi thêm.",
    UiTextKey.FriendsMsgRateLimit to
        "Đã vượt giới hạn. Bạn có thể gửi tối đa {limit} lời mời kết bạn mỗi giờ. Hãy thử lại sau khoảng " +
            "{minutes} phút.",
    UiTextKey.FriendsMsgNoteTooLong to "Ghi chú không được vượt quá {max} ký tự",
    UiTextKey.FriendsMsgRequestSent to "Đã gửi lời mời kết bạn! Họ sẽ nhận được thông báo.",
    UiTextKey.FriendsMsgAlreadyFriends to "Bạn đã là bạn bè với người dùng này.",
    UiTextKey.FriendsMsgRequestPending to "Bạn đã có lời mời đang chờ gửi tới người dùng này. Vui lòng chờ họ trả lời.",
    UiTextKey.FriendsMsgProfileMissing to "Không tìm thấy hồ sơ người dùng. Có thể họ đã xóa tài khoản.",
    UiTextKey.FriendsMsgYouBlocked to "Bạn đã chặn người dùng này. Hãy bỏ chặn trước.",
    UiTextKey.FriendsMsgUnableToSend to "Không thể gửi lời mời kết bạn.",
    UiTextKey.FriendsMsgSendFailed to "Gửi lời mời kết bạn thất bại. Vui lòng thử lại.",
    UiTextKey.FriendsMsgAccepted to "Đã chấp nhận lời mời kết bạn! Giờ các bạn đã là bạn bè.",
    UiTextKey.FriendsMsgAcceptGone to "Lời mời này không còn tồn tại — có thể đã bị hủy.",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "Bạn không được phép chấp nhận lời mời này.",
    UiTextKey.FriendsMsgAcceptFailed to "Chấp nhận lời mời thất bại. Vui lòng thử lại.",
    UiTextKey.FriendsMsgDeclined to "Đã từ chối lời mời.",
    UiTextKey.FriendsMsgDeclineGone to "Lời mời này không còn tồn tại.",
    UiTextKey.FriendsMsgDeclineFailed to "Từ chối lời mời thất bại. Vui lòng thử lại.",
    UiTextKey.FriendsMsgCancelled to "Đã hủy lời mời kết bạn.",
    UiTextKey.FriendsMsgCancelGone to "Lời mời này không còn tồn tại — có thể đã được chấp nhận hoặc từ chối.",
    UiTextKey.FriendsMsgCancelFailed to "Hủy lời mời thất bại. Vui lòng thử lại.",
    UiTextKey.FriendsMsgBatchAcceptAll to "Đã chấp nhận tất cả {count} lời mời kết bạn!",
    UiTextKey.FriendsMsgBatchAcceptFailed to "Chấp nhận lời mời thất bại. Vui lòng thử lại.",
    UiTextKey.FriendsMsgBatchAcceptMixed to
        "{success} đã chấp nhận, {failed} thất bại. Vui lòng thử lại các lời mời thất bại.",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to "Đã hủy chấp nhận hàng loạt sau {processed}/{total} lời mời.",
    UiTextKey.FriendsMsgBatchAcceptStopped to "Đã hủy chấp nhận hàng loạt.",
    UiTextKey.FriendsMsgBatchDeclined to "Đã từ chối {count} lời mời.",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "Đã hủy từ chối hàng loạt sau {processed}/{total} lời mời.",
    UiTextKey.FriendsMsgBatchDeclineStopped to "Đã hủy từ chối hàng loạt.",
    UiTextKey.FriendsMsgBlockedRemoved to "Đã chặn người dùng và xóa khỏi bạn bè.",
    UiTextKey.FriendsMsgBlockFailed to "Chặn người dùng thất bại. Vui lòng thử lại.",
    UiTextKey.FriendsMsgBlocked to "Đã chặn người dùng.",
    UiTextKey.FriendsMsgUnblocked to "Đã bỏ chặn người dùng.",
    UiTextKey.FriendsMsgUnblockFailed to "Bỏ chặn người dùng thất bại. Vui lòng thử lại.",
    UiTextKey.ChatMsgLoadFailed to "Tải tin nhắn thất bại. Vui lòng thử lại.",
    UiTextKey.ChatMsgTooLong to "Tin nhắn không được vượt quá {max} ký tự",
    UiTextKey.ChatMsgTooFast to "Bạn đang gửi tin nhắn quá nhanh. Vui lòng chờ một lát.",
    UiTextKey.ChatMsgSendFailed to "Gửi tin nhắn thất bại",
    UiTextKey.ChatMsgTranslateFailed to "Dịch thất bại. Vui lòng thử lại.",
    UiTextKey.MyProfileMsgLoadFailed to "Tải hồ sơ thất bại. Vui lòng thử lại.",
    UiTextKey.MyProfileMsgNeedUsername to "Hãy đặt tên người dùng trước khi công khai hồ sơ.",
    UiTextKey.MyProfileMsgPublic to "Đã đặt hồ sơ thành Công khai",
    UiTextKey.MyProfileMsgPrivate to "Đã đặt hồ sơ thành Riêng tư",
    UiTextKey.MyProfileMsgVisibilityFailed to "Cập nhật chế độ hiển thị thất bại. Vui lòng thử lại.",
    UiTextKey.SharedMsgAdded to "Đã thêm vào bộ sưu tập của bạn",
    UiTextKey.SharedMsgDeleted to "Đã xóa mục",
    UiTextKey.SharedMsgDismissed to "Đã bỏ qua mục",
    UiTextKey.SharedMsgAcceptFailed to "Nhận mục thất bại",
    UiTextKey.SharedMsgDeleteFailed to "Xóa mục thất bại",
    UiTextKey.SharedMsgDismissFailed to "Bỏ qua mục thất bại",
    UiTextKey.SharedMsgNoItemId to "Không có ID mục",
    UiTextKey.SharedMsgLoadFailed to "Tải tài liệu được chia sẻ thất bại. Vui lòng thử lại.",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "Tin nhắn không được để trống",
    UiTextKey.FeedbackMsgTooShort to "Góp ý phải có ít nhất {min} ký tự",
    UiTextKey.FeedbackMsgTooLong to "Góp ý không được vượt quá {max} ký tự",
    UiTextKey.FeedbackMsgRateLimited to "Gần đây bạn đã gửi quá nhiều góp ý. Vui lòng thử lại sau.",
    UiTextKey.FeedbackMsgSubmitFailed to "Không gửi được góp ý. Vui lòng kiểm tra kết nối internet.",
    UiTextKey.ShopMsgLoadFailed to "Không tải được dữ liệu cửa hàng",
    UiTextKey.ShopMsgPurchaseFailed to "Mua thất bại",
    UiTextKey.ShopMsgHistoryExpanded to "Đã mở rộng giới hạn lịch sử lên {limit} bản ghi!",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "Bảng màu đã được mở khóa",
    UiTextKey.ShopMsgUnlockFailed to "Không mở khóa được bảng màu",
    UiTextKey.ShopMsgPaletteUnlocked to "Đã mở khóa bảng màu!",
    UiTextKey.ShopMsgPaletteSelectFailed to "Không đổi được bảng màu. Vui lòng thử lại.",
    UiTextKey.ProfileMsgLoadFailed to "Không tải được hồ sơ",
    UiTextKey.ProfileMsgUsernameTooShort to "Tên người dùng phải có ít nhất {min} ký tự",
    UiTextKey.ProfileMsgUsernameTooLong to "Tên người dùng không được vượt quá {max} ký tự",
    UiTextKey.ProfileMsgUsernameInvalidChars to "Tên người dùng chỉ được chứa chữ cái, số và dấu gạch dưới",
    UiTextKey.ProfileMsgVerifyFailed to "Không thể xác minh trạng thái tài khoản. Vui lòng thử lại.",
    UiTextKey.ProfileMsgUsernameTaken to "Tên người dùng đã có người dùng",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to
        "Đã cập nhật tên người dùng. Danh sách bạn bè có thể cần một lúc để làm mới.",
    UiTextKey.ProfileMsgUsernameUpdated to "Cập nhật tên người dùng thành công",
    UiTextKey.ProfileMsgUpdateFailed to "Không cập nhật được hồ sơ",
    UiTextKey.ProfileMsgSetUsernameFailed to "Không đặt được tên người dùng",
    UiTextKey.ProfileMsgDeleteFailed to "Không xóa được tài khoản",
    UiTextKey.ProfileMsgInvalidPassword to "Sai mật khẩu. Vui lòng thử lại.",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Xác thực lại bằng Google thất bại. Vui lòng thử lại.",
    UiTextKey.ProfileMsgGoogleNoToken to "Đăng nhập Google thất bại: không có mã ID.",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Đăng nhập Google thất bại. Vui lòng thử lại.",
    UiTextKey.ProfileGoogleReauthHint to "Hãy xác thực lại bằng tài khoản Google của bạn để xác nhận.",
    UiTextKey.ProfileContinueWithGoogle to "Tiếp tục với Google",
    UiTextKey.SettingsMsgLanguageSaveFailed to "Không lưu được cài đặt ngôn ngữ. Vui lòng thử lại.",
    UiTextKey.SettingsMsgFontSaveFailed to "Không lưu được cỡ chữ. Vui lòng thử lại.",
    UiTextKey.SettingsMsgThemeSaveFailed to "Không lưu được cài đặt giao diện. Vui lòng thử lại.",
    UiTextKey.SettingsMsgAutoThemeFailed to "Không tắt được giao diện tự động. Vui lòng thử lại.",
    UiTextKey.SettingsMsgVoiceSaveFailed to "Không lưu được cài đặt giọng nói. Vui lòng thử lại.",
    UiTextKey.SettingsMsgNotificationSaveFailed to "Không lưu được cài đặt thông báo. Vui lòng thử lại.",
    UiTextKey.AuthMsgEmailEmpty to "Email không được để trống",
    UiTextKey.AuthMsgEmailInvalid to "Định dạng email không hợp lệ",
    UiTextKey.AuthMsgTooManyLogins to "Quá nhiều lần thử đăng nhập. Vui lòng thử lại sau.",
    UiTextKey.AuthMsgTooManyResets to "Quá nhiều lần thử đặt lại mật khẩu. Vui lòng thử lại sau.",
    UiTextKey.AuthMsgGoogleEmptyToken to "Đăng nhập Google thất bại: mã ID trống.",
    UiTextKey.AuthMsgGoogleNoToken to "Đăng nhập Google thất bại: không nhận được mã ID.",
    UiTextKey.AuthMsgGoogleFailedCode to "Đăng nhập Google thất bại (mã {code}).",
    UiTextKey.AuthMsgGoogleNotConfigured to "Bản dựng này chưa cấu hình đăng nhập Google.",
    UiTextKey.ErrUnknown to "Đã xảy ra lỗi không xác định.",
    UiTextKey.ErrNetworkFailed to "Kết nối mạng thất bại. Vui lòng kiểm tra kết nối internet.",
    UiTextKey.ErrOperationTimedOut to "Thao tác đã hết thời gian chờ. Vui lòng thử lại.",
    UiTextKey.ErrCancelled to "Thao tác đã bị hủy.",
    UiTextKey.ErrUnexpected to "Đã xảy ra lỗi không mong muốn. Vui lòng thử lại.",
    UiTextKey.ErrAuthInvalidEmail to "Địa chỉ email sai định dạng.",
    UiTextKey.ErrAuthWrongPassword to "Sai mật khẩu.",
    UiTextKey.ErrAuthUserNotFound to "Không tìm thấy tài khoản với email này.",
    UiTextKey.ErrAuthUserDisabled to "Tài khoản này đã bị vô hiệu hóa.",
    UiTextKey.ErrAuthTooManyRequests to "Quá nhiều yêu cầu. Vui lòng thử lại sau.",
    UiTextKey.ErrAuthEmailInUse to "Địa chỉ email này đã được một tài khoản khác sử dụng.",
    UiTextKey.ErrAuthFailed to "Xác thực thất bại. Vui lòng thử lại.",
    UiTextKey.ErrDbPermission to "Bạn không có quyền truy cập dữ liệu này.",
    UiTextKey.ErrDbUnavailable to "Dịch vụ hiện không khả dụng. Vui lòng thử lại sau.",
    UiTextKey.ErrDbGeneric to "Lỗi cơ sở dữ liệu. Vui lòng thử lại.",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "Không thể tải tài liệu học tập.",
    UiTextKey.LearningMsgSheetLoadFailed to "Không thể tải tài liệu học tập.",
    UiTextKey.LearningMsgSheetGenerateCancelled to "Đã hủy tạo tài liệu học tập.",
    UiTextKey.LearningMsgSheetGenerateFailed to "Không thể tạo tài liệu học tập. Vui lòng thử lại.",
    UiTextKey.LearningMsgQuizParseIncomplete to "Bài kiểm tra chỉ có {parsed}/{total} câu hỏi. Vui lòng tạo lại.",
    UiTextKey.LearningMsgQuizGenerateCancelled to "Đã hủy tạo bài kiểm tra.",
    UiTextKey.LearningMsgQuizGenerateFailed to "Không thể tạo bài kiểm tra. Vui lòng thử lại.",
    UiTextKey.LearningMsgShareNotReady to "Nội dung tài liệu chưa sẵn sàng. Vui lòng đợi tải xong.",
    UiTextKey.QuizMsgNotGenerated to "Chưa có bài kiểm tra nào được tạo.",
    UiTextKey.QuizMsgCorrupted to "Bài kiểm tra đã lưu bị hỏng. Vui lòng tạo lại.",
    UiTextKey.QuizMsgLoadFailed to "Không thể tải bài kiểm tra.",
    UiTextKey.QuizMsgSubmitFailed to "Không thể nộp bài kiểm tra. Vui lòng thử lại.",
    UiTextKey.ShareMsgFailed to "Không thể chia sẻ. Vui lòng thử lại.",
    UiTextKey.WordBankMsgLoadFailed to "Không thể tải ngân hàng từ.",
    UiTextKey.WordBankMsgDeleteFailed to "Không thể xóa từ. Vui lòng thử lại.",
    UiTextKey.WordBankMsgNeedMoreRecords to "Cần thêm {count} bản ghi để làm mới ngân hàng từ",
    UiTextKey.WordBankMsgNoHistory to "Không có lịch sử dịch cho ngôn ngữ này",
    UiTextKey.WordBankMsgGenerateFailed to "Không thể tạo ngân hàng từ. Vui lòng thử lại.",
    UiTextKey.WordBankMsgShareIncomplete to "Dữ liệu từ chưa đầy đủ. Hãy làm mới và thử lại.",
    UiTextKey.CustomWordsMsgOriginalRequired to "Từ gốc là bắt buộc",
    UiTextKey.CustomWordsMsgOriginalTooLong to "Từ gốc không được vượt quá {max} ký tự",
    UiTextKey.CustomWordsMsgTranslatedRequired to "Từ đã dịch là bắt buộc",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "Từ đã dịch không được vượt quá {max} ký tự",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "Phát âm không được vượt quá {max} ký tự",
    UiTextKey.CustomWordsMsgExampleTooLong to "Ví dụ không được vượt quá {max} ký tự",
    UiTextKey.CustomWordsMsgDuplicate to "Từ này đã có trong ngân hàng từ tùy chỉnh của bạn",
    UiTextKey.CustomWordsMsgAddFailed to "Không thể thêm từ",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "Yêu cầu cập nhật ngôn ngữ không hợp lệ",
    UiTextKey.CustomWordsMsgTranslateFailed to "Dịch thất bại: {detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "Không thể cập nhật ngôn ngữ của từ",
    UiTextKey.CustomWordsMsgLoadFailed to "Không thể tải từ tùy chỉnh",
    UiTextKey.FavoritesMsgLoadFailed to "Không thể tải mục yêu thích",
    UiTextKey.FavoritesMsgLoadMoreFailed to "Không thể tải thêm mục yêu thích",
    UiTextKey.FavoritesMsgRefreshFailed to "Không thể làm mới mục yêu thích",
    UiTextKey.FavoritesMsgRemoveFailed to "Không thể xóa mục yêu thích",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "Không thể xóa các mục đã chọn",
    UiTextKey.FavoritesLoadMore to "Tải thêm",
    UiTextKey.A11yConfirmDelete to "Xác nhận xóa",
    UiTextKey.A11yDeleteMode to "Chế độ xóa",
    UiTextKey.A11yExpand to "Mở rộng",
    UiTextKey.A11yCollapse to "Thu gọn",
    UiTextKey.EmptyNoHistoryTitle to "Chưa có lịch sử",
    UiTextKey.EmptyNoFavoritesTitle to "Chưa có mục yêu thích",
    UiTextKey.EmptyNoLearningTitle to "Chưa có tài liệu học tập",
    UiTextKey.EmptySharedItemsMessage to "Chưa có mục nào được chia sẻ với bạn",
    UiTextKey.SharedMaterialLoadingContent to "Đang tải nội dung...",
    UiTextKey.HelpVersionTemplate to "Phiên bản: {version}",
    UiTextKey.NavSignInToUse to "Đăng nhập để dùng {feature}.",
    UiTextKey.NavSignInAction to "Đăng nhập",
    UiTextKey.NavTabLocked to "Đã khóa",
    UiTextKey.HomeRecentTitle to "Bản dịch gần đây",
    UiTextKey.HomeRecentEmpty to "Các bản dịch mới nhất của bạn sẽ hiện ở đây.",
    UiTextKey.HomeSeeAll to "Xem tất cả",
    UiTextKey.HomeQuickActionsTitle to "Bắt đầu dịch",
    UiTextKey.HomeGuestTitle to "Đăng nhập để dùng thêm",
    UiTextKey.TranslateSwapLanguages to "Đổi ngôn ngữ",
    UiTextKey.TranslateShare to "Chia sẻ",
    UiTextKey.TranslateSaveFavorite to "Lưu vào yêu thích",
    UiTextKey.TranslateAddToWords to "Thêm vào từ của tôi",
    UiTextKey.TranslateCopied to "Đã sao chép",
    UiTextKey.TranslateSavedFavorite to "Đã lưu vào yêu thích",
    UiTextKey.TranslateAlreadyFavorite to "Đã có trong yêu thích",
    UiTextKey.TranslateAddedToWords to "Đã thêm vào từ của tôi",
    UiTextKey.TranslateFavoritesFull to "Mục yêu thích đã đầy. Hãy xóa một mục để lưu mục khác.",
    UiTextKey.TranslateAutoTranslate to "Dịch sau khi nói",
    UiTextKey.FavoritesAddNote to "Thêm ghi chú",
    UiTextKey.FavoritesEditNote to "Sửa ghi chú",
    UiTextKey.FavoritesNoteLabel to "Ghi chú",
    UiTextKey.FavoritesNoteSaved to "Đã lưu ghi chú",
    UiTextKey.FavoritesNoteSaveFailed to "Không thể lưu ghi chú. Vui lòng thử lại.",
    UiTextKey.FavoritesFilterAll to "Tất cả",
    UiTextKey.QuizFeedbackCorrect to "Chính xác!",
    UiTextKey.QuizFeedbackWrong to "Chưa đúng",
    UiTextKey.QuizStateCorrectAnswer to "Đáp án đúng",
    UiTextKey.QuizStateWrongAnswer to "Đáp án sai",
    UiTextKey.QuizUnansweredTitle to "Có câu hỏi chưa trả lời",
    UiTextKey.QuizUnansweredMessage to "Có {count} câu chưa trả lời. Các câu này sẽ tính là sai.",
    UiTextKey.QuizSubmitAnyway to "Vẫn nộp bài",
    UiTextKey.QuizGoToUnanswered to "Trả lời tiếp",
    UiTextKey.QuizResultExcellent to "Xuất sắc!",
    UiTextKey.QuizResultGood to "Cố gắng tốt!",
    UiTextKey.QuizResultKeepPractising to "Tiếp tục luyện tập!",
    UiTextKey.QuizPracticeWrong to "Luyện câu trả lời sai",
    UiTextKey.QuizPracticeNoCoins to "Vòng luyện tập: không nhận xu.",
    UiTextKey.LearningSheetStartQuiz to "Bắt đầu bài kiểm tra",
    UiTextKey.LearningCardCountTemplate to "{count} bản dịch",
    UiTextKey.LearningCardWaitOther to "Đang tạo một trang khác. Vui lòng chờ.",
    UiTextKey.LearningCardReadyFirst to "Sẵn sàng tạo trang học đầu tiên.",
    UiTextKey.LearningCardReadyRegen to "Đã đủ bản dịch mới cho trang học mới.",
    UiTextKey.LearningCardOpenSheet to "Mở trang học",
    UiTextKey.ReviewTitle to "Ôn tập",
    UiTextKey.ReviewShowAnswer to "Hiện đáp án",
    UiTextKey.ReviewGradeAgain to "Lại",
    UiTextKey.ReviewGradeHard to "Khó",
    UiTextKey.ReviewGradeGood to "Tốt",
    UiTextKey.ReviewGradeEasy to "Dễ",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} ngày",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "Mới",
    UiTextKey.ReviewTapToFlip to "Chạm vào thẻ để xem đáp án",
    UiTextKey.ReviewListen to "Nghe",
    UiTextKey.ReviewEmptyTitle to "Chưa có từ để ôn tập",
    UiTextKey.ReviewEmptyMessage to "Hãy tạo ngân hàng từ hoặc thêm từ của bạn trước.",
    UiTextKey.ReviewOpenWordBank to "Mở ngân hàng từ",
    UiTextKey.ReviewCaughtUpTitle to "Đã ôn xong!",
    UiTextKey.ReviewCaughtUpTomorrow to "Quay lại vào ngày mai cho lần ôn tiếp theo.",
    UiTextKey.ReviewCaughtUpTemplate to "Lần ôn tiếp theo sau {days} ngày.",
    UiTextKey.ReviewFinishedTitle to "Đã xong phiên",
    UiTextKey.ReviewFinishedTemplate to "Số thẻ đã ôn: {count}",
    UiTextKey.ReviewLoadError to "Không tải được từ của bạn. Kiểm tra kết nối và thử lại.",
    UiTextKey.ReviewDoneButton to "Xong",
    UiTextKey.LearningCardReview to "Ôn từ vựng",
    UiTextKey.ReviewAnswerLabel to "Nghĩa",
    UiTextKey.ReviewGradePrompt to "Bạn nhớ nó tốt đến mức nào?",
    UiTextKey.StatsTitle to "Tiến độ của bạn",
    UiTextKey.StatsCurrentStreak to "Chuỗi hiện tại",
    UiTextKey.StatsBestStreak to "Chuỗi dài nhất",
    UiTextKey.StatsToday to "Hôm nay",
    UiTextKey.StatsDaysUnit to "ngày",
    UiTextKey.StatsDailyGoalTitle to "Mục tiêu hằng ngày",
    UiTextKey.StatsDailyGoalHint to "Mỗi bản dịch, thẻ ôn tập và câu trả lời trắc nghiệm được tính là 1.",
    UiTextKey.StatsWeekTitle to "7 ngày qua",
    UiTextKey.StatsWeekSummaryTemplate to "{count} hoạt động trong 7 ngày qua",
    UiTextKey.StatsCalendarTitle to "12 tuần qua",
    UiTextKey.StatsCalendarSummaryTemplate to "Hoạt động {count} trong 84 ngày qua",
    UiTextKey.StatsCalendarLess to "Ít",
    UiTextKey.StatsCalendarMore to "Nhiều",
    UiTextKey.StatsQuizTitle to "Điểm trắc nghiệm",
    UiTextKey.StatsQuizEmpty to "Hoàn thành một bài trắc nghiệm để xem điểm tại đây.",
    UiTextKey.StatsQuizSummaryTemplate to "Điểm gần nhất {latest}%, trung bình {average}%",
    UiTextKey.StatsLanguagesTitle to "Bản dịch theo ngôn ngữ",
    UiTextKey.StatsLanguagesEmpty to "Chưa có bản dịch nào.",
    UiTextKey.HomeTodayTitle to "Mục tiêu hôm nay",
    UiTextKey.HomeGoalTemplate to "Đã xong {done}/{goal}",
    UiTextKey.HomeGoalReached to "Đã đạt mục tiêu. Làm tốt lắm!",
    UiTextKey.HomeStreakTemplate to "Chuỗi ngày: {days}",
    UiTextKey.HomeSeeProgress to "Xem tiến độ",
    UiTextKey.WordBankSearchHint to "Tìm từ",
    UiTextKey.WordBankClearSearch to "Xóa tìm kiếm",
    UiTextKey.WordBankFilterAll to "Tất cả",
    UiTextKey.WordBankLevelBeginner to "Sơ cấp",
    UiTextKey.WordBankLevelIntermediate to "Trung cấp",
    UiTextKey.WordBankLevelAdvanced to "Nâng cao",
    UiTextKey.WordBankShowingTemplate to "{shown}/{total} từ",
    UiTextKey.WordBankClearFilters to "Xóa bộ lọc",
    UiTextKey.ChatDateToday to "Hôm nay",
    UiTextKey.ChatDateYesterday to "Hôm qua",
    UiTextKey.ChatHideOriginal to "Ẩn bản gốc",
    UiTextKey.ChatJumpToLatest to "Đến tin nhắn mới nhất",
    UiTextKey.ChatEmptyHint to "Mẹo: nhấn Dịch để đọc tin nhắn của bạn bè bằng ngôn ngữ của bạn.",
    UiTextKey.ShareNewLabel to "Mới",
    UiTextKey.ShareAddToMyWords to "Thêm vào từ của tôi",
    UiTextKey.FriendsSearchHint to "Tìm người theo tên người dùng",
    UiTextKey.FriendsMoreOptions to "Tùy chọn khác cho {username}",
    UiTextKey.FriendsRemoveSelectedTemplate to "Xóa ({count})",
    UiTextKey.ShareSendToFriend to "Gửi cho bạn bè",
    UiTextKey.ShareSentTemplate to "Đã gửi cho {username}",
    UiTextKey.SettingsAccountTitle to "Tài khoản",
    UiTextKey.SettingsAppearanceTitle to "Giao diện",
    UiTextKey.SettingsLearningTitle to "Học tập",
    UiTextKey.SettingsAppearanceGuestDesc to "Chỉ lưu trên thiết bị này. Đăng nhập để lưu vào tài khoản của bạn.",
    UiTextKey.A11yShowPassword to "Hiện mật khẩu",
    UiTextKey.A11yHidePassword to "Ẩn mật khẩu",
    UiTextKey.A11yLoading to "Đang tải",
    UiTextKey.PermissionOpenSettings to "Mở cài đặt",
    UiTextKey.PermissionBlockedMessage to "Quyền này đang tắt. Mở Cài đặt, vào Quyền và cho phép.",
    UiTextKey.MicPermissionTitle to "Dùng micrô",
    UiTextKey.NotifPermissionTitle to "Bật thông báo?",
    UiTextKey.NotifPermissionMessage to "Nhận thông báo khi bạn bè gửi cho bạn tin nhắn, lời mời kết bạn hoặc mục " +
            "được chia sẻ. Bạn có thể tắt bất cứ lúc nào trong cài đặt điện thoại.",
    UiTextKey.ActionNotNow to "Để sau",
    UiTextKey.OnboardingLanguageTitle to "Chọn ngôn ngữ của bạn",
    UiTextKey.OnboardingLanguageDesc to "Ứng dụng sẽ hiển thị chữ bằng ngôn ngữ này. Bạn có thể đổi sau trong Cài đặt.",
    UiTextKey.OnboardingPageIndicator to "Trang {current} / {total}",
    UiTextKey.ShopCoinsHowTitle to "Cách kiếm xu",
    UiTextKey.ShopCoinsSpendLine to "• Dùng xu ở đây để xem thêm bản ghi lịch sử và mở khóa chủ đề màu mới",
    UiTextKey.ErrSpeechTimedOut to "Hết thời gian nhận dạng. Vui lòng thử lại.",
    UiTextKey.ErrSpeechNoMatch to "Không phát hiện giọng nói. Hãy nói rõ ràng và thử lại.",
    UiTextKey.ErrSpeechBadRequest to "Yêu cầu không hợp lệ. Vui lòng kiểm tra cài đặt.",
    UiTextKey.ErrSpeechFailed to "Nhận dạng giọng nói thất bại. Vui lòng thử lại.",
    UiTextKey.ErrTranslationTimedOut to "Hết thời gian dịch. Vui lòng thử lại.",
    UiTextKey.ErrServiceBusy to "Dịch vụ tạm thời không khả dụng. Vui lòng thử lại sau.",
    UiTextKey.ErrTranslationUnavailable to "Dịch vụ dịch không khả dụng. Vui lòng khởi động lại ứng dụng và thử lại.",
    UiTextKey.ErrTranslationInvalidInput to "Dữ liệu nhập không hợp lệ. Vui lòng kiểm tra văn bản và thử lại.",
    UiTextKey.ErrTranslationFailed to "Dịch thất bại. Vui lòng thử lại.",
    UiTextKey.ErrLanguageNotSupported to "Ngôn ngữ đã chọn không được hỗ trợ.",
    UiTextKey.ErrOcrNoText to "Không phát hiện văn bản trong ảnh. Hãy thử ảnh rõ nét hơn.",
    UiTextKey.ErrOcrLoadFailed to "Không thể tải ảnh. Vui lòng thử lại.",
    UiTextKey.ErrOcrFailed to "Nhận dạng ảnh thất bại. Vui lòng thử lại.",
    UiTextKey.ErrTtsFailed to "Tổng hợp giọng nói thất bại. Vui lòng thử lại.",
    UiTextKey.ErrTtsNoText to "Không có văn bản để đọc.",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "Ngôn ngữ ngoại tuyến",
    UiTextKey.OfflineLanguagesRowDesc to "Dịch văn bản đã nhập khi không có mạng",
    UiTextKey.OfflineLanguagesIntro to "Tải một ngôn ngữ xuống để dịch văn bản đã nhập khi không có mạng. Giọng nói và đọc to vẫn " +
        "cần mạng.",
    UiTextKey.OfflineLangChinese to "Tiếng Trung (Quảng Đông, Phồn thể, Giản thể)",
    UiTextKey.OfflineLangEnglishNote to "Cần cho mọi ngôn ngữ ngoại tuyến",
    UiTextKey.OfflinePackSize to "Khoảng {size} MB",
    UiTextKey.OfflinePackDownload to "Tải xuống",
    UiTextKey.OfflinePackDownloading to "Đang tải xuống…",
    UiTextKey.OfflinePackWaitingWifi to "Đang chờ Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "Đã tải xuống",
    UiTextKey.OfflinePackFailed to "Tải xuống thất bại",
    UiTextKey.OfflinePackDeleteTitle to "Xóa {language}?",
    UiTextKey.OfflinePackDeleteMessage to "Bạn có thể tải xuống lại sau.",
    UiTextKey.OfflinePackDeleteFailed to "Không xóa được ngôn ngữ. Vui lòng thử lại.",
    UiTextKey.OfflineWifiOnly to "Chỉ tải xuống qua Wi-Fi",
    UiTextKey.OfflineCantoneseNote to "Khi không có mạng, tiếng Quảng Đông sẽ cho ra tiếng Trung viết chuẩn bằng chữ Hồng Kông, " +
        "không phải tiếng Quảng Đông viết.",
    UiTextKey.OfflineByGoogle to "Bản dịch ngoại tuyến của Google",
    UiTextKey.OfflineNeedsInternet to "Cần mạng",
    UiTextKey.OfflinePackMissing to "Để dịch cặp ngôn ngữ này khi không có mạng, hãy tải các ngôn ngữ của nó trong Ngôn ngữ ngoại tuyến.",
    UiTextKey.OfflineNeedSourceLanguage to "Khi không có mạng, vui lòng chọn ngôn ngữ nguồn.",
    UiTextKey.OfflineLanguageNotAvailable to "Khi không có mạng, chỉ có thể dịch tiếng Anh, tiếng Trung và tiếng Nhật.",
    UiTextKey.OfflineTranslationFailed to "Dịch ngoại tuyến thất bại. Vui lòng thử lại.",
    UiTextKey.HelpOfflineBody to "Văn bản đã nhập có thể được dịch khi không có mạng sau khi bạn tải ngôn ngữ trong Cài đặt " +
        "> Ngôn ngữ ngoại tuyến. Kết quả ngoại tuyến kém chính xác hơn, và tiếng Quảng Đông cho ra " +
        "tiếng Trung viết chuẩn. Giọng nói và đọc to vẫn cần mạng. Bản dịch ngoại tuyến của Google.",
    UiTextKey.OfflineWifiOnlyActiveNote to "Các bản tải xuống đã bắt đầu vẫn giữ cài đặt cũ; thay đổi áp dụng cho lần tải mới.",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "Dịch ảnh",
    UiTextKey.PhotoReading to "Đang đọc chữ…",
    UiTextKey.PhotoTranslating to "Đang dịch…",
    UiTextKey.PhotoShowTranslated to "Bản dịch",
    UiTextKey.PhotoShowOriginal to "Bản gốc",
    UiTextKey.PhotoTextList to "Danh sách văn bản",
    UiTextKey.PhotoShowPhoto to "Hiện ảnh",
    UiTextKey.PhotoTapHint to "Chạm vào một khối để sao chép, nghe hoặc lưu.",
    UiTextKey.PhotoTranslationLabel to "Bản dịch",
    UiTextKey.PhotoUseAllText to "Dùng toàn bộ văn bản trong Dịch",
    UiTextKey.PhotoUseInTranslate to "Dùng trong Dịch",
    UiTextKey.PhotoSaveToHistory to "Lưu vào lịch sử",
    UiTextKey.PhotoSavedToHistory to "Đã lưu vào lịch sử",
    UiTextKey.PhotoSaveFailed to "Không lưu được. Vui lòng thử lại.",
    UiTextKey.PhotoSaveNeedsLanguage to "Hãy chọn ngôn ngữ nguồn để lưu.",
    UiTextKey.PhotoTranslateFailed to "Không dịch được ảnh này. Vui lòng thử lại.",
    UiTextKey.HelpPhotoBody to
        "Chụp hoặc chọn ảnh trong Dịch để xem bản dịch ngay trên ảnh." +
        " Chuyển giữa Bản dịch và Bản gốc, chụm hai ngón để phóng to " +
        "và chạm vào một khối để sao chép, nghe, lưu hoặc sử dụng. " +
        "Danh sách văn bản hiển thị mọi khối dưới dạng chữ. Chữ trên " +
        "nền cong hoặc rối có thể không được che gọn.",
)
