package com.translator.TalknLearn.model.ui

/**
 * Indonesian (id-ID) UI text map — Antarmuka dalam Bahasa Indonesia.
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val IdIdUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "Gunakan mikrofon",
    UiTextKey.CopyButton to "Salin",
    UiTextKey.SpeakScriptButton to "Baca teks asli",
    UiTextKey.TranslateButton to "Terjemahkan",
    UiTextKey.CopyTranslationButton to "Salin terjemahan",
    UiTextKey.SpeakTranslationButton to "Baca terjemahan",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "Bahasa aplikasi",
    UiTextKey.DetectLanguageLabel to "Deteksi bahasa",
    UiTextKey.TranslateToLabel to "Terjemahkan ke",

    // Language names
    UiTextKey.LangEnUs to "Inggris",
    UiTextKey.LangZhHk to "Kanton",
    UiTextKey.LangJaJp to "Jepang",
    UiTextKey.LangZhCn to "Tionghoa (Sederhana)",
    UiTextKey.LangFrFr to "Prancis",
    UiTextKey.LangDeDe to "Jerman",
    UiTextKey.LangKoKr to "Korea",
    UiTextKey.LangEsEs to "Spanyol",
    UiTextKey.LangIdId to "Indonesia",
    UiTextKey.LangViVn to "Vietnam",
    UiTextKey.LangThTh to "Thai",
    UiTextKey.LangFilPh to "Filipino",
    UiTextKey.LangMsMy to "Melayu",
    UiTextKey.LangPtBr to "Portugis",
    UiTextKey.LangItIt to "Italia",
    UiTextKey.LangRuRu to "Rusia",

    // Navigation
    UiTextKey.NavHistory to "Riwayat",
    UiTextKey.NavLogin to "Masuk",
    UiTextKey.NavLogout to "Keluar",
    UiTextKey.NavBack to "Kembali",
    UiTextKey.ActionCancel to "Batal",
    UiTextKey.ActionDelete to "Hapus",
    UiTextKey.ActionOpen to "Buka",
    UiTextKey.ActionName to "Namai",
    UiTextKey.ActionSave to "Simpan",
    UiTextKey.ActionConfirm to "Konfirmasi",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "Ketik di sini atau gunakan mikrofon...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "Halaman sebelumnya",
    UiTextKey.PaginationNextLabel to "Halaman berikutnya",
    UiTextKey.PaginationPageLabelTemplate to "Halaman {page} dari {total}",

    // Toast
    UiTextKey.DisableText to "Masuk untuk menerjemahkan dan menyimpan riwayat.",

    // Error
    UiTextKey.ErrorRetryButton to "Coba lagi",

    // Shop
    UiTextKey.ShopTitle to "Toko",
    UiTextKey.ShopCoinBalance to "Koin saya",
    UiTextKey.ShopHistoryExpansionTitle to "Perluasan riwayat",
    UiTextKey.ShopHistoryExpansionDesc to "Perluas batas riwayat Anda untuk melihat lebih banyak terjemahan.",
    UiTextKey.ShopCurrentLimit to "Batas saat ini: {limit} entri",
    UiTextKey.ShopMaxLimit to "Batas maksimum:",
    UiTextKey.ShopBuyHistoryExpansion to "Beli (+{increment} entri, {cost} koin)",
    UiTextKey.ShopInsufficientCoins to "Koin tidak cukup",
    UiTextKey.ShopMaxLimitReached to "Batas maksimum tercapai",
    UiTextKey.ShopHistoryExpandedTitle to "Berhasil diperluas!",
    UiTextKey.ShopHistoryExpandedMessage to "Batas riwayat Anda sekarang {limit} entri! Anda dapat melihat lebih banyak terjemahan!",
    UiTextKey.ShopColorPaletteTitle to "Tema warna",
    UiTextKey.ShopColorPaletteDesc to "Pilih tema warna Anda, 10 koin per tema",
    UiTextKey.ShopEntry to "Toko",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "Pengaturan suara",
    UiTextKey.VoiceSettingsDesc to "Pilih suara pembacaan untuk setiap bahasa.",

    // Instructions
    UiTextKey.SpeechInstructions to "Ketuk mikrofon untuk pengenalan suara, lalu terjemahkan. Jika deteksi otomatis tidak diperbarui setelah mengganti teks atau bahasa, ketuk segarkan di kanan atas.",
    UiTextKey.HomeInstructions to "Pilih fitur untuk memulai.",
    UiTextKey.ContinuousInstructions to "Pilih dua bahasa dan mulai mode percakapan.",

    // Home
    UiTextKey.HomeTitle to "Terjemahan Instan",
    UiTextKey.HelpTitle to "Bantuan",
    UiTextKey.SpeechTitle to "Terjemahan Cepat",
    UiTextKey.HomeStartButton to "Mulai terjemahan",

    // Help
    UiTextKey.HelpCurrentTitle to "Fitur saat ini",
    UiTextKey.HelpCautionTitle to "Perhatian",
    UiTextKey.HelpCurrentFeatures to "Fitur saat ini:\n" +
            "  • Terjemahan Cepat: pengenalan suara dan terjemahan\n" +
            "  • Percakapan Langsung: terjemahan suara dua arah\n" +
            "  • Riwayat: lihat terjemahan sebelumnya\n" +
            "  • Materi Belajar: buat kosakata dan kuis\n\n" +
            "Terjemahan:\n" +
            "  • Pengenalan suara Azure AI\n" +
            "  • Layanan terjemahan Azure\n",
    UiTextKey.HelpCaution to "Perhatian:\n" +
            "  • Pengenalan suara memerlukan koneksi internet\n" +
            "  • Cache terjemahan lokal tersedia offline\n" +
            "  • Verifikasi terjemahan penting dengan profesional\n\n" +
            "Akun dan data:\n" +
            "  • Riwayat, pembelajaran, dan koin memerlukan login\n" +
            "  • Data disimpan dengan aman di Firebase Firestore\n\n" +
            "Pemecahan masalah:\n" +
            "  • Jika tidak ada yang berfungsi, mulai ulang aplikasi\n",
    UiTextKey.HelpNotesTitle to "Tips",
    UiTextKey.HelpNotes to "💡 Tips penggunaan:\n\n" +
            "Untuk terjemahan terbaik:\n" +
            "  • Bicara dengan jelas dan kecepatan sedang\n" +
            "  • Kurangi kebisingan untuk pengenalan lebih baik\n" +
            "  • Terjemahan cepat cocok untuk frasa pendek\n\n" +
            "Bahasa aplikasi:\n" +
            "  • Bahasa default: Inggris, lebih banyak bahasa oleh AI\n" +
            "  • Versi Kanton diterjemahkan secara manual\n" +
            "Pembaruan dan umpan balik:\n" +
            "  • Versi aplikasi di Pengaturan → Tentang\n" +
            "  • Kirim umpan balik di Pengaturan → Umpan Balik\n",

    // Feedback
    UiTextKey.FeedbackTitle to "Umpan Balik",
    UiTextKey.FeedbackDesc to "Terima kasih atas umpan balik Anda! Bagikan saran, bug, atau penilaian.",
    UiTextKey.FeedbackMessagePlaceholder to "Ketik umpan balik Anda...",
    UiTextKey.FeedbackSubmitButton to "Kirim",
    UiTextKey.FeedbackSubmitting to "Mengirim...",
    UiTextKey.FeedbackSuccessTitle to "Terima kasih!",
    UiTextKey.FeedbackSuccessMessage to "Umpan balik Anda berhasil dikirim. Terima kasih!",
    UiTextKey.FeedbackErrorTitle to "Gagal mengirim",
    UiTextKey.FeedbackErrorMessage to "Gagal mengirim. Periksa koneksi Anda dan coba lagi.",
    UiTextKey.FeedbackMessageRequired to "Silakan tulis umpan balik Anda.",

    // Continuous mode
    UiTextKey.ContinuousTitle to "Percakapan Langsung",
    UiTextKey.ContinuousStartButton to "Mulai percakapan",
    UiTextKey.ContinuousStopButton to "Hentikan rekaman",
    UiTextKey.ContinuousStartScreenButton to "Percakapan Langsung",
    UiTextKey.ContinuousPersonALabel to "A berbicara",
    UiTextKey.ContinuousPersonBLabel to "B berbicara",
    UiTextKey.ContinuousCurrentStringLabel to "Teks saat ini:",
    UiTextKey.ContinuousSpeakerAName to "Orang A",
    UiTextKey.ContinuousSpeakerBName to "Orang B",
    UiTextKey.ContinuousTranslationSuffix to " · Terjemahan",
    UiTextKey.ContinuousPreparingMicText to "Menyiapkan mikrofon...(jangan bicara)",
    UiTextKey.ContinuousTranslatingText to "Menerjemahkan...",

    // History
    UiTextKey.HistoryTitle to "Riwayat",
    UiTextKey.HistoryTabDiscrete to "Terjemahan Cepat",
    UiTextKey.HistoryTabContinuous to "Percakapan Langsung",
    UiTextKey.HistoryNoContinuousSessions to "Belum ada sesi percakapan.",
    UiTextKey.HistoryNoDiscreteRecords to "Belum ada catatan terjemahan.",
    UiTextKey.DialogDeleteRecordTitle to "Hapus catatan?",
    UiTextKey.DialogDeleteRecordMessage to "Tindakan ini tidak dapat dibatalkan.",
    UiTextKey.DialogDeleteSessionTitle to "Hapus percakapan?",
    UiTextKey.DialogDeleteSessionMessage to "Semua catatan dalam percakapan ini akan dihapus. Tidak dapat dibatalkan.",
    UiTextKey.HistoryDeleteSessionButton to "Hapus",
    UiTextKey.HistoryNameSessionTitle to "Namai",
    UiTextKey.HistorySessionNameLabel to "Nama percakapan",
    UiTextKey.HistorySessionTitleTemplate to "Percakapan {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} entri",

    // Filter
    UiTextKey.FilterDropdownDefault to "Semua bahasa",
    UiTextKey.FilterTitle to "Filter riwayat",
    UiTextKey.FilterLangDrop to "Bahasa",
    UiTextKey.FilterKeyword to "Kata kunci",
    UiTextKey.FilterApply to "Terapkan",
    UiTextKey.FilterCancel to "Batal",
    UiTextKey.FilterClear to "Hapus filter",
    UiTextKey.FilterHistoryScreenTitle to "Filter",

    // Auth
    UiTextKey.AuthLoginTitle to "Masuk",
    UiTextKey.AuthRegisterTitle to "Daftar (dijeda)",
    UiTextKey.AuthLoginHint to "Gunakan email dan kata sandi terdaftar Anda.",
    UiTextKey.AuthRegisterRules to "Pendaftaran dijeda selama pengembangan.\nCatatan: Email tidak valid akan mencegah pemulihan kata sandi.\n" +
            "Aturan pendaftaran:\n" +
            "• Format email valid (cth. nama@contoh.com)\n" +
            "• Kata sandi minimal 8 karakter\n" +
            "• Konfirmasi harus cocok",
    UiTextKey.AuthEmailLabel to "Email",
    UiTextKey.AuthPasswordLabel to "Kata sandi",
    UiTextKey.AuthConfirmPasswordLabel to "Konfirmasi kata sandi",
        UiTextKey.AuthLoginButton to "Masuk",
        UiTextKey.AuthGoogleSignInButton to "Masuk dengan Google",
    UiTextKey.AuthRegisterButton to "Daftar",
    UiTextKey.AuthToggleToRegister to "Belum punya akun? Daftar (dijeda)",
    UiTextKey.AuthToggleToLogin to "Sudah punya akun? Masuk",
    UiTextKey.AuthErrorPasswordsMismatch to "Kata sandi tidak cocok.",
    UiTextKey.AuthErrorPasswordTooShort to "Kata sandi minimal 8 karakter.",
    UiTextKey.AuthRegistrationDisabled to "Pendaftaran dijeda selama pengembangan.",
    UiTextKey.AuthResetEmailSent to "Email pemulihan terkirim (jika ada). Periksa kotak masuk.",

    // Password reset
    UiTextKey.ForgotPwText to "Lupa kata sandi?",
    UiTextKey.ResetPwTitle to "Pulihkan kata sandi",
    UiTextKey.ResetPwText to "Masukkan email akun Anda. Kami akan mengirim tautan pemulihan.\nPastikan email yang terdaftar.\n",
    UiTextKey.ResetSendingText to "Mengirim...",
    UiTextKey.ResetSendText to "Kirim email pemulihan",

    // Settings
    UiTextKey.SettingsTitle to "Pengaturan",
    UiTextKey.SettingsPrimaryLanguageTitle to "Bahasa utama",
    UiTextKey.SettingsPrimaryLanguageDesc to "Digunakan untuk penjelasan dan saran pembelajaran",
    UiTextKey.SettingsPrimaryLanguageLabel to "Bahasa utama",
    UiTextKey.SettingsFontSizeTitle to "Ukuran font",
    UiTextKey.SettingsFontSizeDesc to "Sesuaikan ukuran teks untuk kenyamanan membaca (sinkronisasi antar perangkat)",
    UiTextKey.SettingsScaleTemplate to "Ukuran: {pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} koin",
    UiTextKey.SettingsColorSelectButton to "Pilih",
    UiTextKey.SettingsColorInUse to "Dipakai",
    UiTextKey.SettingsPreviewHeadline to "Judul: Pratinjau teks besar",
    UiTextKey.SettingsPreviewBody to "Isi: Pratinjau teks normal",
    UiTextKey.SettingsPreviewLabel to "Label: Pratinjau teks kecil",
    UiTextKey.SettingsAboutTitle to "Tentang",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "Sudah masuk, pengaturan disimpan dan disinkronkan otomatis.",
    UiTextKey.SettingsThemeTitle to "Tema",
    UiTextKey.SettingsThemeSystem to "Sistem",
    UiTextKey.SettingsThemeLight to "Terang",
    UiTextKey.SettingsThemeDark to "Gelap",
    UiTextKey.SettingsThemeScheduled to "Terjadwal",
    UiTextKey.SettingsResetPW to "Pulihkan kata sandi",
    UiTextKey.SettingsNotLoggedInWarning to "Masuk untuk melihat pengaturan akun. Bahasa aplikasi dapat diganti tanpa masuk.",
    UiTextKey.SettingsVoiceLanguageLabel to "Bahasa",
    UiTextKey.SettingsVoiceSelectLabel to "Suara",
    UiTextKey.SettingsVoiceDefault to "Default",

    // Learning
    UiTextKey.LearningTitle to "Pembelajaran",
    UiTextKey.LearningHintCount to "(*) Jumlah = terjemahan dengan bahasa ini.",
    UiTextKey.LearningErrorTemplate to "Kesalahan: %s",
    UiTextKey.LearningGenerate to "Buat",
    UiTextKey.LearningRegenerate to "Buat ulang",
    UiTextKey.LearningGenerating to "Membuat...",
    UiTextKey.LearningSheetTitleTemplate to "Lembar belajar {speclanguage}",
    UiTextKey.LearningSheetPrimaryTemplate to "Bahasa utama: {speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "Catatan saat ini: {nowCount} (saat dibuat: {savedCount})",
    UiTextKey.LearningSheetNoContent to "Tidak ada konten di lembar.",
    UiTextKey.LearningSheetRegenerate to "Buat ulang",
    UiTextKey.LearningSheetGenerating to "Membuat...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 Apa ini?",
    UiTextKey.LearningSheetWhatIsThisDesc to "Lembar belajar yang dibuat dari riwayat terjemahan Anda. Berisi kosakata, definisi, contoh, dan catatan tata bahasa. Uji pengetahuan Anda dengan kuis!",
    UiTextKey.LearningRegenBlockedTitle to "Tidak dapat membuat ulang",
    UiTextKey.LearningRegenBlockedMessage to "Diperlukan minimal 5 catatan tambahan untuk membuat ulang. Kurang {needed}.",
    UiTextKey.LearningRegenInfoTitle to "Aturan pembuatan ulang",
    UiTextKey.LearningRegenInfoMessage to "Membuat ulang materi belajar:\n\n• Pembuatan pertama: kapan saja\n• Pembuatan ulang: minimal 5 catatan tambahan\n\nTombol menjadi biru saat cukup. Jika abu-abu, terus terjemahkan!\n\n💡 Tips: Jika jumlah tidak diperbarui, mulai ulang aplikasi.",

    // Quiz
    UiTextKey.QuizTitleTemplate to "Kuis: {language}",
    UiTextKey.QuizGenerateButton to "🔄 Buat kuis",
    UiTextKey.QuizGenerating to "⏳ Membuat...",
    UiTextKey.QuizBlocked to "🚫 Diblokir",
    UiTextKey.QuizWait to "⏳ Tunggu...",
    UiTextKey.QuizCanEarnCoins to "🪙 Bisa mendapat koin!",
    UiTextKey.QuizCancelButton to "Batal",
    UiTextKey.QuizPreviousButton to "Pertanyaan sebelumnya",
    UiTextKey.QuizNextButton to "Pertanyaan berikutnya",
    UiTextKey.QuizSubmitButton to "Kirim",
    UiTextKey.QuizRetakeButton to "Ulangi",
    UiTextKey.QuizBackButton to "Kembali",
    UiTextKey.QuizLoadingText to "Memuat kuis...",
    UiTextKey.QuizGeneratingText to "Membuat kuis...",
    UiTextKey.QuizNoMaterialsTitle to "Materi tidak ditemukan",
    UiTextKey.QuizNoMaterialsMessage to "Buat materi belajar terlebih dahulu, lalu akses kuis.",
    UiTextKey.QuizErrorTitle to "⚠️ Kesalahan kuis",
    UiTextKey.QuizErrorSuggestion to "Saran: Gunakan tombol di atas untuk membuat kuis.",
    UiTextKey.QuizCompletedTitle to "Kuis selesai!",
    UiTextKey.QuizAnswerReviewTitle to "Tinjau jawaban",
    UiTextKey.QuizYourAnswerTemplate to "Jawaban Anda: {Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "Jawaban benar: {Answer}",
    UiTextKey.QuizQuestionTemplate to "Pertanyaan {current} / {total}",
    UiTextKey.QuizAnotherGenInProgress to "⏳ Pembuatan lain sedang berlangsung. Tunggu.",
    UiTextKey.QuizCoinRulesTitle to "🪙 Aturan koin",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ Cara mendapat:",
    UiTextKey.QuizCoinRulesRequirements to "Persyaratan:",
    UiTextKey.QuizCoinRulesCurrentStatus to "Status saat ini:",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ Bisa mendapat koin di kuis berikutnya!",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• {count} lagi untuk koin",
    UiTextKey.QuizCoinRule1Coin to "• 1 koin per jawaban benar",
    UiTextKey.QuizCoinRuleFirstAttempt to "• Hanya percobaan pertama yang dihitung",
    UiTextKey.QuizCoinRuleMatchMaterials to "• Kuis harus sesuai versi materi",
    UiTextKey.QuizCoinRulePlus10 to "• Minimal 10 catatan lebih dari kuis berbayar terakhir",
    UiTextKey.QuizCoinRuleNoDelete to "• Koin tidak dikembalikan saat menghapus catatan",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• Materi: {count} catatan",
    UiTextKey.QuizCoinRuleQuizTemplate to "• Kuis: {count} catatan",
    UiTextKey.QuizCoinRuleGotIt to "Mengerti!",
    UiTextKey.QuizRegenConfirmTitle to "🔄 Buat kuis baru?",
    UiTextKey.QuizRegenCanEarnCoins to "✅ Bisa mendapat koin dengan kuis ini! (hanya percobaan pertama)",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ Tidak bisa mendapat koin dengan kuis ini.",
    UiTextKey.QuizRegenNeedMoreTemplate to "Butuh {count} terjemahan lagi untuk memenuhi syarat (10 lebih dari kuis berbayar terakhir).",
    UiTextKey.QuizRegenReminder to "Tips: Anda bisa berlatih dan mengulangi, tapi koin hanya diberikan pada percobaan pertama dengan catatan cukup.",
    UiTextKey.QuizRegenGenerateButton to "Buat",
    UiTextKey.QuizCoinsEarnedTitle to "✨ Koin diperoleh!",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "Selamat! Anda mendapat {Coins} koin!",
    UiTextKey.QuizCoinsRule1 to "• 1 koin per jawaban benar di percobaan pertama",
    UiTextKey.QuizCoinsRule2 to "• Tidak ada koin di percobaan selanjutnya",
    UiTextKey.QuizCoinsRule3 to "• Kuis baru memerlukan 10 catatan tambahan",
    UiTextKey.QuizCoinsRule4 to "• Kuis harus sesuai versi materi",
    UiTextKey.QuizCoinsRule5 to "• Total koin terlihat di riwayat",
    UiTextKey.QuizCoinsGreatButton to "Hebat!",
    UiTextKey.QuizRecordsLabel to "Catatan",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "Info riwayat",
    UiTextKey.HistoryInfoLimitMessage to "Riwayat menampilkan {limit} entri terakhir. Perluas batas di toko!",
    UiTextKey.HistoryInfoOlderRecordsMessage to "Catatan lama disimpan tapi disembunyikan untuk performa.",
    UiTextKey.HistoryInfoFavoritesMessage to "Untuk menyimpan terjemahan secara permanen, ketuk ❤️ untuk favorit di riwayat.",
    UiTextKey.HistoryInfoViewFavoritesMessage to "Lihat yang disimpan di Pengaturan → Favorit.",
    UiTextKey.HistoryInfoFilterMessage to "Gunakan filter untuk mencari di {limit} entri yang ditampilkan.",
    UiTextKey.HistoryInfoGotItButton to "Mengerti",

    // Word bank
    UiTextKey.WordBankTitle to "Bank kata",
    UiTextKey.WordBankSelectLanguage to "Pilih bahasa untuk melihat atau membuat bank kata:",
    UiTextKey.WordBankNoHistory to "Tidak ada riwayat terjemahan",
    UiTextKey.WordBankNoHistoryHint to "Mulai menerjemahkan untuk membangun bank kata!",
    UiTextKey.WordBankWordsCount to "Kata",
    UiTextKey.WordBankGenerating to "Membuat...",
    UiTextKey.WordBankGenerate to "Buat bank kata",
    UiTextKey.WordBankRefresh to "🔄 Segarkan bank",
    UiTextKey.WordBankEmpty to "Bank kata kosong",
    UiTextKey.WordBankEmptyHint to "Ketuk di atas untuk membuat dari riwayat Anda.",
    UiTextKey.WordBankExample to "Contoh:",
    UiTextKey.WordBankDifficulty to "Kesulitan:",
    UiTextKey.WordBankFilterNoResults to "Tidak ada kata yang cocok dengan filter",
    UiTextKey.WordBankRegenInfoTitle to "Aturan pembaruan",
    UiTextKey.WordBankRegenInfoMessage to "Memperbarui bank kata:\n\n• Pembuatan pertama: kapan saja\n• Pembaruan: minimal 20 catatan tambahan\n\nTombol menjadi biru saat cukup. Jika abu-abu, terus terjemahkan!\n\n💡 Tips: Jika jumlah tidak diperbarui, mulai ulang aplikasi.",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "Keluar?",
    UiTextKey.DialogLogoutMessage to "Terjemahan dan akses riwayat memerlukan login kembali.",
    UiTextKey.DialogGenerateOverwriteTitle to "Timpa materi?",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "Materi yang ada akan ditimpa.\nBuat materi untuk {speclanguage}?",

    // Profile
    UiTextKey.ProfileTitle to "Profil",
    UiTextKey.ProfileUsernameLabel to "Nama pengguna",
    UiTextKey.ProfileUsernameHint to "Masukkan nama pengguna",
    UiTextKey.ProfileUpdateButton to "Perbarui profil",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "Hapus akun",
    UiTextKey.AccountDeleteWarning to "⚠️ Tindakan ini permanen dan tidak dapat dibatalkan!",
    UiTextKey.AccountDeleteConfirmMessage to "Semua data akan dihapus permanen: riwayat, bank kata, materi belajar, pengaturan. Masukkan kata sandi untuk konfirmasi.",
    UiTextKey.AccountDeletePasswordLabel to "Kata sandi",
        UiTextKey.AccountDeleteButton to "Hapus akun dan data saya",

    // Favorites
    UiTextKey.FavoritesTitle to "Favorit",
    UiTextKey.FavoritesEmpty to "Tidak ada favorit",
    UiTextKey.FavoritesTabRecords to "Catatan",
    UiTextKey.FavoritesTabSessions to "Percakapan",
    UiTextKey.FavoritesSessionsEmpty to "Tidak ada percakapan tersimpan",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} pesan",

    // Custom words
    UiTextKey.CustomWordsTitle to "Kata kustom",
    UiTextKey.CustomWordsAdd to "Tambah kata",
    UiTextKey.CustomWordsEdit to "Edit kata",
    UiTextKey.CustomWordsDelete to "Hapus kata",
    UiTextKey.CustomWordsOriginalLabel to "Kata asli",
    UiTextKey.CustomWordsTranslatedLabel to "Terjemahan",
    UiTextKey.CustomWordsPronunciationLabel to "Pelafalan (opsional)",
    UiTextKey.CustomWordsExampleLabel to "Contoh (opsional)",
    UiTextKey.CustomWordsOriginalLanguageLabel to "Bahasa asli",
    UiTextKey.CustomWordsTranslationLanguageLabel to "Bahasa terjemahan",
    UiTextKey.CustomWordsSaveButton to "Simpan",
    UiTextKey.CustomWordsCancelButton to "Batal",

    // Language detection
    UiTextKey.LanguageDetectAuto to "Deteksi otomatis",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "Pindai teks dari gambar",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ Peringatan: Pengenalan teks mungkin tidak sepenuhnya akurat. Verifikasi teks yang dikenali." +
            "Mendukung Latin (Inggris, dll.), Tionghoa, Jepang, dan Korea.",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "Tema akan berubah otomatis pada waktu yang dikonfigurasi",

    // Offline mode
    UiTextKey.OfflineSyncPending to "Perubahan akan disinkronkan saat online",

    // Image capture
    UiTextKey.ImageSourceTitle to "Pilih sumber gambar",
    UiTextKey.ImageSourceCamera to "Ambil foto",
    UiTextKey.ImageSourceGallery to "Pilih dari galeri",
    UiTextKey.ImageSourceCancel to "Batal",
    UiTextKey.CameraCaptureContentDesc to "Ambil gambar",

    // Friends
    UiTextKey.FriendsTitle to "Teman",
    UiTextKey.FriendsSearchTitle to "Cari pengguna",
    UiTextKey.FriendsSearchPlaceholder to "Nama pengguna atau ID...",
    UiTextKey.FriendsSearchNoResults to "Pengguna tidak ditemukan",
    UiTextKey.FriendsRequestsSection to "Permintaan pertemanan ({count})",
    UiTextKey.FriendsSectionTitle to "Teman ({count})",
    UiTextKey.FriendsAcceptButton to "Terima",
    UiTextKey.FriendsRejectButton to "Tolak",
    UiTextKey.FriendsSendRequestButton to "Tambah",
    UiTextKey.FriendsCloseButton to "Tutup",
    UiTextKey.FriendsCancelButton to "Batal",
    UiTextKey.FriendsRemoveConfirm to "Hapus",
    UiTextKey.FriendsNewRequestsTemplate to "Anda punya {count} permintaan pertemanan baru!",
    UiTextKey.FriendsSentRequestsSection to "Permintaan terkirim ({count})",
    UiTextKey.FriendsPendingStatus to "Menunggu",
    UiTextKey.FriendsCancelRequestButton to "Batalkan permintaan",
    UiTextKey.FriendsDeleteModeButton to "Hapus teman",
    UiTextKey.FriendsDeleteMultipleTitle to "Hapus teman",
    UiTextKey.FriendsDeleteMultipleMessage to "Hapus {count} teman yang dipilih?",
    UiTextKey.FriendsSearchMinChars3 to "Masukkan minimal 3 karakter untuk nama",
    UiTextKey.FriendsSearchByUserIdHint to "Atau cari persis berdasarkan ID pengguna",
    UiTextKey.FriendsStatusAlreadyFriends to "Sudah berteman",
    UiTextKey.FriendsStatusRequestSent to "Permintaan terkirim — menunggu tanggapan",
    UiTextKey.FriendsStatusRequestReceived to "Pengguna ini mengirim permintaan kepada Anda",

    // Chat
    UiTextKey.ChatTitle to "Chat dengan {username}",
    UiTextKey.ChatInputPlaceholder to "Tulis pesan...",
    UiTextKey.ChatSendButton to "Kirim",
    UiTextKey.ChatEmpty to "Tidak ada pesan. Mulai percakapan!",
    UiTextKey.ChatUnreadBadge to "{count} belum dibaca",
    UiTextKey.ChatTranslateButton to "Terjemahkan",
    UiTextKey.ChatTranslateDialogTitle to "Terjemahkan percakapan",
    UiTextKey.ChatTranslateDialogMessage to "Terjemahkan pesan teman ke bahasa Anda? Bahasa setiap pesan akan dideteksi dan diterjemahkan.",
    UiTextKey.ChatTranslateConfirm to "Terjemahkan semua",
    UiTextKey.ChatShowOriginal to "Tampilkan asli",
    UiTextKey.ChatShowTranslation to "Tampilkan terjemahan",
    UiTextKey.ChatTranslatedLabel to "Diterjemahkan",

    // Sharing
    UiTextKey.ShareInboxTitle to "Kotak berbagi",
    UiTextKey.ShareInboxEmpty to "Tidak ada konten berbagi. Teman Anda bisa berbagi kata dan materi!",
    UiTextKey.ShareWordButton to "Bagikan kata",
    UiTextKey.ShareMaterialButton to "Bagikan materi",
    UiTextKey.ShareSelectFriendTitle to "Pilih teman",
    UiTextKey.ShareSelectFriendMessage to "Pilih teman untuk berbagi:",
    UiTextKey.ShareSuccess to "Berhasil dibagikan!",
    UiTextKey.ShareDismissButton to "Abaikan",
    UiTextKey.ShareTypeWord to "Kata",
    UiTextKey.ShareTypeLearningSheet to "Lembar belajar",
    UiTextKey.ShareReceivedFrom to "Dari: {username}",
    UiTextKey.ShareNewItemsTemplate to "{count} item baru!",
    UiTextKey.ShareViewFullMaterial to "Ketuk \"Lihat\" untuk materi lengkap",
    UiTextKey.ShareDeleteItemTitle to "Hapus item",
    UiTextKey.ShareDeleteItemMessage to "Hapus item berbagi ini? Tidak dapat dibatalkan.",
    UiTextKey.ShareDeleteButton to "Hapus",
    UiTextKey.ShareViewButton to "Lihat",
    UiTextKey.ShareItemNotFound to "Item tidak ditemukan.",
    UiTextKey.ShareNoContent to "Tidak ada konten di materi ini.",
    UiTextKey.ShareSaveToSelf to "Simpan ke kotak saya",
    UiTextKey.ShareSavedToSelf to "Tersimpan di kotak Anda!",

    // My profile
    UiTextKey.MyProfileTitle to "Profil saya",
    UiTextKey.MyProfileUserId to "ID pengguna",
    UiTextKey.MyProfileUsername to "Nama pengguna",
    UiTextKey.MyProfileCopyUserId to "Salin ID",
    UiTextKey.MyProfileCopyUsername to "Salin nama",
    UiTextKey.MyProfileShare to "Bagikan profil",
    UiTextKey.MyProfileCopied to "Disalin ke clipboard!",
    UiTextKey.MyProfilePrimaryLanguage to "Bahasa utama",
    UiTextKey.MyProfileLearningLanguages to "Bahasa yang dipelajari",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "Halaman teman",
    UiTextKey.FriendsInfoMessage to "• Geser ke bawah untuk menyegarkan daftar, permintaan, dan status.\n" +
            "• Ketuk kartu untuk membuka chat.\n" +
            "• Titik merah (●) menunjukkan pesan belum dibaca, ✓✓ untuk tandai dibaca.\n" +
            "• 📥 untuk kotak berbagi, ✓✓ untuk hapus titik.\n" +
            "• 🚫 untuk blokir — teman dihapus dan tidak bisa menghubungi Anda.\n" +
            "• Memblokir juga menghapus riwayat chat.\n" +
            "• Ikon sampah untuk mode hapus.\n" +
            "• Menghapus teman juga menghapus semua pesan.\n" +
            "• Ikon cari untuk mencari berdasarkan nama atau ID.\n" +
            "• Notifikasi push nonaktif secara default — aktifkan di pengaturan.\n",
    UiTextKey.FriendsEmptyTitle to "Belum ada teman",
    UiTextKey.FriendsEmptyMessage to "Ketuk \"Tambah teman\" untuk mencari berdasarkan nama atau ID.\n",
    UiTextKey.FriendsInfoGotItButton to "Mengerti",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "Halaman pembelajaran",
    UiTextKey.LearningInfoMessage to "• Geser untuk menyegarkan catatan.\n" +
            "• Setiap kartu menampilkan bahasa dan jumlah.\n" +
            "• \"Buat\" untuk lembar (gratis pertama kali).\n" +
            "• Pembuatan ulang memerlukan min. 5 catatan tambahan.\n" +
            "• Tombol lembar membuka materi yang dibuat.\n" +
            "• Setelah lembar, Anda bisa mengikuti kuis.",
    UiTextKey.LearningEmptyMessage to "Mulai menerjemahkan untuk membuat catatan.\n" +
            "Lembar dibuat dari riwayat.\n" +
            "Setelah menerjemahkan, geser untuk menyegarkan.",
    UiTextKey.LearningInfoGotItButton to "Mengerti",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "Halaman bank kata",
    UiTextKey.WordBankInfoMessage to "• Geser untuk menyegarkan daftar bahasa.\n" +
            "• Pilih bahasa untuk melihat atau membuat.\n" +
            "• Bank kata dibuat dari riwayat.\n" +
            "• Pembaruan memerlukan min. 20 catatan tambahan.\n" +
            "• Tambahkan kata kustom secara manual.\n" +
            "• Bagikan kata dengan teman.",
    UiTextKey.WordBankInfoGotItButton to "Mengerti",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "Kotak berbagi",
    UiTextKey.ShareInboxInfoMessage to "• Geser untuk menyegarkan kotak.\n" +
            "• Item yang dibagikan teman muncul di sini.\n" +
            "• Terima atau abaikan kata.\n" +
            "• \"Lihat\" untuk lembar dan kuis.\n" +
            "• Titik merah (●) menunjukkan item baru/belum dibaca.\n" +
            "• Konfirmasi sebelum mengabaikan kata yang dibagikan.",
    UiTextKey.ShareInboxInfoGotItButton to "Mengerti",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "Visibilitas profil",
    UiTextKey.MyProfileVisibilityPublic to "Publik",
    UiTextKey.MyProfileVisibilityPrivate to "Privat",
    UiTextKey.MyProfileVisibilityDescription to "Publik: Siapa saja bisa menemukan dan menambahkan Anda.\nPrivat: Tidak muncul di pencarian.",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "Abaikan kata",
    UiTextKey.ShareDismissWordMessage to "Abaikan kata yang dibagikan ini? Tidak dapat dibatalkan.",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "Tutup",
    UiTextKey.AccessibilityWordBankExists to "Bank kata ada",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "T.Umpan Balik",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "Pengaturan notif.",
    UiTextKey.FriendsNotifSettingsTitle to "Pengaturan notifikasi",
    UiTextKey.FriendsNotifNewMessages to "Pesan chat baru",
    UiTextKey.FriendsNotifFriendRequests to "Permintaan pertemanan diterima",
    UiTextKey.FriendsNotifRequestAccepted to "Permintaan pertemanan diterima",
    UiTextKey.FriendsNotifSharedInbox to "Item berbagi baru",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "Lencana dalam aplikasi (titik merah)",
    UiTextKey.InAppBadgeMessages to "Lencana pesan belum dibaca",
    UiTextKey.InAppBadgeFriendRequests to "Lencana permintaan pertemanan",
    UiTextKey.InAppBadgeSharedInbox to "Lencana kotak berbagi belum dibaca",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "Perlu {needed} terjemahan lagi untuk membuat materi",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "Beralih ke percakapan langsung →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "Hapus percakapan",
    UiTextKey.ChatClearConversationMessage to "Sembunyikan semua pesan dari percakapan ini? Akan tetap tersembunyi saat dibuka kembali. Orang lain tidak terpengaruh.",
    UiTextKey.ChatClearConversationConfirm to "Hapus semua",
    UiTextKey.ChatClearConversationSuccess to "Percakapan dihapus",

    // Block user
    UiTextKey.BlockUserButton to "Blokir",
    UiTextKey.BlockUserTitle to "Blokir pengguna ini?",
    UiTextKey.BlockUserMessage to "Blokir {username}? Akan dihapus dari daftar Anda dan tidak bisa menghubungi Anda.",
    UiTextKey.BlockUserConfirm to "Blokir",
    UiTextKey.BlockedUsersTitle to "Pengguna diblokir",
    UiTextKey.BlockedUsersEmpty to "Tidak ada pengguna diblokir.",
    UiTextKey.UnblockUserButton to "Buka blokir",
    UiTextKey.UnblockUserTitle to "Buka blokir?",
    UiTextKey.UnblockUserMessage to "Buka blokir {username}? Dapat mengirim permintaan kembali.",
    UiTextKey.BlockedUsersManageButton to "Kelola blokir",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "Catatan permintaan (opsional)",
    UiTextKey.FriendsRequestNotePlaceholder to "Tambah catatan singkat...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "Lembar siap! Ketuk untuk membuka.",
    UiTextKey.GenerationBannerWordBank to "Bank kata siap! Ketuk untuk melihat.",
    UiTextKey.GenerationBannerQuiz to "Kuis siap! Ketuk untuk memulai.",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "Tionghoa (Tradisional)",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "Sistem teman",
    UiTextKey.HelpFriendSystemBody to "• Cari teman berdasarkan nama atau ID\n" +
            "• Kirim, terima, atau tolak permintaan\n" +
            "• Chat langsung dengan terjemahan\n" +
            "• Bagikan kata dan materi belajar\n" +
            "• Kelola konten berbagi di kotak\n" +
            "• Titik merah (●) menunjukkan konten belum dibaca atau baru\n" +
            "• Geser untuk menyegarkan",
    UiTextKey.HelpProfileVisibilityTitle to "Visibilitas profil",
    UiTextKey.HelpProfileVisibilityBody to "• Profil publik atau privat di pengaturan\n" +
            "• Publik: Siapa saja bisa menemukan Anda\n" +
            "• Privat: Tidak terlihat di pencarian\n" +
            "• Tetap privat: Bagikan ID Anda untuk ditambahkan",
    UiTextKey.HelpColorPalettesTitle to "Tema dan koin",
    UiTextKey.HelpColorPalettesBody to "• 1 tema gratis: Langit biru (default)\n" +
            "• 10 tema bisa dibuka, 10 koin per tema\n" +
            "• Dapatkan koin dari kuis\n" +
            "• Koin untuk tema dan perluasan riwayat\n" +
            "• Tema otomatis: Terang 6–18, Gelap 18–6",
    UiTextKey.HelpPrivacyTitle to "Privasi dan data",
    UiTextKey.HelpPrivacyBody to "• Audio hanya untuk pengenalan, tidak disimpan permanen\n" +
            "• OCR diproses di perangkat (privasi)\n" +
            "• Akun dan data bisa dihapus kapan saja\n" +
            "• Mode privat: tidak terlihat di pencarian\n" +
            "• Semua data disinkronkan dengan aman via Firebase",
    UiTextKey.HelpAppVersionTitle to "Versi aplikasi",
    UiTextKey.HelpAppVersionNotes to "• Batas riwayat: 30 hingga 60 entri (bisa diperluas dengan koin)\n" +
            "• Nama pengguna unik — menggantinya membebaskan yang lama\n" +
            "• Keluar otomatis saat pembaruan keamanan\n" +
            "• Semua terjemahan oleh Azure AI",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "Terjemahan Instan",
    UiTextKey.OnboardingPage1Desc to "Terjemahan cepat untuk frasa singkat, percakapan langsung untuk dialog dua arah.",
    UiTextKey.OnboardingPage2Title to "Pelajari kosakata",
    UiTextKey.OnboardingPage2Desc to "Buat lembar kosakata dan kuis dari riwayat Anda.",
    UiTextKey.OnboardingPage3Title to "Terhubung dengan teman",
    UiTextKey.OnboardingPage3Desc to "Mengobrol, berbagi kata, dan belajar bersama.",
    UiTextKey.OnboardingSkipButton to "Lewati",
    UiTextKey.OnboardingNextButton to "Berikutnya",
    UiTextKey.OnboardingGetStartedButton to "Mulai",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 Selamat datang kembali, {name}!",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "Pengguna:",
    UiTextKey.ChatUserIdLabel to "ID pengguna:",
    UiTextKey.ChatLearningLabel to "Sedang belajar:",
    UiTextKey.ChatBlockedMessage to "Tidak bisa mengirim pesan ke pengguna ini.",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "Cari",
    UiTextKey.CustomWordsEmptyState to "Belum ada kata kustom",
    UiTextKey.CustomWordsEmptyHint to "Ketuk + untuk menambahkan kata",
    UiTextKey.CustomWordsNoSearchResults to "Tidak ada kata yang cocok",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} catatan",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID: {id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "Email: {email}",
    UiTextKey.ProfileUsernameHintFull to "Nama pengguna untuk teman (3–20 karakter, alfanumerik/_)",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "Tidak ada pilihan suara untuk bahasa ini",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "Aplikasi diperbarui. Silakan masuk kembali",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "Batas favorit tercapai",
    UiTextKey.FavoritesLimitMessage to "Maksimum 20 favorit. Hapus satu untuk menambahkan yang lain.",
    UiTextKey.FavoritesLimitGotIt to "Mengerti",
    UiTextKey.FavoritesInfoTitle to "Info favorit",
    UiTextKey.FavoritesInfoMessage to "Maksimum 20 favorit (catatan dan percakapan). Batas ini mengurangi beban database. Hapus satu untuk menambahkan yang lain.",
    UiTextKey.FavoritesInfoGotIt to "Mengerti",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "Perubahan tidak tersedia",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "Bahasa utama hanya dapat diubah setiap 30 hari. Tunggu {days} hari lagi.",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "Bahasa utama hanya dapat diubah setiap 30 hari. Tunggu {hours} jam lagi.",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "Konfirmasi perubahan bahasa",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "Mengubah bahasa utama akan mencegah perubahan selama 30 hari. Lanjutkan?",

    // Bottom navigation
    UiTextKey.NavHome to "Beranda",
    UiTextKey.NavTranslate to "Terjemahkan",
    UiTextKey.NavLearn to "Belajar",
    UiTextKey.NavFriends to "Teman",
    UiTextKey.NavSettings to "Pengaturan",

    // Permissions
    UiTextKey.CameraPermissionTitle to "Izin kamera diperlukan",
    UiTextKey.CameraPermissionMessage to "Izinkan akses kamera untuk pengenalan teks.",
    UiTextKey.CameraPermissionGrant to "Izinkan",
    UiTextKey.MicPermissionMessage to "Akses mikrofon diperlukan untuk pengenalan suara.",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "Hapus {count} item yang dipilih? Tidak dapat dibatalkan.",
    UiTextKey.WordBankDeleteConfirm to "Hapus \"{word}\"?",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "Terima semua",
    UiTextKey.FriendsRejectAllButton to "Tolak semua",
    UiTextKey.ChatBlockedCannotSend to "Tidak bisa mengirim pesan",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "Buka kunci {name}?",
    UiTextKey.ShopUnlockCost to "Biaya: {cost} koin",
    UiTextKey.ShopYourCoins to "Koin saya: {coins}",
    UiTextKey.ShopUnlockButton to "Buka kunci",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "Bahasa utama",
    UiTextKey.HelpPrimaryLanguageBody to "• Bahasa utama digunakan untuk penjelasan pembelajaran\n" +
            "• Hanya dapat diubah setiap 30 hari untuk konsistensi\n" +
            "• Dapat diubah di pengaturan\n" +
            "• Pengaturan global untuk semua halaman",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 Tips: Untuk pengenalan lebih baik, atur \"Bahasa sumber\" ke bahasa teks yang akan dipindai.",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "Perubahan tidak tersedia",
    UiTextKey.SettingsUsernameCooldownMessage to "Nama pengguna hanya dapat diubah setiap 30 hari. Tunggu {days} hari lagi.",
    UiTextKey.SettingsUsernameCooldownMessageHours to "Nama pengguna hanya dapat diubah setiap 30 hari. Tunggu {hours} jam lagi.",
    UiTextKey.SettingsUsernameConfirmTitle to "Konfirmasi perubahan nama",
    UiTextKey.SettingsUsernameConfirmMessage to "Mengubah nama pengguna akan mencegah perubahan selama 30 hari. Lanjutkan?",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "Kata sandi dikelola oleh Google",
    UiTextKey.SpeechListeningLabel to "Mendengarkan… silakan bicara",
    UiTextKey.QuizLeaveTitle to "Keluar dari kuis?",
    UiTextKey.QuizLeaveMessage to "Jawaban Anda akan hilang.",
    UiTextKey.QuizLeaveConfirm to "Keluar",
    UiTextKey.QuizLeaveStay to "Tetap",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "Tambah ke favorit",
    UiTextKey.A11yRemoveFavorite to "Hapus dari favorit",
    UiTextKey.A11yViewFriendProfile to "Lihat profil teman",
    UiTextKey.A11yRefreshAutoDetect to "Ulangi deteksi otomatis",
    UiTextKey.A11yInstructions to "Petunjuk",
    UiTextKey.A11yClearText to "Hapus teks",
    UiTextKey.A11yAddCustomWords to "Tambah kata kustom",
    UiTextKey.A11ySpeakOriginal to "Ucapkan teks asli",
    UiTextKey.A11ySpeakTranslation to "Ucapkan terjemahan",
    UiTextKey.A11ySpeakExample to "Ucapkan contoh",
    UiTextKey.A11yCoinRules to "Aturan koin",
    UiTextKey.StatusWaiting to "Menunggu…",
    UiTextKey.ErrorNotLoggedIn to "Belum masuk",
    UiTextKey.HistoryErrorDeleteFailed to "Gagal menghapus. Silakan coba lagi.",
    UiTextKey.HistoryErrorRenameFailed to "Gagal mengganti nama. Silakan coba lagi.",
    UiTextKey.HistoryErrorDeleteSessionFailed to "Tidak dapat menghapus sesi. Silakan coba lagi.",
    UiTextKey.HistoryErrorLoadMoreFailed to "Tidak dapat memuat catatan lainnya.",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "Tidak dapat menghapus dari favorit.",
    UiTextKey.HistoryErrorAddFavoriteFailed to "Tidak dapat menambahkan ke favorit.",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "Tidak dapat menyimpan sesi ke favorit.",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "Tidak dapat menghapus sesi dari favorit.",
    UiTextKey.TtsSpeaking to "Mengucapkan…",
    UiTextKey.TtsSpeakingTranslation to "Mengucapkan terjemahan…",
    UiTextKey.TtsSpoken to "✓ Selesai diucapkan",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "Kesalahan pengenalan: {detail}",
    UiTextKey.SpeechStatusAutoDetecting to "Mendeteksi bahasa otomatis…",
    UiTextKey.SpeechStatusDetected to "Terdeteksi: {language}",
    UiTextKey.SpeechStatusDetectedConfidence to "Terdeteksi: {language} (keyakinan {confidence}%)",
    UiTextKey.SpeechStatusEnterText to "Masukkan atau ucapkan teks yang ingin diterjemahkan.",
    UiTextKey.SpeechStatusLoginRequired to "Perlu masuk untuk menggunakan terjemahan.",
    UiTextKey.SpeechStatusDetectFailed to "Bahasa sumber tidak terdeteksi. Silakan pilih secara manual.",
    UiTextKey.SpeechStatusTranslationError to "Kesalahan terjemahan: {detail}",
    UiTextKey.SpeechStatusScanningImage to "Memindai teks pada gambar…",
    UiTextKey.SpeechStatusTextExtracted to "Teks berhasil diambil",
    UiTextKey.SpeechStatusOcrError to "Kesalahan pemindaian gambar: {detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "Masukkan atau ucapkan teks terlebih dahulu.",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "Bahasa sumber untuk ucapan tidak terdeteksi. Silakan pilih bahasa sumber.",
    UiTextKey.SpeechStatusRefreshed to "Diperbarui. Deteksi otomatis akan berjalan lagi saat terjemahan atau ucapan berikutnya.",
    UiTextKey.ContinuousStatusLoginRequired to "Silakan masuk untuk menggunakan terjemahan berkelanjutan.",
    UiTextKey.ContinuousStatusPreparingMic to "Menyiapkan mikrofon…",
    UiTextKey.ContinuousStatusTranslationError to "Kesalahan terjemahan berkelanjutan: {detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} Mode berkelanjutan dihentikan untuk mencegah kegagalan berulang.",
    UiTextKey.ContinuousStatusRecognitionError to "Kesalahan pengenalan berkelanjutan: {detail}",
    UiTextKey.ContinuousStatusStartError to "Tidak dapat memulai mode berkelanjutan: {detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "Terjadi kesalahan. Silakan coba lagi.",
    UiTextKey.ErrNoInternet to "Tidak ada koneksi internet. Periksa jaringan Anda lalu coba lagi.",
    UiTextKey.ErrPermissionDenied to "Anda tidak punya izin untuk melakukan tindakan ini.",
    UiTextKey.ErrSessionExpired to "Sesi Anda telah berakhir. Silakan masuk lagi.",
    UiTextKey.ErrItemNotFound to "Item yang diminta tidak ditemukan. Mungkin sudah dihapus.",
    UiTextKey.ErrAccessDenied to "Akses ditolak.",
    UiTextKey.ErrAlreadyFriends to "Anda sudah berteman dengan pengguna ini.",
    UiTextKey.ErrUserMaybeBlocked to "Tidak dapat menyelesaikan tindakan ini. Pengguna mungkin diblokir.",
    UiTextKey.ErrRequestGone to "Permintaan pertemanan ini sudah tidak ada.",
    UiTextKey.ErrRequestHandled to "Permintaan ini sudah ditangani oleh orang lain.",
    UiTextKey.ErrNotAuthorized to "Anda tidak berwenang melakukan tindakan ini.",
    UiTextKey.ErrTooManyRequests to "Terlalu banyak permintaan. Tunggu sebentar lalu coba lagi.",
    UiTextKey.ErrInvalidInput to "Input tidak valid. Periksa lalu coba lagi.",
    UiTextKey.ErrCannotCompleteNow to "Operasi tidak dapat diselesaikan saat ini.",
    UiTextKey.ErrTimedOut to "Waktu operasi habis. Silakan coba lagi.",
    UiTextKey.FriendsMsgRemoved to "Teman berhasil dihapus.",
    UiTextKey.FriendsMsgRemoveFailed to "Tidak dapat menghapus teman. Periksa koneksi Anda lalu coba lagi.",
    UiTextKey.FriendsMsgRemovedMany to "Teman dihapus.",
    UiTextKey.FriendsMsgNeedUsername to "Atur nama pengguna di profil Anda sebelum mengelola permintaan pertemanan.",
    UiTextKey.FriendsMsgMaxPending to
        "Anda telah mencapai batas {limit} permintaan pertemanan tertunda. Tunggu hingga sebagian diterima atau " +
            "batalkan beberapa sebelum mengirim lagi.",
    UiTextKey.FriendsMsgRateLimit to
        "Batas terlampaui. Anda dapat mengirim hingga {limit} permintaan pertemanan per jam. Coba lagi dalam " +
            "sekitar {minutes} menit.",
    UiTextKey.FriendsMsgNoteTooLong to "Catatan tidak boleh lebih dari {max} karakter",
    UiTextKey.FriendsMsgRequestSent to "Permintaan pertemanan terkirim! Mereka akan diberi tahu.",
    UiTextKey.FriendsMsgAlreadyFriends to "Anda sudah berteman dengan pengguna ini.",
    UiTextKey.FriendsMsgRequestPending to
        "Anda sudah punya permintaan tertunda ke pengguna ini. Tunggu balasan mereka.",
    UiTextKey.FriendsMsgProfileMissing to "Profil pengguna tidak ditemukan. Mungkin akunnya sudah dihapus.",
    UiTextKey.FriendsMsgYouBlocked to "Anda telah memblokir pengguna ini. Buka blokirnya terlebih dahulu.",
    UiTextKey.FriendsMsgUnableToSend to "Tidak dapat mengirim permintaan pertemanan.",
    UiTextKey.FriendsMsgSendFailed to "Gagal mengirim permintaan pertemanan. Silakan coba lagi.",
    UiTextKey.FriendsMsgAccepted to "Permintaan pertemanan diterima! Sekarang kalian berteman.",
    UiTextKey.FriendsMsgAcceptGone to "Permintaan ini sudah tidak ada — mungkin sudah dibatalkan.",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "Anda tidak berwenang menerima permintaan ini.",
    UiTextKey.FriendsMsgAcceptFailed to "Gagal menerima permintaan. Silakan coba lagi.",
    UiTextKey.FriendsMsgDeclined to "Permintaan ditolak.",
    UiTextKey.FriendsMsgDeclineGone to "Permintaan ini sudah tidak ada.",
    UiTextKey.FriendsMsgDeclineFailed to "Gagal menolak permintaan. Silakan coba lagi.",
    UiTextKey.FriendsMsgCancelled to "Permintaan pertemanan dibatalkan.",
    UiTextKey.FriendsMsgCancelGone to "Permintaan ini sudah tidak ada — mungkin sudah diterima atau ditolak.",
    UiTextKey.FriendsMsgCancelFailed to "Gagal membatalkan permintaan. Silakan coba lagi.",
    UiTextKey.FriendsMsgBatchAcceptAll to "Semua {count} permintaan pertemanan diterima!",
    UiTextKey.FriendsMsgBatchAcceptFailed to "Gagal menerima permintaan. Silakan coba lagi.",
    UiTextKey.FriendsMsgBatchAcceptMixed to "{success} diterima, {failed} gagal. Coba lagi untuk yang gagal.",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to "Penerimaan massal dibatalkan setelah {processed}/{total} permintaan.",
    UiTextKey.FriendsMsgBatchAcceptStopped to "Penerimaan massal dibatalkan.",
    UiTextKey.FriendsMsgBatchDeclined to "{count} permintaan ditolak.",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "Penolakan massal dibatalkan setelah {processed}/{total} permintaan.",
    UiTextKey.FriendsMsgBatchDeclineStopped to "Penolakan massal dibatalkan.",
    UiTextKey.FriendsMsgBlockedRemoved to "Pengguna diblokir dan dihapus dari teman.",
    UiTextKey.FriendsMsgBlockFailed to "Gagal memblokir pengguna. Silakan coba lagi.",
    UiTextKey.FriendsMsgBlocked to "Pengguna diblokir.",
    UiTextKey.FriendsMsgUnblocked to "Blokir pengguna dibuka.",
    UiTextKey.FriendsMsgUnblockFailed to "Gagal membuka blokir pengguna. Silakan coba lagi.",
    UiTextKey.ChatMsgLoadFailed to "Gagal memuat pesan. Silakan coba lagi.",
    UiTextKey.ChatMsgTooLong to "Pesan tidak boleh lebih dari {max} karakter",
    UiTextKey.ChatMsgTooFast to "Anda mengirim pesan terlalu cepat. Tunggu sebentar.",
    UiTextKey.ChatMsgSendFailed to "Gagal mengirim pesan",
    UiTextKey.ChatMsgTranslateFailed to "Terjemahan gagal. Silakan coba lagi.",
    UiTextKey.MyProfileMsgLoadFailed to "Gagal memuat profil. Silakan coba lagi.",
    UiTextKey.MyProfileMsgNeedUsername to "Atur nama pengguna sebelum membuat profil Anda publik.",
    UiTextKey.MyProfileMsgPublic to "Profil diatur ke Publik",
    UiTextKey.MyProfileMsgPrivate to "Profil diatur ke Pribadi",
    UiTextKey.MyProfileMsgVisibilityFailed to "Gagal memperbarui visibilitas. Silakan coba lagi.",
    UiTextKey.SharedMsgAdded to "Ditambahkan ke koleksi Anda",
    UiTextKey.SharedMsgDeleted to "Item dihapus",
    UiTextKey.SharedMsgDismissed to "Item diabaikan",
    UiTextKey.SharedMsgAcceptFailed to "Gagal menerima item",
    UiTextKey.SharedMsgDeleteFailed to "Gagal menghapus item",
    UiTextKey.SharedMsgDismissFailed to "Gagal mengabaikan item",
    UiTextKey.SharedMsgNoItemId to "Tidak ada ID item",
    UiTextKey.SharedMsgLoadFailed to "Gagal memuat materi yang dibagikan. Silakan coba lagi.",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "Pesan tidak boleh kosong",
    UiTextKey.FeedbackMsgTooShort to "Masukan harus minimal {min} karakter",
    UiTextKey.FeedbackMsgTooLong to "Masukan tidak boleh lebih dari {max} karakter",
    UiTextKey.FeedbackMsgRateLimited to "Anda baru saja mengirim terlalu banyak masukan. Silakan coba lagi nanti.",
    UiTextKey.FeedbackMsgSubmitFailed to "Gagal mengirim masukan. Periksa koneksi internet Anda.",
    UiTextKey.ShopMsgLoadFailed to "Gagal memuat data toko",
    UiTextKey.ShopMsgPurchaseFailed to "Pembelian gagal",
    UiTextKey.ShopMsgHistoryExpanded to "Batas riwayat diperluas menjadi {limit} catatan!",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "Palet sudah dibuka",
    UiTextKey.ShopMsgUnlockFailed to "Gagal membuka palet",
    UiTextKey.ShopMsgPaletteUnlocked to "Palet berhasil dibuka!",
    UiTextKey.ShopMsgPaletteSelectFailed to "Gagal mengganti palet warna. Silakan coba lagi.",
    UiTextKey.ProfileMsgLoadFailed to "Gagal memuat profil",
    UiTextKey.ProfileMsgUsernameTooShort to "Nama pengguna harus minimal {min} karakter",
    UiTextKey.ProfileMsgUsernameTooLong to "Nama pengguna tidak boleh lebih dari {max} karakter",
    UiTextKey.ProfileMsgUsernameInvalidChars to "Nama pengguna hanya boleh berisi huruf, angka, dan garis bawah",
    UiTextKey.ProfileMsgVerifyFailed to "Tidak dapat memverifikasi status akun. Silakan coba lagi.",
    UiTextKey.ProfileMsgUsernameTaken to "Nama pengguna sudah dipakai",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to
        "Nama pengguna diperbarui. Daftar teman Anda mungkin perlu waktu sebentar untuk diperbarui.",
    UiTextKey.ProfileMsgUsernameUpdated to "Nama pengguna berhasil diperbarui",
    UiTextKey.ProfileMsgUpdateFailed to "Gagal memperbarui profil",
    UiTextKey.ProfileMsgSetUsernameFailed to "Gagal mengatur nama pengguna",
    UiTextKey.ProfileMsgDeleteFailed to "Gagal menghapus akun",
    UiTextKey.ProfileMsgInvalidPassword to "Kata sandi salah. Silakan coba lagi.",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Autentikasi ulang Google gagal. Silakan coba lagi.",
    UiTextKey.ProfileMsgGoogleNoToken to "Masuk dengan Google gagal: tidak ada token ID.",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Masuk dengan Google gagal. Silakan coba lagi.",
    UiTextKey.ProfileGoogleReauthHint to "Autentikasi ulang dengan akun Google Anda untuk mengonfirmasi.",
    UiTextKey.ProfileContinueWithGoogle to "Lanjutkan dengan Google",
    UiTextKey.SettingsMsgLanguageSaveFailed to "Gagal menyimpan pengaturan bahasa. Silakan coba lagi.",
    UiTextKey.SettingsMsgFontSaveFailed to "Gagal menyimpan ukuran font. Silakan coba lagi.",
    UiTextKey.SettingsMsgThemeSaveFailed to "Gagal menyimpan pengaturan tema. Silakan coba lagi.",
    UiTextKey.SettingsMsgAutoThemeFailed to "Gagal menonaktifkan tema otomatis. Silakan coba lagi.",
    UiTextKey.SettingsMsgVoiceSaveFailed to "Gagal menyimpan pengaturan suara. Silakan coba lagi.",
    UiTextKey.SettingsMsgNotificationSaveFailed to "Gagal menyimpan pengaturan notifikasi. Silakan coba lagi.",
    UiTextKey.AuthMsgEmailEmpty to "Email tidak boleh kosong",
    UiTextKey.AuthMsgEmailInvalid to "Format email tidak valid",
    UiTextKey.AuthMsgTooManyLogins to "Terlalu banyak percobaan masuk. Silakan coba lagi nanti.",
    UiTextKey.AuthMsgTooManyResets to "Terlalu banyak percobaan atur ulang kata sandi. Silakan coba lagi nanti.",
    UiTextKey.AuthMsgGoogleEmptyToken to "Masuk dengan Google gagal: token ID kosong.",
    UiTextKey.AuthMsgGoogleNoToken to "Masuk dengan Google gagal: token ID tidak diterima.",
    UiTextKey.AuthMsgGoogleFailedCode to "Masuk dengan Google gagal (kode {code}).",
    UiTextKey.AuthMsgGoogleNotConfigured to "Masuk dengan Google belum dikonfigurasi untuk build ini.",
    UiTextKey.ErrUnknown to "Terjadi kesalahan yang tidak diketahui.",
    UiTextKey.ErrNetworkFailed to "Koneksi jaringan gagal. Periksa koneksi internet Anda.",
    UiTextKey.ErrOperationTimedOut to "Waktu operasi habis. Silakan coba lagi.",
    UiTextKey.ErrCancelled to "Operasi dibatalkan.",
    UiTextKey.ErrUnexpected to "Terjadi kesalahan tak terduga. Silakan coba lagi.",
    UiTextKey.ErrAuthInvalidEmail to "Format alamat email salah.",
    UiTextKey.ErrAuthWrongPassword to "Kata sandi salah.",
    UiTextKey.ErrAuthUserNotFound to "Tidak ada akun dengan email ini.",
    UiTextKey.ErrAuthUserDisabled to "Akun ini telah dinonaktifkan.",
    UiTextKey.ErrAuthTooManyRequests to "Terlalu banyak permintaan. Silakan coba lagi nanti.",
    UiTextKey.ErrAuthEmailInUse to "Alamat email ini sudah digunakan oleh akun lain.",
    UiTextKey.ErrAuthFailed to "Autentikasi gagal. Silakan coba lagi.",
    UiTextKey.ErrDbPermission to "Anda tidak memiliki izin untuk mengakses data ini.",
    UiTextKey.ErrDbUnavailable to "Layanan sedang tidak tersedia. Silakan coba lagi nanti.",
    UiTextKey.ErrDbGeneric to "Kesalahan database. Silakan coba lagi.",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "Gagal memuat lembar belajar.",
    UiTextKey.LearningMsgSheetLoadFailed to "Gagal memuat lembar belajar.",
    UiTextKey.LearningMsgSheetGenerateCancelled to "Pembuatan lembar belajar dibatalkan.",
    UiTextKey.LearningMsgSheetGenerateFailed to "Gagal membuat lembar belajar. Silakan coba lagi.",
    UiTextKey.LearningMsgQuizParseIncomplete to "Kuis hanya memiliki {parsed} dari {total} soal. Silakan buat ulang.",
    UiTextKey.LearningMsgQuizGenerateCancelled to "Pembuatan kuis dibatalkan.",
    UiTextKey.LearningMsgQuizGenerateFailed to "Gagal membuat kuis. Silakan coba lagi.",
    UiTextKey.LearningMsgShareNotReady to "Konten lembar belum siap. Harap tunggu hingga selesai dimuat.",
    UiTextKey.QuizMsgNotGenerated to "Belum ada kuis yang dibuat.",
    UiTextKey.QuizMsgCorrupted to "Kuis yang tersimpan rusak. Silakan buat ulang.",
    UiTextKey.QuizMsgLoadFailed to "Gagal memuat kuis.",
    UiTextKey.QuizMsgSubmitFailed to "Gagal mengirim kuis. Silakan coba lagi.",
    UiTextKey.ShareMsgFailed to "Gagal membagikan. Silakan coba lagi.",
    UiTextKey.WordBankMsgLoadFailed to "Gagal memuat bank kata.",
    UiTextKey.WordBankMsgDeleteFailed to "Gagal menghapus kata. Silakan coba lagi.",
    UiTextKey.WordBankMsgNeedMoreRecords to "Perlu {count} catatan lagi untuk memperbarui bank kata",
    UiTextKey.WordBankMsgNoHistory to "Tidak ada riwayat terjemahan untuk bahasa ini",
    UiTextKey.WordBankMsgGenerateFailed to "Gagal membuat bank kata. Silakan coba lagi.",
    UiTextKey.WordBankMsgShareIncomplete to "Data kata tidak lengkap. Muat ulang dan coba lagi.",
    UiTextKey.CustomWordsMsgOriginalRequired to "Kata asli wajib diisi",
    UiTextKey.CustomWordsMsgOriginalTooLong to "Kata asli tidak boleh lebih dari {max} karakter",
    UiTextKey.CustomWordsMsgTranslatedRequired to "Kata terjemahan wajib diisi",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "Kata terjemahan tidak boleh lebih dari {max} karakter",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "Pelafalan tidak boleh lebih dari {max} karakter",
    UiTextKey.CustomWordsMsgExampleTooLong to "Contoh tidak boleh lebih dari {max} karakter",
    UiTextKey.CustomWordsMsgDuplicate to "Kata ini sudah ada di bank kata kustom Anda",
    UiTextKey.CustomWordsMsgAddFailed to "Gagal menambahkan kata",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "Permintaan pembaruan bahasa tidak valid",
    UiTextKey.CustomWordsMsgTranslateFailed to "Terjemahan gagal: {detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "Gagal memperbarui bahasa kata",
    UiTextKey.CustomWordsMsgLoadFailed to "Gagal memuat kata kustom",
    UiTextKey.FavoritesMsgLoadFailed to "Gagal memuat favorit",
    UiTextKey.FavoritesMsgLoadMoreFailed to "Gagal memuat lebih banyak favorit",
    UiTextKey.FavoritesMsgRefreshFailed to "Gagal memperbarui favorit",
    UiTextKey.FavoritesMsgRemoveFailed to "Gagal menghapus favorit",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "Gagal menghapus item yang dipilih",
    UiTextKey.FavoritesLoadMore to "Muat Lebih Banyak",
    UiTextKey.A11yConfirmDelete to "Konfirmasi hapus",
    UiTextKey.A11yDeleteMode to "Mode hapus",
    UiTextKey.A11yExpand to "Bentangkan",
    UiTextKey.A11yCollapse to "Ciutkan",
    UiTextKey.EmptyNoHistoryTitle to "Belum Ada Riwayat",
    UiTextKey.EmptyNoFavoritesTitle to "Tidak Ada Favorit",
    UiTextKey.EmptyNoLearningTitle to "Tidak Ada Materi Belajar",
    UiTextKey.EmptySharedItemsMessage to "Belum ada item yang dibagikan kepada Anda",
    UiTextKey.SharedMaterialLoadingContent to "Memuat konten...",
    UiTextKey.HelpVersionTemplate to "Versi: {version}",
    UiTextKey.NavSignInToUse to "Masuk untuk menggunakan {feature}.",
    UiTextKey.NavSignInAction to "Masuk",
    UiTextKey.NavTabLocked to "Terkunci",
    UiTextKey.HomeRecentTitle to "Terjemahan terbaru",
    UiTextKey.HomeRecentEmpty to "Terjemahan terbaru Anda akan muncul di sini.",
    UiTextKey.HomeSeeAll to "Lihat semua",
    UiTextKey.HomeQuickActionsTitle to "Mulai menerjemahkan",
    UiTextKey.HomeGuestTitle to "Masuk untuk fitur lainnya",
    UiTextKey.TranslateSwapLanguages to "Tukar bahasa",
    UiTextKey.TranslateShare to "Bagikan",
    UiTextKey.TranslateSaveFavorite to "Simpan ke favorit",
    UiTextKey.TranslateAddToWords to "Tambahkan ke kata saya",
    UiTextKey.TranslateCopied to "Disalin",
    UiTextKey.TranslateSavedFavorite to "Disimpan ke favorit",
    UiTextKey.TranslateAlreadyFavorite to "Sudah ada di favorit Anda",
    UiTextKey.TranslateAddedToWords to "Ditambahkan ke kata saya",
    UiTextKey.TranslateFavoritesFull to "Favorit penuh. Hapus satu untuk menyimpan yang lain.",
    UiTextKey.TranslateAutoTranslate to "Terjemahkan setelah berbicara",
    UiTextKey.FavoritesAddNote to "Tambah catatan",
    UiTextKey.FavoritesEditNote to "Edit catatan",
    UiTextKey.FavoritesNoteLabel to "Catatan",
    UiTextKey.FavoritesNoteSaved to "Catatan disimpan",
    UiTextKey.FavoritesNoteSaveFailed to "Tidak dapat menyimpan catatan. Silakan coba lagi.",
    UiTextKey.FavoritesFilterAll to "Semua",
    UiTextKey.QuizFeedbackCorrect to "Benar!",
    UiTextKey.QuizFeedbackWrong to "Belum tepat",
    UiTextKey.QuizStateCorrectAnswer to "Jawaban benar",
    UiTextKey.QuizStateWrongAnswer to "Jawaban salah",
    UiTextKey.QuizUnansweredTitle to "Beberapa soal belum dijawab",
    UiTextKey.QuizUnansweredMessage to "{count} soal belum dijawab. Soal itu akan dihitung salah.",
    UiTextKey.QuizSubmitAnyway to "Tetap kirim",
    UiTextKey.QuizGoToUnanswered to "Jawab sekarang",
    UiTextKey.QuizResultExcellent to "Luar biasa!",
    UiTextKey.QuizResultGood to "Usaha yang bagus!",
    UiTextKey.QuizResultKeepPractising to "Terus berlatih!",
    UiTextKey.QuizPracticeWrong to "Latih jawaban salah",
    UiTextKey.QuizPracticeNoCoins to "Ronde latihan: tidak ada koin yang diberikan.",
    UiTextKey.LearningSheetStartQuiz to "Mulai kuis",
    UiTextKey.LearningCardCountTemplate to "{count} terjemahan",
    UiTextKey.LearningCardWaitOther to "Lembar lain sedang dibuat. Harap tunggu.",
    UiTextKey.LearningCardReadyFirst to "Siap membuat lembar pertama Anda.",
    UiTextKey.LearningCardReadyRegen to "Cukup terjemahan baru untuk lembar baru.",
    UiTextKey.LearningCardOpenSheet to "Buka lembar",
    UiTextKey.ReviewTitle to "Ulasan",
    UiTextKey.ReviewShowAnswer to "Tampilkan jawaban",
    UiTextKey.ReviewGradeAgain to "Lagi",
    UiTextKey.ReviewGradeHard to "Sulit",
    UiTextKey.ReviewGradeGood to "Bagus",
    UiTextKey.ReviewGradeEasy to "Mudah",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} hari",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "Baru",
    UiTextKey.ReviewTapToFlip to "Ketuk kartu untuk melihat jawaban",
    UiTextKey.ReviewListen to "Dengar",
    UiTextKey.ReviewEmptyTitle to "Belum ada kata untuk diulas",
    UiTextKey.ReviewEmptyMessage to "Buat bank kata atau tambahkan kata Anda sendiri terlebih dahulu.",
    UiTextKey.ReviewOpenWordBank to "Buka bank kata",
    UiTextKey.ReviewCaughtUpTitle to "Semua selesai!",
    UiTextKey.ReviewCaughtUpTomorrow to "Kembali besok untuk ulasan berikutnya.",
    UiTextKey.ReviewCaughtUpTemplate to "Ulasan berikutnya dalam {days} hari.",
    UiTextKey.ReviewFinishedTitle to "Sesi selesai",
    UiTextKey.ReviewFinishedTemplate to "Kartu diulas: {count}",
    UiTextKey.ReviewLoadError to "Tidak dapat memuat kata Anda. Periksa koneksi dan coba lagi.",
    UiTextKey.ReviewDoneButton to "Selesai",
    UiTextKey.LearningCardReview to "Ulas kata",
    UiTextKey.ReviewAnswerLabel to "Arti",
    UiTextKey.ReviewGradePrompt to "Seberapa baik Anda mengingatnya?",
    UiTextKey.StatsTitle to "Kemajuanmu",
    UiTextKey.StatsCurrentStreak to "Rentetan saat ini",
    UiTextKey.StatsBestStreak to "Rentetan terbaik",
    UiTextKey.StatsToday to "Hari ini",
    UiTextKey.StatsDaysUnit to "hari",
    UiTextKey.StatsDailyGoalTitle to "Target harian",
    UiTextKey.StatsDailyGoalHint to "Setiap terjemahan, kartu ulasan, dan jawaban kuis dihitung 1.",
    UiTextKey.StatsWeekTitle to "7 hari terakhir",
    UiTextKey.StatsWeekSummaryTemplate to "{count} aktivitas dalam 7 hari terakhir",
    UiTextKey.StatsCalendarTitle to "12 minggu terakhir",
    UiTextKey.StatsCalendarSummaryTemplate to "Aktif {count} dari 84 hari terakhir",
    UiTextKey.StatsCalendarLess to "Sedikit",
    UiTextKey.StatsCalendarMore to "Banyak",
    UiTextKey.StatsQuizTitle to "Skor kuis",
    UiTextKey.StatsQuizEmpty to "Selesaikan kuis untuk melihat skormu di sini.",
    UiTextKey.StatsQuizSummaryTemplate to "Skor terakhir {latest}%, rata-rata {average}%",
    UiTextKey.StatsLanguagesTitle to "Terjemahan per bahasa",
    UiTextKey.StatsLanguagesEmpty to "Belum ada terjemahan.",
    UiTextKey.HomeTodayTitle to "Target hari ini",
    UiTextKey.HomeGoalTemplate to "{done} dari {goal} selesai",
    UiTextKey.HomeGoalReached to "Target tercapai. Bagus sekali!",
    UiTextKey.HomeStreakTemplate to "Hari berturut-turut: {days}",
    UiTextKey.HomeSeeProgress to "Lihat kemajuanmu",
    UiTextKey.WordBankSearchHint to "Cari kata",
    UiTextKey.WordBankClearSearch to "Hapus pencarian",
    UiTextKey.WordBankFilterAll to "Semua",
    UiTextKey.WordBankLevelBeginner to "Pemula",
    UiTextKey.WordBankLevelIntermediate to "Menengah",
    UiTextKey.WordBankLevelAdvanced to "Lanjutan",
    UiTextKey.WordBankShowingTemplate to "{shown} dari {total} kata",
    UiTextKey.WordBankClearFilters to "Hapus filter",
    UiTextKey.ChatDateToday to "Hari ini",
    UiTextKey.ChatDateYesterday to "Kemarin",
    UiTextKey.ChatHideOriginal to "Sembunyikan asli",
    UiTextKey.ChatJumpToLatest to "Ke pesan terbaru",
    UiTextKey.ChatEmptyHint to "Tips: ketuk Terjemahkan untuk membaca pesan temanmu dalam bahasamu.",
    UiTextKey.ShareNewLabel to "Baru",
    UiTextKey.ShareAddToMyWords to "Tambahkan ke kata saya",
    UiTextKey.FriendsSearchHint to "Cari orang berdasarkan nama pengguna",
    UiTextKey.FriendsMoreOptions to "Opsi lain untuk {username}",
    UiTextKey.FriendsRemoveSelectedTemplate to "Hapus ({count})",
    UiTextKey.ShareSendToFriend to "Kirim ke teman",
    UiTextKey.ShareSentTemplate to "Terkirim ke {username}",
    UiTextKey.SettingsAccountTitle to "Akun",
    UiTextKey.SettingsAppearanceTitle to "Tampilan",
    UiTextKey.SettingsLearningTitle to "Belajar",
    UiTextKey.SettingsAppearanceGuestDesc to "Hanya disimpan di perangkat ini. Masuk untuk menyimpannya di akun Anda.",
    UiTextKey.A11yShowPassword to "Tampilkan kata sandi",
    UiTextKey.A11yHidePassword to "Sembunyikan kata sandi",
    UiTextKey.A11yLoading to "Memuat",
    UiTextKey.PermissionOpenSettings to "Buka pengaturan",
    UiTextKey.PermissionBlockedMessage to "Izin ini dimatikan. Buka Pengaturan, masuk ke Izin, lalu izinkan.",
    UiTextKey.MicPermissionTitle to "Gunakan mikrofon",
    UiTextKey.NotifPermissionTitle to "Nyalakan notifikasi?",
    UiTextKey.NotifPermissionMessage to "Dapatkan pemberitahuan saat teman mengirimimu pesan, permintaan pertemanan, atau " +
            "item yang dibagikan. Kamu bisa mematikannya kapan saja di pengaturan ponsel.",
    UiTextKey.ActionNotNow to "Nanti saja",
    UiTextKey.OnboardingLanguageTitle to "Pilih bahasamu",
    UiTextKey.OnboardingLanguageDesc to "Aplikasi akan menampilkan teks dalam bahasa ini. Kamu bisa mengubahnya nanti di Pengaturan.",
    UiTextKey.OnboardingPageIndicator to "Halaman {current} dari {total}",
    UiTextKey.ShopCoinsHowTitle to "Cara mendapatkan koin",
    UiTextKey.ShopCoinsSpendLine to "• Gunakan koin di sini untuk menambah catatan riwayat dan membuka tema warna baru",
    UiTextKey.ErrSpeechTimedOut to "Waktu pengenalan habis. Silakan coba lagi.",
    UiTextKey.ErrSpeechNoMatch to "Tidak ada suara yang terdeteksi. Bicaralah dengan jelas lalu coba lagi.",
    UiTextKey.ErrSpeechBadRequest to "Permintaan tidak valid. Periksa pengaturan Anda.",
    UiTextKey.ErrSpeechFailed to "Pengenalan suara gagal. Silakan coba lagi.",
    UiTextKey.ErrTranslationTimedOut to "Waktu terjemahan habis. Silakan coba lagi.",
    UiTextKey.ErrServiceBusy to "Layanan sementara tidak tersedia. Silakan coba lagi nanti.",
    UiTextKey.ErrTranslationUnavailable to "Layanan terjemahan tidak tersedia. Mulai ulang aplikasi lalu coba lagi.",
    UiTextKey.ErrTranslationInvalidInput to "Input tidak valid. Periksa teks Anda lalu coba lagi.",
    UiTextKey.ErrTranslationFailed to "Terjemahan gagal. Silakan coba lagi.",
    UiTextKey.ErrLanguageNotSupported to "Bahasa yang dipilih tidak didukung.",
    UiTextKey.ErrOcrNoText to "Tidak ada teks yang terdeteksi pada gambar. Coba gambar yang lebih jelas.",
    UiTextKey.ErrOcrLoadFailed to "Gagal memuat gambar. Silakan coba lagi.",
    UiTextKey.ErrOcrFailed to "Pengenalan gambar gagal. Silakan coba lagi.",
    UiTextKey.ErrTtsFailed to "Sintesis suara gagal. Silakan coba lagi.",
    UiTextKey.ErrTtsNoText to "Tidak ada teks untuk dibacakan.",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "Bahasa offline",
    UiTextKey.OfflineLanguagesRowDesc to "Terjemahkan teks ketikan tanpa internet",
    UiTextKey.OfflineLanguagesIntro to "Unduh bahasa untuk menerjemahkan teks ketikan tanpa internet. Suara dan pembacaan tetap " +
        "memerlukan internet.",
    UiTextKey.OfflineLangChinese to "Mandarin (Kanton, Tradisional, Sederhana)",
    UiTextKey.OfflineLangEnglishNote to "Diperlukan untuk semua bahasa offline",
    UiTextKey.OfflinePackSize to "Sekitar {size} MB",
    UiTextKey.OfflinePackDownload to "Unduh",
    UiTextKey.OfflinePackDownloading to "Mengunduh…",
    UiTextKey.OfflinePackWaitingWifi to "Menunggu Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "Sudah diunduh",
    UiTextKey.OfflinePackFailed to "Unduhan gagal",
    UiTextKey.OfflinePackDeleteTitle to "Hapus {language}?",
    UiTextKey.OfflinePackDeleteMessage to "Anda bisa mengunduhnya lagi nanti.",
    UiTextKey.OfflinePackDeleteFailed to "Tidak dapat menghapus bahasa. Silakan coba lagi.",
    UiTextKey.OfflineWifiOnly to "Unduh hanya lewat Wi-Fi",
    UiTextKey.OfflineCantoneseNote to "Tanpa internet, bahasa Kanton menghasilkan bahasa Mandarin tulis standar dengan aksara " +
        "Hong Kong, bukan bahasa Kanton tulis.",
    UiTextKey.OfflineByGoogle to "Terjemahan offline oleh Google",
    UiTextKey.OfflineNeedsInternet to "Perlu internet",
    UiTextKey.OfflinePackMissing to "Untuk menerjemahkan pasangan ini tanpa internet, unduh bahasanya di Bahasa offline.",
    UiTextKey.OfflineNeedSourceLanguage to "Tanpa internet, silakan pilih bahasa asal.",
    UiTextKey.OfflineLanguageNotAvailable to "Tanpa internet, hanya bahasa Inggris, Mandarin, dan Jepang yang bisa diterjemahkan.",
    UiTextKey.OfflineTranslationFailed to "Terjemahan offline gagal. Silakan coba lagi.",
    UiTextKey.HelpOfflineBody to "Teks ketikan dapat diterjemahkan tanpa internet setelah Anda mengunduh bahasanya di " +
        "Pengaturan > Bahasa offline. Hasil offline kurang akurat, dan bahasa Kanton menghasilkan " +
        "bahasa Mandarin tulis standar. Suara dan pembacaan tetap memerlukan internet. Terjemahan " +
        "offline oleh Google.",
    UiTextKey.OfflineWifiOnlyActiveNote to "Unduhan yang sudah dimulai tetap memakai pengaturannya; perubahan berlaku untuk unduhan baru.",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "Terjemahan foto",
    UiTextKey.PhotoReading to "Membaca teks…",
    UiTextKey.PhotoTranslating to "Menerjemahkan…",
    UiTextKey.PhotoShowTranslated to "Terjemahan",
    UiTextKey.PhotoShowOriginal to "Asli",
    UiTextKey.PhotoTextList to "Daftar teks",
    UiTextKey.PhotoShowPhoto to "Tampilkan foto",
    UiTextKey.PhotoTapHint to "Ketuk blok untuk menyalin, mendengarkan, atau menyimpannya.",
    UiTextKey.PhotoTranslationLabel to "Terjemahan",
    UiTextKey.PhotoUseAllText to "Gunakan semua teks di Terjemahkan",
    UiTextKey.PhotoUseInTranslate to "Gunakan di Terjemahkan",
    UiTextKey.PhotoSaveToHistory to "Simpan ke riwayat",
    UiTextKey.PhotoSavedToHistory to "Disimpan ke riwayat",
    UiTextKey.PhotoSaveFailed to "Tidak dapat menyimpan. Coba lagi.",
    UiTextKey.PhotoSaveNeedsLanguage to "Pilih bahasa asal untuk menyimpan.",
    UiTextKey.PhotoTranslateFailed to "Tidak dapat menerjemahkan foto ini. Coba lagi.",
    UiTextKey.HelpPhotoBody to
        "Ambil atau pilih foto di Terjemahkan untuk melihat " +
        "terjemahan langsung di foto. Beralih antara Terjemahan dan " +
        "Asli, cubit untuk memperbesar, dan ketuk blok untuk " +
        "menyalin, mendengarkan, menyimpan, atau menggunakannya. " +
        "Daftar teks menampilkan setiap blok sebagai teks. Teks di " +
        "latar melengkung atau ramai mungkin tidak tertutup rapi.",
)
