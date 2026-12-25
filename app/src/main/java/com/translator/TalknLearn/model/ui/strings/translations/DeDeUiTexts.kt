package com.translator.TalknLearn.model.ui

/**
 * German (de-DE) UI text map — Deutsche Benutzeroberfläche.
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val DeDeUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "Mikrofon verwenden",
    UiTextKey.CopyButton to "Kopieren",
    UiTextKey.SpeakScriptButton to "Originaltext vorlesen",
    UiTextKey.TranslateButton to "Übersetzen",
    UiTextKey.CopyTranslationButton to "Übersetzung kopieren",
    UiTextKey.SpeakTranslationButton to "Übersetzung vorlesen",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "App-Sprache",
    UiTextKey.DetectLanguageLabel to "Sprache erkennen",
    UiTextKey.TranslateToLabel to "Übersetzen nach",

    // Language names
    UiTextKey.LangEnUs to "Englisch",
    UiTextKey.LangZhHk to "Kantonesisch",
    UiTextKey.LangJaJp to "Japanisch",
    UiTextKey.LangZhCn to "Chinesisch (vereinfacht)",
    UiTextKey.LangFrFr to "Französisch",
    UiTextKey.LangDeDe to "Deutsch",
    UiTextKey.LangKoKr to "Koreanisch",
    UiTextKey.LangEsEs to "Spanisch",
    UiTextKey.LangIdId to "Indonesisch",
    UiTextKey.LangViVn to "Vietnamesisch",
    UiTextKey.LangThTh to "Thailändisch",
    UiTextKey.LangFilPh to "Filipino",
    UiTextKey.LangMsMy to "Malaiisch",
    UiTextKey.LangPtBr to "Portugiesisch",
    UiTextKey.LangItIt to "Italienisch",
    UiTextKey.LangRuRu to "Russisch",

    // Navigation
    UiTextKey.NavHistory to "Verlauf",
    UiTextKey.NavLogin to "Anmelden",
    UiTextKey.NavLogout to "Abmelden",
    UiTextKey.NavBack to "Zurück",
    UiTextKey.ActionCancel to "Abbrechen",
    UiTextKey.ActionDelete to "Löschen",
    UiTextKey.ActionOpen to "Öffnen",
    UiTextKey.ActionName to "Benennen",
    UiTextKey.ActionSave to "Speichern",
    UiTextKey.ActionConfirm to "Bestätigen",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "Hier eingeben oder Mikrofon verwenden...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "Vorherige Seite",
    UiTextKey.PaginationNextLabel to "Nächste Seite",
    UiTextKey.PaginationPageLabelTemplate to "Seite {page} von {total}",

    // Toast
    UiTextKey.DisableText to "Melden Sie sich an, um zu übersetzen und den Verlauf zu speichern.",

    // Error
    UiTextKey.ErrorRetryButton to "Erneut versuchen",

    // Shop
    UiTextKey.ShopTitle to "Shop",
    UiTextKey.ShopCoinBalance to "Meine Münzen",
    UiTextKey.ShopHistoryExpansionTitle to "Verlaufserweiterung",
    UiTextKey.ShopHistoryExpansionDesc to "Erweitern Sie Ihr Verlaufslimit, um mehr Übersetzungen zu sehen.",
    UiTextKey.ShopCurrentLimit to "Aktuelles Limit: {limit} Einträge",
    UiTextKey.ShopMaxLimit to "Maximales Limit:",
    UiTextKey.ShopBuyHistoryExpansion to "Kaufen (+{increment} Einträge, {cost} Münzen)",
    UiTextKey.ShopInsufficientCoins to "Nicht genug Münzen",
    UiTextKey.ShopMaxLimitReached to "Maximales Limit erreicht",
    UiTextKey.ShopHistoryExpandedTitle to "Erfolgreich erweitert!",
    UiTextKey.ShopHistoryExpandedMessage to "Ihr Verlaufslimit beträgt jetzt {limit} Einträge! Sie können mehr Übersetzungen sehen!",
    UiTextKey.ShopColorPaletteTitle to "Farbthemen",
    UiTextKey.ShopColorPaletteDesc to "Wählen Sie Ihr App-Farbthema, je 10 Münzen",
    UiTextKey.ShopEntry to "Shop",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "Stimmeinstellungen",
    UiTextKey.VoiceSettingsDesc to "Wählen Sie die Vorlesestimme für jede Sprache.",

    // Instructions
    UiTextKey.SpeechInstructions to "Tippen Sie auf das Mikrofon für Spracherkennung, dann auf Übersetzen. Wenn die automatische Erkennung nach Text- oder Sprachwechsel nicht aktualisiert, tippen Sie oben rechts auf Aktualisieren.",
    UiTextKey.HomeInstructions to "Wählen Sie eine Funktion zum Starten.",
    UiTextKey.ContinuousInstructions to "Wählen Sie zwei Sprachen und starten Sie den Gesprächsmodus.",

    // Home
    UiTextKey.HomeTitle to "Sofortübersetzung",
    UiTextKey.HelpTitle to "Hilfe",
    UiTextKey.SpeechTitle to "Schnellübersetzung",
    UiTextKey.HomeStartButton to "Übersetzung starten",

    // Help
    UiTextKey.HelpCurrentTitle to "Aktuelle Funktionen",
    UiTextKey.HelpCautionTitle to "Hinweise",
    UiTextKey.HelpCurrentFeatures to "Aktuelle Funktionen:\n" +
            "  • Schnellübersetzung: Spracherkennung dann Übersetzung\n" +
            "  • Live-Gespräch: bidirektionale Sprachübersetzung\n" +
            "  • Verlauf: Übersetzungsverlauf einsehen\n" +
            "  • Lernmaterial: Vokabeln und Quiz generieren\n\n" +
            "Übersetzung:\n" +
            "  • Azure AI Spracherkennung\n" +
            "  • Azure Übersetzungsdienst\n",
    UiTextKey.HelpCaution to "Hinweise:\n" +
            "  • Spracherkennung benötigt Internetverbindung\n" +
            "  • Lokaler Übersetzungscache ist offline verfügbar\n" +
            "  • Überprüfen Sie wichtige Übersetzungen professionell\n\n" +
            "Konto und Daten:\n" +
            "  • Verlauf, Lernen und Münzen erfordern Anmeldung\n" +
            "  • Daten werden sicher auf Firebase Firestore gespeichert\n\n" +
            "Fehlerbehebung:\n" +
            "  • Wenn nichts funktioniert, starten Sie die App neu\n",
    UiTextKey.HelpNotesTitle to "Tipps",
    UiTextKey.HelpNotes to "💡 Nutzungstipps:\n\n" +
            "Für bessere Übersetzungen:\n" +
            "  • Sprechen Sie klar und in moderatem Tempo\n" +
            "  • Reduzieren Sie Umgebungsgeräusche für bessere Erkennung\n" +
            "  • Schnellübersetzung eignet sich für kurze Sätze\n\n" +
            "App-Sprache:\n" +
            "  • Standardsprache: Englisch, weitere per KI\n" +
            "  • Die kantonesische Version ist manuell übersetzt\n" +
            "Updates und Feedback:\n" +
            "  • App-Version in Einstellungen → Über\n" +
            "  • Feedback senden in Einstellungen → Feedback\n",

    // Feedback
    UiTextKey.FeedbackTitle to "Feedback",
    UiTextKey.FeedbackDesc to "Vielen Dank für Ihr Feedback! Teilen Sie uns Vorschläge, Fehler oder Bewertungen mit.",
    UiTextKey.FeedbackMessagePlaceholder to "Feedback eingeben...",
    UiTextKey.FeedbackSubmitButton to "Absenden",
    UiTextKey.FeedbackSubmitting to "Wird gesendet...",
    UiTextKey.FeedbackSuccessTitle to "Vielen Dank!",
    UiTextKey.FeedbackSuccessMessage to "Ihr Feedback wurde erfolgreich gesendet. Vielen Dank!",
    UiTextKey.FeedbackErrorTitle to "Senden fehlgeschlagen",
    UiTextKey.FeedbackErrorMessage to "Senden fehlgeschlagen. Überprüfen Sie Ihre Verbindung und versuchen Sie es erneut.",
    UiTextKey.FeedbackMessageRequired to "Bitte geben Sie Ihr Feedback ein.",

    // Continuous mode
    UiTextKey.ContinuousTitle to "Live-Gespräch",
    UiTextKey.ContinuousStartButton to "Gespräch starten",
    UiTextKey.ContinuousStopButton to "Aufnahme stoppen",
    UiTextKey.ContinuousStartScreenButton to "Live-Gespräch",
    UiTextKey.ContinuousPersonALabel to "A spricht",
    UiTextKey.ContinuousPersonBLabel to "B spricht",
    UiTextKey.ContinuousCurrentStringLabel to "Aktueller Text:",
    UiTextKey.ContinuousSpeakerAName to "Person A",
    UiTextKey.ContinuousSpeakerBName to "Person B",
    UiTextKey.ContinuousTranslationSuffix to " · Übersetzung",
    UiTextKey.ContinuousPreparingMicText to "Mikrofon wird vorbereitet...(nicht sprechen)",
    UiTextKey.ContinuousTranslatingText to "Übersetze...",

    // History
    UiTextKey.HistoryTitle to "Verlauf",
    UiTextKey.HistoryTabDiscrete to "Schnellübersetzung",
    UiTextKey.HistoryTabContinuous to "Live-Gespräch",
    UiTextKey.HistoryNoContinuousSessions to "Keine Gesprächssitzungen.",
    UiTextKey.HistoryNoDiscreteRecords to "Keine Übersetzungseinträge.",
    UiTextKey.DialogDeleteRecordTitle to "Eintrag löschen?",
    UiTextKey.DialogDeleteRecordMessage to "Diese Aktion kann nicht rückgängig gemacht werden.",
    UiTextKey.DialogDeleteSessionTitle to "Gespräch löschen?",
    UiTextKey.DialogDeleteSessionMessage to "Alle Einträge dieses Gesprächs werden gelöscht. Nicht rückgängig zu machen.",
    UiTextKey.HistoryDeleteSessionButton to "Löschen",
    UiTextKey.HistoryNameSessionTitle to "Benennen",
    UiTextKey.HistorySessionNameLabel to "Gesprächsname",
    UiTextKey.HistorySessionTitleTemplate to "Gespräch {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} Einträge",

    // Filter
    UiTextKey.FilterDropdownDefault to "Alle Sprachen",
    UiTextKey.FilterTitle to "Verlauf filtern",
    UiTextKey.FilterLangDrop to "Sprache",
    UiTextKey.FilterKeyword to "Stichwort",
    UiTextKey.FilterApply to "Anwenden",
    UiTextKey.FilterCancel to "Abbrechen",
    UiTextKey.FilterClear to "Löschen",
    UiTextKey.FilterHistoryScreenTitle to "Filter",

    // Auth
    UiTextKey.AuthLoginTitle to "Anmelden",
    UiTextKey.AuthRegisterTitle to "Registrieren (pausiert)",
    UiTextKey.AuthLoginHint to "Verwenden Sie Ihre registrierte E-Mail und Ihr Passwort.",
    UiTextKey.AuthRegisterRules to "Die Registrierung ist während der Entwicklung pausiert.\nHinweis: Eine nicht existierende E-Mail verhindert die Passwortzurücksetzung.\n" +
            "Registrierungsregeln:\n" +
            "• Gültiges E-Mail-Format (z.B. name@beispiel.de)\n" +
            "• Passwort mindestens 8 Zeichen\n" +
            "• Passwortbestätigung muss übereinstimmen",
    UiTextKey.AuthEmailLabel to "E-Mail",
    UiTextKey.AuthPasswordLabel to "Passwort",
    UiTextKey.AuthConfirmPasswordLabel to "Passwort bestätigen",
        UiTextKey.AuthLoginButton to "Anmelden",
        UiTextKey.AuthGoogleSignInButton to "Mit Google anmelden",
    UiTextKey.AuthRegisterButton to "Registrieren",
    UiTextKey.AuthToggleToRegister to "Kein Konto? Registrieren (pausiert)",
    UiTextKey.AuthToggleToLogin to "Bereits ein Konto? Anmelden",
    UiTextKey.AuthErrorPasswordsMismatch to "Passwörter stimmen nicht überein.",
    UiTextKey.AuthErrorPasswordTooShort to "Passwort muss mindestens 8 Zeichen lang sein.",
    UiTextKey.AuthRegistrationDisabled to "Registrierung ist während der Entwicklung pausiert.",
    UiTextKey.AuthResetEmailSent to "Zurücksetzungs-E-Mail gesendet (falls vorhanden). Überprüfen Sie Ihren Posteingang.",

    // Password reset
    UiTextKey.ForgotPwText to "Passwort vergessen?",
    UiTextKey.ResetPwTitle to "Passwort zurücksetzen",
    UiTextKey.ResetPwText to "Geben Sie die E-Mail Ihres Kontos ein. Wir senden einen Zurücksetzungslink.\nStellen Sie sicher, dass es die registrierte E-Mail ist.\n",
    UiTextKey.ResetSendingText to "Wird gesendet...",
    UiTextKey.ResetSendText to "Zurücksetzungs-E-Mail senden",

    // Settings
    UiTextKey.SettingsTitle to "Einstellungen",
    UiTextKey.SettingsPrimaryLanguageTitle to "Hauptsprache",
    UiTextKey.SettingsPrimaryLanguageDesc to "Wird für Lernerklärungen und -vorschläge verwendet",
    UiTextKey.SettingsPrimaryLanguageLabel to "Hauptsprache",
    UiTextKey.SettingsFontSizeTitle to "Schriftgröße",
    UiTextKey.SettingsFontSizeDesc to "Textgröße für bessere Lesbarkeit anpassen (geräteübergreifend synchronisiert)",
    UiTextKey.SettingsScaleTemplate to "Größe: {pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} Münzen",
    UiTextKey.SettingsColorSelectButton to "Auswählen",
    UiTextKey.SettingsColorInUse to "Aktiv",
    UiTextKey.SettingsPreviewHeadline to "Überschrift: Großer Text Vorschau",
    UiTextKey.SettingsPreviewBody to "Fließtext: Normaler Text Vorschau",
    UiTextKey.SettingsPreviewLabel to "Beschriftung: Kleiner Text Vorschau",
    UiTextKey.SettingsAboutTitle to "Über",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "Angemeldet, Einstellungen werden automatisch gespeichert und synchronisiert.",
    UiTextKey.SettingsThemeTitle to "Design",
    UiTextKey.SettingsThemeSystem to "System",
    UiTextKey.SettingsThemeLight to "Hell",
    UiTextKey.SettingsThemeDark to "Dunkel",
    UiTextKey.SettingsThemeScheduled to "Geplant",
    UiTextKey.SettingsResetPW to "Passwort zurücksetzen",
    UiTextKey.SettingsNotLoggedInWarning to "Melden Sie sich an, um die Kontoeinstellungen zu sehen. Die App-Sprache können Sie weiterhin ändern.",
    UiTextKey.SettingsVoiceLanguageLabel to "Sprache",
    UiTextKey.SettingsVoiceSelectLabel to "Stimme",
    UiTextKey.SettingsVoiceDefault to "Standard",

    // Learning
    UiTextKey.LearningTitle to "Lernen",
    UiTextKey.LearningHintCount to "(*) Anzahl = Übersetzungen mit dieser Sprache.",
    UiTextKey.LearningErrorTemplate to "Fehler: %s",
    UiTextKey.LearningGenerate to "Generieren",
    UiTextKey.LearningRegenerate to "Neu generieren",
    UiTextKey.LearningGenerating to "Wird generiert...",
    UiTextKey.LearningSheetTitleTemplate to "Lernblatt {speclanguage}",
    UiTextKey.LearningSheetPrimaryTemplate to "Hauptsprache: {speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "Aktuelle Einträge: {nowCount} (bei Erstellung: {savedCount})",
    UiTextKey.LearningSheetNoContent to "Kein Blattinhalt.",
    UiTextKey.LearningSheetRegenerate to "Neu generieren",
    UiTextKey.LearningSheetGenerating to "Wird generiert...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 Was ist das?",
    UiTextKey.LearningSheetWhatIsThisDesc to "Aus Ihrem Übersetzungsverlauf generiertes Lernblatt. Enthält Vokabeln, Definitionen, Beispiele und Grammatikhinweise. Testen Sie Ihr Wissen mit dem Quiz unten!",
    UiTextKey.LearningRegenBlockedTitle to "Momentan nicht regenerierbar",
    UiTextKey.LearningRegenBlockedMessage to "Zur Regenerierung werden mindestens 5 zusätzliche Einträge benötigt. Noch {needed} nötig.",
    UiTextKey.LearningRegenInfoTitle to "Regenerierungsregeln",
    UiTextKey.LearningRegenInfoMessage to "Lernmaterial regenerieren:\n\n• Erste Generierung: jederzeit\n• Regenerierung: mindestens 5 zusätzliche Einträge\n\nDer Button wird blau, wenn genug Einträge vorhanden sind. Wenn er grau ist, übersetzen Sie weiter!\n\n💡 Tipp: Falls die Zählung nicht aktualisiert, starten Sie die App neu.",

    // Quiz
    UiTextKey.QuizTitleTemplate to "Quiz: {language}",
    UiTextKey.QuizGenerateButton to "🔄 Quiz generieren",
    UiTextKey.QuizGenerating to "⏳ Generierung...",
    UiTextKey.QuizBlocked to "🚫 Blockiert",
    UiTextKey.QuizWait to "⏳ Bitte warten...",
    UiTextKey.QuizCanEarnCoins to "🪙 Sie können Münzen verdienen!",
    UiTextKey.QuizCancelButton to "Abbrechen",
    UiTextKey.QuizPreviousButton to "Vorherige Frage",
    UiTextKey.QuizNextButton to "Nächste Frage",
    UiTextKey.QuizSubmitButton to "Absenden",
    UiTextKey.QuizRetakeButton to "Wiederholen",
    UiTextKey.QuizBackButton to "Zurück",
    UiTextKey.QuizLoadingText to "Quiz wird geladen...",
    UiTextKey.QuizGeneratingText to "Quiz wird generiert...",
    UiTextKey.QuizNoMaterialsTitle to "Material nicht gefunden",
    UiTextKey.QuizNoMaterialsMessage to "Generieren Sie zuerst das Lernmaterial, dann greifen Sie auf das Quiz zu.",
    UiTextKey.QuizErrorTitle to "⚠️ Quiz-Fehler",
    UiTextKey.QuizErrorSuggestion to "Vorschlag: Verwenden Sie den Button oben, um ein Quiz zu generieren.",
    UiTextKey.QuizCompletedTitle to "Quiz abgeschlossen!",
    UiTextKey.QuizAnswerReviewTitle to "Antworten überprüfen",
    UiTextKey.QuizYourAnswerTemplate to "Ihre Antwort: {Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "Richtige Antwort: {Answer}",
    UiTextKey.QuizQuestionTemplate to "Frage {current} / {total}",
    UiTextKey.QuizAnotherGenInProgress to "⏳ Eine andere Generierung läuft. Bitte warten.",
    UiTextKey.QuizCoinRulesTitle to "🪙 Münzregeln",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ So verdienen:",
    UiTextKey.QuizCoinRulesRequirements to "Anforderungen:",
    UiTextKey.QuizCoinRulesCurrentStatus to "Aktueller Status:",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ Sie können beim nächsten Quiz Münzen verdienen!",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• {count} mehr für Münzen",
    UiTextKey.QuizCoinRule1Coin to "• 1 Münze pro richtige Antwort",
    UiTextKey.QuizCoinRuleFirstAttempt to "• Nur der erste Versuch zählt",
    UiTextKey.QuizCoinRuleMatchMaterials to "• Quiz muss zur Materialversion passen",
    UiTextKey.QuizCoinRulePlus10 to "• Mindestens 10 Einträge mehr als beim letzten bezahlten Quiz",
    UiTextKey.QuizCoinRuleNoDelete to "• Münzen können nach Löschen von Einträgen nicht zurückgewonnen werden",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• Material: {count} Einträge",
    UiTextKey.QuizCoinRuleQuizTemplate to "• Quiz: {count} Einträge",
    UiTextKey.QuizCoinRuleGotIt to "Verstanden!",
    UiTextKey.QuizRegenConfirmTitle to "🔄 Neues Quiz generieren?",
    UiTextKey.QuizRegenCanEarnCoins to "✅ Sie können mit diesem Quiz Münzen verdienen! (nur erster Versuch)",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ Sie können mit diesem Quiz keine Münzen verdienen.",
    UiTextKey.QuizRegenNeedMoreTemplate to "Sie brauchen {count} weitere Übersetzungen für Münzberechtigung (10 mehr als beim letzten bezahlten Quiz).",
    UiTextKey.QuizRegenReminder to "Tipp: Sie können üben und wiederholen, aber Münzen gibt es nur beim ersten Versuch mit genug Einträgen.",
    UiTextKey.QuizRegenGenerateButton to "Generieren",
    UiTextKey.QuizCoinsEarnedTitle to "✨ Münzen verdient!",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "Glückwunsch! Sie haben {Coins} Münzen verdient!",
    UiTextKey.QuizCoinsRule1 to "• 1 Münze pro richtige Antwort beim ersten Versuch",
    UiTextKey.QuizCoinsRule2 to "• Keine Münzen für weitere Versuche",
    UiTextKey.QuizCoinsRule3 to "• Neue Quiz benötigen 10 zusätzliche Einträge",
    UiTextKey.QuizCoinsRule4 to "• Quiz muss zur Materialversion passen",
    UiTextKey.QuizCoinsRule5 to "• Gesamtmünzen im Verlauf sichtbar",
    UiTextKey.QuizCoinsGreatButton to "Toll!",
    UiTextKey.QuizRecordsLabel to "Einträge",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "Verlauf-Info",
    UiTextKey.HistoryInfoLimitMessage to "Der Verlauf zeigt die neuesten {limit} Einträge. Erweitern Sie das Limit im Shop!",
    UiTextKey.HistoryInfoOlderRecordsMessage to "Ältere Einträge werden aufbewahrt, aber aus Leistungsgründen ausgeblendet.",
    UiTextKey.HistoryInfoFavoritesMessage to "Um eine Übersetzung dauerhaft zu speichern, tippen Sie im Verlauf auf ❤️ als Favorit.",
    UiTextKey.HistoryInfoViewFavoritesMessage to "Gespeichertes finden Sie unter Einstellungen → Favoriten.",
    UiTextKey.HistoryInfoFilterMessage to "Verwenden Sie den Filter, um in den {limit} angezeigten Einträgen zu suchen.",
    UiTextKey.HistoryInfoGotItButton to "Verstanden",

    // Word bank
    UiTextKey.WordBankTitle to "Wortbank",
    UiTextKey.WordBankSelectLanguage to "Wählen Sie eine Sprache, um Ihre Wortbank anzuzeigen oder zu erstellen:",
    UiTextKey.WordBankNoHistory to "Kein Übersetzungsverlauf",
    UiTextKey.WordBankNoHistoryHint to "Beginnen Sie mit dem Übersetzen, um Ihre Wortbank zu erstellen!",
    UiTextKey.WordBankWordsCount to "Wörter",
    UiTextKey.WordBankGenerating to "Wird generiert...",
    UiTextKey.WordBankGenerate to "Wortbank generieren",
    UiTextKey.WordBankRefresh to "🔄 Bank aktualisieren",
    UiTextKey.WordBankEmpty to "Wortbank leer",
    UiTextKey.WordBankEmptyHint to "Tippen Sie oben, um aus Ihrem Verlauf zu generieren.",
    UiTextKey.WordBankExample to "Beispiel:",
    UiTextKey.WordBankDifficulty to "Schwierigkeit:",
    UiTextKey.WordBankFilterNoResults to "Keine Wörter entsprechen den Filtern",
    UiTextKey.WordBankRegenInfoTitle to "Aktualisierungsregeln",
    UiTextKey.WordBankRegenInfoMessage to "Wortbank aktualisieren:\n\n• Erste Generierung: jederzeit\n• Aktualisierung: mindestens 20 zusätzliche Einträge\n\nDer Button wird blau, wenn genug vorhanden. Wenn grau, übersetzen Sie weiter!\n\n💡 Tipp: Falls die Zählung nicht aktualisiert, starten Sie die App neu.",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "Abmelden?",
    UiTextKey.DialogLogoutMessage to "Übersetzung und Verlaufszugriff erfordern erneute Anmeldung.",
    UiTextKey.DialogGenerateOverwriteTitle to "Material überschreiben?",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "Vorhandenes Material wird überschrieben.\nMaterial für {speclanguage} generieren?",

    // Profile
    UiTextKey.ProfileTitle to "Profil",
    UiTextKey.ProfileUsernameLabel to "Benutzername",
    UiTextKey.ProfileUsernameHint to "Benutzernamen eingeben",
    UiTextKey.ProfileUpdateButton to "Profil aktualisieren",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "Konto löschen",
    UiTextKey.AccountDeleteWarning to "⚠️ Diese Aktion ist dauerhaft und nicht rückgängig zu machen!",
    UiTextKey.AccountDeleteConfirmMessage to "Alle Daten werden dauerhaft gelöscht: Verlauf, Wortbank, Lernmaterial, Einstellungen. Geben Sie Ihr Passwort zur Bestätigung ein.",
    UiTextKey.AccountDeletePasswordLabel to "Passwort",
        UiTextKey.AccountDeleteButton to "Konto und Daten löschen",

    // Favorites
    UiTextKey.FavoritesTitle to "Favoriten",
    UiTextKey.FavoritesEmpty to "Keine Favoriten",
    UiTextKey.FavoritesTabRecords to "Einträge",
    UiTextKey.FavoritesTabSessions to "Gespräche",
    UiTextKey.FavoritesSessionsEmpty to "Keine gespeicherten Gespräche",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} Nachrichten",

    // Custom words
    UiTextKey.CustomWordsTitle to "Eigene Wörter",
    UiTextKey.CustomWordsAdd to "Wort hinzufügen",
    UiTextKey.CustomWordsEdit to "Wort bearbeiten",
    UiTextKey.CustomWordsDelete to "Wort löschen",
    UiTextKey.CustomWordsOriginalLabel to "Originalwort",
    UiTextKey.CustomWordsTranslatedLabel to "Übersetzung",
    UiTextKey.CustomWordsPronunciationLabel to "Aussprache (optional)",
    UiTextKey.CustomWordsExampleLabel to "Beispiel (optional)",
    UiTextKey.CustomWordsOriginalLanguageLabel to "Originalsprache",
    UiTextKey.CustomWordsTranslationLanguageLabel to "Übersetzungssprache",
    UiTextKey.CustomWordsSaveButton to "Speichern",
    UiTextKey.CustomWordsCancelButton to "Abbrechen",

    // Language detection
    UiTextKey.LanguageDetectAuto to "Auto-Erkennung",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "Text aus Bild scannen",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ Hinweis: Bildtexterkennung ist möglicherweise nicht vollständig genau. Überprüfen Sie den erkannten Text." +
            "Unterstützt Lateinisch (Englisch usw.), Chinesisch, Japanisch und Koreanisch.",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "Das Design ändert sich automatisch zu den festgelegten Zeiten",

    // Offline mode
    UiTextKey.OfflineSyncPending to "Änderungen werden online synchronisiert",

    // Image capture
    UiTextKey.ImageSourceTitle to "Bildquelle wählen",
    UiTextKey.ImageSourceCamera to "Foto aufnehmen",
    UiTextKey.ImageSourceGallery to "Aus Galerie wählen",
    UiTextKey.ImageSourceCancel to "Abbrechen",
    UiTextKey.CameraCaptureContentDesc to "Aufnehmen",

    // Friends
    UiTextKey.FriendsTitle to "Freunde",
    UiTextKey.FriendsSearchTitle to "Benutzer suchen",
    UiTextKey.FriendsSearchPlaceholder to "Benutzername oder ID...",
    UiTextKey.FriendsSearchNoResults to "Kein Benutzer gefunden",
    UiTextKey.FriendsRequestsSection to "Freundschaftsanfragen ({count})",
    UiTextKey.FriendsSectionTitle to "Freunde ({count})",
    UiTextKey.FriendsAcceptButton to "Annehmen",
    UiTextKey.FriendsRejectButton to "Ablehnen",
    UiTextKey.FriendsSendRequestButton to "Hinzufügen",
    UiTextKey.FriendsCloseButton to "Schließen",
    UiTextKey.FriendsCancelButton to "Abbrechen",
    UiTextKey.FriendsRemoveConfirm to "Entfernen",
    UiTextKey.FriendsNewRequestsTemplate to "Sie haben {count} neue Freundschaftsanfrage(n)!",
    UiTextKey.FriendsSentRequestsSection to "Gesendete Anfragen ({count})",
    UiTextKey.FriendsPendingStatus to "Ausstehend",
    UiTextKey.FriendsCancelRequestButton to "Anfrage zurückziehen",
    UiTextKey.FriendsDeleteModeButton to "Freunde löschen",
    UiTextKey.FriendsDeleteMultipleTitle to "Freunde löschen",
    UiTextKey.FriendsDeleteMultipleMessage to "Die {count} ausgewählten Freunde löschen?",
    UiTextKey.FriendsSearchMinChars3 to "Mindestens 3 Zeichen für Namen eingeben",
    UiTextKey.FriendsSearchByUserIdHint to "Oder exakt nach Benutzer-ID suchen",
    UiTextKey.FriendsStatusAlreadyFriends to "Bereits befreundet",
    UiTextKey.FriendsStatusRequestSent to "Anfrage gesendet — wartet auf Antwort",
    UiTextKey.FriendsStatusRequestReceived to "Dieser Benutzer hat Ihnen eine Anfrage gesendet",

    // Chat
    UiTextKey.ChatTitle to "Chat mit {username}",
    UiTextKey.ChatInputPlaceholder to "Nachricht eingeben...",
    UiTextKey.ChatSendButton to "Senden",
    UiTextKey.ChatEmpty to "Keine Nachrichten. Starten Sie ein Gespräch!",
    UiTextKey.ChatUnreadBadge to "{count} ungelesen",
    UiTextKey.ChatTranslateButton to "Übersetzen",
    UiTextKey.ChatTranslateDialogTitle to "Gespräch übersetzen",
    UiTextKey.ChatTranslateDialogMessage to "Nachrichten Ihres Freundes in Ihre Sprache übersetzen? Die Sprache jeder Nachricht wird erkannt und übersetzt.",
    UiTextKey.ChatTranslateConfirm to "Alle übersetzen",
    UiTextKey.ChatShowOriginal to "Original anzeigen",
    UiTextKey.ChatShowTranslation to "Übersetzung anzeigen",
    UiTextKey.ChatTranslatedLabel to "Übersetzt",

    // Sharing
    UiTextKey.ShareInboxTitle to "Geteilte Inbox",
    UiTextKey.ShareInboxEmpty to "Kein Inhalt geteilt. Ihre Freunde können Wörter und Material teilen!",
    UiTextKey.ShareWordButton to "Wort teilen",
    UiTextKey.ShareMaterialButton to "Material teilen",
    UiTextKey.ShareSelectFriendTitle to "Freund wählen",
    UiTextKey.ShareSelectFriendMessage to "Wählen Sie einen Freund zum Teilen:",
    UiTextKey.ShareSuccess to "Erfolgreich geteilt!",
    UiTextKey.ShareDismissButton to "Verwerfen",
    UiTextKey.ShareTypeWord to "Wort",
    UiTextKey.ShareTypeLearningSheet to "Lernblatt",
    UiTextKey.ShareReceivedFrom to "Von: {username}",
    UiTextKey.ShareNewItemsTemplate to "{count} neue(s) Element(e)!",
    UiTextKey.ShareViewFullMaterial to "Tippen Sie auf „Ansehen“ für das vollständige Material",
    UiTextKey.ShareDeleteItemTitle to "Element löschen",
    UiTextKey.ShareDeleteItemMessage to "Dieses geteilte Element löschen? Nicht rückgängig zu machen.",
    UiTextKey.ShareDeleteButton to "Löschen",
    UiTextKey.ShareViewButton to "Ansehen",
    UiTextKey.ShareItemNotFound to "Element nicht gefunden.",
    UiTextKey.ShareNoContent to "Kein Inhalt in diesem Material.",
    UiTextKey.ShareSaveToSelf to "In meiner Box speichern",
    UiTextKey.ShareSavedToSelf to "In Ihrer Box gespeichert!",

    // My profile
    UiTextKey.MyProfileTitle to "Mein Profil",
    UiTextKey.MyProfileUserId to "Benutzer-ID",
    UiTextKey.MyProfileUsername to "Benutzername",
    UiTextKey.MyProfileCopyUserId to "ID kopieren",
    UiTextKey.MyProfileCopyUsername to "Namen kopieren",
    UiTextKey.MyProfileShare to "Profil teilen",
    UiTextKey.MyProfileCopied to "In Zwischenablage kopiert!",
    UiTextKey.MyProfilePrimaryLanguage to "Hauptsprache",
    UiTextKey.MyProfileLearningLanguages to "Lernsprachen",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "Freundeseite",
    UiTextKey.FriendsInfoMessage to "• Nach unten ziehen, um Liste, Anfragen und Status zu aktualisieren.\n" +
            "• Karte antippen, um den Chat zu öffnen.\n" +
            "• Roter Punkt (●) zeigt ungelesene Nachrichten, ✓✓ zum Lesen markieren.\n" +
            "• 📥 für die geteilte Inbox, ✓✓ zum Punkt löschen.\n" +
            "• 🚫 zum Blockieren — Freund wird entfernt und kann Sie nicht kontaktieren.\n" +
            "• Blockieren löscht auch den Chatverlauf.\n" +
            "• Papierkorb-Symbol für Löschmodus.\n" +
            "• Freund entfernen löscht auch alle Nachrichten.\n" +
            "• Suchsymbol zum Suchen nach Name oder ID.\n" +
            "• Push-Benachrichtigungen sind standardmäßig deaktiviert — in Einstellungen aktivieren.\n",
    UiTextKey.FriendsEmptyTitle to "Keine Freunde",
    UiTextKey.FriendsEmptyMessage to "Tippen Sie auf „Freund hinzufügen“, um nach Name oder ID zu suchen.\n",
    UiTextKey.FriendsInfoGotItButton to "Verstanden",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "Lernseite",
    UiTextKey.LearningInfoMessage to "• Ziehen zum Aktualisieren der Einträge.\n" +
            "• Jede Karte zeigt Sprache und Anzahl.\n" +
            "• „Generieren“ für ein Lernblatt (1. Mal kostenlos).\n" +
            "• Regenerierung erfordert mind. 5 zusätzliche Einträge.\n" +
            "• Blatt-Button öffnet generiertes Material.\n" +
            "• Nach dem Blatt können Sie auch das Quiz machen.",
    UiTextKey.LearningEmptyMessage to "Beginnen Sie mit dem Übersetzen, um Einträge zu erstellen.\n" +
            "Blätter werden aus dem Verlauf generiert.\n" +
            "Nach dem Übersetzen nach unten ziehen zum Aktualisieren.",
    UiTextKey.LearningInfoGotItButton to "Verstanden",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "Wortbank-Seite",
    UiTextKey.WordBankInfoMessage to "• Ziehen zum Aktualisieren der Sprachliste.\n" +
            "• Sprache wählen zum Anzeigen oder Erstellen.\n" +
            "• Die Wortbank wird aus dem Verlauf generiert.\n" +
            "• Aktualisierung erfordert mind. 20 zusätzliche Einträge.\n" +
            "• Eigene Wörter manuell hinzufügen.\n" +
            "• Wörter mit Freunden teilen.",
    UiTextKey.WordBankInfoGotItButton to "Verstanden",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "Geteilte Inbox",
    UiTextKey.ShareInboxInfoMessage to "• Ziehen zum Aktualisieren der Inbox.\n" +
            "• Von Freunden geteilte Elemente erscheinen hier.\n" +
            "• Wörter annehmen oder verwerfen.\n" +
            "• „Ansehen“ für Blätter und Quiz.\n" +
            "• Roter Punkt (●) zeigt neue/ungelesene Elemente.\n" +
            "• Bestätigung vor dem Verwerfen eines geteilten Worts.",
    UiTextKey.ShareInboxInfoGotItButton to "Verstanden",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "Profilsichtbarkeit",
    UiTextKey.MyProfileVisibilityPublic to "Öffentlich",
    UiTextKey.MyProfileVisibilityPrivate to "Privat",
    UiTextKey.MyProfileVisibilityDescription to "Öffentlich: Jeder kann Sie finden und hinzufügen.\nPrivat: Sie erscheinen nicht in der Suche.",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "Wort verwerfen",
    UiTextKey.ShareDismissWordMessage to "Dieses geteilte Wort verwerfen? Nicht rückgängig zu machen.",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "Schließen",
    UiTextKey.AccessibilityWordBankExists to "Wortbank vorhanden",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "T.Feedback",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "Benachr. Einst.",
    UiTextKey.FriendsNotifSettingsTitle to "Benachrichtigungseinstellungen",
    UiTextKey.FriendsNotifNewMessages to "Neue Chat-Nachrichten",
    UiTextKey.FriendsNotifFriendRequests to "Empfangene Freundschaftsanfragen",
    UiTextKey.FriendsNotifRequestAccepted to "Freundschaftsanfrage angenommen",
    UiTextKey.FriendsNotifSharedInbox to "Neue geteilte Elemente",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "In-App-Badges (rote Punkte)",
    UiTextKey.InAppBadgeMessages to "Badge für ungelesene Nachrichten",
    UiTextKey.InAppBadgeFriendRequests to "Badge für Freundschaftsanfragen",
    UiTextKey.InAppBadgeSharedInbox to "Badge für ungelesene geteilte Inbox",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "Noch {needed} Übersetzungen für Materialerstellung nötig",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "Zum Live-Gespräch wechseln →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "Gespräch löschen",
    UiTextKey.ChatClearConversationMessage to "Alle Nachrichten in diesem Gespräch ausblenden? Sie bleiben auch nach erneutem Öffnen ausgeblendet. Die andere Person ist nicht betroffen.",
    UiTextKey.ChatClearConversationConfirm to "Alles löschen",
    UiTextKey.ChatClearConversationSuccess to "Gespräch gelöscht",

    // Block user
    UiTextKey.BlockUserButton to "Blockieren",
    UiTextKey.BlockUserTitle to "Diesen Benutzer blockieren?",
    UiTextKey.BlockUserMessage to "{username} blockieren? Wird aus Ihrer Liste entfernt und kann Sie nicht mehr kontaktieren.",
    UiTextKey.BlockUserConfirm to "Blockieren",
    UiTextKey.BlockedUsersTitle to "Blockierte Benutzer",
    UiTextKey.BlockedUsersEmpty to "Keine blockierten Benutzer.",
    UiTextKey.UnblockUserButton to "Entsperren",
    UiTextKey.UnblockUserTitle to "Entsperren?",
    UiTextKey.UnblockUserMessage to "{username} entsperren? Kann Ihnen wieder Anfragen senden.",
    UiTextKey.BlockedUsersManageButton to "Blockierte verwalten",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "Anfragenotiz (optional)",
    UiTextKey.FriendsRequestNotePlaceholder to "Kurze Notiz hinzufügen...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "Lernblatt fertig! Tippen zum Öffnen.",
    UiTextKey.GenerationBannerWordBank to "Wortbank fertig! Tippen zum Anzeigen.",
    UiTextKey.GenerationBannerQuiz to "Quiz fertig! Tippen zum Starten.",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "Chinesisch (traditionell)",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "Freundesystem",
    UiTextKey.HelpFriendSystemBody to "• Freunde nach Name oder ID suchen\n" +
            "• Anfragen senden, annehmen oder ablehnen\n" +
            "• Echtzeit-Chat mit Übersetzung\n" +
            "• Wörter und Lernmaterial teilen\n" +
            "• Geteiltes in der Inbox verwalten\n" +
            "• Roter Punkt (●) zeigt ungelesene oder neue Inhalte\n" +
            "• Nach unten ziehen zum Aktualisieren",
    UiTextKey.HelpProfileVisibilityTitle to "Profilsichtbarkeit",
    UiTextKey.HelpProfileVisibilityBody to "• Profil öffentlich oder privat in Einstellungen\n" +
            "• Öffentlich: Jeder kann Sie finden\n" +
            "• Privat: Unsichtbar in der Suche\n" +
            "• Auch privat: ID teilen zum Hinzufügen",
    UiTextKey.HelpColorPalettesTitle to "Themen und Münzen",
    UiTextKey.HelpColorPalettesBody to "• 1 kostenloses Thema: Himmelblau (Standard)\n" +
            "• 10 freischaltbare Themen, je 10 Münzen\n" +
            "• Münzen durch Quiz verdienen\n" +
            "• Münzen für Themen und Verlaufserweiterung\n" +
            "• Auto-Thema: Hell 6–18 Uhr, Dunkel 18–6 Uhr",
    UiTextKey.HelpPrivacyTitle to "Datenschutz und Daten",
    UiTextKey.HelpPrivacyBody to "• Audio nur für Erkennung, keine dauerhafte Speicherung\n" +
            "• OCR wird auf dem Gerät verarbeitet (Datenschutz)\n" +
            "• Konto und alle Daten jederzeit löschbar\n" +
            "• Privater Modus: nicht in der Suche sichtbar\n" +
            "• Alle Daten werden sicher über Firebase synchronisiert",
    UiTextKey.HelpAppVersionTitle to "App-Version",
    UiTextKey.HelpAppVersionNotes to "• Verlaufslimit: 30 bis 60 Einträge (erweiterbar mit Münzen)\n" +
            "• Benutzername ist eindeutig — Änderung gibt den alten frei\n" +
            "• Automatische Abmeldung bei Sicherheitsupdates\n" +
            "• Alle Übersetzungen durch Azure AI",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "Sofortübersetzung",
    UiTextKey.OnboardingPage1Desc to "Schnellübersetzung für kurze Sätze, Live-Gespräch für bidirektionalen Dialog.",
    UiTextKey.OnboardingPage2Title to "Vokabeln lernen",
    UiTextKey.OnboardingPage2Desc to "Vokabelblätter und Quiz aus Ihrem Verlauf generieren.",
    UiTextKey.OnboardingPage3Title to "Mit Freunden vernetzen",
    UiTextKey.OnboardingPage3Desc to "Chatten, Wörter teilen und gemeinsam lernen.",
    UiTextKey.OnboardingSkipButton to "Überspringen",
    UiTextKey.OnboardingNextButton to "Weiter",
    UiTextKey.OnboardingGetStartedButton to "Los geht's",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 Willkommen zurück, {name}!",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "Benutzername:",
    UiTextKey.ChatUserIdLabel to "Benutzer-ID:",
    UiTextKey.ChatLearningLabel to "Lernt:",
    UiTextKey.ChatBlockedMessage to "Sie können diesem Benutzer keine Nachricht senden.",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "Suchen",
    UiTextKey.CustomWordsEmptyState to "Keine eigenen Wörter",
    UiTextKey.CustomWordsEmptyHint to "Tippen Sie auf +, um ein Wort hinzuzufügen",
    UiTextKey.CustomWordsNoSearchResults to "Keine passenden Wörter",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} Einträge",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID: {id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "E-Mail: {email}",
    UiTextKey.ProfileUsernameHintFull to "Benutzername für Freunde (3–20 Zeichen, alphanumerisch/_)",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "Keine Stimmoptionen für diese Sprache",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "App wurde aktualisiert. Bitte erneut anmelden",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "Favoritenlimit erreicht",
    UiTextKey.FavoritesLimitMessage to "Maximal 20 Favoriten. Entfernen Sie einen, um einen neuen hinzuzufügen.",
    UiTextKey.FavoritesLimitGotIt to "Verstanden",
    UiTextKey.FavoritesInfoTitle to "Favoriten-Info",
    UiTextKey.FavoritesInfoMessage to "Maximal 20 Favoriten (Einträge und Gespräche). Dieses Limit reduziert die Datenbankbelastung. Entfernen Sie einen für einen neuen.",
    UiTextKey.FavoritesInfoGotIt to "Verstanden",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "Sprachwechsel nicht möglich",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "Die Hauptsprache kann nur alle 30 Tage geändert werden. Bitte warten Sie noch {days} Tag(e).",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "Die Hauptsprache kann nur alle 30 Tage geändert werden. Bitte warten Sie noch {hours} Stunde(n).",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "Sprachwechsel bestätigen",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "Die Hauptsprache zu ändern verhindert weitere Änderungen für 30 Tage. Fortfahren?",

    // Bottom navigation
    UiTextKey.NavHome to "Startseite",
    UiTextKey.NavTranslate to "Übersetzen",
    UiTextKey.NavLearn to "Lernen",
    UiTextKey.NavFriends to "Freunde",
    UiTextKey.NavSettings to "Einstellungen",

    // Permissions
    UiTextKey.CameraPermissionTitle to "Kameraberechtigung erforderlich",
    UiTextKey.CameraPermissionMessage to "Bitte erlauben Sie den Kamerazugriff für Texterkennung.",
    UiTextKey.CameraPermissionGrant to "Erlauben",
    UiTextKey.MicPermissionMessage to "Mikrofonzugriff wird für die Spracherkennung benötigt.",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "Die {count} ausgewählten Elemente löschen? Nicht rückgängig zu machen.",
    UiTextKey.WordBankDeleteConfirm to "„{word}“ löschen?",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "Alle annehmen",
    UiTextKey.FriendsRejectAllButton to "Alle ablehnen",
    UiTextKey.ChatBlockedCannotSend to "Nachricht kann nicht gesendet werden",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "{name} freischalten?",
    UiTextKey.ShopUnlockCost to "Kosten: {cost} Münzen",
    UiTextKey.ShopYourCoins to "Meine Münzen: {coins}",
    UiTextKey.ShopUnlockButton to "Freischalten",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "Hauptsprache",
    UiTextKey.HelpPrimaryLanguageBody to "• Die Hauptsprache wird für Lernerklärungen verwendet\n" +
            "• Nur alle 30 Tage änderbar für Konsistenz\n" +
            "• In den Einstellungen änderbar\n" +
            "• Globale Einstellung für alle Seiten",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 Tipp: Für bessere Erkennung stellen Sie „Quellsprache“ auf die Sprache des zu scannenden Textes.",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "Namensänderung nicht möglich",
    UiTextKey.SettingsUsernameCooldownMessage to "Der Benutzername kann nur alle 30 Tage geändert werden. Bitte warten Sie noch {days} Tag(e).",
    UiTextKey.SettingsUsernameCooldownMessageHours to "Der Benutzername kann nur alle 30 Tage geändert werden. Bitte warten Sie noch {hours} Stunde(n).",
    UiTextKey.SettingsUsernameConfirmTitle to "Namensänderung bestätigen",
    UiTextKey.SettingsUsernameConfirmMessage to "Die Änderung des Benutzernamens verhindert weitere Änderungen für 30 Tage. Fortfahren?",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "Passwort wird von Google verwaltet",
    UiTextKey.SpeechListeningLabel to "Hört zu… jetzt sprechen",
    UiTextKey.QuizLeaveTitle to "Quiz verlassen?",
    UiTextKey.QuizLeaveMessage to "Deine Antworten gehen verloren.",
    UiTextKey.QuizLeaveConfirm to "Verlassen",
    UiTextKey.QuizLeaveStay to "Bleiben",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "Zu Favoriten hinzufügen",
    UiTextKey.A11yRemoveFavorite to "Aus Favoriten entfernen",
    UiTextKey.A11yViewFriendProfile to "Profil des Freundes ansehen",
    UiTextKey.A11yRefreshAutoDetect to "Automatische Erkennung neu starten",
    UiTextKey.A11yInstructions to "Anleitung",
    UiTextKey.A11yClearText to "Text löschen",
    UiTextKey.A11yAddCustomWords to "Eigene Wörter hinzufügen",
    UiTextKey.A11ySpeakOriginal to "Original vorlesen",
    UiTextKey.A11ySpeakTranslation to "Übersetzung vorlesen",
    UiTextKey.A11ySpeakExample to "Beispiel vorlesen",
    UiTextKey.A11yCoinRules to "Münzregeln",
    UiTextKey.StatusWaiting to "Warten…",
    UiTextKey.ErrorNotLoggedIn to "Nicht angemeldet",
    UiTextKey.HistoryErrorDeleteFailed to "Löschen fehlgeschlagen. Bitte erneut versuchen.",
    UiTextKey.HistoryErrorRenameFailed to "Umbenennen fehlgeschlagen. Bitte erneut versuchen.",
    UiTextKey.HistoryErrorDeleteSessionFailed to "Sitzung konnte nicht gelöscht werden. Bitte erneut versuchen.",
    UiTextKey.HistoryErrorLoadMoreFailed to "Weitere Einträge konnten nicht geladen werden.",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "Konnte nicht aus den Favoriten entfernt werden.",
    UiTextKey.HistoryErrorAddFavoriteFailed to "Konnte nicht zu den Favoriten hinzugefügt werden.",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "Sitzung konnte nicht in den Favoriten gespeichert werden.",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "Sitzung konnte nicht aus den Favoriten entfernt werden.",
    UiTextKey.TtsSpeaking to "Wird vorgelesen…",
    UiTextKey.TtsSpeakingTranslation to "Übersetzung wird vorgelesen…",
    UiTextKey.TtsSpoken to "✓ Vorgelesen",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "Erkennungsfehler: {detail}",
    UiTextKey.SpeechStatusAutoDetecting to "Sprache wird automatisch erkannt…",
    UiTextKey.SpeechStatusDetected to "Erkannt: {language}",
    UiTextKey.SpeechStatusDetectedConfidence to "Erkannt: {language} ({confidence} % Sicherheit)",
    UiTextKey.SpeechStatusEnterText to "Bitte Text eingeben oder sprechen, um zu übersetzen.",
    UiTextKey.SpeechStatusLoginRequired to "Für die Übersetzung ist eine Anmeldung erforderlich.",
    UiTextKey.SpeechStatusDetectFailed to "Ausgangssprache nicht erkannt. Bitte manuell auswählen.",
    UiTextKey.SpeechStatusTranslationError to "Übersetzungsfehler: {detail}",
    UiTextKey.SpeechStatusScanningImage to "Bild wird nach Text durchsucht…",
    UiTextKey.SpeechStatusTextExtracted to "Text erfolgreich erkannt",
    UiTextKey.SpeechStatusOcrError to "Fehler beim Bildscan: {detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "Bitte zuerst Text eingeben oder sprechen.",
    UiTextKey.SpeechStatusDetectFailedForSpeech to
        "Ausgangssprache für die Sprachausgabe nicht erkannt. Bitte eine Ausgangssprache wählen.",
    UiTextKey.SpeechStatusRefreshed to "Aktualisiert. Die automatische Erkennung läuft beim nächsten Übersetzen oder Vorlesen erneut.",
    UiTextKey.ContinuousStatusLoginRequired to "Bitte anmelden, um die fortlaufende Übersetzung zu nutzen.",
    UiTextKey.ContinuousStatusPreparingMic to "Mikrofon wird vorbereitet…",
    UiTextKey.ContinuousStatusTranslationError to "Fehler bei fortlaufender Übersetzung: {detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} Der fortlaufende Modus wurde gestoppt, um wiederholte Fehler zu vermeiden.",
    UiTextKey.ContinuousStatusRecognitionError to "Fehler bei fortlaufender Erkennung: {detail}",
    UiTextKey.ContinuousStatusStartError to "Fortlaufender Modus konnte nicht gestartet werden: {detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "Etwas ist schiefgelaufen. Bitte versuchen Sie es erneut.",
    UiTextKey.ErrNoInternet to "Keine Internetverbindung. Bitte prüfen Sie Ihr Netzwerk und versuchen Sie es erneut.",
    UiTextKey.ErrPermissionDenied to "Sie haben keine Berechtigung für diese Aktion.",
    UiTextKey.ErrSessionExpired to "Ihre Sitzung ist abgelaufen. Bitte melden Sie sich erneut an.",
    UiTextKey.ErrItemNotFound to "Das angeforderte Element wurde nicht gefunden. Es wurde möglicherweise gelöscht.",
    UiTextKey.ErrAccessDenied to "Zugriff verweigert.",
    UiTextKey.ErrAlreadyFriends to "Sie sind bereits mit diesem Benutzer befreundet.",
    UiTextKey.ErrUserMaybeBlocked to "Aktion nicht möglich. Der Benutzer ist möglicherweise blockiert.",
    UiTextKey.ErrRequestGone to "Diese Freundschaftsanfrage existiert nicht mehr.",
    UiTextKey.ErrRequestHandled to "Diese Anfrage wurde bereits von jemand anderem bearbeitet.",
    UiTextKey.ErrNotAuthorized to "Sie sind nicht berechtigt, diese Aktion auszuführen.",
    UiTextKey.ErrTooManyRequests to "Zu viele Anfragen. Bitte warten Sie kurz und versuchen Sie es erneut.",
    UiTextKey.ErrInvalidInput to "Ungültige Eingabe. Bitte prüfen und erneut versuchen.",
    UiTextKey.ErrCannotCompleteNow to "Der Vorgang kann gerade nicht abgeschlossen werden.",
    UiTextKey.ErrTimedOut to "Zeitüberschreitung. Bitte versuchen Sie es erneut.",
    UiTextKey.FriendsMsgRemoved to "Freund entfernt.",
    UiTextKey.FriendsMsgRemoveFailed to
        "Freund konnte nicht entfernt werden. Bitte prüfen Sie Ihre Verbindung und versuchen Sie es erneut.",
    UiTextKey.FriendsMsgRemovedMany to "Freund(e) entfernt.",
    UiTextKey.FriendsMsgNeedUsername to
        "Bitte legen Sie in Ihrem Profil einen Benutzernamen fest, bevor Sie Freundschaftsanfragen verwalten.",
    UiTextKey.FriendsMsgMaxPending to
        "Sie haben das Maximum von {limit} offenen Freundschaftsanfragen erreicht. Warten Sie, bis einige " +
            "angenommen werden, oder ziehen Sie welche zurück.",
    UiTextKey.FriendsMsgRateLimit to
        "Limit überschritten. Sie können bis zu {limit} Freundschaftsanfragen pro Stunde senden. Versuchen Sie es" +
            " in etwa {minutes} Minute(n) erneut.",
    UiTextKey.FriendsMsgNoteTooLong to "Die Notiz darf höchstens {max} Zeichen lang sein",
    UiTextKey.FriendsMsgRequestSent to "Freundschaftsanfrage gesendet! Die Person wird benachrichtigt.",
    UiTextKey.FriendsMsgAlreadyFriends to "Sie sind bereits mit diesem Benutzer befreundet.",
    UiTextKey.FriendsMsgRequestPending to
        "Sie haben bereits eine offene Anfrage an diesen Benutzer. Bitte warten Sie auf die Antwort.",
    UiTextKey.FriendsMsgProfileMissing to "Profil nicht gefunden. Der Benutzer hat sein Konto möglicherweise gelöscht.",
    UiTextKey.FriendsMsgYouBlocked to "Sie haben diesen Benutzer blockiert. Heben Sie die Blockierung zuerst auf.",
    UiTextKey.FriendsMsgUnableToSend to "Freundschaftsanfrage kann nicht gesendet werden.",
    UiTextKey.FriendsMsgSendFailed to "Freundschaftsanfrage konnte nicht gesendet werden. Bitte erneut versuchen.",
    UiTextKey.FriendsMsgAccepted to "Freundschaftsanfrage angenommen! Sie sind jetzt befreundet.",
    UiTextKey.FriendsMsgAcceptGone to "Diese Anfrage existiert nicht mehr — sie wurde möglicherweise zurückgezogen.",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "Sie sind nicht berechtigt, diese Anfrage anzunehmen.",
    UiTextKey.FriendsMsgAcceptFailed to "Anfrage konnte nicht angenommen werden. Bitte erneut versuchen.",
    UiTextKey.FriendsMsgDeclined to "Anfrage abgelehnt.",
    UiTextKey.FriendsMsgDeclineGone to "Diese Anfrage existiert nicht mehr.",
    UiTextKey.FriendsMsgDeclineFailed to "Anfrage konnte nicht abgelehnt werden. Bitte erneut versuchen.",
    UiTextKey.FriendsMsgCancelled to "Freundschaftsanfrage zurückgezogen.",
    UiTextKey.FriendsMsgCancelGone to
        "Diese Anfrage existiert nicht mehr — sie wurde möglicherweise bereits angenommen oder abgelehnt.",
    UiTextKey.FriendsMsgCancelFailed to "Anfrage konnte nicht zurückgezogen werden. Bitte erneut versuchen.",
    UiTextKey.FriendsMsgBatchAcceptAll to "Alle {count} Freundschaftsanfragen angenommen!",
    UiTextKey.FriendsMsgBatchAcceptFailed to "Anfragen konnten nicht angenommen werden. Bitte erneut versuchen.",
    UiTextKey.FriendsMsgBatchAcceptMixed to
        "{success} angenommen, {failed} fehlgeschlagen. Bitte die fehlgeschlagenen erneut versuchen.",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to "Sammelannahme nach {processed}/{total} Anfrage(n) abgebrochen.",
    UiTextKey.FriendsMsgBatchAcceptStopped to "Sammelannahme abgebrochen.",
    UiTextKey.FriendsMsgBatchDeclined to "{count} Anfrage(n) abgelehnt.",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "Sammelablehnung nach {processed}/{total} Anfrage(n) abgebrochen.",
    UiTextKey.FriendsMsgBatchDeclineStopped to "Sammelablehnung abgebrochen.",
    UiTextKey.FriendsMsgBlockedRemoved to "Benutzer blockiert und aus den Freunden entfernt.",
    UiTextKey.FriendsMsgBlockFailed to "Benutzer konnte nicht blockiert werden. Bitte erneut versuchen.",
    UiTextKey.FriendsMsgBlocked to "Benutzer blockiert.",
    UiTextKey.FriendsMsgUnblocked to "Blockierung aufgehoben.",
    UiTextKey.FriendsMsgUnblockFailed to "Blockierung konnte nicht aufgehoben werden. Bitte erneut versuchen.",
    UiTextKey.ChatMsgLoadFailed to "Nachrichten konnten nicht geladen werden. Bitte erneut versuchen.",
    UiTextKey.ChatMsgTooLong to "Die Nachricht darf höchstens {max} Zeichen lang sein",
    UiTextKey.ChatMsgTooFast to "Sie senden Nachrichten zu schnell. Bitte warten Sie kurz.",
    UiTextKey.ChatMsgSendFailed to "Nachricht konnte nicht gesendet werden",
    UiTextKey.ChatMsgTranslateFailed to "Übersetzung fehlgeschlagen. Bitte erneut versuchen.",
    UiTextKey.MyProfileMsgLoadFailed to "Profil konnte nicht geladen werden. Bitte erneut versuchen.",
    UiTextKey.MyProfileMsgNeedUsername to "Legen Sie einen Benutzernamen fest, bevor Sie Ihr Profil öffentlich machen.",
    UiTextKey.MyProfileMsgPublic to "Profil auf Öffentlich gesetzt",
    UiTextKey.MyProfileMsgPrivate to "Profil auf Privat gesetzt",
    UiTextKey.MyProfileMsgVisibilityFailed to "Sichtbarkeit konnte nicht aktualisiert werden. Bitte erneut versuchen.",
    UiTextKey.SharedMsgAdded to "Zu Ihrer Sammlung hinzugefügt",
    UiTextKey.SharedMsgDeleted to "Element gelöscht",
    UiTextKey.SharedMsgDismissed to "Element ausgeblendet",
    UiTextKey.SharedMsgAcceptFailed to "Element konnte nicht angenommen werden",
    UiTextKey.SharedMsgDeleteFailed to "Element konnte nicht gelöscht werden",
    UiTextKey.SharedMsgDismissFailed to "Element konnte nicht ausgeblendet werden",
    UiTextKey.SharedMsgNoItemId to "Keine Element-ID",
    UiTextKey.SharedMsgLoadFailed to "Geteiltes Material konnte nicht geladen werden. Bitte erneut versuchen.",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "Die Nachricht darf nicht leer sein",
    UiTextKey.FeedbackMsgTooShort to "Das Feedback muss mindestens {min} Zeichen lang sein",
    UiTextKey.FeedbackMsgTooLong to "Das Feedback darf höchstens {max} Zeichen lang sein",
    UiTextKey.FeedbackMsgRateLimited to
        "Du hast in letzter Zeit zu viel Feedback gesendet. Bitte versuche es später erneut.",
    UiTextKey.FeedbackMsgSubmitFailed to "Feedback konnte nicht gesendet werden. Bitte prüfe deine Internetverbindung.",
    UiTextKey.ShopMsgLoadFailed to "Shop-Daten konnten nicht geladen werden",
    UiTextKey.ShopMsgPurchaseFailed to "Kauf fehlgeschlagen",
    UiTextKey.ShopMsgHistoryExpanded to "Verlaufslimit auf {limit} Einträge erweitert!",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "Palette bereits freigeschaltet",
    UiTextKey.ShopMsgUnlockFailed to "Palette konnte nicht freigeschaltet werden",
    UiTextKey.ShopMsgPaletteUnlocked to "Palette freigeschaltet!",
    UiTextKey.ShopMsgPaletteSelectFailed to "Farbpalette konnte nicht geändert werden. Bitte versuche es erneut.",
    UiTextKey.ProfileMsgLoadFailed to "Profil konnte nicht geladen werden",
    UiTextKey.ProfileMsgUsernameTooShort to "Der Benutzername muss mindestens {min} Zeichen lang sein",
    UiTextKey.ProfileMsgUsernameTooLong to "Der Benutzername darf höchstens {max} Zeichen lang sein",
    UiTextKey.ProfileMsgUsernameInvalidChars to
        "Der Benutzername darf nur Buchstaben, Zahlen und Unterstriche enthalten",
    UiTextKey.ProfileMsgVerifyFailed to "Kontostatus konnte nicht geprüft werden. Bitte versuche es erneut.",
    UiTextKey.ProfileMsgUsernameTaken to "Benutzername ist bereits vergeben",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to
        "Benutzername aktualisiert. Deine Freundesliste kann einen Moment brauchen, bis sie aktualisiert ist.",
    UiTextKey.ProfileMsgUsernameUpdated to "Benutzername erfolgreich aktualisiert",
    UiTextKey.ProfileMsgUpdateFailed to "Profil konnte nicht aktualisiert werden",
    UiTextKey.ProfileMsgSetUsernameFailed to "Benutzername konnte nicht festgelegt werden",
    UiTextKey.ProfileMsgDeleteFailed to "Konto konnte nicht gelöscht werden",
    UiTextKey.ProfileMsgInvalidPassword to "Falsches Passwort. Bitte versuche es erneut.",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Erneute Google-Anmeldung fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.ProfileMsgGoogleNoToken to "Google-Anmeldung fehlgeschlagen: kein ID-Token.",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Google-Anmeldung fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.ProfileGoogleReauthHint to "Melde dich zur Bestätigung erneut mit deinem Google-Konto an.",
    UiTextKey.ProfileContinueWithGoogle to "Weiter mit Google",
    UiTextKey.SettingsMsgLanguageSaveFailed to
        "Spracheinstellung konnte nicht gespeichert werden. Bitte versuche es erneut.",
    UiTextKey.SettingsMsgFontSaveFailed to "Schriftgröße konnte nicht gespeichert werden. Bitte versuche es erneut.",
    UiTextKey.SettingsMsgThemeSaveFailed to
        "Design-Einstellung konnte nicht gespeichert werden. Bitte versuche es erneut.",
    UiTextKey.SettingsMsgAutoThemeFailed to
        "Automatisches Design konnte nicht deaktiviert werden. Bitte versuche es erneut.",
    UiTextKey.SettingsMsgVoiceSaveFailed to
        "Stimmeinstellung konnte nicht gespeichert werden. Bitte versuche es erneut.",
    UiTextKey.SettingsMsgNotificationSaveFailed to
        "Benachrichtigungseinstellung konnte nicht gespeichert werden. Bitte versuche es erneut.",
    UiTextKey.AuthMsgEmailEmpty to "E-Mail darf nicht leer sein",
    UiTextKey.AuthMsgEmailInvalid to "Ungültiges E-Mail-Format",
    UiTextKey.AuthMsgTooManyLogins to "Zu viele Anmeldeversuche. Bitte versuche es später erneut.",
    UiTextKey.AuthMsgTooManyResets to
        "Zu viele Versuche zum Zurücksetzen des Passworts. Bitte versuche es später erneut.",
    UiTextKey.AuthMsgGoogleEmptyToken to "Google-Anmeldung fehlgeschlagen: leeres ID-Token.",
    UiTextKey.AuthMsgGoogleNoToken to "Google-Anmeldung fehlgeschlagen: kein ID-Token erhalten.",
    UiTextKey.AuthMsgGoogleFailedCode to "Google-Anmeldung fehlgeschlagen (Code {code}).",
    UiTextKey.AuthMsgGoogleNotConfigured to "Google-Anmeldung ist für diesen Build nicht eingerichtet.",
    UiTextKey.ErrUnknown to "Ein unbekannter Fehler ist aufgetreten.",
    UiTextKey.ErrNetworkFailed to "Netzwerkverbindung fehlgeschlagen. Bitte prüfe deine Internetverbindung.",
    UiTextKey.ErrOperationTimedOut to "Zeitüberschreitung bei der Aktion. Bitte versuche es erneut.",
    UiTextKey.ErrCancelled to "Die Aktion wurde abgebrochen.",
    UiTextKey.ErrUnexpected to "Ein unerwarteter Fehler ist aufgetreten. Bitte versuche es erneut.",
    UiTextKey.ErrAuthInvalidEmail to "Die E-Mail-Adresse hat ein ungültiges Format.",
    UiTextKey.ErrAuthWrongPassword to "Falsches Passwort.",
    UiTextKey.ErrAuthUserNotFound to "Kein Konto mit dieser E-Mail gefunden.",
    UiTextKey.ErrAuthUserDisabled to "Dieses Konto wurde deaktiviert.",
    UiTextKey.ErrAuthTooManyRequests to "Zu viele Anfragen. Bitte versuche es später erneut.",
    UiTextKey.ErrAuthEmailInUse to "Diese E-Mail-Adresse wird bereits von einem anderen Konto verwendet.",
    UiTextKey.ErrAuthFailed to "Authentifizierung fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.ErrDbPermission to "Du hast keine Berechtigung, auf diese Daten zuzugreifen.",
    UiTextKey.ErrDbUnavailable to "Dienst derzeit nicht verfügbar. Bitte versuche es später erneut.",
    UiTextKey.ErrDbGeneric to "Datenbankfehler. Bitte versuche es erneut.",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "Lernblätter konnten nicht geladen werden.",
    UiTextKey.LearningMsgSheetLoadFailed to "Das Lernblatt konnte nicht geladen werden.",
    UiTextKey.LearningMsgSheetGenerateCancelled to "Erstellung des Lernblatts abgebrochen.",
    UiTextKey.LearningMsgSheetGenerateFailed to "Das Lernblatt konnte nicht erstellt werden. Bitte versuche es erneut.",
    UiTextKey.LearningMsgQuizParseIncomplete to "Das Quiz hat nur {parsed} von {total} Fragen. Bitte erstelle es neu.",
    UiTextKey.LearningMsgQuizGenerateCancelled to "Quiz-Erstellung abgebrochen.",
    UiTextKey.LearningMsgQuizGenerateFailed to "Das Quiz konnte nicht erstellt werden. Bitte versuche es erneut.",
    UiTextKey.LearningMsgShareNotReady to
        "Der Inhalt des Blatts ist noch nicht bereit. Bitte warte, bis er geladen ist.",
    UiTextKey.QuizMsgNotGenerated to "Noch kein Quiz erstellt.",
    UiTextKey.QuizMsgCorrupted to "Das gespeicherte Quiz ist beschädigt. Bitte erstelle es neu.",
    UiTextKey.QuizMsgLoadFailed to "Quiz konnte nicht geladen werden.",
    UiTextKey.QuizMsgSubmitFailed to "Quiz konnte nicht gesendet werden. Bitte versuche es erneut.",
    UiTextKey.ShareMsgFailed to "Teilen fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.WordBankMsgLoadFailed to "Die Wortbank konnte nicht geladen werden.",
    UiTextKey.WordBankMsgDeleteFailed to "Das Wort konnte nicht gelöscht werden. Bitte versuche es erneut.",
    UiTextKey.WordBankMsgNeedMoreRecords to "Noch {count} weitere Einträge nötig, um die Wortbank zu aktualisieren",
    UiTextKey.WordBankMsgNoHistory to "Kein Übersetzungsverlauf für diese Sprache gefunden",
    UiTextKey.WordBankMsgGenerateFailed to "Die Wortbank konnte nicht erstellt werden. Bitte versuche es erneut.",
    UiTextKey.WordBankMsgShareIncomplete to "Die Wortdaten sind unvollständig. Aktualisiere und versuche es erneut.",
    UiTextKey.CustomWordsMsgOriginalRequired to "Das Originalwort ist erforderlich",
    UiTextKey.CustomWordsMsgOriginalTooLong to "Das Originalwort darf höchstens {max} Zeichen haben",
    UiTextKey.CustomWordsMsgTranslatedRequired to "Die Übersetzung ist erforderlich",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "Die Übersetzung darf höchstens {max} Zeichen haben",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "Die Aussprache darf höchstens {max} Zeichen haben",
    UiTextKey.CustomWordsMsgExampleTooLong to "Das Beispiel darf höchstens {max} Zeichen haben",
    UiTextKey.CustomWordsMsgDuplicate to "Dieses Wort ist bereits in deiner eigenen Wortbank",
    UiTextKey.CustomWordsMsgAddFailed to "Wort konnte nicht hinzugefügt werden",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "Ungültige Anfrage zur Sprachaktualisierung",
    UiTextKey.CustomWordsMsgTranslateFailed to "Übersetzung fehlgeschlagen: {detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "Die Sprache des Worts konnte nicht aktualisiert werden",
    UiTextKey.CustomWordsMsgLoadFailed to "Eigene Wörter konnten nicht geladen werden",
    UiTextKey.FavoritesMsgLoadFailed to "Favoriten konnten nicht geladen werden",
    UiTextKey.FavoritesMsgLoadMoreFailed to "Weitere Favoriten konnten nicht geladen werden",
    UiTextKey.FavoritesMsgRefreshFailed to "Favoriten konnten nicht aktualisiert werden",
    UiTextKey.FavoritesMsgRemoveFailed to "Favorit konnte nicht entfernt werden",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "Ausgewählte Elemente konnten nicht gelöscht werden",
    UiTextKey.FavoritesLoadMore to "Mehr laden",
    UiTextKey.A11yConfirmDelete to "Löschen bestätigen",
    UiTextKey.A11yDeleteMode to "Löschmodus",
    UiTextKey.A11yExpand to "Ausklappen",
    UiTextKey.A11yCollapse to "Einklappen",
    UiTextKey.EmptyNoHistoryTitle to "Noch kein Verlauf",
    UiTextKey.EmptyNoFavoritesTitle to "Keine Favoriten",
    UiTextKey.EmptyNoLearningTitle to "Keine Lernmaterialien",
    UiTextKey.EmptySharedItemsMessage to "Noch keine Elemente mit dir geteilt",
    UiTextKey.SharedMaterialLoadingContent to "Inhalt wird geladen...",
    UiTextKey.HelpVersionTemplate to "Version: {version}",
    UiTextKey.NavSignInToUse to "Melde dich an, um {feature} zu nutzen.",
    UiTextKey.NavSignInAction to "Anmelden",
    UiTextKey.NavTabLocked to "Gesperrt",
    UiTextKey.HomeRecentTitle to "Letzte Übersetzungen",
    UiTextKey.HomeRecentEmpty to "Deine neuesten Übersetzungen erscheinen hier.",
    UiTextKey.HomeSeeAll to "Alle anzeigen",
    UiTextKey.HomeQuickActionsTitle to "Übersetzen",
    UiTextKey.HomeGuestTitle to "Melde dich an für mehr",
    UiTextKey.TranslateSwapLanguages to "Sprachen tauschen",
    UiTextKey.TranslateShare to "Teilen",
    UiTextKey.TranslateSaveFavorite to "Zu Favoriten hinzufügen",
    UiTextKey.TranslateAddToWords to "Zu meinen Wörtern hinzufügen",
    UiTextKey.TranslateCopied to "Kopiert",
    UiTextKey.TranslateSavedFavorite to "Zu Favoriten hinzugefügt",
    UiTextKey.TranslateAlreadyFavorite to "Bereits in deinen Favoriten",
    UiTextKey.TranslateAddedToWords to "Zu meinen Wörtern hinzugefügt",
    UiTextKey.TranslateFavoritesFull to "Favoriten sind voll. Entferne einen, um einen neuen zu speichern.",
    UiTextKey.TranslateAutoTranslate to "Nach dem Sprechen übersetzen",
    UiTextKey.FavoritesAddNote to "Notiz hinzufügen",
    UiTextKey.FavoritesEditNote to "Notiz bearbeiten",
    UiTextKey.FavoritesNoteLabel to "Notiz",
    UiTextKey.FavoritesNoteSaved to "Notiz gespeichert",
    UiTextKey.FavoritesNoteSaveFailed to "Die Notiz konnte nicht gespeichert werden. Bitte versuche es erneut.",
    UiTextKey.FavoritesFilterAll to "Alle",
    UiTextKey.QuizFeedbackCorrect to "Richtig!",
    UiTextKey.QuizFeedbackWrong to "Nicht ganz",
    UiTextKey.QuizStateCorrectAnswer to "Richtige Antwort",
    UiTextKey.QuizStateWrongAnswer to "Falsche Antwort",
    UiTextKey.QuizUnansweredTitle to "Einige Fragen sind unbeantwortet",
    UiTextKey.QuizUnansweredMessage to "{count} Fragen sind unbeantwortet. Sie zählen als falsch.",
    UiTextKey.QuizSubmitAnyway to "Trotzdem abgeben",
    UiTextKey.QuizGoToUnanswered to "Beantworten",
    UiTextKey.QuizResultExcellent to "Ausgezeichnet!",
    UiTextKey.QuizResultGood to "Gute Leistung!",
    UiTextKey.QuizResultKeepPractising to "Weiter üben!",
    UiTextKey.QuizPracticeWrong to "Falsche Antworten üben",
    UiTextKey.QuizPracticeNoCoins to "Übungsrunde: Es gibt keine Münzen.",
    UiTextKey.LearningSheetStartQuiz to "Quiz starten",
    UiTextKey.LearningCardCountTemplate to "{count} Übersetzungen",
    UiTextKey.LearningCardWaitOther to "Ein anderes Blatt wird erstellt. Bitte warten.",
    UiTextKey.LearningCardReadyFirst to "Bereit für dein erstes Blatt.",
    UiTextKey.LearningCardReadyRegen to "Genug neue Übersetzungen für ein neues Blatt.",
    UiTextKey.LearningCardOpenSheet to "Blatt öffnen",
    UiTextKey.ReviewTitle to "Wiederholen",
    UiTextKey.ReviewShowAnswer to "Antwort zeigen",
    UiTextKey.ReviewGradeAgain to "Nochmal",
    UiTextKey.ReviewGradeHard to "Schwer",
    UiTextKey.ReviewGradeGood to "Gut",
    UiTextKey.ReviewGradeEasy to "Leicht",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} T",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "Neu",
    UiTextKey.ReviewTapToFlip to "Tippe auf die Karte, um die Antwort zu sehen",
    UiTextKey.ReviewListen to "Anhören",
    UiTextKey.ReviewEmptyTitle to "Noch keine Wörter zum Wiederholen",
    UiTextKey.ReviewEmptyMessage to "Erstelle zuerst eine Wortbank oder füge eigene Wörter hinzu.",
    UiTextKey.ReviewOpenWordBank to "Wortbank öffnen",
    UiTextKey.ReviewCaughtUpTitle to "Alles erledigt!",
    UiTextKey.ReviewCaughtUpTomorrow to "Komm morgen für die nächste Wiederholung zurück.",
    UiTextKey.ReviewCaughtUpTemplate to "Deine nächste Wiederholung ist in {days} Tagen.",
    UiTextKey.ReviewFinishedTitle to "Sitzung beendet",
    UiTextKey.ReviewFinishedTemplate to "Wiederholte Karten: {count}",
    UiTextKey.ReviewLoadError to "Deine Wörter konnten nicht geladen werden. Prüfe die Verbindung und versuche es erneut.",
    UiTextKey.ReviewDoneButton to "Fertig",
    UiTextKey.LearningCardReview to "Wörter wiederholen",
    UiTextKey.ReviewAnswerLabel to "Bedeutung",
    UiTextKey.ReviewGradePrompt to "Wie gut hast du es gewusst?",
    UiTextKey.StatsTitle to "Dein Fortschritt",
    UiTextKey.StatsCurrentStreak to "Aktuelle Serie",
    UiTextKey.StatsBestStreak to "Beste Serie",
    UiTextKey.StatsToday to "Heute",
    UiTextKey.StatsDaysUnit to "Tage",
    UiTextKey.StatsDailyGoalTitle to "Tagesziel",
    UiTextKey.StatsDailyGoalHint to "Jede Übersetzung, jede Lernkarte und jede Quizantwort zählt 1.",
    UiTextKey.StatsWeekTitle to "Letzte 7 Tage",
    UiTextKey.StatsWeekSummaryTemplate to "{count} Aktionen in den letzten 7 Tagen",
    UiTextKey.StatsCalendarTitle to "Letzte 12 Wochen",
    UiTextKey.StatsCalendarSummaryTemplate to "An {count} der letzten 84 Tage aktiv",
    UiTextKey.StatsCalendarLess to "Weniger",
    UiTextKey.StatsCalendarMore to "Mehr",
    UiTextKey.StatsQuizTitle to "Quizergebnisse",
    UiTextKey.StatsQuizEmpty to "Schließe ein Quiz ab, um hier deine Ergebnisse zu sehen.",
    UiTextKey.StatsQuizSummaryTemplate to "Letztes Ergebnis {latest} %, Durchschnitt {average} %",
    UiTextKey.StatsLanguagesTitle to "Übersetzungen nach Sprache",
    UiTextKey.StatsLanguagesEmpty to "Noch keine Übersetzungen.",
    UiTextKey.HomeTodayTitle to "Heutiges Ziel",
    UiTextKey.HomeGoalTemplate to "{done} von {goal} erledigt",
    UiTextKey.HomeGoalReached to "Ziel erreicht. Gut gemacht!",
    UiTextKey.HomeStreakTemplate to "Tage in Folge: {days}",
    UiTextKey.HomeSeeProgress to "Fortschritt ansehen",
    UiTextKey.WordBankSearchHint to "Wörter suchen",
    UiTextKey.WordBankClearSearch to "Suche löschen",
    UiTextKey.WordBankFilterAll to "Alle",
    UiTextKey.WordBankLevelBeginner to "Anfänger",
    UiTextKey.WordBankLevelIntermediate to "Mittelstufe",
    UiTextKey.WordBankLevelAdvanced to "Fortgeschritten",
    UiTextKey.WordBankShowingTemplate to "{shown} von {total} Wörtern",
    UiTextKey.WordBankClearFilters to "Filter löschen",
    UiTextKey.ChatDateToday to "Heute",
    UiTextKey.ChatDateYesterday to "Gestern",
    UiTextKey.ChatHideOriginal to "Original ausblenden",
    UiTextKey.ChatJumpToLatest to "Zu den neuesten Nachrichten",
    UiTextKey.ChatEmptyHint to "Tipp: Tippe auf „Übersetzen“, um die Nachrichten deines Freundes in deiner Sprache zu lesen.",
    UiTextKey.ShareNewLabel to "Neu",
    UiTextKey.ShareAddToMyWords to "Zu meinen Wörtern",
    UiTextKey.FriendsSearchHint to "Personen per Benutzername finden",
    UiTextKey.FriendsMoreOptions to "Weitere Optionen für {username}",
    UiTextKey.FriendsRemoveSelectedTemplate to "Entfernen ({count})",
    UiTextKey.ShareSendToFriend to "An Freund senden",
    UiTextKey.ShareSentTemplate to "An {username} gesendet",
    UiTextKey.SettingsAccountTitle to "Konto",
    UiTextKey.SettingsAppearanceTitle to "Darstellung",
    UiTextKey.SettingsLearningTitle to "Lernen",
    UiTextKey.SettingsAppearanceGuestDesc to "Nur auf diesem Gerät gespeichert. Melde dich an, um sie in deinem Konto zu behalten.",
    UiTextKey.A11yShowPassword to "Passwort anzeigen",
    UiTextKey.A11yHidePassword to "Passwort verbergen",
    UiTextKey.A11yLoading to "Wird geladen",
    UiTextKey.PermissionOpenSettings to "Einstellungen öffnen",
    UiTextKey.PermissionBlockedMessage to "Diese Berechtigung ist ausgeschaltet. Öffne die " +
            "Einstellungen, gehe zu Berechtigungen und erlaube sie.",
    UiTextKey.MicPermissionTitle to "Mikrofon verwenden",
    UiTextKey.NotifPermissionTitle to "Benachrichtigungen einschalten?",
    UiTextKey.NotifPermissionMessage to "Erhalte einen Hinweis, wenn dir ein Freund eine Nachricht, eine Freundschaftsanfrage oder einen " +
            "geteilten Eintrag schickt. Du kannst das jederzeit in den Einstellungen deines Telefons ausschalten.",
    UiTextKey.ActionNotNow to "Nicht jetzt",
    UiTextKey.OnboardingLanguageTitle to "Wähle deine Sprache",
    UiTextKey.OnboardingLanguageDesc to "Die App zeigt ihre Texte in dieser Sprache. Du kannst sie später in den Einstellungen ändern.",
    UiTextKey.OnboardingPageIndicator to "Seite {current} von {total}",
    UiTextKey.ShopCoinsHowTitle to "So verdienst du Münzen",
    UiTextKey.ShopCoinsSpendLine to "• Gib Münzen hier für mehr Verlaufseinträge und neue Farbthemen aus",
    UiTextKey.ErrSpeechTimedOut to "Zeitüberschreitung bei der Erkennung. Bitte versuche es erneut.",
    UiTextKey.ErrSpeechNoMatch to "Keine Sprache erkannt. Bitte sprich deutlich und versuche es erneut.",
    UiTextKey.ErrSpeechBadRequest to "Ungültige Anfrage. Bitte prüfe deine Einstellungen.",
    UiTextKey.ErrSpeechFailed to "Spracherkennung fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.ErrTranslationTimedOut to "Zeitüberschreitung bei der Übersetzung. Bitte versuche es erneut.",
    UiTextKey.ErrServiceBusy to "Dienst vorübergehend nicht verfügbar. Bitte versuche es später erneut.",
    UiTextKey.ErrTranslationUnavailable to "Übersetzungsdienst nicht verfügbar. Bitte starte die App neu und versuche es erneut.",
    UiTextKey.ErrTranslationInvalidInput to "Ungültige Eingabe. Bitte prüfe deinen Text und versuche es erneut.",
    UiTextKey.ErrTranslationFailed to "Übersetzung fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.ErrLanguageNotSupported to "Die ausgewählte Sprache wird nicht unterstützt.",
    UiTextKey.ErrOcrNoText to "Kein Text im Bild erkannt. Bitte versuche es mit einem schärferen Bild.",
    UiTextKey.ErrOcrLoadFailed to "Bild konnte nicht geladen werden. Bitte versuche es erneut.",
    UiTextKey.ErrOcrFailed to "Bilderkennung fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.ErrTtsFailed to "Sprachausgabe fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.ErrTtsNoText to "Kein Text zum Vorlesen.",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "Offline-Sprachen",
    UiTextKey.OfflineLanguagesRowDesc to "Eingegebenen Text ohne Internet übersetzen",
    UiTextKey.OfflineLanguagesIntro to "Lade eine Sprache herunter, um eingegebenen Text ohne Internet zu übersetzen. " +
        "Spracheingabe und Vorlesen brauchen weiterhin Internet.",
    UiTextKey.OfflineLangChinese to "Chinesisch (Kantonesisch, traditionell, vereinfacht)",
    UiTextKey.OfflineLangEnglishNote to "Für alle Offline-Sprachen nötig",
    UiTextKey.OfflinePackSize to "Etwa {size} MB",
    UiTextKey.OfflinePackDownload to "Herunterladen",
    UiTextKey.OfflinePackDownloading to "Wird heruntergeladen…",
    UiTextKey.OfflinePackWaitingWifi to "Warte auf WLAN",
    UiTextKey.OfflinePackDownloaded to "Heruntergeladen",
    UiTextKey.OfflinePackFailed to "Download fehlgeschlagen",
    UiTextKey.OfflinePackDeleteTitle to "{language} löschen?",
    UiTextKey.OfflinePackDeleteMessage to "Du kannst sie später erneut herunterladen.",
    UiTextKey.OfflinePackDeleteFailed to "Die Sprache konnte nicht gelöscht werden. Bitte versuche es erneut.",
    UiTextKey.OfflineWifiOnly to "Nur über WLAN herunterladen",
    UiTextKey.OfflineCantoneseNote to "Ohne Internet ergibt Kantonesisch geschriebenes Standardchinesisch in Hongkonger " +
        "Schriftzeichen, kein geschriebenes Kantonesisch.",
    UiTextKey.OfflineByGoogle to "Offline-Übersetzung von Google",
    UiTextKey.OfflineNeedsInternet to "Braucht Internet",
    UiTextKey.OfflinePackMissing to "Um dieses Sprachpaar ohne Internet zu übersetzen, lade seine Sprachen unter " +
        "Offline-Sprachen herunter.",
    UiTextKey.OfflineNeedSourceLanguage to "Ohne Internet wähle bitte die Ausgangssprache.",
    UiTextKey.OfflineLanguageNotAvailable to "Ohne Internet können nur Englisch, Chinesisch und Japanisch übersetzt werden.",
    UiTextKey.OfflineTranslationFailed to "Offline-Übersetzung fehlgeschlagen. Bitte versuche es erneut.",
    UiTextKey.HelpOfflineBody to "Eingegebener Text kann ohne Internet übersetzt werden, sobald du seine Sprachen unter " +
        "Einstellungen > Offline-Sprachen heruntergeladen hast. Offline-Ergebnisse sind ungenauer, " +
        "und Kantonesisch ergibt geschriebenes Standardchinesisch. Spracheingabe und Vorlesen " +
        "brauchen weiterhin Internet. Offline-Übersetzung von Google.",
    UiTextKey.OfflineWifiOnlyActiveNote to "Bereits gestartete Downloads behalten ihre Einstellung; Änderungen gelten für neue Downloads.",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "Fotoübersetzung",
    UiTextKey.PhotoReading to "Text wird gelesen…",
    UiTextKey.PhotoTranslating to "Wird übersetzt…",
    UiTextKey.PhotoShowTranslated to "Übersetzt",
    UiTextKey.PhotoShowOriginal to "Original",
    UiTextKey.PhotoTextList to "Textliste",
    UiTextKey.PhotoShowPhoto to "Foto zeigen",
    UiTextKey.PhotoTapHint to "Tippe auf einen Block, um ihn zu kopieren, anzuhören oder zu speichern.",
    UiTextKey.PhotoTranslationLabel to "Übersetzung",
    UiTextKey.PhotoUseAllText to "Gesamten Text in Übersetzen verwenden",
    UiTextKey.PhotoUseInTranslate to "In Übersetzen verwenden",
    UiTextKey.PhotoSaveToHistory to "Im Verlauf speichern",
    UiTextKey.PhotoSavedToHistory to "Im Verlauf gespeichert",
    UiTextKey.PhotoSaveFailed to "Speichern nicht möglich. Bitte versuche es erneut.",
    UiTextKey.PhotoSaveNeedsLanguage to "Wähle die Ausgangssprache, um dies zu speichern.",
    UiTextKey.PhotoTranslateFailed to "Dieses Foto konnte nicht übersetzt werden. Bitte versuche es erneut.",
    UiTextKey.HelpPhotoBody to
        "Nimm auf „Übersetzen“ ein Foto auf oder wähle eines aus, um " +
        "die Übersetzung direkt auf dem Foto zu sehen. Wechsle " +
        "zwischen Übersetzt und Original, zoome mit zwei Fingern und " +
        "tippe auf einen Block, um ihn zu kopieren, anzuhören, zu " +
        "speichern oder zu verwenden. Die Textliste zeigt jeden " +
        "Block als Text. Text auf gebogenen oder unruhigen " +
        "Hintergründen wird eventuell nicht sauber verdeckt.",
)
