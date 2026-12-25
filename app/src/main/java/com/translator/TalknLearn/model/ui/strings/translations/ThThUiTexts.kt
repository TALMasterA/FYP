package com.translator.TalknLearn.model.ui

/**
 * Thai (th-TH) UI text map — ข้อความภาษาไทย.
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val ThThUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "ใช้ไมโครโฟน",
    UiTextKey.CopyButton to "คัดลอก",
    UiTextKey.SpeakScriptButton to "อ่านข้อความต้นฉบับ",
    UiTextKey.TranslateButton to "แปล",
    UiTextKey.CopyTranslationButton to "คัดลอกคำแปล",
    UiTextKey.SpeakTranslationButton to "อ่านคำแปล",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "ภาษาแอป",
    UiTextKey.DetectLanguageLabel to "ตรวจจับภาษา",
    UiTextKey.TranslateToLabel to "แปลเป็น",

    // Language names
    UiTextKey.LangEnUs to "อังกฤษ",
    UiTextKey.LangZhHk to "กวางตุ้ง",
    UiTextKey.LangJaJp to "ญี่ปุ่น",
    UiTextKey.LangZhCn to "จีน (ตัวย่อ)",
    UiTextKey.LangFrFr to "ฝรั่งเศส",
    UiTextKey.LangDeDe to "เยอรมัน",
    UiTextKey.LangKoKr to "เกาหลี",
    UiTextKey.LangEsEs to "สเปน",
    UiTextKey.LangIdId to "อินโดนีเซีย",
    UiTextKey.LangViVn to "เวียดนาม",
    UiTextKey.LangThTh to "ไทย",
    UiTextKey.LangFilPh to "ฟิลิปปินส์",
    UiTextKey.LangMsMy to "มาเลย์",
    UiTextKey.LangPtBr to "โปรตุเกส",
    UiTextKey.LangItIt to "อิตาลี",
    UiTextKey.LangRuRu to "รัสเซีย",

    // Navigation
    UiTextKey.NavHistory to "ประวัติ",
    UiTextKey.NavLogin to "เข้าสู่ระบบ",
    UiTextKey.NavLogout to "ออกจากระบบ",
    UiTextKey.NavBack to "ย้อนกลับ",
    UiTextKey.ActionCancel to "ยกเลิก",
    UiTextKey.ActionDelete to "ลบ",
    UiTextKey.ActionOpen to "เปิด",
    UiTextKey.ActionName to "ตั้งชื่อ",
    UiTextKey.ActionSave to "บันทึก",
    UiTextKey.ActionConfirm to "ยืนยัน",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "พิมพ์ที่นี่หรือใช้ไมโครโฟน...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "หน้าก่อน",
    UiTextKey.PaginationNextLabel to "หน้าถัดไป",
    UiTextKey.PaginationPageLabelTemplate to "หน้า {page} / {total}",

    // Toast
    UiTextKey.DisableText to "เข้าสู่ระบบเพื่อแปลและบันทึกประวัติ",

    // Error
    UiTextKey.ErrorRetryButton to "ลองใหม่",

    // Shop
    UiTextKey.ShopTitle to "ร้านค้า",
    UiTextKey.ShopCoinBalance to "เหรียญของฉัน",
    UiTextKey.ShopHistoryExpansionTitle to "ขยายประวัติ",
    UiTextKey.ShopHistoryExpansionDesc to "ขยายจำนวนประวัติเพื่อดูคำแปลมากขึ้น",
    UiTextKey.ShopCurrentLimit to "จำนวนปัจจุบัน: {limit} รายการ",
    UiTextKey.ShopMaxLimit to "จำนวนสูงสุด:",
    UiTextKey.ShopBuyHistoryExpansion to "ซื้อ (+{increment} รายการ, {cost} เหรียญ)",
    UiTextKey.ShopInsufficientCoins to "เหรียญไม่พอ",
    UiTextKey.ShopMaxLimitReached to "ถึงจำนวนสูงสุดแล้ว",
    UiTextKey.ShopHistoryExpandedTitle to "ขยายสำเร็จ!",
    UiTextKey.ShopHistoryExpandedMessage to "จำนวนประวัติของคุณตอนนี้คือ {limit} รายการ! ดูคำแปลได้มากขึ้น!",
    UiTextKey.ShopColorPaletteTitle to "ธีมสี",
    UiTextKey.ShopColorPaletteDesc to "เลือกธีมสี 10 เหรียญต่อธีม",
    UiTextKey.ShopEntry to "ร้านค้า",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "ตั้งค่าเสียง",
    UiTextKey.VoiceSettingsDesc to "เลือกเสียงอ่านสำหรับแต่ละภาษา",

    // Instructions
    UiTextKey.SpeechInstructions to "กดไมค์เพื่อรู้จำเสียง แล้วแปล หากตรวจจับอัตโนมัติไม่อัพเดทหลังเปลี่ยน กดรีเฟรชที่มุมขวา",
    UiTextKey.HomeInstructions to "เลือกฟีเจอร์เพื่อเริ่มต้น",
    UiTextKey.ContinuousInstructions to "เลือกสองภาษาและเริ่มโหมดสนทนา",

    // Home
    UiTextKey.HomeTitle to "แปลทันที",
    UiTextKey.HelpTitle to "ช่วยเหลือ",
    UiTextKey.SpeechTitle to "แปลด่วน",
    UiTextKey.HomeStartButton to "เริ่มแปล",

    // Help
    UiTextKey.HelpCurrentTitle to "ฟีเจอร์ปัจจุบัน",
    UiTextKey.HelpCautionTitle to "ข้อควรระวัง",
    UiTextKey.HelpCurrentFeatures to "ฟีเจอร์ปัจจุบัน:\n" +
            "  • แปลด่วน: รู้จำเสียงและแปล\n" +
            "  • สนทนาต่อเนื่อง: แปลเสียงสองทาง\n" +
            "  • ประวัติ: ดูคำแปลก่อนหน้า\n" +
            "  • สื่อการเรียน: สร้างคำศัพท์และแบบทดสอบ\n\n" +
            "การแปล:\n" +
            "  • รู้จำเสียง Azure AI\n" +
            "  • บริการแปล Azure\n",
    UiTextKey.HelpCaution to "ข้อควรระวัง:\n" +
            "  • รู้จำเสียงต้องใช้อินเทอร์เน็ต\n" +
            "  • แคชแปลในเครื่องใช้งานออฟไลน์ได้\n" +
            "  • ตรวจสอบคำแปลสำคัญกับผู้เชี่ยวชาญ\n\n" +
            "บัญชีและข้อมูล:\n" +
            "  • ประวัติ การเรียน และเหรียญต้องเข้าสู่ระบบ\n" +
            "  • ข้อมูลเก็บอย่างปลอดภัยใน Firebase Firestore\n\n" +
            "แก้ไขปัญหา:\n" +
            "  • หากไม่ทำงาน เปิดแอปใหม่\n",
    UiTextKey.HelpNotesTitle to "เคล็ดลับ",
    UiTextKey.HelpNotes to "💡 เคล็ดลับการใช้งาน:\n\n" +
            "เพื่อคำแปลที่ดี:\n" +
            "  • พูดชัดเจนด้วยความเร็วปกติ\n" +
            "  • ลดเสียงรบกวนเพื่อรู้จำได้ดีขึ้น\n" +
            "  • แปลด่วนเหมาะกับประโยคสั้น\n\n" +
            "ภาษาแอป:\n" +
            "  • ค่าเริ่มต้น: อังกฤษ, ภาษาอื่นโดย AI\n" +
            "  • เวอร์ชันกวางตุ้งแปลด้วยมือ\n" +
            "อัพเดทและฟีดแบ็ก:\n" +
            "  • เวอร์ชันแอปที่ ตั้งค่า → เกี่ยวกับ\n" +
            "  • ส่งฟีดแบ็กที่ ตั้งค่า → ฟีดแบ็ก\n",

    // Feedback
    UiTextKey.FeedbackTitle to "ฟีดแบ็ก",
    UiTextKey.FeedbackDesc to "ขอบคุณสำหรับฟีดแบ็ก! แชร์คำแนะนำ บั๊ก หรือการให้คะแนน",
    UiTextKey.FeedbackMessagePlaceholder to "พิมพ์ฟีดแบ็ก...",
    UiTextKey.FeedbackSubmitButton to "ส่ง",
    UiTextKey.FeedbackSubmitting to "กำลังส่ง...",
    UiTextKey.FeedbackSuccessTitle to "ขอบคุณ!",
    UiTextKey.FeedbackSuccessMessage to "ฟีดแบ็กของคุณถูกส่งเรียบร้อย ขอบคุณ!",
    UiTextKey.FeedbackErrorTitle to "ส่งไม่สำเร็จ",
    UiTextKey.FeedbackErrorMessage to "ส่งไม่สำเร็จ ตรวจสอบการเชื่อมต่อแล้วลองใหม่",
    UiTextKey.FeedbackMessageRequired to "กรุณาพิมพ์ฟีดแบ็ก",

    // Continuous mode
    UiTextKey.ContinuousTitle to "สนทนาต่อเนื่อง",
    UiTextKey.ContinuousStartButton to "เริ่มสนทนา",
    UiTextKey.ContinuousStopButton to "หยุดบันทึก",
    UiTextKey.ContinuousStartScreenButton to "สนทนาต่อเนื่อง",
    UiTextKey.ContinuousPersonALabel to "A กำลังพูด",
    UiTextKey.ContinuousPersonBLabel to "B กำลังพูด",
    UiTextKey.ContinuousCurrentStringLabel to "ข้อความปัจจุบัน:",
    UiTextKey.ContinuousSpeakerAName to "คน A",
    UiTextKey.ContinuousSpeakerBName to "คน B",
    UiTextKey.ContinuousTranslationSuffix to " · คำแปล",
    UiTextKey.ContinuousPreparingMicText to "กำลังเตรียมไมค์...(ยังไม่ต้องพูด)",
    UiTextKey.ContinuousTranslatingText to "กำลังแปล...",

    // History
    UiTextKey.HistoryTitle to "ประวัติ",
    UiTextKey.HistoryTabDiscrete to "แปลด่วน",
    UiTextKey.HistoryTabContinuous to "สนทนาต่อเนื่อง",
    UiTextKey.HistoryNoContinuousSessions to "ยังไม่มีเซสชันสนทนา",
    UiTextKey.HistoryNoDiscreteRecords to "ยังไม่มีคำแปล",
    UiTextKey.DialogDeleteRecordTitle to "ลบรายการ?",
    UiTextKey.DialogDeleteRecordMessage to "การกระทำนี้ไม่สามารถย้อนกลับได้",
    UiTextKey.DialogDeleteSessionTitle to "ลบเซสชัน?",
    UiTextKey.DialogDeleteSessionMessage to "รายการทั้งหมดในเซสชันนี้จะถูกลบ ไม่สามารถย้อนกลับได้",
    UiTextKey.HistoryDeleteSessionButton to "ลบ",
    UiTextKey.HistoryNameSessionTitle to "ตั้งชื่อ",
    UiTextKey.HistorySessionNameLabel to "ชื่อเซสชัน",
    UiTextKey.HistorySessionTitleTemplate to "เซสชัน {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} รายการ",

    // Filter
    UiTextKey.FilterDropdownDefault to "ทุกภาษา",
    UiTextKey.FilterTitle to "กรองประวัติ",
    UiTextKey.FilterLangDrop to "ภาษา",
    UiTextKey.FilterKeyword to "คำค้นหา",
    UiTextKey.FilterApply to "ใช้",
    UiTextKey.FilterCancel to "ยกเลิก",
    UiTextKey.FilterClear to "ล้างตัวกรอง",
    UiTextKey.FilterHistoryScreenTitle to "ตัวกรอง",

    // Auth
    UiTextKey.AuthLoginTitle to "เข้าสู่ระบบ",
    UiTextKey.AuthRegisterTitle to "สมัครสมาชิก (หยุดชั่วคราว)",
    UiTextKey.AuthLoginHint to "ใช้อีเมลและรหัสผ่านที่ลงทะเบียนไว้",
    UiTextKey.AuthRegisterRules to "สมัครสมาชิกหยุดชั่วคราวระหว่างพัฒนา\nหมายเหตุ: อีเมลไม่ถูกต้องจะไม่สามารถกู้รหัสผ่านได้\n" +
            "กฎการสมัคร:\n" +
            "• รูปแบบอีเมลที่ถูกต้อง (เช่น name@example.com)\n" +
            "• รหัสผ่านอย่างน้อย 8 ตัวอักษร\n" +
            "• ยืนยันรหัสผ่านต้องตรงกัน",
    UiTextKey.AuthEmailLabel to "อีเมล",
    UiTextKey.AuthPasswordLabel to "รหัสผ่าน",
    UiTextKey.AuthConfirmPasswordLabel to "ยืนยันรหัสผ่าน",
        UiTextKey.AuthLoginButton to "เข้าสู่ระบบ",
        UiTextKey.AuthGoogleSignInButton to "ลงชื่อเข้าใช้ด้วย Google",
    UiTextKey.AuthRegisterButton to "สมัครสมาชิก",
    UiTextKey.AuthToggleToRegister to "ยังไม่มีบัญชี? สมัคร (หยุดชั่วคราว)",
    UiTextKey.AuthToggleToLogin to "มีบัญชีแล้ว? เข้าสู่ระบบ",
    UiTextKey.AuthErrorPasswordsMismatch to "รหัสผ่านไม่ตรงกัน",
    UiTextKey.AuthErrorPasswordTooShort to "รหัสผ่านอย่างน้อย 8 ตัวอักษร",
    UiTextKey.AuthRegistrationDisabled to "สมัครสมาชิกหยุดชั่วคราวระหว่างพัฒนา",
    UiTextKey.AuthResetEmailSent to "อีเมลรีเซ็ตถูกส่ง (ถ้ามีบัญชี) ตรวจสอบกล่องจดหมาย",

    // Password reset
    UiTextKey.ForgotPwText to "ลืมรหัสผ่าน?",
    UiTextKey.ResetPwTitle to "รีเซ็ตรหัสผ่าน",
    UiTextKey.ResetPwText to "กรอกอีเมลบัญชี เราจะส่งลิงก์รีเซ็ต\nตรวจสอบว่าอีเมลลงทะเบียนแล้ว\n",
    UiTextKey.ResetSendingText to "กำลังส่ง...",
    UiTextKey.ResetSendText to "ส่งอีเมลรีเซ็ต",

    // Settings
    UiTextKey.SettingsTitle to "ตั้งค่า",
    UiTextKey.SettingsPrimaryLanguageTitle to "ภาษาหลัก",
    UiTextKey.SettingsPrimaryLanguageDesc to "ใช้สำหรับคำอธิบายและแนะนำในการเรียน",
    UiTextKey.SettingsPrimaryLanguageLabel to "ภาษาหลัก",
    UiTextKey.SettingsFontSizeTitle to "ขนาดตัวอักษร",
    UiTextKey.SettingsFontSizeDesc to "ปรับขนาดตัวอักษร (ซิงค์ข้ามอุปกรณ์)",
    UiTextKey.SettingsScaleTemplate to "สเกล: {pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} เหรียญ",
    UiTextKey.SettingsColorSelectButton to "เลือก",
    UiTextKey.SettingsColorInUse to "กำลังใช้",
    UiTextKey.SettingsPreviewHeadline to "หัวข้อ: ตัวอย่างตัวอักษรใหญ่",
    UiTextKey.SettingsPreviewBody to "เนื้อหา: ตัวอย่างตัวอักษรปกติ",
    UiTextKey.SettingsPreviewLabel to "ป้ายกำกับ: ตัวอย่างตัวอักษรเล็ก",
    UiTextKey.SettingsAboutTitle to "เกี่ยวกับ",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "เข้าสู่ระบบแล้ว ตั้งค่าบันทึกและซิงค์อัตโนมัติ",
    UiTextKey.SettingsThemeTitle to "ธีม",
    UiTextKey.SettingsThemeSystem to "ระบบ",
    UiTextKey.SettingsThemeLight to "สว่าง",
    UiTextKey.SettingsThemeDark to "มืด",
    UiTextKey.SettingsThemeScheduled to "ตามเวลา",
    UiTextKey.SettingsResetPW to "รีเซ็ตรหัสผ่าน",
    UiTextKey.SettingsNotLoggedInWarning to "เข้าสู่ระบบเพื่อดูตั้งค่าบัญชี ภาษาแอปเปลี่ยนได้โดยไม่ต้องเข้าสู่ระบบ",
    UiTextKey.SettingsVoiceLanguageLabel to "ภาษา",
    UiTextKey.SettingsVoiceSelectLabel to "เสียง",
    UiTextKey.SettingsVoiceDefault to "ค่าเริ่มต้น",

    // Learning
    UiTextKey.LearningTitle to "การเรียน",
    UiTextKey.LearningHintCount to "(*) จำนวน = คำแปลที่มีภาษานี้",
    UiTextKey.LearningErrorTemplate to "ข้อผิดพลาด: %s",
    UiTextKey.LearningGenerate to "สร้าง",
    UiTextKey.LearningRegenerate to "สร้างใหม่",
    UiTextKey.LearningGenerating to "กำลังสร้าง...",
    UiTextKey.LearningSheetTitleTemplate to "สื่อการเรียน {speclanguage}",
    UiTextKey.LearningSheetPrimaryTemplate to "ภาษาหลัก: {speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "รายการปัจจุบัน: {nowCount} (ตอนสร้าง: {savedCount})",
    UiTextKey.LearningSheetNoContent to "ไม่มีเนื้อหา",
    UiTextKey.LearningSheetRegenerate to "สร้างใหม่",
    UiTextKey.LearningSheetGenerating to "กำลังสร้าง...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 นี่คืออะไร?",
    UiTextKey.LearningSheetWhatIsThisDesc to "สื่อการเรียนสร้างจากประวัติแปล ประกอบด้วยคำศัพท์ คำจำกัดความ ตัวอย่าง และหมายเหตุไวยากรณ์ ทดสอบความรู้ด้วยแบบทดสอบ!",
    UiTextKey.LearningRegenBlockedTitle to "ไม่สามารถสร้างใหม่",
    UiTextKey.LearningRegenBlockedMessage to "ต้องมีอย่างน้อย 5 รายการเพิ่มเพื่อสร้างใหม่ ยังขาดอีก {needed}",
    UiTextKey.LearningRegenInfoTitle to "กฎการสร้างใหม่",
    UiTextKey.LearningRegenInfoMessage to "สร้างสื่อการเรียนใหม่:\n\n• ครั้งแรก: เมื่อไหร่ก็ได้\n• สร้างใหม่: ต้องมี 5 รายการเพิ่ม\n\nปุ่มจะเปลี่ยนเขียวเมื่อพร้อม ถ้าเทา แปลเพิ่มอีก!\n\n💡 เคล็ดลับ: หากจำนวนไม่อัพเดท เปิดแอปใหม่",

    // Quiz
    UiTextKey.QuizTitleTemplate to "แบบทดสอบ: {language}",
    UiTextKey.QuizGenerateButton to "🔄 สร้างแบบทดสอบ",
    UiTextKey.QuizGenerating to "⏳ กำลังสร้าง...",
    UiTextKey.QuizBlocked to "🚫 ถูกบล็อก",
    UiTextKey.QuizWait to "⏳ รอ...",
    UiTextKey.QuizCanEarnCoins to "🪙 สามารถรับเหรียญ!",
    UiTextKey.QuizCancelButton to "ยกเลิก",
    UiTextKey.QuizPreviousButton to "ข้อก่อน",
    UiTextKey.QuizNextButton to "ข้อถัดไป",
    UiTextKey.QuizSubmitButton to "ส่ง",
    UiTextKey.QuizRetakeButton to "ทำใหม่",
    UiTextKey.QuizBackButton to "กลับ",
    UiTextKey.QuizLoadingText to "กำลังโหลดแบบทดสอบ...",
    UiTextKey.QuizGeneratingText to "กำลังสร้างแบบทดสอบ...",
    UiTextKey.QuizNoMaterialsTitle to "ไม่พบสื่อ",
    UiTextKey.QuizNoMaterialsMessage to "สร้างสื่อการเรียนก่อน แล้วเข้าแบบทดสอบ",
    UiTextKey.QuizErrorTitle to "⚠️ ข้อผิดพลาดแบบทดสอบ",
    UiTextKey.QuizErrorSuggestion to "แนะนำ: ใช้ปุ่มด้านบนเพื่อสร้างแบบทดสอบ",
    UiTextKey.QuizCompletedTitle to "ทำแบบทดสอบเสร็จ!",
    UiTextKey.QuizAnswerReviewTitle to "ตรวจคำตอบ",
    UiTextKey.QuizYourAnswerTemplate to "คำตอบของคุณ: {Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "คำตอบที่ถูก: {Answer}",
    UiTextKey.QuizQuestionTemplate to "ข้อ {current} / {total}",
    UiTextKey.QuizAnotherGenInProgress to "⏳ กำลังสร้างอื่น กรุณารอ",
    UiTextKey.QuizCoinRulesTitle to "🪙 กฎเหรียญ",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ วิธีรับ:",
    UiTextKey.QuizCoinRulesRequirements to "ข้อกำหนด:",
    UiTextKey.QuizCoinRulesCurrentStatus to "สถานะปัจจุบัน:",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ รับเหรียญได้ในแบบทดสอบถัดไป!",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• ยังขาดอีก {count} สำหรับเหรียญ",
    UiTextKey.QuizCoinRule1Coin to "• 1 เหรียญต่อคำตอบถูก",
    UiTextKey.QuizCoinRuleFirstAttempt to "• นับเฉพาะครั้งแรก",
    UiTextKey.QuizCoinRuleMatchMaterials to "• แบบทดสอบต้องตรงกับสื่อ",
    UiTextKey.QuizCoinRulePlus10 to "• อย่างน้อย 10 รายการเพิ่มจากครั้งรับสุดท้าย",
    UiTextKey.QuizCoinRuleNoDelete to "• เหรียญไม่คืนเมื่อลบรายการ",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• สื่อ: {count} รายการ",
    UiTextKey.QuizCoinRuleQuizTemplate to "• แบบทดสอบ: {count} รายการ",
    UiTextKey.QuizCoinRuleGotIt to "เข้าใจ!",
    UiTextKey.QuizRegenConfirmTitle to "🔄 สร้างแบบทดสอบใหม่?",
    UiTextKey.QuizRegenCanEarnCoins to "✅ รับเหรียญจากแบบทดสอบนี้ได้! (เฉพาะครั้งแรก)",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ ไม่สามารถรับเหรียญจากแบบทดสอบนี้",
    UiTextKey.QuizRegenNeedMoreTemplate to "ต้องการอีก {count} คำแปลเพื่อมีสิทธิ์ (10 มากกว่าครั้งรับสุดท้าย)",
    UiTextKey.QuizRegenReminder to "เคล็ดลับ: ฝึกและทำใหม่ได้ แต่เหรียญเฉพาะครั้งแรกที่มีรายการเพียงพอ",
    UiTextKey.QuizRegenGenerateButton to "สร้าง",
    UiTextKey.QuizCoinsEarnedTitle to "✨ ได้เหรียญ!",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "ยินดีด้วย! คุณได้รับ {Coins} เหรียญ!",
    UiTextKey.QuizCoinsRule1 to "• 1 เหรียญต่อคำตอบถูกในครั้งแรก",
    UiTextKey.QuizCoinsRule2 to "• ไม่มีเหรียญสำหรับครั้งต่อไป",
    UiTextKey.QuizCoinsRule3 to "• แบบทดสอบใหม่ต้องการ 10 รายการเพิ่ม",
    UiTextKey.QuizCoinsRule4 to "• แบบทดสอบต้องตรงกับสื่อ",
    UiTextKey.QuizCoinsRule5 to "• เหรียญรวมอยู่ในประวัติ",
    UiTextKey.QuizCoinsGreatButton to "เยี่ยม!",
    UiTextKey.QuizRecordsLabel to "รายการ",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "ข้อมูลประวัติ",
    UiTextKey.HistoryInfoLimitMessage to "ประวัติแสดง {limit} รายการล่าสุด ขยายได้ที่ร้านค้า!",
    UiTextKey.HistoryInfoOlderRecordsMessage to "รายการเก่าถูกเก็บแต่ซ่อนเพื่อประสิทธิภาพ",
    UiTextKey.HistoryInfoFavoritesMessage to "หากต้องการเก็บคำแปลถาวร กด ❤️ เพื่อบันทึกในรายการโปรด",
    UiTextKey.HistoryInfoViewFavoritesMessage to "ดูรายการที่บันทึกที่ ตั้งค่า → รายการโปรด",
    UiTextKey.HistoryInfoFilterMessage to "ใช้ตัวกรองค้นหาใน {limit} รายการที่แสดง",
    UiTextKey.HistoryInfoGotItButton to "เข้าใจ",

    // Word bank
    UiTextKey.WordBankTitle to "คลังคำ",
    UiTextKey.WordBankSelectLanguage to "เลือกภาษาเพื่อดูหรือสร้างคลังคำ:",
    UiTextKey.WordBankNoHistory to "ยังไม่มีประวัติแปล",
    UiTextKey.WordBankNoHistoryHint to "เริ่มแปลเพื่อสร้างคลังคำ!",
    UiTextKey.WordBankWordsCount to "คำ",
    UiTextKey.WordBankGenerating to "กำลังสร้าง...",
    UiTextKey.WordBankGenerate to "สร้างคลังคำ",
    UiTextKey.WordBankRefresh to "🔄 รีเฟรชคลัง",
    UiTextKey.WordBankEmpty to "คลังคำว่าง",
    UiTextKey.WordBankEmptyHint to "กดด้านบนเพื่อสร้างจากประวัติ",
    UiTextKey.WordBankExample to "ตัวอย่าง:",
    UiTextKey.WordBankDifficulty to "ระดับ:",
    UiTextKey.WordBankFilterNoResults to "ไม่มีคำที่ตรงกับตัวกรอง",
    UiTextKey.WordBankRegenInfoTitle to "กฎการอัพเดท",
    UiTextKey.WordBankRegenInfoMessage to "อัพเดทคลังคำ:\n\n• ครั้งแรก: เมื่อไหร่ก็ได้\n• อัพเดท: ต้องมี 20 รายการเพิ่ม\n\nปุ่มจะเขียวเมื่อพร้อม ถ้าเทา แปลเพิ่ม!\n\n💡 เคล็ดลับ: หากจำนวนไม่อัพเดท เปิดแอปใหม่",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "ออกจากระบบ?",
    UiTextKey.DialogLogoutMessage to "ต้องเข้าสู่ระบบอีกครั้งเพื่อแปลและดูประวัติ",
    UiTextKey.DialogGenerateOverwriteTitle to "เขียนทับสื่อ?",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "สื่อปัจจุบันจะถูกเขียนทับ\nสร้างสื่อสำหรับ {speclanguage}?",

    // Profile
    UiTextKey.ProfileTitle to "โปรไฟล์",
    UiTextKey.ProfileUsernameLabel to "ชื่อผู้ใช้",
    UiTextKey.ProfileUsernameHint to "กรอกชื่อผู้ใช้",
    UiTextKey.ProfileUpdateButton to "อัพเดทโปรไฟล์",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "ลบบัญชี",
    UiTextKey.AccountDeleteWarning to "⚠️ การกระทำนี้ถาวรและไม่สามารถย้อนกลับ!",
    UiTextKey.AccountDeleteConfirmMessage to "ข้อมูลทั้งหมดจะถูกลบถาวร: ประวัติ คลังคำ สื่อการเรียน ตั้งค่า กรอกรหัสผ่านเพื่อยืนยัน",
    UiTextKey.AccountDeletePasswordLabel to "รหัสผ่าน",
        UiTextKey.AccountDeleteButton to "ลบบัญชีและข้อมูลของฉัน",

    // Favorites
    UiTextKey.FavoritesTitle to "รายการโปรด",
    UiTextKey.FavoritesEmpty to "ยังไม่มีรายการโปรด",
    UiTextKey.FavoritesTabRecords to "รายการ",
    UiTextKey.FavoritesTabSessions to "เซสชัน",
    UiTextKey.FavoritesSessionsEmpty to "ยังไม่มีเซสชันโปรด",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} ข้อความ",

    // Custom words
    UiTextKey.CustomWordsTitle to "คำกำหนดเอง",
    UiTextKey.CustomWordsAdd to "เพิ่มคำ",
    UiTextKey.CustomWordsEdit to "แก้ไขคำ",
    UiTextKey.CustomWordsDelete to "ลบคำ",
    UiTextKey.CustomWordsOriginalLabel to "คำต้นฉบับ",
    UiTextKey.CustomWordsTranslatedLabel to "คำแปล",
    UiTextKey.CustomWordsPronunciationLabel to "คำอ่าน (ไม่บังคับ)",
    UiTextKey.CustomWordsExampleLabel to "ตัวอย่าง (ไม่บังคับ)",
    UiTextKey.CustomWordsOriginalLanguageLabel to "ภาษาต้นฉบับ",
    UiTextKey.CustomWordsTranslationLanguageLabel to "ภาษาแปล",
    UiTextKey.CustomWordsSaveButton to "บันทึก",
    UiTextKey.CustomWordsCancelButton to "ยกเลิก",

    // Language detection
    UiTextKey.LanguageDetectAuto to "ตรวจจับอัตโนมัติ",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "สแกนข้อความจากรูป",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ คำเตือน: การรู้จำตัวอักษรอาจไม่สมบูรณ์ ตรวจสอบข้อความที่รู้จำอีกครั้ง" +
            "รองรับ Latin (อังกฤษ ฯลฯ), จีน, ญี่ปุ่น, และเกาหลี",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "ธีมจะสลับอัตโนมัติตามเวลาที่ตั้งไว้",

    // Offline mode
    UiTextKey.OfflineSyncPending to "การเปลี่ยนแปลงจะซิงค์เมื่อออนไลน์",

    // Image capture
    UiTextKey.ImageSourceTitle to "เลือกแหล่งรูป",
    UiTextKey.ImageSourceCamera to "ถ่ายรูป",
    UiTextKey.ImageSourceGallery to "เลือกจากแกลเลอรี",
    UiTextKey.ImageSourceCancel to "ยกเลิก",
    UiTextKey.CameraCaptureContentDesc to "ถ่ายรูป",

    // Friends
    UiTextKey.FriendsTitle to "เพื่อน",
    UiTextKey.FriendsSearchTitle to "ค้นหาผู้ใช้",
    UiTextKey.FriendsSearchPlaceholder to "ชื่อผู้ใช้หรือ ID...",
    UiTextKey.FriendsSearchNoResults to "ไม่พบผู้ใช้",
    UiTextKey.FriendsRequestsSection to "คำขอเป็นเพื่อน ({count})",
    UiTextKey.FriendsSectionTitle to "เพื่อน ({count})",
    UiTextKey.FriendsAcceptButton to "รับ",
    UiTextKey.FriendsRejectButton to "ปฏิเสธ",
    UiTextKey.FriendsSendRequestButton to "เพิ่ม",
    UiTextKey.FriendsCloseButton to "ปิด",
    UiTextKey.FriendsCancelButton to "ยกเลิก",
    UiTextKey.FriendsRemoveConfirm to "ลบ",
    UiTextKey.FriendsNewRequestsTemplate to "คุณมี {count} คำขอเป็นเพื่อนใหม่!",
    UiTextKey.FriendsSentRequestsSection to "คำขอที่ส่ง ({count})",
    UiTextKey.FriendsPendingStatus to "รอดำเนินการ",
    UiTextKey.FriendsCancelRequestButton to "ยกเลิกคำขอ",
    UiTextKey.FriendsDeleteModeButton to "ลบเพื่อน",
    UiTextKey.FriendsDeleteMultipleTitle to "ลบเพื่อน",
    UiTextKey.FriendsDeleteMultipleMessage to "ลบ {count} เพื่อนที่เลือก?",
    UiTextKey.FriendsSearchMinChars3 to "กรอกอย่างน้อย 3 ตัวอักษรสำหรับชื่อ",
    UiTextKey.FriendsSearchByUserIdHint to "หรือค้นหาตรงด้วย ID ผู้ใช้",
    UiTextKey.FriendsStatusAlreadyFriends to "เป็นเพื่อนแล้ว",
    UiTextKey.FriendsStatusRequestSent to "ส่งคำขอแล้ว — รอตอบรับ",
    UiTextKey.FriendsStatusRequestReceived to "ผู้ใช้นี้ส่งคำขอให้คุณ",

    // Chat
    UiTextKey.ChatTitle to "แชทกับ {username}",
    UiTextKey.ChatInputPlaceholder to "พิมพ์ข้อความ...",
    UiTextKey.ChatSendButton to "ส่ง",
    UiTextKey.ChatEmpty to "ยังไม่มีข้อความ เริ่มสนทนาเลย!",
    UiTextKey.ChatUnreadBadge to "{count} ยังไม่อ่าน",
    UiTextKey.ChatTranslateButton to "แปล",
    UiTextKey.ChatTranslateDialogTitle to "แปลแชท",
    UiTextKey.ChatTranslateDialogMessage to "แปลข้อความเพื่อนเป็นภาษาของคุณ? ภาษาแต่ละข้อความจะถูกตรวจจับและแปล",
    UiTextKey.ChatTranslateConfirm to "แปลทั้งหมด",
    UiTextKey.ChatShowOriginal to "แสดงต้นฉบับ",
    UiTextKey.ChatShowTranslation to "แสดงคำแปล",
    UiTextKey.ChatTranslatedLabel to "แปลแล้ว",

    // Sharing
    UiTextKey.ShareInboxTitle to "กล่องแชร์",
    UiTextKey.ShareInboxEmpty to "ยังไม่มีการแชร์ เพื่อนสามารถแชร์คำและสื่อ!",
    UiTextKey.ShareWordButton to "แชร์คำ",
    UiTextKey.ShareMaterialButton to "แชร์สื่อ",
    UiTextKey.ShareSelectFriendTitle to "เลือกเพื่อน",
    UiTextKey.ShareSelectFriendMessage to "เลือกเพื่อนเพื่อแชร์:",
    UiTextKey.ShareSuccess to "แชร์สำเร็จ!",
    UiTextKey.ShareDismissButton to "ข้าม",
    UiTextKey.ShareTypeWord to "คำ",
    UiTextKey.ShareTypeLearningSheet to "สื่อการเรียน",
    UiTextKey.ShareReceivedFrom to "จาก: {username}",
    UiTextKey.ShareNewItemsTemplate to "{count} รายการใหม่!",
    UiTextKey.ShareViewFullMaterial to "กด \"ดู\" เพื่อดูสื่อทั้งหมด",
    UiTextKey.ShareDeleteItemTitle to "ลบรายการ",
    UiTextKey.ShareDeleteItemMessage to "ลบรายการแชร์นี้? ไม่สามารถย้อนกลับ",
    UiTextKey.ShareDeleteButton to "ลบ",
    UiTextKey.ShareViewButton to "ดู",
    UiTextKey.ShareItemNotFound to "ไม่พบรายการ",
    UiTextKey.ShareNoContent to "ไม่มีเนื้อหาในสื่อ",
    UiTextKey.ShareSaveToSelf to "บันทึกในกล่องของฉัน",
    UiTextKey.ShareSavedToSelf to "บันทึกในกล่องของคุณแล้ว!",

    // My profile
    UiTextKey.MyProfileTitle to "โปรไฟล์ของฉัน",
    UiTextKey.MyProfileUserId to "ID ผู้ใช้",
    UiTextKey.MyProfileUsername to "ชื่อผู้ใช้",
    UiTextKey.MyProfileCopyUserId to "คัดลอก ID",
    UiTextKey.MyProfileCopyUsername to "คัดลอกชื่อ",
    UiTextKey.MyProfileShare to "แชร์โปรไฟล์",
    UiTextKey.MyProfileCopied to "คัดลอกแล้ว!",
    UiTextKey.MyProfilePrimaryLanguage to "ภาษาหลัก",
    UiTextKey.MyProfileLearningLanguages to "ภาษาที่กำลังเรียน",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "หน้าเพื่อน",
    UiTextKey.FriendsInfoMessage to "• ดึงลงเพื่อรีเฟรชรายชื่อ คำขอ และสถานะ\n" +
            "• กดการ์ดเพื่อเปิดแชท\n" +
            "• จุดแดง (●) สำหรับข้อความยังไม่อ่าน ✓✓ เพื่ออ่านทั้งหมด\n" +
            "• 📥 สำหรับกล่องแชร์ ✓✓ เพื่อล้างจุด\n" +
            "• 🚫 เพื่อบล็อก — เพื่อนถูกลบและไม่สามารถติดต่อ\n" +
            "• บล็อกลบประวัติแชทด้วย\n" +
            "• ไอคอนถังขยะสำหรับโหมดลบ\n" +
            "• ลบเพื่อนจะลบข้อความทั้งหมด\n" +
            "• ไอคอนค้นหาเพื่อค้นหาตามชื่อหรือ ID\n" +
            "• แจ้งเตือนปิดเริ่มต้น — เปิดในตั้งค่า\n",
    UiTextKey.FriendsEmptyTitle to "ยังไม่มีเพื่อน",
    UiTextKey.FriendsEmptyMessage to "กด \"เพิ่มเพื่อน\" เพื่อค้นหาตามชื่อหรือ ID\n",
    UiTextKey.FriendsInfoGotItButton to "เข้าใจ",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "หน้าการเรียน",
    UiTextKey.LearningInfoMessage to "• ดึงเพื่อรีเฟรชรายการ\n" +
            "• แต่ละการ์ดแสดงภาษาและจำนวน\n" +
            "• \"สร้าง\" สำหรับสื่อ (ฟรีครั้งแรก)\n" +
            "• สร้างใหม่ต้องการ 5 รายการเพิ่ม\n" +
            "• ปุ่มสื่อเปิดเนื้อหาที่สร้าง\n" +
            "• หลังสร้างสื่อ ทำแบบทดสอบได้",
    UiTextKey.LearningEmptyMessage to "เริ่มแปลเพื่อสร้างรายการ\n" +
            "สื่อสร้างจากประวัติ\n" +
            "หลังแปล ดึงเพื่อรีเฟรช",
    UiTextKey.LearningInfoGotItButton to "เข้าใจ",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "หน้าคลังคำ",
    UiTextKey.WordBankInfoMessage to "• ดึงเพื่อรีเฟรชรายชื่อภาษา\n" +
            "• เลือกภาษาเพื่อดูหรือสร้าง\n" +
            "• คลังคำสร้างจากประวัติ\n" +
            "• อัพเดทต้องการ 20 รายการเพิ่ม\n" +
            "• เพิ่มคำกำหนดเองด้วยมือ\n" +
            "• แชร์คำกับเพื่อน",
    UiTextKey.WordBankInfoGotItButton to "เข้าใจ",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "กล่องแชร์",
    UiTextKey.ShareInboxInfoMessage to "• ดึงเพื่อรีเฟรชกล่อง\n" +
            "• รายการที่เพื่อนแชร์จะแสดงที่นี่\n" +
            "• รับหรือข้ามคำ\n" +
            "• \"ดู\" สำหรับสื่อและแบบทดสอบ\n" +
            "• จุดแดง (●) สำหรับรายการใหม่/ยังไม่อ่าน\n" +
            "• ยืนยันก่อนข้ามคำแชร์",
    UiTextKey.ShareInboxInfoGotItButton to "เข้าใจ",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "การมองเห็นโปรไฟล์",
    UiTextKey.MyProfileVisibilityPublic to "สาธารณะ",
    UiTextKey.MyProfileVisibilityPrivate to "ส่วนตัว",
    UiTextKey.MyProfileVisibilityDescription to "สาธารณะ: ทุกคนค้นหาและเพิ่มได้\nส่วนตัว: ไม่แสดงในการค้นหา",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "ข้ามคำ",
    UiTextKey.ShareDismissWordMessage to "ข้ามคำแชร์นี้? ไม่สามารถย้อนกลับ",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "ปิด",
    UiTextKey.AccessibilityWordBankExists to "คลังคำมีอยู่",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "PH.ฟีดแบ็ก",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "ตั้งค่าแจ้งเตือน",
    UiTextKey.FriendsNotifSettingsTitle to "ตั้งค่าแจ้งเตือน",
    UiTextKey.FriendsNotifNewMessages to "ข้อความแชทใหม่",
    UiTextKey.FriendsNotifFriendRequests to "คำขอเป็นเพื่อนที่ได้รับ",
    UiTextKey.FriendsNotifRequestAccepted to "คำขอเป็นเพื่อนที่ตอบรับ",
    UiTextKey.FriendsNotifSharedInbox to "รายการแชร์ใหม่",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "ป้ายในแอป (จุดแดง)",
    UiTextKey.InAppBadgeMessages to "ป้ายข้อความยังไม่อ่าน",
    UiTextKey.InAppBadgeFriendRequests to "ป้ายคำขอเป็นเพื่อน",
    UiTextKey.InAppBadgeSharedInbox to "ป้ายกล่องแชร์ยังไม่อ่าน",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "ต้องการอีก {needed} คำแปลเพื่อสร้างสื่อ",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "สลับไปสนทนาต่อเนื่อง →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "ล้างแชท",
    UiTextKey.ChatClearConversationMessage to "ซ่อนข้อความทั้งหมด? จะยังซ่อนเมื่อเปิดใหม่ คนอื่นไม่ได้รับผลกระทบ",
    UiTextKey.ChatClearConversationConfirm to "ล้างทั้งหมด",
    UiTextKey.ChatClearConversationSuccess to "ล้างแชทแล้ว",

    // Block user
    UiTextKey.BlockUserButton to "บล็อก",
    UiTextKey.BlockUserTitle to "บล็อกผู้ใช้นี้?",
    UiTextKey.BlockUserMessage to "บล็อก {username}? จะถูกลบจากรายชื่อและไม่สามารถติดต่อ",
    UiTextKey.BlockUserConfirm to "บล็อก",
    UiTextKey.BlockedUsersTitle to "ผู้ใช้ที่ถูกบล็อก",
    UiTextKey.BlockedUsersEmpty to "ไม่มีผู้ใช้ที่ถูกบล็อก",
    UiTextKey.UnblockUserButton to "เลิกบล็อก",
    UiTextKey.UnblockUserTitle to "เลิกบล็อก?",
    UiTextKey.UnblockUserMessage to "เลิกบล็อก {username}? สามารถส่งคำขอได้อีกครั้ง",
    UiTextKey.BlockedUsersManageButton to "จัดการบล็อก",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "บันทึกคำขอ (ไม่บังคับ)",
    UiTextKey.FriendsRequestNotePlaceholder to "เพิ่มบันทึกสั้นๆ...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "สื่อพร้อมแล้ว! กดเพื่อเปิด",
    UiTextKey.GenerationBannerWordBank to "คลังคำพร้อมแล้ว! กดเพื่อดู",
    UiTextKey.GenerationBannerQuiz to "แบบทดสอบพร้อม! กดเพื่อเริ่ม",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "จีน (ตัวเต็ม)",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "ระบบเพื่อน",
    UiTextKey.HelpFriendSystemBody to "• ค้นหาเพื่อนตามชื่อหรือ ID\n" +
            "• ส่ง รับ หรือปฏิเสธคำขอ\n" +
            "• แชทโดยตรงพร้อมแปล\n" +
            "• แชร์คำและสื่อการเรียน\n" +
            "• จัดการเนื้อหาแชร์ในกล่อง\n" +
            "• จุดแดง (●) สำหรับเนื้อหาใหม่/ยังไม่อ่าน\n" +
            "• ดึงเพื่อรีเฟรช",
    UiTextKey.HelpProfileVisibilityTitle to "การมองเห็นโปรไฟล์",
    UiTextKey.HelpProfileVisibilityBody to "• โปรไฟล์สาธารณะหรือส่วนตัวในตั้งค่า\n" +
            "• สาธารณะ: ทุกคนค้นหาเจอ\n" +
            "• ส่วนตัว: ไม่แสดงในค้นหา\n" +
            "• ใช้ส่วนตัว: แชร์ ID เพื่อให้เพิ่มได้",
    UiTextKey.HelpColorPalettesTitle to "ธีมและเหรียญ",
    UiTextKey.HelpColorPalettesBody to "• 1 ธีมฟรี: ท้องฟ้าสีฟ้า (ค่าเริ่มต้น)\n" +
            "• 10 ธีมปลดล็อก 10 เหรียญต่อธีม\n" +
            "• รับเหรียญจากแบบทดสอบ\n" +
            "• เหรียญใช้ซื้อธีมและขยายประวัติ\n" +
            "• ธีมอัตโนมัติ: สว่าง 6-18, มืด 18-6",
    UiTextKey.HelpPrivacyTitle to "ความเป็นส่วนตัวและข้อมูล",
    UiTextKey.HelpPrivacyBody to "• เสียงใช้รู้จำเท่านั้น ไม่เก็บถาวร\n" +
            "• OCR ประมวลผลบนอุปกรณ์ (ปลอดภัย)\n" +
            "• บัญชีและข้อมูลลบได้ทุกเมื่อ\n" +
            "• โหมดส่วนตัว: ไม่แสดงในค้นหา\n" +
            "• ข้อมูลทั้งหมดซิงค์ปลอดภัยผ่าน Firebase",
    UiTextKey.HelpAppVersionTitle to "เวอร์ชันแอป",
    UiTextKey.HelpAppVersionNotes to "• จำกัดประวัติ: 30 ถึง 60 รายการ (ขยายด้วยเหรียญ)\n" +
            "• ชื่อผู้ใช้ไม่ซ้ำ — เปลี่ยนชื่อปล่อยชื่อเก่า\n" +
            "• ออกจากระบบอัตโนมัติเมื่ออัพเดทความปลอดภัย\n" +
            "• คำแปลทั้งหมดโดย Azure AI",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "แปลทันที",
    UiTextKey.OnboardingPage1Desc to "แปลด่วนสำหรับประโยคสั้น สนทนาต่อเนื่องสำหรับบทสนทนาสองทาง",
    UiTextKey.OnboardingPage2Title to "เรียนคำศัพท์",
    UiTextKey.OnboardingPage2Desc to "สร้างรายการคำศัพท์และแบบทดสอบจากประวัติ",
    UiTextKey.OnboardingPage3Title to "เชื่อมต่อกับเพื่อน",
    UiTextKey.OnboardingPage3Desc to "แชท แชร์คำ และเรียนรู้ด้วยกัน",
    UiTextKey.OnboardingSkipButton to "ข้าม",
    UiTextKey.OnboardingNextButton to "ถัดไป",
    UiTextKey.OnboardingGetStartedButton to "เริ่มเลย",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 ยินดีต้อนรับกลับ, {name}!",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "ผู้ใช้:",
    UiTextKey.ChatUserIdLabel to "ID ผู้ใช้:",
    UiTextKey.ChatLearningLabel to "กำลังเรียน:",
    UiTextKey.ChatBlockedMessage to "ไม่สามารถส่งข้อความให้ผู้ใช้นี้",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "ค้นหา",
    UiTextKey.CustomWordsEmptyState to "ยังไม่มีคำกำหนดเอง",
    UiTextKey.CustomWordsEmptyHint to "กด + เพื่อเพิ่มคำ",
    UiTextKey.CustomWordsNoSearchResults to "ไม่มีคำที่ตรงกัน",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} รายการ",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID: {id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "อีเมล: {email}",
    UiTextKey.ProfileUsernameHintFull to "ชื่อผู้ใช้สำหรับเพื่อน (3–20 ตัว ตัวอักษร/ตัวเลข/_)",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "ไม่มีตัวเลือกเสียงสำหรับภาษานี้",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "แอปอัพเดทแล้ว กรุณาเข้าสู่ระบบใหม่",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "ถึงจำนวนรายการโปรดสูงสุด",
    UiTextKey.FavoritesLimitMessage to "สูงสุด 20 รายการโปรด ลบรายการเพื่อเพิ่มใหม่",
    UiTextKey.FavoritesLimitGotIt to "เข้าใจ",
    UiTextKey.FavoritesInfoTitle to "ข้อมูลรายการโปรด",
    UiTextKey.FavoritesInfoMessage to "สูงสุด 20 รายการโปรด (รายการและเซสชัน) จำกัดเพื่อลดภาระฐานข้อมูล ลบรายการเพื่อเพิ่มใหม่",
    UiTextKey.FavoritesInfoGotIt to "เข้าใจ",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "ไม่สามารถเปลี่ยน",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "ภาษาหลักเปลี่ยนได้ทุก 30 วัน เหลืออีก {days} วัน",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "ภาษาหลักเปลี่ยนได้ทุก 30 วัน เหลืออีก {hours} ชั่วโมง",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "ยืนยันเปลี่ยนภาษา",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "เปลี่ยนภาษาหลักจะไม่สามารถเปลี่ยนได้ใน 30 วัน ดำเนินการต่อ?",

    // Bottom navigation
    UiTextKey.NavHome to "หน้าหลัก",
    UiTextKey.NavTranslate to "แปล",
    UiTextKey.NavLearn to "เรียน",
    UiTextKey.NavFriends to "เพื่อน",
    UiTextKey.NavSettings to "ตั้งค่า",

    // Permissions
    UiTextKey.CameraPermissionTitle to "ต้องการสิทธิ์กล้อง",
    UiTextKey.CameraPermissionMessage to "อนุญาตกล้องเพื่อรู้จำข้อความ",
    UiTextKey.CameraPermissionGrant to "อนุญาต",
    UiTextKey.MicPermissionMessage to "ต้องการสิทธิ์ไมค์เพื่อรู้จำเสียง",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "ลบ {count} รายการที่เลือก? ไม่สามารถย้อนกลับ",
    UiTextKey.WordBankDeleteConfirm to "ลบ \"{word}\"?",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "รับทั้งหมด",
    UiTextKey.FriendsRejectAllButton to "ปฏิเสธทั้งหมด",
    UiTextKey.ChatBlockedCannotSend to "ไม่สามารถส่งข้อความ",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "ปลดล็อก {name}?",
    UiTextKey.ShopUnlockCost to "ราคา: {cost} เหรียญ",
    UiTextKey.ShopYourCoins to "เหรียญของฉัน: {coins}",
    UiTextKey.ShopUnlockButton to "ปลดล็อก",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "ภาษาหลัก",
    UiTextKey.HelpPrimaryLanguageBody to "• ภาษาหลักใช้สำหรับคำอธิบายการเรียน\n" +
            "• เปลี่ยนได้ทุก 30 วันเพื่อความต่อเนื่อง\n" +
            "• เปลี่ยนในตั้งค่า\n" +
            "• ตั้งค่ารวมสำหรับทุกหน้า",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 เคล็ดลับ: เพื่อรู้จำที่ดีขึ้น ตั้ง \"ภาษาต้นทาง\" เป็นภาษาของข้อความที่จะสแกน",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "ไม่สามารถเปลี่ยน",
    UiTextKey.SettingsUsernameCooldownMessage to "ชื่อผู้ใช้เปลี่ยนได้ทุก 30 วัน เหลืออีก {days} วัน",
    UiTextKey.SettingsUsernameCooldownMessageHours to "ชื่อผู้ใช้เปลี่ยนได้ทุก 30 วัน เหลืออีก {hours} ชั่วโมง",
    UiTextKey.SettingsUsernameConfirmTitle to "ยืนยันเปลี่ยนชื่อ",
    UiTextKey.SettingsUsernameConfirmMessage to "เปลี่ยนชื่อผู้ใช้จะไม่สามารถเปลี่ยนได้ใน 30 วัน ดำเนินการต่อ?",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "รหัสผ่านจัดการโดย Google",
    UiTextKey.SpeechListeningLabel to "กำลังฟัง… พูดได้เลย",
    UiTextKey.QuizLeaveTitle to "ออกจากแบบทดสอบหรือไม่?",
    UiTextKey.QuizLeaveMessage to "คำตอบของคุณจะหายไป",
    UiTextKey.QuizLeaveConfirm to "ออก",
    UiTextKey.QuizLeaveStay to "อยู่ต่อ",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "เพิ่มในรายการโปรด",
    UiTextKey.A11yRemoveFavorite to "นำออกจากรายการโปรด",
    UiTextKey.A11yViewFriendProfile to "ดูโปรไฟล์เพื่อน",
    UiTextKey.A11yRefreshAutoDetect to "ตรวจจับอัตโนมัติใหม่",
    UiTextKey.A11yInstructions to "วิธีใช้",
    UiTextKey.A11yClearText to "ล้างข้อความ",
    UiTextKey.A11yAddCustomWords to "เพิ่มคำที่กำหนดเอง",
    UiTextKey.A11ySpeakOriginal to "อ่านต้นฉบับ",
    UiTextKey.A11ySpeakTranslation to "อ่านคำแปล",
    UiTextKey.A11ySpeakExample to "อ่านตัวอย่าง",
    UiTextKey.A11yCoinRules to "กฎเหรียญ",
    UiTextKey.StatusWaiting to "กำลังรอ…",
    UiTextKey.ErrorNotLoggedIn to "ยังไม่ได้เข้าสู่ระบบ",
    UiTextKey.HistoryErrorDeleteFailed to "ลบไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.HistoryErrorRenameFailed to "เปลี่ยนชื่อไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.HistoryErrorDeleteSessionFailed to "ไม่สามารถลบเซสชันได้ โปรดลองอีกครั้ง",
    UiTextKey.HistoryErrorLoadMoreFailed to "ไม่สามารถโหลดบันทึกเพิ่มเติมได้",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "ไม่สามารถนำออกจากรายการโปรดได้",
    UiTextKey.HistoryErrorAddFavoriteFailed to "ไม่สามารถเพิ่มในรายการโปรดได้",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "ไม่สามารถบันทึกเซสชันในรายการโปรดได้",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "ไม่สามารถนำเซสชันออกจากรายการโปรดได้",
    UiTextKey.TtsSpeaking to "กำลังอ่าน…",
    UiTextKey.TtsSpeakingTranslation to "กำลังอ่านคำแปล…",
    UiTextKey.TtsSpoken to "✓ อ่านแล้ว",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "ข้อผิดพลาดในการจดจำ: {detail}",
    UiTextKey.SpeechStatusAutoDetecting to "กำลังตรวจจับภาษาอัตโนมัติ…",
    UiTextKey.SpeechStatusDetected to "ตรวจพบ: {language}",
    UiTextKey.SpeechStatusDetectedConfidence to "ตรวจพบ: {language} (ความมั่นใจ {confidence}%)",
    UiTextKey.SpeechStatusEnterText to "โปรดพิมพ์หรือพูดข้อความที่ต้องการแปล",
    UiTextKey.SpeechStatusLoginRequired to "ต้องเข้าสู่ระบบเพื่อใช้การแปล",
    UiTextKey.SpeechStatusDetectFailed to "ตรวจไม่พบภาษาต้นทาง โปรดเลือกเอง",
    UiTextKey.SpeechStatusTranslationError to "ข้อผิดพลาดในการแปล: {detail}",
    UiTextKey.SpeechStatusScanningImage to "กำลังสแกนข้อความในรูปภาพ…",
    UiTextKey.SpeechStatusTextExtracted to "ดึงข้อความสำเร็จ",
    UiTextKey.SpeechStatusOcrError to "ข้อผิดพลาดในการสแกนรูปภาพ: {detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "โปรดพิมพ์หรือพูดข้อความก่อน",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "ตรวจไม่พบภาษาต้นทางสำหรับการอ่าน โปรดเลือกภาษาต้นทาง",
    UiTextKey.SpeechStatusRefreshed to "รีเฟรชแล้ว การตรวจจับอัตโนมัติจะทำงานอีกครั้งเมื่อแปลหรืออ่านครั้งถัดไป",
    UiTextKey.ContinuousStatusLoginRequired to "โปรดเข้าสู่ระบบเพื่อใช้การแปลต่อเนื่อง",
    UiTextKey.ContinuousStatusPreparingMic to "กำลังเตรียมไมโครโฟน…",
    UiTextKey.ContinuousStatusTranslationError to "ข้อผิดพลาดในการแปลต่อเนื่อง: {detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} หยุดโหมดต่อเนื่องแล้วเพื่อป้องกันความล้มเหลวซ้ำ",
    UiTextKey.ContinuousStatusRecognitionError to "ข้อผิดพลาดในการจดจำต่อเนื่อง: {detail}",
    UiTextKey.ContinuousStatusStartError to "ไม่สามารถเริ่มโหมดต่อเนื่องได้: {detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "เกิดข้อผิดพลาด โปรดลองอีกครั้ง",
    UiTextKey.ErrNoInternet to "ไม่มีการเชื่อมต่ออินเทอร์เน็ต โปรดตรวจสอบเครือข่ายแล้วลองอีกครั้ง",
    UiTextKey.ErrPermissionDenied to "คุณไม่มีสิทธิ์ดำเนินการนี้",
    UiTextKey.ErrSessionExpired to "เซสชันของคุณหมดอายุแล้ว โปรดลงชื่อเข้าใช้อีกครั้ง",
    UiTextKey.ErrItemNotFound to "ไม่พบรายการที่ร้องขอ อาจถูกลบไปแล้ว",
    UiTextKey.ErrAccessDenied to "การเข้าถึงถูกปฏิเสธ",
    UiTextKey.ErrAlreadyFriends to "คุณเป็นเพื่อนกับผู้ใช้นี้อยู่แล้ว",
    UiTextKey.ErrUserMaybeBlocked to "ไม่สามารถดำเนินการนี้ได้ ผู้ใช้อาจถูกบล็อก",
    UiTextKey.ErrRequestGone to "คำขอเป็นเพื่อนนี้ไม่มีอยู่แล้ว",
    UiTextKey.ErrRequestHandled to "คำขอนี้ได้รับการจัดการโดยผู้อื่นแล้ว",
    UiTextKey.ErrNotAuthorized to "คุณไม่ได้รับอนุญาตให้ดำเนินการนี้",
    UiTextKey.ErrTooManyRequests to "คำขอมากเกินไป โปรดรอสักครู่แล้วลองอีกครั้ง",
    UiTextKey.ErrInvalidInput to "ข้อมูลไม่ถูกต้อง โปรดตรวจสอบแล้วลองอีกครั้ง",
    UiTextKey.ErrCannotCompleteNow to "ไม่สามารถดำเนินการได้ในขณะนี้",
    UiTextKey.ErrTimedOut to "การดำเนินการหมดเวลา โปรดลองอีกครั้ง",
    UiTextKey.FriendsMsgRemoved to "ลบเพื่อนเรียบร้อยแล้ว",
    UiTextKey.FriendsMsgRemoveFailed to "ไม่สามารถลบเพื่อนได้ โปรดตรวจสอบการเชื่อมต่อแล้วลองอีกครั้ง",
    UiTextKey.FriendsMsgRemovedMany to "ลบเพื่อนแล้ว",
    UiTextKey.FriendsMsgNeedUsername to "โปรดตั้งชื่อผู้ใช้ในโปรไฟล์ก่อนจัดการคำขอเป็นเพื่อน",
    UiTextKey.FriendsMsgMaxPending to
        "คุณมีคำขอเป็นเพื่อนที่รอดำเนินการครบ {limit} รายการแล้ว " +
            "โปรดรอให้มีการยอมรับบางรายการหรือยกเลิกบางรายการก่อนส่งเพิ่ม",
    UiTextKey.FriendsMsgRateLimit to
        "เกินขีดจำกัด คุณส่งคำขอเป็นเพื่อนได้สูงสุด {limit} รายการต่อชั่วโมง โปรดลองอีกครั้งในอีกประมาณ {minutes} นาที",
    UiTextKey.FriendsMsgNoteTooLong to "หมายเหตุต้องไม่เกิน {max} ตัวอักษร",
    UiTextKey.FriendsMsgRequestSent to "ส่งคำขอเป็นเพื่อนแล้ว! อีกฝ่ายจะได้รับการแจ้งเตือน",
    UiTextKey.FriendsMsgAlreadyFriends to "คุณเป็นเพื่อนกับผู้ใช้นี้อยู่แล้ว",
    UiTextKey.FriendsMsgRequestPending to "คุณมีคำขอที่รอดำเนินการถึงผู้ใช้นี้อยู่แล้ว โปรดรอการตอบกลับ",
    UiTextKey.FriendsMsgProfileMissing to "ไม่พบโปรไฟล์ของผู้ใช้ อาจลบบัญชีไปแล้ว",
    UiTextKey.FriendsMsgYouBlocked to "คุณบล็อกผู้ใช้นี้อยู่ โปรดเลิกบล็อกก่อน",
    UiTextKey.FriendsMsgUnableToSend to "ไม่สามารถส่งคำขอเป็นเพื่อนได้",
    UiTextKey.FriendsMsgSendFailed to "ส่งคำขอเป็นเพื่อนไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.FriendsMsgAccepted to "ยอมรับคำขอเป็นเพื่อนแล้ว! ตอนนี้คุณเป็นเพื่อนกันแล้ว",
    UiTextKey.FriendsMsgAcceptGone to "คำขอนี้ไม่มีอยู่แล้ว — อาจถูกยกเลิกไปแล้ว",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "คุณไม่ได้รับอนุญาตให้ยอมรับคำขอนี้",
    UiTextKey.FriendsMsgAcceptFailed to "ยอมรับคำขอไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.FriendsMsgDeclined to "ปฏิเสธคำขอแล้ว",
    UiTextKey.FriendsMsgDeclineGone to "คำขอนี้ไม่มีอยู่แล้ว",
    UiTextKey.FriendsMsgDeclineFailed to "ปฏิเสธคำขอไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.FriendsMsgCancelled to "ยกเลิกคำขอเป็นเพื่อนแล้ว",
    UiTextKey.FriendsMsgCancelGone to "คำขอนี้ไม่มีอยู่แล้ว — อาจถูกยอมรับหรือปฏิเสธไปแล้ว",
    UiTextKey.FriendsMsgCancelFailed to "ยกเลิกคำขอไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.FriendsMsgBatchAcceptAll to "ยอมรับคำขอเป็นเพื่อนทั้ง {count} รายการแล้ว!",
    UiTextKey.FriendsMsgBatchAcceptFailed to "ยอมรับคำขอไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.FriendsMsgBatchAcceptMixed to
        "ยอมรับ {success} รายการ ล้มเหลว {failed} รายการ โปรดลองอีกครั้งสำหรับรายการที่ล้มเหลว",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to "ยกเลิกการยอมรับทั้งหมดหลังจากดำเนินการ {processed}/{total} รายการ",
    UiTextKey.FriendsMsgBatchAcceptStopped to "ยกเลิกการยอมรับทั้งหมดแล้ว",
    UiTextKey.FriendsMsgBatchDeclined to "ปฏิเสธ {count} คำขอแล้ว",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "ยกเลิกการปฏิเสธทั้งหมดหลังจากดำเนินการ {processed}/{total} รายการ",
    UiTextKey.FriendsMsgBatchDeclineStopped to "ยกเลิกการปฏิเสธทั้งหมดแล้ว",
    UiTextKey.FriendsMsgBlockedRemoved to "บล็อกผู้ใช้และลบออกจากเพื่อนแล้ว",
    UiTextKey.FriendsMsgBlockFailed to "บล็อกผู้ใช้ไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.FriendsMsgBlocked to "บล็อกผู้ใช้แล้ว",
    UiTextKey.FriendsMsgUnblocked to "เลิกบล็อกผู้ใช้แล้ว",
    UiTextKey.FriendsMsgUnblockFailed to "เลิกบล็อกผู้ใช้ไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.ChatMsgLoadFailed to "โหลดข้อความไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.ChatMsgTooLong to "ข้อความต้องไม่เกิน {max} ตัวอักษร",
    UiTextKey.ChatMsgTooFast to "คุณส่งข้อความเร็วเกินไป โปรดรอสักครู่",
    UiTextKey.ChatMsgSendFailed to "ส่งข้อความไม่สำเร็จ",
    UiTextKey.ChatMsgTranslateFailed to "แปลไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.MyProfileMsgLoadFailed to "โหลดโปรไฟล์ไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.MyProfileMsgNeedUsername to "โปรดตั้งชื่อผู้ใช้ก่อนเปิดโปรไฟล์เป็นสาธารณะ",
    UiTextKey.MyProfileMsgPublic to "ตั้งโปรไฟล์เป็นสาธารณะแล้ว",
    UiTextKey.MyProfileMsgPrivate to "ตั้งโปรไฟล์เป็นส่วนตัวแล้ว",
    UiTextKey.MyProfileMsgVisibilityFailed to "อัปเดตการมองเห็นไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.SharedMsgAdded to "เพิ่มในคอลเลกชันของคุณแล้ว",
    UiTextKey.SharedMsgDeleted to "ลบรายการแล้ว",
    UiTextKey.SharedMsgDismissed to "ซ่อนรายการแล้ว",
    UiTextKey.SharedMsgAcceptFailed to "รับรายการไม่สำเร็จ",
    UiTextKey.SharedMsgDeleteFailed to "ลบรายการไม่สำเร็จ",
    UiTextKey.SharedMsgDismissFailed to "ซ่อนรายการไม่สำเร็จ",
    UiTextKey.SharedMsgNoItemId to "ไม่มี ID รายการ",
    UiTextKey.SharedMsgLoadFailed to "โหลดเนื้อหาที่แชร์ไม่สำเร็จ โปรดลองอีกครั้ง",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "ข้อความต้องไม่ว่างเปล่า",
    UiTextKey.FeedbackMsgTooShort to "ความคิดเห็นต้องมีอย่างน้อย {min} ตัวอักษร",
    UiTextKey.FeedbackMsgTooLong to "ความคิดเห็นต้องไม่เกิน {max} ตัวอักษร",
    UiTextKey.FeedbackMsgRateLimited to "คุณส่งความคิดเห็นมากเกินไปเมื่อเร็วๆ นี้ โปรดลองอีกครั้งภายหลัง",
    UiTextKey.FeedbackMsgSubmitFailed to "ส่งความคิดเห็นไม่สำเร็จ โปรดตรวจสอบการเชื่อมต่ออินเทอร์เน็ต",
    UiTextKey.ShopMsgLoadFailed to "โหลดข้อมูลร้านค้าไม่สำเร็จ",
    UiTextKey.ShopMsgPurchaseFailed to "ซื้อไม่สำเร็จ",
    UiTextKey.ShopMsgHistoryExpanded to "ขยายขีดจำกัดประวัติเป็น {limit} รายการแล้ว!",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "ปลดล็อกจานสีนี้แล้ว",
    UiTextKey.ShopMsgUnlockFailed to "ปลดล็อกจานสีไม่สำเร็จ",
    UiTextKey.ShopMsgPaletteUnlocked to "ปลดล็อกจานสีแล้ว!",
    UiTextKey.ShopMsgPaletteSelectFailed to "เปลี่ยนจานสีไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.ProfileMsgLoadFailed to "โหลดโปรไฟล์ไม่สำเร็จ",
    UiTextKey.ProfileMsgUsernameTooShort to "ชื่อผู้ใช้ต้องมีอย่างน้อย {min} ตัวอักษร",
    UiTextKey.ProfileMsgUsernameTooLong to "ชื่อผู้ใช้ต้องไม่เกิน {max} ตัวอักษร",
    UiTextKey.ProfileMsgUsernameInvalidChars to "ชื่อผู้ใช้ใช้ได้เฉพาะตัวอักษร ตัวเลข และขีดล่าง",
    UiTextKey.ProfileMsgVerifyFailed to "ไม่สามารถตรวจสอบสถานะบัญชีได้ โปรดลองอีกครั้ง",
    UiTextKey.ProfileMsgUsernameTaken to "ชื่อผู้ใช้นี้มีคนใช้แล้ว",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to
        "อัปเดตชื่อผู้ใช้แล้ว รายชื่อเพื่อนของคุณอาจใช้เวลาสักครู่ในการรีเฟรช",
    UiTextKey.ProfileMsgUsernameUpdated to "อัปเดตชื่อผู้ใช้สำเร็จ",
    UiTextKey.ProfileMsgUpdateFailed to "อัปเดตโปรไฟล์ไม่สำเร็จ",
    UiTextKey.ProfileMsgSetUsernameFailed to "ตั้งชื่อผู้ใช้ไม่สำเร็จ",
    UiTextKey.ProfileMsgDeleteFailed to "ลบบัญชีไม่สำเร็จ",
    UiTextKey.ProfileMsgInvalidPassword to "รหัสผ่านไม่ถูกต้อง โปรดลองอีกครั้ง",
    UiTextKey.ProfileMsgGoogleReauthFailed to "ยืนยันตัวตนกับ Google อีกครั้งไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.ProfileMsgGoogleNoToken to "ลงชื่อเข้าใช้ด้วย Google ไม่สำเร็จ: ไม่มีโทเค็น ID",
    UiTextKey.ProfileMsgGoogleSignInFailed to "ลงชื่อเข้าใช้ด้วย Google ไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.ProfileGoogleReauthHint to "โปรดยืนยันตัวตนอีกครั้งด้วยบัญชี Google ของคุณเพื่อยืนยัน",
    UiTextKey.ProfileContinueWithGoogle to "ดำเนินการต่อด้วย Google",
    UiTextKey.SettingsMsgLanguageSaveFailed to "บันทึกการตั้งค่าภาษาไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.SettingsMsgFontSaveFailed to "บันทึกขนาดตัวอักษรไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.SettingsMsgThemeSaveFailed to "บันทึกการตั้งค่าธีมไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.SettingsMsgAutoThemeFailed to "ปิดธีมอัตโนมัติไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.SettingsMsgVoiceSaveFailed to "บันทึกการตั้งค่าเสียงไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.SettingsMsgNotificationSaveFailed to "บันทึกการตั้งค่าการแจ้งเตือนไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.AuthMsgEmailEmpty to "อีเมลต้องไม่ว่างเปล่า",
    UiTextKey.AuthMsgEmailInvalid to "รูปแบบอีเมลไม่ถูกต้อง",
    UiTextKey.AuthMsgTooManyLogins to "พยายามเข้าสู่ระบบมากเกินไป โปรดลองอีกครั้งภายหลัง",
    UiTextKey.AuthMsgTooManyResets to "พยายามรีเซ็ตรหัสผ่านมากเกินไป โปรดลองอีกครั้งภายหลัง",
    UiTextKey.AuthMsgGoogleEmptyToken to "ลงชื่อเข้าใช้ด้วย Google ไม่สำเร็จ: โทเค็น ID ว่างเปล่า",
    UiTextKey.AuthMsgGoogleNoToken to "ลงชื่อเข้าใช้ด้วย Google ไม่สำเร็จ: ไม่ได้รับโทเค็น ID",
    UiTextKey.AuthMsgGoogleFailedCode to "ลงชื่อเข้าใช้ด้วย Google ไม่สำเร็จ (รหัส {code})",
    UiTextKey.AuthMsgGoogleNotConfigured to "บิลด์นี้ยังไม่ได้ตั้งค่าการลงชื่อเข้าใช้ด้วย Google",
    UiTextKey.ErrUnknown to "เกิดข้อผิดพลาดที่ไม่ทราบสาเหตุ",
    UiTextKey.ErrNetworkFailed to "การเชื่อมต่อเครือข่ายล้มเหลว โปรดตรวจสอบการเชื่อมต่ออินเทอร์เน็ต",
    UiTextKey.ErrOperationTimedOut to "การดำเนินการหมดเวลา โปรดลองอีกครั้ง",
    UiTextKey.ErrCancelled to "ยกเลิกการดำเนินการแล้ว",
    UiTextKey.ErrUnexpected to "เกิดข้อผิดพลาดที่ไม่คาดคิด โปรดลองอีกครั้ง",
    UiTextKey.ErrAuthInvalidEmail to "รูปแบบที่อยู่อีเมลไม่ถูกต้อง",
    UiTextKey.ErrAuthWrongPassword to "รหัสผ่านไม่ถูกต้อง",
    UiTextKey.ErrAuthUserNotFound to "ไม่พบบัญชีที่ใช้อีเมลนี้",
    UiTextKey.ErrAuthUserDisabled to "บัญชีนี้ถูกปิดใช้งานแล้ว",
    UiTextKey.ErrAuthTooManyRequests to "มีคำขอมากเกินไป โปรดลองอีกครั้งภายหลัง",
    UiTextKey.ErrAuthEmailInUse to "อีเมลนี้ถูกใช้โดยบัญชีอื่นแล้ว",
    UiTextKey.ErrAuthFailed to "การยืนยันตัวตนล้มเหลว โปรดลองอีกครั้ง",
    UiTextKey.ErrDbPermission to "คุณไม่มีสิทธิ์เข้าถึงข้อมูลนี้",
    UiTextKey.ErrDbUnavailable to "บริการไม่พร้อมใช้งานในขณะนี้ โปรดลองอีกครั้งภายหลัง",
    UiTextKey.ErrDbGeneric to "ฐานข้อมูลผิดพลาด โปรดลองอีกครั้ง",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "โหลดเอกสารการเรียนไม่สำเร็จ",
    UiTextKey.LearningMsgSheetLoadFailed to "โหลดเอกสารการเรียนไม่สำเร็จ",
    UiTextKey.LearningMsgSheetGenerateCancelled to "ยกเลิกการสร้างเอกสารการเรียนแล้ว",
    UiTextKey.LearningMsgSheetGenerateFailed to "สร้างเอกสารการเรียนไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.LearningMsgQuizParseIncomplete to "แบบทดสอบมีเพียง {parsed}/{total} ข้อ โปรดสร้างใหม่",
    UiTextKey.LearningMsgQuizGenerateCancelled to "ยกเลิกการสร้างแบบทดสอบแล้ว",
    UiTextKey.LearningMsgQuizGenerateFailed to "สร้างแบบทดสอบไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.LearningMsgShareNotReady to "เนื้อหาเอกสารยังไม่พร้อม โปรดรอให้โหลดเสร็จ",
    UiTextKey.QuizMsgNotGenerated to "ยังไม่ได้สร้างแบบทดสอบ",
    UiTextKey.QuizMsgCorrupted to "แบบทดสอบที่บันทึกไว้เสียหาย โปรดสร้างใหม่",
    UiTextKey.QuizMsgLoadFailed to "โหลดแบบทดสอบไม่สำเร็จ",
    UiTextKey.QuizMsgSubmitFailed to "ส่งแบบทดสอบไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.ShareMsgFailed to "แชร์ไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.WordBankMsgLoadFailed to "โหลดคลังคำศัพท์ไม่สำเร็จ",
    UiTextKey.WordBankMsgDeleteFailed to "ลบคำศัพท์ไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.WordBankMsgNeedMoreRecords to "ต้องมีบันทึกเพิ่มอีก {count} รายการจึงจะรีเฟรชคลังคำศัพท์ได้",
    UiTextKey.WordBankMsgNoHistory to "ไม่พบประวัติการแปลสำหรับภาษานี้",
    UiTextKey.WordBankMsgGenerateFailed to "สร้างคลังคำศัพท์ไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.WordBankMsgShareIncomplete to "ข้อมูลคำศัพท์ไม่ครบถ้วน โปรดรีเฟรชแล้วลองอีกครั้ง",
    UiTextKey.CustomWordsMsgOriginalRequired to "ต้องกรอกคำต้นฉบับ",
    UiTextKey.CustomWordsMsgOriginalTooLong to "คำต้นฉบับต้องไม่เกิน {max} ตัวอักษร",
    UiTextKey.CustomWordsMsgTranslatedRequired to "ต้องกรอกคำแปล",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "คำแปลต้องไม่เกิน {max} ตัวอักษร",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "คำอ่านต้องไม่เกิน {max} ตัวอักษร",
    UiTextKey.CustomWordsMsgExampleTooLong to "ตัวอย่างต้องไม่เกิน {max} ตัวอักษร",
    UiTextKey.CustomWordsMsgDuplicate to "คำนี้มีอยู่แล้วในคลังคำศัพท์ของคุณ",
    UiTextKey.CustomWordsMsgAddFailed to "เพิ่มคำศัพท์ไม่สำเร็จ",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "คำขออัปเดตภาษาไม่ถูกต้อง",
    UiTextKey.CustomWordsMsgTranslateFailed to "แปลไม่สำเร็จ: {detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "อัปเดตภาษาของคำศัพท์ไม่สำเร็จ",
    UiTextKey.CustomWordsMsgLoadFailed to "โหลดคำศัพท์ที่กำหนดเองไม่สำเร็จ",
    UiTextKey.FavoritesMsgLoadFailed to "โหลดรายการโปรดไม่สำเร็จ",
    UiTextKey.FavoritesMsgLoadMoreFailed to "โหลดรายการโปรดเพิ่มเติมไม่สำเร็จ",
    UiTextKey.FavoritesMsgRefreshFailed to "รีเฟรชรายการโปรดไม่สำเร็จ",
    UiTextKey.FavoritesMsgRemoveFailed to "ลบรายการโปรดไม่สำเร็จ",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "ลบรายการที่เลือกไม่สำเร็จ",
    UiTextKey.FavoritesLoadMore to "โหลดเพิ่มเติม",
    UiTextKey.A11yConfirmDelete to "ยืนยันการลบ",
    UiTextKey.A11yDeleteMode to "โหมดลบ",
    UiTextKey.A11yExpand to "ขยาย",
    UiTextKey.A11yCollapse to "ยุบ",
    UiTextKey.EmptyNoHistoryTitle to "ยังไม่มีประวัติ",
    UiTextKey.EmptyNoFavoritesTitle to "ไม่มีรายการโปรด",
    UiTextKey.EmptyNoLearningTitle to "ไม่มีสื่อการเรียน",
    UiTextKey.EmptySharedItemsMessage to "ยังไม่มีรายการที่แชร์กับคุณ",
    UiTextKey.SharedMaterialLoadingContent to "กำลังโหลดเนื้อหา...",
    UiTextKey.HelpVersionTemplate to "เวอร์ชัน: {version}",
    UiTextKey.NavSignInToUse to "เข้าสู่ระบบเพื่อใช้ {feature}",
    UiTextKey.NavSignInAction to "เข้าสู่ระบบ",
    UiTextKey.NavTabLocked to "ล็อกอยู่",
    UiTextKey.HomeRecentTitle to "คำแปลล่าสุด",
    UiTextKey.HomeRecentEmpty to "คำแปลล่าสุดของคุณจะแสดงที่นี่",
    UiTextKey.HomeSeeAll to "ดูทั้งหมด",
    UiTextKey.HomeQuickActionsTitle to "เริ่มแปล",
    UiTextKey.HomeGuestTitle to "เข้าสู่ระบบเพื่อใช้งานเพิ่มเติม",
    UiTextKey.TranslateSwapLanguages to "สลับภาษา",
    UiTextKey.TranslateShare to "แชร์",
    UiTextKey.TranslateSaveFavorite to "บันทึกในรายการโปรด",
    UiTextKey.TranslateAddToWords to "เพิ่มในคำศัพท์ของฉัน",
    UiTextKey.TranslateCopied to "คัดลอกแล้ว",
    UiTextKey.TranslateSavedFavorite to "บันทึกในรายการโปรดแล้ว",
    UiTextKey.TranslateAlreadyFavorite to "อยู่ในรายการโปรดแล้ว",
    UiTextKey.TranslateAddedToWords to "เพิ่มในคำศัพท์ของฉันแล้ว",
    UiTextKey.TranslateFavoritesFull to "รายการโปรดเต็มแล้ว ลบหนึ่งรายการเพื่อบันทึกรายการใหม่",
    UiTextKey.TranslateAutoTranslate to "แปลหลังพูดจบ",
    UiTextKey.FavoritesAddNote to "เพิ่มโน้ต",
    UiTextKey.FavoritesEditNote to "แก้ไขโน้ต",
    UiTextKey.FavoritesNoteLabel to "โน้ต",
    UiTextKey.FavoritesNoteSaved to "บันทึกโน้ตแล้ว",
    UiTextKey.FavoritesNoteSaveFailed to "บันทึกโน้ตไม่ได้ โปรดลองอีกครั้ง",
    UiTextKey.FavoritesFilterAll to "ทั้งหมด",
    UiTextKey.QuizFeedbackCorrect to "ถูกต้อง!",
    UiTextKey.QuizFeedbackWrong to "ยังไม่ถูก",
    UiTextKey.QuizStateCorrectAnswer to "คำตอบที่ถูก",
    UiTextKey.QuizStateWrongAnswer to "คำตอบที่ผิด",
    UiTextKey.QuizUnansweredTitle to "ยังมีคำถามที่ไม่ได้ตอบ",
    UiTextKey.QuizUnansweredMessage to "มี {count} ข้อที่ยังไม่ได้ตอบ จะนับเป็นตอบผิด",
    UiTextKey.QuizSubmitAnyway to "ส่งเลย",
    UiTextKey.QuizGoToUnanswered to "ไปตอบ",
    UiTextKey.QuizResultExcellent to "ยอดเยี่ยม!",
    UiTextKey.QuizResultGood to "ทำได้ดี!",
    UiTextKey.QuizResultKeepPractising to "ฝึกต่อไป!",
    UiTextKey.QuizPracticeWrong to "ฝึกข้อที่ตอบผิด",
    UiTextKey.QuizPracticeNoCoins to "รอบฝึก: ไม่ได้รับเหรียญ",
    UiTextKey.LearningSheetStartQuiz to "เริ่มแบบทดสอบ",
    UiTextKey.LearningCardCountTemplate to "{count} คำแปล",
    UiTextKey.LearningCardWaitOther to "กำลังสร้างชีตอื่นอยู่ โปรดรอสักครู่",
    UiTextKey.LearningCardReadyFirst to "พร้อมสร้างชีตแรกของคุณแล้ว",
    UiTextKey.LearningCardReadyRegen to "มีคำแปลใหม่พอสำหรับชีตใหม่แล้ว",
    UiTextKey.LearningCardOpenSheet to "เปิดชีต",
    UiTextKey.ReviewTitle to "ทบทวน",
    UiTextKey.ReviewShowAnswer to "แสดงคำตอบ",
    UiTextKey.ReviewGradeAgain to "อีกครั้ง",
    UiTextKey.ReviewGradeHard to "ยาก",
    UiTextKey.ReviewGradeGood to "ดี",
    UiTextKey.ReviewGradeEasy to "ง่าย",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} วัน",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "ใหม่",
    UiTextKey.ReviewTapToFlip to "แตะการ์ดเพื่อดูคำตอบ",
    UiTextKey.ReviewListen to "ฟัง",
    UiTextKey.ReviewEmptyTitle to "ยังไม่มีคำให้ทบทวน",
    UiTextKey.ReviewEmptyMessage to "สร้างคลังคำหรือเพิ่มคำของคุณเองก่อน",
    UiTextKey.ReviewOpenWordBank to "เปิดคลังคำ",
    UiTextKey.ReviewCaughtUpTitle to "ทบทวนครบแล้ว!",
    UiTextKey.ReviewCaughtUpTomorrow to "กลับมาพรุ่งนี้เพื่อทบทวนครั้งต่อไป",
    UiTextKey.ReviewCaughtUpTemplate to "การทบทวนครั้งต่อไปในอีก {days} วัน",
    UiTextKey.ReviewFinishedTitle to "จบรอบแล้ว",
    UiTextKey.ReviewFinishedTemplate to "การ์ดที่ทบทวน: {count}",
    UiTextKey.ReviewLoadError to "โหลดคำของคุณไม่ได้ ตรวจสอบการเชื่อมต่อแล้วลองอีกครั้ง",
    UiTextKey.ReviewDoneButton to "เสร็จสิ้น",
    UiTextKey.LearningCardReview to "ทบทวนคำศัพท์",
    UiTextKey.ReviewAnswerLabel to "ความหมาย",
    UiTextKey.ReviewGradePrompt to "คุณจำได้ดีแค่ไหน?",
    UiTextKey.StatsTitle to "ความคืบหน้าของคุณ",
    UiTextKey.StatsCurrentStreak to "ต่อเนื่องปัจจุบัน",
    UiTextKey.StatsBestStreak to "ต่อเนื่องสูงสุด",
    UiTextKey.StatsToday to "วันนี้",
    UiTextKey.StatsDaysUnit to "วัน",
    UiTextKey.StatsDailyGoalTitle to "เป้าหมายรายวัน",
    UiTextKey.StatsDailyGoalHint to "การแปล การ์ดทบทวน และคำตอบแบบทดสอบแต่ละครั้งนับเป็น 1",
    UiTextKey.StatsWeekTitle to "7 วันที่ผ่านมา",
    UiTextKey.StatsWeekSummaryTemplate to "{count} ครั้งใน 7 วันที่ผ่านมา",
    UiTextKey.StatsCalendarTitle to "12 สัปดาห์ที่ผ่านมา",
    UiTextKey.StatsCalendarSummaryTemplate to "เรียน {count} วันจาก 84 วันที่ผ่านมา",
    UiTextKey.StatsCalendarLess to "น้อย",
    UiTextKey.StatsCalendarMore to "มาก",
    UiTextKey.StatsQuizTitle to "คะแนนแบบทดสอบ",
    UiTextKey.StatsQuizEmpty to "ทำแบบทดสอบให้เสร็จเพื่อดูคะแนนที่นี่",
    UiTextKey.StatsQuizSummaryTemplate to "คะแนนล่าสุด {latest}% เฉลี่ย {average}%",
    UiTextKey.StatsLanguagesTitle to "การแปลตามภาษา",
    UiTextKey.StatsLanguagesEmpty to "ยังไม่มีการแปล",
    UiTextKey.HomeTodayTitle to "เป้าหมายวันนี้",
    UiTextKey.HomeGoalTemplate to "ทำแล้ว {done} จาก {goal}",
    UiTextKey.HomeGoalReached to "ทำได้ตามเป้าหมายแล้ว เยี่ยมมาก!",
    UiTextKey.HomeStreakTemplate to "ต่อเนื่อง: {days} วัน",
    UiTextKey.HomeSeeProgress to "ดูความคืบหน้า",
    UiTextKey.WordBankSearchHint to "ค้นหาคำ",
    UiTextKey.WordBankClearSearch to "ล้างการค้นหา",
    UiTextKey.WordBankFilterAll to "ทั้งหมด",
    UiTextKey.WordBankLevelBeginner to "เริ่มต้น",
    UiTextKey.WordBankLevelIntermediate to "ระดับกลาง",
    UiTextKey.WordBankLevelAdvanced to "ขั้นสูง",
    UiTextKey.WordBankShowingTemplate to "{shown} จาก {total} คำ",
    UiTextKey.WordBankClearFilters to "ล้างตัวกรอง",
    UiTextKey.ChatDateToday to "วันนี้",
    UiTextKey.ChatDateYesterday to "เมื่อวาน",
    UiTextKey.ChatHideOriginal to "ซ่อนต้นฉบับ",
    UiTextKey.ChatJumpToLatest to "ไปที่ข้อความล่าสุด",
    UiTextKey.ChatEmptyHint to "เคล็ดลับ: แตะ แปล เพื่ออ่านข้อความของเพื่อนเป็นภาษาของคุณ",
    UiTextKey.ShareNewLabel to "ใหม่",
    UiTextKey.ShareAddToMyWords to "เพิ่มในคำศัพท์ของฉัน",
    UiTextKey.FriendsSearchHint to "ค้นหาผู้คนด้วยชื่อผู้ใช้",
    UiTextKey.FriendsMoreOptions to "ตัวเลือกเพิ่มเติมสำหรับ {username}",
    UiTextKey.FriendsRemoveSelectedTemplate to "ลบ ({count})",
    UiTextKey.ShareSendToFriend to "ส่งให้เพื่อน",
    UiTextKey.ShareSentTemplate to "ส่งให้ {username} แล้ว",
    UiTextKey.SettingsAccountTitle to "บัญชี",
    UiTextKey.SettingsAppearanceTitle to "รูปลักษณ์",
    UiTextKey.SettingsLearningTitle to "การเรียนรู้",
    UiTextKey.SettingsAppearanceGuestDesc to "บันทึกไว้ในอุปกรณ์นี้เท่านั้น ลงชื่อเข้าใช้เพื่อเก็บไว้ในบัญชีของคุณ",
    UiTextKey.A11yShowPassword to "แสดงรหัสผ่าน",
    UiTextKey.A11yHidePassword to "ซ่อนรหัสผ่าน",
    UiTextKey.A11yLoading to "กำลังโหลด",
    UiTextKey.PermissionOpenSettings to "เปิดการตั้งค่า",
    UiTextKey.PermissionBlockedMessage to "สิทธิ์นี้ถูกปิดอยู่ เปิดการตั้งค่า ไปที่สิทธิ์ แล้วอนุญาต",
    UiTextKey.MicPermissionTitle to "ใช้ไมโครโฟน",
    UiTextKey.NotifPermissionTitle to "เปิดการแจ้งเตือนไหม",
    UiTextKey.NotifPermissionMessage to "รับการแจ้งเตือนเมื่อเพื่อนส่งข้อความ คำขอเป็นเพื่อน " +
            "หรือรายการที่แชร์มาให้คุณ คุณปิดได้ทุกเมื่อในการตั้งค่าโทรศัพท์",
    UiTextKey.ActionNotNow to "ไว้ทีหลัง",
    UiTextKey.OnboardingLanguageTitle to "เลือกภาษาของคุณ",
    UiTextKey.OnboardingLanguageDesc to "แอปจะแสดงข้อความเป็นภาษานี้ คุณเปลี่ยนได้ภายหลังในตั้งค่า",
    UiTextKey.OnboardingPageIndicator to "หน้า {current} จาก {total}",
    UiTextKey.ShopCoinsHowTitle to "วิธีรับเหรียญ",
    UiTextKey.ShopCoinsSpendLine to "• ใช้เหรียญที่นี่เพื่อเพิ่มจำนวนประวัติที่ดูได้และปลดล็อกธีมสีใหม่",
    UiTextKey.ErrSpeechTimedOut to "การจดจำหมดเวลา โปรดลองอีกครั้ง",
    UiTextKey.ErrSpeechNoMatch to "ไม่พบเสียงพูด โปรดพูดให้ชัดเจนแล้วลองอีกครั้ง",
    UiTextKey.ErrSpeechBadRequest to "คำขอไม่ถูกต้อง โปรดตรวจสอบการตั้งค่า",
    UiTextKey.ErrSpeechFailed to "การจดจำเสียงพูดล้มเหลว โปรดลองอีกครั้ง",
    UiTextKey.ErrTranslationTimedOut to "การแปลหมดเวลา โปรดลองอีกครั้ง",
    UiTextKey.ErrServiceBusy to "บริการไม่พร้อมใช้งานชั่วคราว โปรดลองอีกครั้งในภายหลัง",
    UiTextKey.ErrTranslationUnavailable to "บริการแปลไม่พร้อมใช้งาน โปรดรีสตาร์ทแอปแล้วลองอีกครั้ง",
    UiTextKey.ErrTranslationInvalidInput to "ข้อมูลที่ป้อนไม่ถูกต้อง โปรดตรวจสอบข้อความแล้วลองอีกครั้ง",
    UiTextKey.ErrTranslationFailed to "การแปลล้มเหลว โปรดลองอีกครั้ง",
    UiTextKey.ErrLanguageNotSupported to "ไม่รองรับภาษาที่เลือก",
    UiTextKey.ErrOcrNoText to "ไม่พบข้อความในรูปภาพ โปรดลองใช้รูปภาพที่ชัดกว่านี้",
    UiTextKey.ErrOcrLoadFailed to "โหลดรูปภาพไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.ErrOcrFailed to "การจดจำรูปภาพล้มเหลว โปรดลองอีกครั้ง",
    UiTextKey.ErrTtsFailed to "การสังเคราะห์เสียงล้มเหลว โปรดลองอีกครั้ง",
    UiTextKey.ErrTtsNoText to "ไม่มีข้อความให้อ่าน",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "ภาษาออฟไลน์",
    UiTextKey.OfflineLanguagesRowDesc to "แปลข้อความที่พิมพ์โดยไม่ใช้อินเทอร์เน็ต",
    UiTextKey.OfflineLanguagesIntro to "ดาวน์โหลดภาษาเพื่อแปลข้อความที่พิมพ์โดยไม่ใช้อินเทอร์เน็ต " +
        "เสียงพูดและการอ่านออกเสียงยังต้องใช้อินเทอร์เน็ต",
    UiTextKey.OfflineLangChinese to "จีน (กวางตุ้ง ตัวเต็ม ตัวย่อ)",
    UiTextKey.OfflineLangEnglishNote to "จำเป็นสำหรับทุกภาษาออฟไลน์",
    UiTextKey.OfflinePackSize to "ประมาณ {size} MB",
    UiTextKey.OfflinePackDownload to "ดาวน์โหลด",
    UiTextKey.OfflinePackDownloading to "กำลังดาวน์โหลด…",
    UiTextKey.OfflinePackWaitingWifi to "กำลังรอ Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "ดาวน์โหลดแล้ว",
    UiTextKey.OfflinePackFailed to "ดาวน์โหลดไม่สำเร็จ",
    UiTextKey.OfflinePackDeleteTitle to "ลบ{language}ไหม",
    UiTextKey.OfflinePackDeleteMessage to "คุณดาวน์โหลดอีกครั้งได้ภายหลัง",
    UiTextKey.OfflinePackDeleteFailed to "ลบภาษาไม่ได้ โปรดลองอีกครั้ง",
    UiTextKey.OfflineWifiOnly to "ดาวน์โหลดผ่าน Wi-Fi เท่านั้น",
    UiTextKey.OfflineCantoneseNote to "เมื่อไม่มีอินเทอร์เน็ต ภาษากวางตุ้งจะได้เป็นภาษาจีนเขียนมาตรฐานด้วยตัวอักษรแบบฮ่องกง " +
        "ไม่ใช่ภาษากวางตุ้งแบบเขียน",
    UiTextKey.OfflineByGoogle to "การแปลออฟไลน์โดย Google",
    UiTextKey.OfflineNeedsInternet to "ต้องใช้อินเทอร์เน็ต",
    UiTextKey.OfflinePackMissing to "หากต้องการแปลคู่ภาษานี้โดยไม่ใช้อินเทอร์เน็ต ให้ดาวน์โหลดภาษาในภาษาออฟไลน์",
    UiTextKey.OfflineNeedSourceLanguage to "เมื่อไม่มีอินเทอร์เน็ต โปรดเลือกภาษาต้นทาง",
    UiTextKey.OfflineLanguageNotAvailable to "เมื่อไม่มีอินเทอร์เน็ต แปลได้เฉพาะภาษาอังกฤษ จีน และญี่ปุ่น",
    UiTextKey.OfflineTranslationFailed to "แปลออฟไลน์ไม่สำเร็จ โปรดลองอีกครั้ง",
    UiTextKey.HelpOfflineBody to "ข้อความที่พิมพ์แปลได้โดยไม่ใช้อินเทอร์เน็ตเมื่อดาวน์โหลดภาษาใน การตั้งค่า > ภาษาออฟไลน์ " +
        "ผลแปลออฟไลน์แม่นยำน้อยกว่า และภาษากวางตุ้งจะได้เป็นภาษาจีนเขียนมาตรฐาน " +
        "เสียงพูดและการอ่านออกเสียงยังต้องใช้อินเทอร์เน็ต การแปลออฟไลน์โดย Google",
    UiTextKey.OfflineWifiOnlyActiveNote to "การดาวน์โหลดที่เริ่มไปแล้วจะใช้การตั้งค่าเดิม การเปลี่ยนแปลงจะมีผลกับการดาวน์โหลดใหม่",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "แปลรูปภาพ",
    UiTextKey.PhotoReading to "กำลังอ่านข้อความ…",
    UiTextKey.PhotoTranslating to "กำลังแปล…",
    UiTextKey.PhotoShowTranslated to "คำแปล",
    UiTextKey.PhotoShowOriginal to "ต้นฉบับ",
    UiTextKey.PhotoTextList to "รายการข้อความ",
    UiTextKey.PhotoShowPhoto to "แสดงรูปภาพ",
    UiTextKey.PhotoTapHint to "แตะที่บล็อกเพื่อคัดลอก ฟัง หรือบันทึก",
    UiTextKey.PhotoTranslationLabel to "คำแปล",
    UiTextKey.PhotoUseAllText to "ใช้ข้อความทั้งหมดในหน้าแปล",
    UiTextKey.PhotoUseInTranslate to "ใช้ในหน้าแปล",
    UiTextKey.PhotoSaveToHistory to "บันทึกในประวัติ",
    UiTextKey.PhotoSavedToHistory to "บันทึกในประวัติแล้ว",
    UiTextKey.PhotoSaveFailed to "บันทึกไม่ได้ โปรดลองอีกครั้ง",
    UiTextKey.PhotoSaveNeedsLanguage to "โปรดเลือกภาษาต้นทางเพื่อบันทึก",
    UiTextKey.PhotoTranslateFailed to "แปลรูปภาพนี้ไม่ได้ โปรดลองอีกครั้ง",
    UiTextKey.HelpPhotoBody to
        "ถ่ายหรือเลือกรูปในหน้าแปลเพื่อดูคำแปลบนรูปโดยตรง " +
        "สลับระหว่างคำแปลและต้นฉบับ ใช้สองนิ้วเพื่อซูม " +
        "และแตะที่บล็อกเพื่อคัดลอก ฟัง บันทึก หรือนำไปใช้ " +
        "รายการข้อความจะแสดงทุกบล็อกเป็นข้อความ " +
        "ข้อความบนพื้นหลังโค้งหรือซับซ้อนอาจปิดได้ไม่เรียบร้อย",
)
