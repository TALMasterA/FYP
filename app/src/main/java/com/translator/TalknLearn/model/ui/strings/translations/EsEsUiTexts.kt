package com.translator.TalknLearn.model.ui

/**
 * Spanish (es-ES) UI text map — Interfaz en español.
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val EsEsUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "Usar micrófono",
    UiTextKey.CopyButton to "Copiar",
    UiTextKey.SpeakScriptButton to "Leer texto original",
    UiTextKey.TranslateButton to "Traducir",
    UiTextKey.CopyTranslationButton to "Copiar traducción",
    UiTextKey.SpeakTranslationButton to "Leer traducción",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "Idioma de la app",
    UiTextKey.DetectLanguageLabel to "Detectar idioma",
    UiTextKey.TranslateToLabel to "Traducir a",

    // Language names
    UiTextKey.LangEnUs to "Inglés",
    UiTextKey.LangZhHk to "Cantonés",
    UiTextKey.LangJaJp to "Japonés",
    UiTextKey.LangZhCn to "Chino (simplificado)",
    UiTextKey.LangFrFr to "Francés",
    UiTextKey.LangDeDe to "Alemán",
    UiTextKey.LangKoKr to "Coreano",
    UiTextKey.LangEsEs to "Español",
    UiTextKey.LangIdId to "Indonesio",
    UiTextKey.LangViVn to "Vietnamita",
    UiTextKey.LangThTh to "Tailandés",
    UiTextKey.LangFilPh to "Filipino",
    UiTextKey.LangMsMy to "Malayo",
    UiTextKey.LangPtBr to "Portugués",
    UiTextKey.LangItIt to "Italiano",
    UiTextKey.LangRuRu to "Ruso",

    // Navigation
    UiTextKey.NavHistory to "Historial",
    UiTextKey.NavLogin to "Iniciar sesión",
    UiTextKey.NavLogout to "Cerrar sesión",
    UiTextKey.NavBack to "Atrás",
    UiTextKey.ActionCancel to "Cancelar",
    UiTextKey.ActionDelete to "Eliminar",
    UiTextKey.ActionOpen to "Abrir",
    UiTextKey.ActionName to "Nombrar",
    UiTextKey.ActionSave to "Guardar",
    UiTextKey.ActionConfirm to "Confirmar",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "Escriba aquí o use el micrófono...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "Página anterior",
    UiTextKey.PaginationNextLabel to "Página siguiente",
    UiTextKey.PaginationPageLabelTemplate to "Página {page} de {total}",

    // Toast
    UiTextKey.DisableText to "Inicie sesión para traducir y guardar el historial.",

    // Error
    UiTextKey.ErrorRetryButton to "Reintentar",

    // Shop
    UiTextKey.ShopTitle to "Tienda",
    UiTextKey.ShopCoinBalance to "Mis monedas",
    UiTextKey.ShopHistoryExpansionTitle to "Expansión de historial",
    UiTextKey.ShopHistoryExpansionDesc to "Amplíe su límite de historial para ver más traducciones.",
    UiTextKey.ShopCurrentLimit to "Límite actual: {limit} entradas",
    UiTextKey.ShopMaxLimit to "Límite máximo:",
    UiTextKey.ShopBuyHistoryExpansion to "Comprar (+{increment} entradas, {cost} monedas)",
    UiTextKey.ShopInsufficientCoins to "Monedas insuficientes",
    UiTextKey.ShopMaxLimitReached to "Límite máximo alcanzado",
    UiTextKey.ShopHistoryExpandedTitle to "¡Expandido con éxito!",
    UiTextKey.ShopHistoryExpandedMessage to "¡Su límite de historial es ahora {limit} entradas! ¡Puede ver más traducciones!",
    UiTextKey.ShopColorPaletteTitle to "Temas de color",
    UiTextKey.ShopColorPaletteDesc to "Elija su tema de color, 10 monedas cada uno",
    UiTextKey.ShopEntry to "Tienda",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "Configuración de voz",
    UiTextKey.VoiceSettingsDesc to "Elija la voz de lectura para cada idioma.",

    // Instructions
    UiTextKey.SpeechInstructions to "Toque el micrófono para reconocimiento de voz, luego traducir. Si la detección automática no se actualiza después de cambiar texto o idioma, toque actualizar arriba a la derecha.",
    UiTextKey.HomeInstructions to "Seleccione una función para comenzar.",
    UiTextKey.ContinuousInstructions to "Seleccione dos idiomas e inicie el modo conversación.",

    // Home
    UiTextKey.HomeTitle to "Traducción instantánea",
    UiTextKey.HelpTitle to "Ayuda",
    UiTextKey.SpeechTitle to "Traducción rápida",
    UiTextKey.HomeStartButton to "Iniciar traducción",

    // Help
    UiTextKey.HelpCurrentTitle to "Funciones actuales",
    UiTextKey.HelpCautionTitle to "Precauciones",
    UiTextKey.HelpCurrentFeatures to "Funciones actuales:\n" +
            "  • Traducción rápida: reconocimiento de voz y traducción\n" +
            "  • Conversación en vivo: traducción de voz bidireccional\n" +
            "  • Historial: ver traducciones anteriores\n" +
            "  • Material de aprendizaje: generar vocabulario y cuestionarios\n\n" +
            "Traducción:\n" +
            "  • Reconocimiento de voz Azure AI\n" +
            "  • Servicio de traducción Azure\n",
    UiTextKey.HelpCaution to "Precauciones:\n" +
            "  • El reconocimiento de voz requiere conexión a internet\n" +
            "  • La caché de traducción local está disponible sin conexión\n" +
            "  • Verifique traducciones importantes con un profesional\n\n" +
            "Cuenta y datos:\n" +
            "  • Historial, aprendizaje y monedas requieren inicio de sesión\n" +
            "  • Los datos se almacenan de forma segura en Firebase Firestore\n\n" +
            "Solución de problemas:\n" +
            "  • Si nada funciona, reinicie la aplicación\n",
    UiTextKey.HelpNotesTitle to "Consejos",
    UiTextKey.HelpNotes to "💡 Consejos de uso:\n\n" +
            "Para mejores traducciones:\n" +
            "  • Hable claramente y a velocidad moderada\n" +
            "  • Reduzca el ruido ambiental para mejor reconocimiento\n" +
            "  • La traducción rápida es ideal para frases cortas\n\n" +
            "Idioma de la app:\n" +
            "  • Idioma predeterminado: inglés, más idiomas por IA\n" +
            "  • La versión cantonesa está traducida manualmente\n" +
            "Actualizaciones y comentarios:\n" +
            "  • Versión de la app en Configuración → Acerca de\n" +
            "  • Enviar comentarios en Configuración → Comentarios\n",

    // Feedback
    UiTextKey.FeedbackTitle to "Comentarios",
    UiTextKey.FeedbackDesc to "¡Gracias por sus comentarios! Comparta sugerencias, errores o valoraciones.",
    UiTextKey.FeedbackMessagePlaceholder to "Escriba sus comentarios...",
    UiTextKey.FeedbackSubmitButton to "Enviar",
    UiTextKey.FeedbackSubmitting to "Enviando...",
    UiTextKey.FeedbackSuccessTitle to "¡Gracias!",
    UiTextKey.FeedbackSuccessMessage to "Sus comentarios fueron enviados exitosamente. ¡Gracias!",
    UiTextKey.FeedbackErrorTitle to "Error al enviar",
    UiTextKey.FeedbackErrorMessage to "Error al enviar. Verifique su conexión e inténtelo de nuevo.",
    UiTextKey.FeedbackMessageRequired to "Por favor escriba sus comentarios.",

    // Continuous mode
    UiTextKey.ContinuousTitle to "Conversación en vivo",
    UiTextKey.ContinuousStartButton to "Iniciar conversación",
    UiTextKey.ContinuousStopButton to "Detener grabación",
    UiTextKey.ContinuousStartScreenButton to "Conversación en vivo",
    UiTextKey.ContinuousPersonALabel to "A habla",
    UiTextKey.ContinuousPersonBLabel to "B habla",
    UiTextKey.ContinuousCurrentStringLabel to "Texto actual:",
    UiTextKey.ContinuousSpeakerAName to "Persona A",
    UiTextKey.ContinuousSpeakerBName to "Persona B",
    UiTextKey.ContinuousTranslationSuffix to " · Traducción",
    UiTextKey.ContinuousPreparingMicText to "Preparando micrófono...(no hable)",
    UiTextKey.ContinuousTranslatingText to "Traduciendo...",

    // History
    UiTextKey.HistoryTitle to "Historial",
    UiTextKey.HistoryTabDiscrete to "Traducción rápida",
    UiTextKey.HistoryTabContinuous to "Conversación en vivo",
    UiTextKey.HistoryNoContinuousSessions to "No hay sesiones de conversación.",
    UiTextKey.HistoryNoDiscreteRecords to "No hay registros de traducción.",
    UiTextKey.DialogDeleteRecordTitle to "¿Eliminar registro?",
    UiTextKey.DialogDeleteRecordMessage to "Esta acción no se puede deshacer.",
    UiTextKey.DialogDeleteSessionTitle to "¿Eliminar conversación?",
    UiTextKey.DialogDeleteSessionMessage to "Se eliminarán todos los registros de esta conversación. No se puede deshacer.",
    UiTextKey.HistoryDeleteSessionButton to "Eliminar",
    UiTextKey.HistoryNameSessionTitle to "Nombrar",
    UiTextKey.HistorySessionNameLabel to "Nombre de conversación",
    UiTextKey.HistorySessionTitleTemplate to "Conversación {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} entradas",

    // Filter
    UiTextKey.FilterDropdownDefault to "Todos los idiomas",
    UiTextKey.FilterTitle to "Filtrar historial",
    UiTextKey.FilterLangDrop to "Idioma",
    UiTextKey.FilterKeyword to "Palabra clave",
    UiTextKey.FilterApply to "Aplicar",
    UiTextKey.FilterCancel to "Cancelar",
    UiTextKey.FilterClear to "Limpiar",
    UiTextKey.FilterHistoryScreenTitle to "Filtro",

    // Auth
    UiTextKey.AuthLoginTitle to "Iniciar sesión",
    UiTextKey.AuthRegisterTitle to "Registrarse (pausado)",
    UiTextKey.AuthLoginHint to "Use su correo y contraseña registrados.",
    UiTextKey.AuthRegisterRules to "El registro está pausado durante el desarrollo.\nNota: Un correo inexistente impedirá restablecer la contraseña.\n" +
            "Reglas de registro:\n" +
            "• Formato de correo válido (ej. nombre@ejemplo.com)\n" +
            "• Contraseña de al menos 8 caracteres\n" +
            "• La confirmación debe coincidir",
    UiTextKey.AuthEmailLabel to "Correo electrónico",
    UiTextKey.AuthPasswordLabel to "Contraseña",
    UiTextKey.AuthConfirmPasswordLabel to "Confirmar contraseña",
        UiTextKey.AuthLoginButton to "Iniciar sesión",
        UiTextKey.AuthGoogleSignInButton to "Iniciar sesión con Google",
    UiTextKey.AuthRegisterButton to "Registrarse",
    UiTextKey.AuthToggleToRegister to "¿No tiene cuenta? Registrarse (pausado)",
    UiTextKey.AuthToggleToLogin to "¿Ya tiene cuenta? Iniciar sesión",
    UiTextKey.AuthErrorPasswordsMismatch to "Las contraseñas no coinciden.",
    UiTextKey.AuthErrorPasswordTooShort to "La contraseña debe tener al menos 8 caracteres.",
    UiTextKey.AuthRegistrationDisabled to "El registro está pausado durante el desarrollo.",
    UiTextKey.AuthResetEmailSent to "Correo de restablecimiento enviado (si existe). Revise su bandeja.",

    // Password reset
    UiTextKey.ForgotPwText to "¿Olvidó su contraseña?",
    UiTextKey.ResetPwTitle to "Restablecer contraseña",
    UiTextKey.ResetPwText to "Ingrese el correo de su cuenta. Le enviaremos un enlace de restablecimiento.\nAsegúrese de que sea el correo registrado.\n",
    UiTextKey.ResetSendingText to "Enviando...",
    UiTextKey.ResetSendText to "Enviar correo de restablecimiento",

    // Settings
    UiTextKey.SettingsTitle to "Configuración",
    UiTextKey.SettingsPrimaryLanguageTitle to "Idioma principal",
    UiTextKey.SettingsPrimaryLanguageDesc to "Se usa para explicaciones y sugerencias de aprendizaje",
    UiTextKey.SettingsPrimaryLanguageLabel to "Idioma principal",
    UiTextKey.SettingsFontSizeTitle to "Tamaño de fuente",
    UiTextKey.SettingsFontSizeDesc to "Ajuste el tamaño del texto para mejor lectura (sincronizado entre dispositivos)",
    UiTextKey.SettingsScaleTemplate to "Tamaño: {pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} monedas",
    UiTextKey.SettingsColorSelectButton to "Seleccionar",
    UiTextKey.SettingsColorInUse to "En uso",
    UiTextKey.SettingsPreviewHeadline to "Título: Vista previa de texto grande",
    UiTextKey.SettingsPreviewBody to "Cuerpo: Vista previa de texto normal",
    UiTextKey.SettingsPreviewLabel to "Etiqueta: Vista previa de texto pequeño",
    UiTextKey.SettingsAboutTitle to "Acerca de",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "Sesión iniciada, la configuración se guarda y sincroniza automáticamente.",
    UiTextKey.SettingsThemeTitle to "Tema",
    UiTextKey.SettingsThemeSystem to "Sistema",
    UiTextKey.SettingsThemeLight to "Claro",
    UiTextKey.SettingsThemeDark to "Oscuro",
    UiTextKey.SettingsThemeScheduled to "Programado",
    UiTextKey.SettingsResetPW to "Restablecer contraseña",
    UiTextKey.SettingsNotLoggedInWarning to "Inicie sesión para ver la configuración de la cuenta. El idioma de la app puede cambiarse sin iniciar sesión.",
    UiTextKey.SettingsVoiceLanguageLabel to "Idioma",
    UiTextKey.SettingsVoiceSelectLabel to "Voz",
    UiTextKey.SettingsVoiceDefault to "Predeterminada",

    // Learning
    UiTextKey.LearningTitle to "Aprendizaje",
    UiTextKey.LearningHintCount to "(*) Conteo = traducciones con este idioma.",
    UiTextKey.LearningErrorTemplate to "Error: %s",
    UiTextKey.LearningGenerate to "Generar",
    UiTextKey.LearningRegenerate to "Regenerar",
    UiTextKey.LearningGenerating to "Generando...",
    UiTextKey.LearningSheetTitleTemplate to "Hoja de aprendizaje {speclanguage}",
    UiTextKey.LearningSheetPrimaryTemplate to "Idioma principal: {speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "Registros actuales: {nowCount} (al crear: {savedCount})",
    UiTextKey.LearningSheetNoContent to "Sin contenido en la hoja.",
    UiTextKey.LearningSheetRegenerate to "Regenerar",
    UiTextKey.LearningSheetGenerating to "Generando...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 ¿Qué es esto?",
    UiTextKey.LearningSheetWhatIsThisDesc to "Hoja de aprendizaje generada de su historial de traducciones. Contiene vocabulario, definiciones, ejemplos y notas gramaticales. ¡Pruebe su conocimiento con el cuestionario!",
    UiTextKey.LearningRegenBlockedTitle to "No se puede regenerar ahora",
    UiTextKey.LearningRegenBlockedMessage to "Se necesitan al menos 5 registros adicionales para regenerar. Faltan {needed}.",
    UiTextKey.LearningRegenInfoTitle to "Reglas de regeneración",
    UiTextKey.LearningRegenInfoMessage to "Regenerar material de aprendizaje:\n\n• Primera generación: en cualquier momento\n• Regeneración: al menos 5 registros adicionales\n\nEl botón se vuelve azul cuando hay suficientes. Si está gris, ¡siga traduciendo!\n\n💡 Consejo: Si el conteo no se actualiza, reinicie la app.",

    // Quiz
    UiTextKey.QuizTitleTemplate to "Cuestionario: {language}",
    UiTextKey.QuizGenerateButton to "🔄 Generar cuestionario",
    UiTextKey.QuizGenerating to "⏳ Generando...",
    UiTextKey.QuizBlocked to "🚫 Bloqueado",
    UiTextKey.QuizWait to "⏳ Espere...",
    UiTextKey.QuizCanEarnCoins to "🪙 ¡Puede ganar monedas!",
    UiTextKey.QuizCancelButton to "Cancelar",
    UiTextKey.QuizPreviousButton to "Pregunta anterior",
    UiTextKey.QuizNextButton to "Siguiente pregunta",
    UiTextKey.QuizSubmitButton to "Enviar",
    UiTextKey.QuizRetakeButton to "Repetir",
    UiTextKey.QuizBackButton to "Atrás",
    UiTextKey.QuizLoadingText to "Cargando cuestionario...",
    UiTextKey.QuizGeneratingText to "Generando cuestionario...",
    UiTextKey.QuizNoMaterialsTitle to "Material no encontrado",
    UiTextKey.QuizNoMaterialsMessage to "Genere primero el material de aprendizaje, luego acceda al cuestionario.",
    UiTextKey.QuizErrorTitle to "⚠️ Error del cuestionario",
    UiTextKey.QuizErrorSuggestion to "Sugerencia: Use el botón de arriba para generar un cuestionario.",
    UiTextKey.QuizCompletedTitle to "¡Cuestionario completado!",
    UiTextKey.QuizAnswerReviewTitle to "Revisar respuestas",
    UiTextKey.QuizYourAnswerTemplate to "Su respuesta: {Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "Respuesta correcta: {Answer}",
    UiTextKey.QuizQuestionTemplate to "Pregunta {current} / {total}",
    UiTextKey.QuizAnotherGenInProgress to "⏳ Otra generación en progreso. Espere.",
    UiTextKey.QuizCoinRulesTitle to "🪙 Reglas de monedas",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ Cómo ganar:",
    UiTextKey.QuizCoinRulesRequirements to "Requisitos:",
    UiTextKey.QuizCoinRulesCurrentStatus to "Estado actual:",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ ¡Puede ganar monedas en el próximo cuestionario!",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• {count} más para monedas",
    UiTextKey.QuizCoinRule1Coin to "• 1 moneda por respuesta correcta",
    UiTextKey.QuizCoinRuleFirstAttempt to "• Solo el primer intento cuenta",
    UiTextKey.QuizCoinRuleMatchMaterials to "• El cuestionario debe coincidir con la versión del material",
    UiTextKey.QuizCoinRulePlus10 to "• Al menos 10 registros más que el último cuestionario pagado",
    UiTextKey.QuizCoinRuleNoDelete to "• Las monedas no se recuperan al eliminar registros",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• Material: {count} registros",
    UiTextKey.QuizCoinRuleQuizTemplate to "• Cuestionario: {count} registros",
    UiTextKey.QuizCoinRuleGotIt to "¡Entendido!",
    UiTextKey.QuizRegenConfirmTitle to "🔄 ¿Generar nuevo cuestionario?",
    UiTextKey.QuizRegenCanEarnCoins to "✅ ¡Puede ganar monedas con este cuestionario! (solo primer intento)",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ No puede ganar monedas con este cuestionario.",
    UiTextKey.QuizRegenNeedMoreTemplate to "Necesita {count} traducciones más para ser elegible (10 más que el último cuestionario pagado).",
    UiTextKey.QuizRegenReminder to "Consejo: Puede practicar y repetir, pero las monedas solo se otorgan en el primer intento con suficientes registros.",
    UiTextKey.QuizRegenGenerateButton to "Generar",
    UiTextKey.QuizCoinsEarnedTitle to "✨ ¡Monedas ganadas!",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "¡Felicidades! ¡Ganó {Coins} monedas!",
    UiTextKey.QuizCoinsRule1 to "• 1 moneda por respuesta correcta en el primer intento",
    UiTextKey.QuizCoinsRule2 to "• Sin monedas en intentos posteriores",
    UiTextKey.QuizCoinsRule3 to "• Nuevos cuestionarios requieren 10 registros adicionales",
    UiTextKey.QuizCoinsRule4 to "• El cuestionario debe coincidir con la versión del material",
    UiTextKey.QuizCoinsRule5 to "• Monedas totales visibles en el historial",
    UiTextKey.QuizCoinsGreatButton to "¡Genial!",
    UiTextKey.QuizRecordsLabel to "Registros",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "Info del historial",
    UiTextKey.HistoryInfoLimitMessage to "El historial muestra las últimas {limit} entradas. ¡Amplíe el límite en la tienda!",
    UiTextKey.HistoryInfoOlderRecordsMessage to "Los registros más antiguos se conservan pero se ocultan por rendimiento.",
    UiTextKey.HistoryInfoFavoritesMessage to "Para guardar una traducción permanentemente, toque ❤️ como favorito en el historial.",
    UiTextKey.HistoryInfoViewFavoritesMessage to "Vea lo guardado en Configuración → Favoritos.",
    UiTextKey.HistoryInfoFilterMessage to "Use el filtro para buscar en las {limit} entradas mostradas.",
    UiTextKey.HistoryInfoGotItButton to "Entendido",

    // Word bank
    UiTextKey.WordBankTitle to "Banco de palabras",
    UiTextKey.WordBankSelectLanguage to "Seleccione un idioma para ver o crear su banco de palabras:",
    UiTextKey.WordBankNoHistory to "Sin historial de traducción",
    UiTextKey.WordBankNoHistoryHint to "¡Comience a traducir para construir su banco de palabras!",
    UiTextKey.WordBankWordsCount to "Palabras",
    UiTextKey.WordBankGenerating to "Generando...",
    UiTextKey.WordBankGenerate to "Generar banco de palabras",
    UiTextKey.WordBankRefresh to "🔄 Actualizar banco",
    UiTextKey.WordBankEmpty to "Banco de palabras vacío",
    UiTextKey.WordBankEmptyHint to "Toque arriba para generar de su historial.",
    UiTextKey.WordBankExample to "Ejemplo:",
    UiTextKey.WordBankDifficulty to "Dificultad:",
    UiTextKey.WordBankFilterNoResults to "Ninguna palabra coincide con los filtros",
    UiTextKey.WordBankRegenInfoTitle to "Reglas de actualización",
    UiTextKey.WordBankRegenInfoMessage to "Actualizar banco de palabras:\n\n• Primera generación: en cualquier momento\n• Actualización: al menos 20 registros adicionales\n\nEl botón se vuelve azul cuando hay suficientes. Si está gris, ¡siga traduciendo!\n\n💡 Consejo: Si el conteo no se actualiza, reinicie la app.",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "¿Cerrar sesión?",
    UiTextKey.DialogLogoutMessage to "La traducción y el acceso al historial requieren volver a iniciar sesión.",
    UiTextKey.DialogGenerateOverwriteTitle to "¿Sobrescribir material?",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "El material existente será sobrescrito.\n¿Generar material para {speclanguage}?",

    // Profile
    UiTextKey.ProfileTitle to "Perfil",
    UiTextKey.ProfileUsernameLabel to "Nombre de usuario",
    UiTextKey.ProfileUsernameHint to "Ingrese nombre de usuario",
    UiTextKey.ProfileUpdateButton to "Actualizar perfil",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "Eliminar cuenta",
    UiTextKey.AccountDeleteWarning to "⚠️ ¡Esta acción es permanente e irreversible!",
    UiTextKey.AccountDeleteConfirmMessage to "Se eliminarán permanentemente todos los datos: historial, banco de palabras, material de aprendizaje, configuración. Ingrese su contraseña para confirmar.",
    UiTextKey.AccountDeletePasswordLabel to "Contraseña",
        UiTextKey.AccountDeleteButton to "Eliminar mi cuenta y datos",

    // Favorites
    UiTextKey.FavoritesTitle to "Favoritos",
    UiTextKey.FavoritesEmpty to "Sin favoritos",
    UiTextKey.FavoritesTabRecords to "Registros",
    UiTextKey.FavoritesTabSessions to "Conversaciones",
    UiTextKey.FavoritesSessionsEmpty to "Sin conversaciones guardadas",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} mensajes",

    // Custom words
    UiTextKey.CustomWordsTitle to "Palabras personalizadas",
    UiTextKey.CustomWordsAdd to "Añadir palabra",
    UiTextKey.CustomWordsEdit to "Editar palabra",
    UiTextKey.CustomWordsDelete to "Eliminar palabra",
    UiTextKey.CustomWordsOriginalLabel to "Palabra original",
    UiTextKey.CustomWordsTranslatedLabel to "Traducción",
    UiTextKey.CustomWordsPronunciationLabel to "Pronunciación (opcional)",
    UiTextKey.CustomWordsExampleLabel to "Ejemplo (opcional)",
    UiTextKey.CustomWordsOriginalLanguageLabel to "Idioma original",
    UiTextKey.CustomWordsTranslationLanguageLabel to "Idioma de traducción",
    UiTextKey.CustomWordsSaveButton to "Guardar",
    UiTextKey.CustomWordsCancelButton to "Cancelar",

    // Language detection
    UiTextKey.LanguageDetectAuto to "Auto-detección",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "Escanear texto de imagen",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ Aviso: El reconocimiento de texto puede no ser completamente preciso. Verifique el texto reconocido." +
            "Compatible con latino (inglés, etc.), chino, japonés y coreano.",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "El tema cambiará automáticamente a las horas configuradas",

    // Offline mode
    UiTextKey.OfflineSyncPending to "Los cambios se sincronizarán cuando esté en línea",

    // Image capture
    UiTextKey.ImageSourceTitle to "Seleccionar fuente de imagen",
    UiTextKey.ImageSourceCamera to "Tomar foto",
    UiTextKey.ImageSourceGallery to "Elegir de galería",
    UiTextKey.ImageSourceCancel to "Cancelar",
    UiTextKey.CameraCaptureContentDesc to "Capturar",

    // Friends
    UiTextKey.FriendsTitle to "Amigos",
    UiTextKey.FriendsSearchTitle to "Buscar usuario",
    UiTextKey.FriendsSearchPlaceholder to "Nombre de usuario o ID...",
    UiTextKey.FriendsSearchNoResults to "No se encontraron usuarios",
    UiTextKey.FriendsRequestsSection to "Solicitudes de amistad ({count})",
    UiTextKey.FriendsSectionTitle to "Amigos ({count})",
    UiTextKey.FriendsAcceptButton to "Aceptar",
    UiTextKey.FriendsRejectButton to "Rechazar",
    UiTextKey.FriendsSendRequestButton to "Añadir",
    UiTextKey.FriendsCloseButton to "Cerrar",
    UiTextKey.FriendsCancelButton to "Cancelar",
    UiTextKey.FriendsRemoveConfirm to "Eliminar",
    UiTextKey.FriendsNewRequestsTemplate to "¡Tiene {count} nueva(s) solicitud(es) de amistad!",
    UiTextKey.FriendsSentRequestsSection to "Solicitudes enviadas ({count})",
    UiTextKey.FriendsPendingStatus to "Pendiente",
    UiTextKey.FriendsCancelRequestButton to "Cancelar solicitud",
    UiTextKey.FriendsDeleteModeButton to "Eliminar amigos",
    UiTextKey.FriendsDeleteMultipleTitle to "Eliminar amigos",
    UiTextKey.FriendsDeleteMultipleMessage to "¿Eliminar a los {count} amigos seleccionados?",
    UiTextKey.FriendsSearchMinChars3 to "Ingrese al menos 3 caracteres para nombres",
    UiTextKey.FriendsSearchByUserIdHint to "O busque exactamente por ID de usuario",
    UiTextKey.FriendsStatusAlreadyFriends to "Ya son amigos",
    UiTextKey.FriendsStatusRequestSent to "Solicitud enviada — esperando respuesta",
    UiTextKey.FriendsStatusRequestReceived to "Este usuario le envió una solicitud",

    // Chat
    UiTextKey.ChatTitle to "Chat con {username}",
    UiTextKey.ChatInputPlaceholder to "Escriba un mensaje...",
    UiTextKey.ChatSendButton to "Enviar",
    UiTextKey.ChatEmpty to "Sin mensajes. ¡Inicie una conversación!",
    UiTextKey.ChatUnreadBadge to "{count} sin leer",
    UiTextKey.ChatTranslateButton to "Traducir",
    UiTextKey.ChatTranslateDialogTitle to "Traducir conversación",
    UiTextKey.ChatTranslateDialogMessage to "¿Traducir los mensajes de su amigo a su idioma? Se detectará y traducirá el idioma de cada mensaje.",
    UiTextKey.ChatTranslateConfirm to "Traducir todo",
    UiTextKey.ChatShowOriginal to "Mostrar original",
    UiTextKey.ChatShowTranslation to "Mostrar traducción",
    UiTextKey.ChatTranslatedLabel to "Traducido",

    // Sharing
    UiTextKey.ShareInboxTitle to "Bandeja compartida",
    UiTextKey.ShareInboxEmpty to "Sin contenido compartido. ¡Sus amigos pueden compartir palabras y material!",
    UiTextKey.ShareWordButton to "Compartir palabra",
    UiTextKey.ShareMaterialButton to "Compartir material",
    UiTextKey.ShareSelectFriendTitle to "Seleccionar amigo",
    UiTextKey.ShareSelectFriendMessage to "Elija un amigo para compartir:",
    UiTextKey.ShareSuccess to "¡Compartido exitosamente!",
    UiTextKey.ShareDismissButton to "Descartar",
    UiTextKey.ShareTypeWord to "Palabra",
    UiTextKey.ShareTypeLearningSheet to "Hoja de aprendizaje",
    UiTextKey.ShareReceivedFrom to "De: {username}",
    UiTextKey.ShareNewItemsTemplate to "¡{count} elemento(s) nuevo(s)!",
    UiTextKey.ShareViewFullMaterial to "Toque \"Ver\" para el material completo",
    UiTextKey.ShareDeleteItemTitle to "Eliminar elemento",
    UiTextKey.ShareDeleteItemMessage to "¿Eliminar este elemento compartido? No se puede deshacer.",
    UiTextKey.ShareDeleteButton to "Eliminar",
    UiTextKey.ShareViewButton to "Ver",
    UiTextKey.ShareItemNotFound to "Elemento no encontrado.",
    UiTextKey.ShareNoContent to "Sin contenido en este material.",
    UiTextKey.ShareSaveToSelf to "Guardar en mi caja",
    UiTextKey.ShareSavedToSelf to "¡Guardado en su caja!",

    // My profile
    UiTextKey.MyProfileTitle to "Mi perfil",
    UiTextKey.MyProfileUserId to "ID de usuario",
    UiTextKey.MyProfileUsername to "Nombre de usuario",
    UiTextKey.MyProfileCopyUserId to "Copiar ID",
    UiTextKey.MyProfileCopyUsername to "Copiar nombre",
    UiTextKey.MyProfileShare to "Compartir perfil",
    UiTextKey.MyProfileCopied to "¡Copiado al portapapeles!",
    UiTextKey.MyProfilePrimaryLanguage to "Idioma principal",
    UiTextKey.MyProfileLearningLanguages to "Idiomas de aprendizaje",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "Página de amigos",
    UiTextKey.FriendsInfoMessage to "• Deslice hacia abajo para actualizar lista, solicitudes y estado.\n" +
            "• Toque una tarjeta para abrir el chat.\n" +
            "• El punto rojo (●) indica mensajes no leídos, ✓✓ para marcar leído.\n" +
            "• 📥 para la bandeja compartida, ✓✓ para limpiar el punto.\n" +
            "• 🚫 para bloquear — el amigo es eliminado y no podrá contactarle.\n" +
            "• Bloquear también elimina el historial de chat.\n" +
            "• Icono de papelera para modo eliminación.\n" +
            "• Eliminar un amigo también borra todos los mensajes.\n" +
            "• Icono de búsqueda para buscar por nombre o ID.\n" +
            "• Las notificaciones push están desactivadas por defecto — actívelas en configuración.\n",
    UiTextKey.FriendsEmptyTitle to "Sin amigos",
    UiTextKey.FriendsEmptyMessage to "Toque \"Añadir amigo\" para buscar por nombre o ID.\n",
    UiTextKey.FriendsInfoGotItButton to "Entendido",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "Página de aprendizaje",
    UiTextKey.LearningInfoMessage to "• Deslice para actualizar los registros.\n" +
            "• Cada tarjeta muestra idioma y conteo.\n" +
            "• \"Generar\" para una hoja (1ª vez gratis).\n" +
            "• La regeneración requiere mín. 5 registros adicionales.\n" +
            "• El botón de hoja abre el material generado.\n" +
            "• Después de la hoja puede hacer el cuestionario.",
    UiTextKey.LearningEmptyMessage to "Comience a traducir para crear registros.\n" +
            "Las hojas se generan del historial.\n" +
            "Después de traducir, deslice para actualizar.",
    UiTextKey.LearningInfoGotItButton to "Entendido",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "Página del banco de palabras",
    UiTextKey.WordBankInfoMessage to "• Deslice para actualizar la lista de idiomas.\n" +
            "• Seleccione un idioma para ver o crear.\n" +
            "• El banco se genera del historial.\n" +
            "• La actualización requiere mín. 20 registros adicionales.\n" +
            "• Añada palabras personalizadas manualmente.\n" +
            "• Comparta palabras con amigos.",
    UiTextKey.WordBankInfoGotItButton to "Entendido",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "Bandeja compartida",
    UiTextKey.ShareInboxInfoMessage to "• Deslice para actualizar la bandeja.\n" +
            "• Los elementos compartidos por amigos aparecen aquí.\n" +
            "• Acepte o descarte palabras.\n" +
            "• \"Ver\" para hojas y cuestionarios.\n" +
            "• El punto rojo (●) indica elementos nuevos/no leídos.\n" +
            "• Confirmación antes de descartar una palabra compartida.",
    UiTextKey.ShareInboxInfoGotItButton to "Entendido",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "Visibilidad del perfil",
    UiTextKey.MyProfileVisibilityPublic to "Público",
    UiTextKey.MyProfileVisibilityPrivate to "Privado",
    UiTextKey.MyProfileVisibilityDescription to "Público: Cualquiera puede encontrarle y añadirle.\nPrivado: No aparece en búsquedas.",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "Descartar palabra",
    UiTextKey.ShareDismissWordMessage to "¿Descartar esta palabra compartida? No se puede deshacer.",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "Cerrar",
    UiTextKey.AccessibilityWordBankExists to "Banco de palabras existe",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "T.Comentarios",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "Config. notif.",
    UiTextKey.FriendsNotifSettingsTitle to "Configuración de notificaciones",
    UiTextKey.FriendsNotifNewMessages to "Nuevos mensajes de chat",
    UiTextKey.FriendsNotifFriendRequests to "Solicitudes de amistad recibidas",
    UiTextKey.FriendsNotifRequestAccepted to "Solicitud de amistad aceptada",
    UiTextKey.FriendsNotifSharedInbox to "Nuevos elementos compartidos",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "Insignias en la app (puntos rojos)",
    UiTextKey.InAppBadgeMessages to "Insignia de mensajes no leídos",
    UiTextKey.InAppBadgeFriendRequests to "Insignia de solicitudes de amistad",
    UiTextKey.InAppBadgeSharedInbox to "Insignia de bandeja compartida no leída",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "Faltan {needed} traducciones para crear material",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "Cambiar a conversación en vivo →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "Limpiar conversación",
    UiTextKey.ChatClearConversationMessage to "¿Ocultar todos los mensajes de esta conversación? Permanecerán ocultos al volver a abrir. La otra persona no se ve afectada.",
    UiTextKey.ChatClearConversationConfirm to "Limpiar todo",
    UiTextKey.ChatClearConversationSuccess to "Conversación limpiada",

    // Block user
    UiTextKey.BlockUserButton to "Bloquear",
    UiTextKey.BlockUserTitle to "¿Bloquear a este usuario?",
    UiTextKey.BlockUserMessage to "¿Bloquear a {username}? Será eliminado de su lista y no podrá contactarle.",
    UiTextKey.BlockUserConfirm to "Bloquear",
    UiTextKey.BlockedUsersTitle to "Usuarios bloqueados",
    UiTextKey.BlockedUsersEmpty to "Sin usuarios bloqueados.",
    UiTextKey.UnblockUserButton to "Desbloquear",
    UiTextKey.UnblockUserTitle to "¿Desbloquear?",
    UiTextKey.UnblockUserMessage to "¿Desbloquear a {username}? Podrá enviarle solicitudes de nuevo.",
    UiTextKey.BlockedUsersManageButton to "Gestionar bloqueados",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "Nota de solicitud (opcional)",
    UiTextKey.FriendsRequestNotePlaceholder to "Añadir nota breve...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "¡Hoja lista! Toque para abrir.",
    UiTextKey.GenerationBannerWordBank to "¡Banco de palabras listo! Toque para ver.",
    UiTextKey.GenerationBannerQuiz to "¡Cuestionario listo! Toque para iniciar.",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "Chino (tradicional)",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "Sistema de amigos",
    UiTextKey.HelpFriendSystemBody to "• Buscar amigos por nombre o ID\n" +
            "• Enviar, aceptar o rechazar solicitudes\n" +
            "• Chat en tiempo real con traducción\n" +
            "• Compartir palabras y material de aprendizaje\n" +
            "• Gestionar contenido compartido en la bandeja\n" +
            "• El punto rojo (●) indica contenido no leído o nuevo\n" +
            "• Deslice para actualizar",
    UiTextKey.HelpProfileVisibilityTitle to "Visibilidad del perfil",
    UiTextKey.HelpProfileVisibilityBody to "• Perfil público o privado en configuración\n" +
            "• Público: Cualquiera puede encontrarle\n" +
            "• Privado: Invisible en búsquedas\n" +
            "• Aún privado: Comparta su ID para ser añadido",
    UiTextKey.HelpColorPalettesTitle to "Temas y monedas",
    UiTextKey.HelpColorPalettesBody to "• 1 tema gratis: Azul cielo (predeterminado)\n" +
            "• 10 temas desbloqueables, 10 monedas cada uno\n" +
            "• Gane monedas con cuestionarios\n" +
            "• Monedas para temas y expansión de historial\n" +
            "• Tema automático: Claro 6–18h, Oscuro 18–6h",
    UiTextKey.HelpPrivacyTitle to "Privacidad y datos",
    UiTextKey.HelpPrivacyBody to "• Audio solo para reconocimiento, sin almacenamiento permanente\n" +
            "• OCR procesado en el dispositivo (privacidad)\n" +
            "• Cuenta y datos eliminables en cualquier momento\n" +
            "• Modo privado: no visible en búsquedas\n" +
            "• Todos los datos se sincronizan de forma segura vía Firebase",
    UiTextKey.HelpAppVersionTitle to "Versión de la app",
    UiTextKey.HelpAppVersionNotes to "• Límite de historial: 30 a 60 entradas (ampliable con monedas)\n" +
            "• El nombre de usuario es único — cambiarlo libera el anterior\n" +
            "• Cierre de sesión automático en actualizaciones de seguridad\n" +
            "• Todas las traducciones por Azure AI",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "Traducción instantánea",
    UiTextKey.OnboardingPage1Desc to "Traducción rápida para frases cortas, conversación en vivo para diálogos bidireccionales.",
    UiTextKey.OnboardingPage2Title to "Aprende vocabulario",
    UiTextKey.OnboardingPage2Desc to "Genere hojas de vocabulario y cuestionarios de su historial.",
    UiTextKey.OnboardingPage3Title to "Conéctese con amigos",
    UiTextKey.OnboardingPage3Desc to "Chatee, comparta palabras y aprenda juntos.",
    UiTextKey.OnboardingSkipButton to "Omitir",
    UiTextKey.OnboardingNextButton to "Siguiente",
    UiTextKey.OnboardingGetStartedButton to "Comenzar",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 ¡Bienvenido de vuelta, {name}!",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "Usuario:",
    UiTextKey.ChatUserIdLabel to "ID de usuario:",
    UiTextKey.ChatLearningLabel to "Aprendiendo:",
    UiTextKey.ChatBlockedMessage to "No puede enviar mensajes a este usuario.",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "Buscar",
    UiTextKey.CustomWordsEmptyState to "Sin palabras personalizadas",
    UiTextKey.CustomWordsEmptyHint to "Toque + para añadir una palabra",
    UiTextKey.CustomWordsNoSearchResults to "Sin palabras coincidentes",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} registros",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID: {id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "Correo: {email}",
    UiTextKey.ProfileUsernameHintFull to "Nombre de usuario para amigos (3–20 caracteres, alfanuméricos/_)",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "Sin opciones de voz para este idioma",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "La app fue actualizada. Inicie sesión de nuevo",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "Límite de favoritos alcanzado",
    UiTextKey.FavoritesLimitMessage to "Máximo 20 favoritos. Elimine uno para añadir otro.",
    UiTextKey.FavoritesLimitGotIt to "Entendido",
    UiTextKey.FavoritesInfoTitle to "Info de favoritos",
    UiTextKey.FavoritesInfoMessage to "Máximo 20 favoritos (registros y conversaciones). Este límite reduce la carga de la base de datos. Elimine uno para añadir otro.",
    UiTextKey.FavoritesInfoGotIt to "Entendido",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "Cambio no disponible",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "El idioma principal solo puede cambiarse cada 30 días. Espere {days} día(s) más.",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "El idioma principal solo puede cambiarse cada 30 días. Espere {hours} hora(s) más.",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "Confirmar cambio de idioma",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "Cambiar el idioma principal impedirá cambiarlo durante 30 días. ¿Continuar?",

    // Bottom navigation
    UiTextKey.NavHome to "Inicio",
    UiTextKey.NavTranslate to "Traducir",
    UiTextKey.NavLearn to "Aprender",
    UiTextKey.NavFriends to "Amigos",
    UiTextKey.NavSettings to "Configuración",

    // Permissions
    UiTextKey.CameraPermissionTitle to "Permiso de cámara requerido",
    UiTextKey.CameraPermissionMessage to "Permita el acceso a la cámara para el reconocimiento de texto.",
    UiTextKey.CameraPermissionGrant to "Permitir",
    UiTextKey.MicPermissionMessage to "Se necesita acceso al micrófono para el reconocimiento de voz.",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "¿Eliminar los {count} elementos seleccionados? No se puede deshacer.",
    UiTextKey.WordBankDeleteConfirm to "¿Eliminar \"{word}\"?",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "Aceptar todas",
    UiTextKey.FriendsRejectAllButton to "Rechazar todas",
    UiTextKey.ChatBlockedCannotSend to "No se puede enviar mensaje",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "¿Desbloquear {name}?",
    UiTextKey.ShopUnlockCost to "Costo: {cost} monedas",
    UiTextKey.ShopYourCoins to "Mis monedas: {coins}",
    UiTextKey.ShopUnlockButton to "Desbloquear",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "Idioma principal",
    UiTextKey.HelpPrimaryLanguageBody to "• El idioma principal se usa para explicaciones de aprendizaje\n" +
            "• Solo cambiable cada 30 días para consistencia\n" +
            "• Cambiable en configuración\n" +
            "• Configuración global para todas las páginas",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 Consejo: Para mejor reconocimiento, configure \"Idioma fuente\" al idioma del texto a escanear.",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "Cambio no disponible",
    UiTextKey.SettingsUsernameCooldownMessage to "El nombre de usuario solo puede cambiarse cada 30 días. Espere {days} día(s) más.",
    UiTextKey.SettingsUsernameCooldownMessageHours to "El nombre de usuario solo puede cambiarse cada 30 días. Espere {hours} hora(s) más.",
    UiTextKey.SettingsUsernameConfirmTitle to "Confirmar cambio de nombre",
    UiTextKey.SettingsUsernameConfirmMessage to "Cambiar el nombre de usuario impedirá cambiarlo durante 30 días. ¿Continuar?",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "Contraseña gestionada por Google",
    UiTextKey.SpeechListeningLabel to "Escuchando… habla ahora",
    UiTextKey.QuizLeaveTitle to "¿Salir del cuestionario?",
    UiTextKey.QuizLeaveMessage to "Se perderán tus respuestas.",
    UiTextKey.QuizLeaveConfirm to "Salir",
    UiTextKey.QuizLeaveStay to "Quedarse",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "Añadir a favoritos",
    UiTextKey.A11yRemoveFavorite to "Quitar de favoritos",
    UiTextKey.A11yViewFriendProfile to "Ver perfil del amigo",
    UiTextKey.A11yRefreshAutoDetect to "Repetir detección automática",
    UiTextKey.A11yInstructions to "Instrucciones",
    UiTextKey.A11yClearText to "Borrar texto",
    UiTextKey.A11yAddCustomWords to "Añadir palabras propias",
    UiTextKey.A11ySpeakOriginal to "Leer original",
    UiTextKey.A11ySpeakTranslation to "Leer traducción",
    UiTextKey.A11ySpeakExample to "Leer ejemplo",
    UiTextKey.A11yCoinRules to "Reglas de monedas",
    UiTextKey.StatusWaiting to "Esperando…",
    UiTextKey.ErrorNotLoggedIn to "No has iniciado sesión",
    UiTextKey.HistoryErrorDeleteFailed to "No se pudo eliminar. Inténtalo de nuevo.",
    UiTextKey.HistoryErrorRenameFailed to "No se pudo cambiar el nombre. Inténtalo de nuevo.",
    UiTextKey.HistoryErrorDeleteSessionFailed to "No se pudo eliminar la sesión. Inténtalo de nuevo.",
    UiTextKey.HistoryErrorLoadMoreFailed to "No se pudieron cargar más registros.",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "No se pudo quitar de favoritos.",
    UiTextKey.HistoryErrorAddFavoriteFailed to "No se pudo añadir a favoritos.",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "No se pudo guardar la sesión en favoritos.",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "No se pudo quitar la sesión de favoritos.",
    UiTextKey.TtsSpeaking to "Leyendo…",
    UiTextKey.TtsSpeakingTranslation to "Leyendo traducción…",
    UiTextKey.TtsSpoken to "✓ Leído",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "Error de reconocimiento: {detail}",
    UiTextKey.SpeechStatusAutoDetecting to "Detectando idioma automáticamente…",
    UiTextKey.SpeechStatusDetected to "Detectado: {language}",
    UiTextKey.SpeechStatusDetectedConfidence to "Detectado: {language} ({confidence} % de confianza)",
    UiTextKey.SpeechStatusEnterText to "Escribe o di el texto que quieres traducir.",
    UiTextKey.SpeechStatusLoginRequired to "Debes iniciar sesión para usar la traducción.",
    UiTextKey.SpeechStatusDetectFailed to "No se pudo detectar el idioma de origen. Selecciónalo manualmente.",
    UiTextKey.SpeechStatusTranslationError to "Error de traducción: {detail}",
    UiTextKey.SpeechStatusScanningImage to "Buscando texto en la imagen…",
    UiTextKey.SpeechStatusTextExtracted to "Texto extraído correctamente",
    UiTextKey.SpeechStatusOcrError to "Error al escanear la imagen: {detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "Primero escribe o di un texto.",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "No se pudo detectar el idioma de origen para la voz. Selecciona un idioma de origen.",
    UiTextKey.SpeechStatusRefreshed to "Actualizado. La detección automática se repetirá en la próxima traducción o lectura.",
    UiTextKey.ContinuousStatusLoginRequired to "Inicia sesión para usar la traducción continua.",
    UiTextKey.ContinuousStatusPreparingMic to "Preparando micrófono…",
    UiTextKey.ContinuousStatusTranslationError to "Error de traducción continua: {detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} El modo continuo se detuvo para evitar fallos repetidos.",
    UiTextKey.ContinuousStatusRecognitionError to "Error de reconocimiento continuo: {detail}",
    UiTextKey.ContinuousStatusStartError to "No se pudo iniciar el modo continuo: {detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "Algo salió mal. Inténtelo de nuevo.",
    UiTextKey.ErrNoInternet to "Sin conexión a Internet. Compruebe su red e inténtelo de nuevo.",
    UiTextKey.ErrPermissionDenied to "No tiene permiso para realizar esta acción.",
    UiTextKey.ErrSessionExpired to "Su sesión ha caducado. Vuelva a iniciar sesión.",
    UiTextKey.ErrItemNotFound to "No se encontró el elemento solicitado. Puede que se haya eliminado.",
    UiTextKey.ErrAccessDenied to "Acceso denegado.",
    UiTextKey.ErrAlreadyFriends to "Ya es amigo de este usuario.",
    UiTextKey.ErrUserMaybeBlocked to "No se pudo completar esta acción. Puede que el usuario esté bloqueado.",
    UiTextKey.ErrRequestGone to "Esta solicitud de amistad ya no existe.",
    UiTextKey.ErrRequestHandled to "Otra persona ya ha gestionado esta solicitud.",
    UiTextKey.ErrNotAuthorized to "No está autorizado para realizar esta acción.",
    UiTextKey.ErrTooManyRequests to "Demasiadas solicitudes. Espere un momento e inténtelo de nuevo.",
    UiTextKey.ErrInvalidInput to "Entrada no válida. Revísela e inténtelo de nuevo.",
    UiTextKey.ErrCannotCompleteNow to "No se puede completar la operación ahora mismo.",
    UiTextKey.ErrTimedOut to "La operación ha excedido el tiempo de espera. Inténtelo de nuevo.",
    UiTextKey.FriendsMsgRemoved to "Amigo eliminado correctamente.",
    UiTextKey.FriendsMsgRemoveFailed to "No se pudo eliminar al amigo. Compruebe su conexión e inténtelo de nuevo.",
    UiTextKey.FriendsMsgRemovedMany to "Amigo(s) eliminado(s).",
    UiTextKey.FriendsMsgNeedUsername to
        "Establezca un nombre de usuario en su perfil antes de gestionar solicitudes de amistad.",
    UiTextKey.FriendsMsgMaxPending to
        "Ha alcanzado el máximo de {limit} solicitudes de amistad pendientes. Espere a que acepten algunas o " +
            "cancele alguna antes de enviar más.",
    UiTextKey.FriendsMsgRateLimit to
        "Límite superado. Puede enviar hasta {limit} solicitudes de amistad por hora. Inténtelo de nuevo en unos " +
            "{minutes} minuto(s).",
    UiTextKey.FriendsMsgNoteTooLong to "La nota no debe superar los {max} caracteres",
    UiTextKey.FriendsMsgRequestSent to "¡Solicitud de amistad enviada! Se le notificará.",
    UiTextKey.FriendsMsgAlreadyFriends to "Ya es amigo de este usuario.",
    UiTextKey.FriendsMsgRequestPending to "Ya tiene una solicitud pendiente para este usuario. Espere su respuesta.",
    UiTextKey.FriendsMsgProfileMissing to "No se encontró el perfil del usuario. Puede que haya eliminado su cuenta.",
    UiTextKey.FriendsMsgYouBlocked to "Ha bloqueado a este usuario. Desbloquéelo primero.",
    UiTextKey.FriendsMsgUnableToSend to "No se pudo enviar la solicitud de amistad.",
    UiTextKey.FriendsMsgSendFailed to "Error al enviar la solicitud de amistad. Inténtelo de nuevo.",
    UiTextKey.FriendsMsgAccepted to "¡Solicitud de amistad aceptada! Ahora son amigos.",
    UiTextKey.FriendsMsgAcceptGone to "Esta solicitud ya no existe — puede que se haya cancelado.",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "No está autorizado para aceptar esta solicitud.",
    UiTextKey.FriendsMsgAcceptFailed to "Error al aceptar la solicitud. Inténtelo de nuevo.",
    UiTextKey.FriendsMsgDeclined to "Solicitud rechazada.",
    UiTextKey.FriendsMsgDeclineGone to "Esta solicitud ya no existe.",
    UiTextKey.FriendsMsgDeclineFailed to "Error al rechazar la solicitud. Inténtelo de nuevo.",
    UiTextKey.FriendsMsgCancelled to "Solicitud de amistad cancelada.",
    UiTextKey.FriendsMsgCancelGone to "Esta solicitud ya no existe — puede que ya se haya aceptado o rechazado.",
    UiTextKey.FriendsMsgCancelFailed to "Error al cancelar la solicitud. Inténtelo de nuevo.",
    UiTextKey.FriendsMsgBatchAcceptAll to "¡Se aceptaron las {count} solicitudes de amistad!",
    UiTextKey.FriendsMsgBatchAcceptFailed to "Error al aceptar las solicitudes. Inténtelo de nuevo.",
    UiTextKey.FriendsMsgBatchAcceptMixed to "{success} aceptadas, {failed} fallidas. Vuelva a intentar las fallidas.",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to "Aceptación en lote cancelada tras {processed}/{total} solicitud(es).",
    UiTextKey.FriendsMsgBatchAcceptStopped to "Aceptación en lote cancelada.",
    UiTextKey.FriendsMsgBatchDeclined to "{count} solicitud(es) rechazada(s).",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "Rechazo en lote cancelado tras {processed}/{total} solicitud(es).",
    UiTextKey.FriendsMsgBatchDeclineStopped to "Rechazo en lote cancelado.",
    UiTextKey.FriendsMsgBlockedRemoved to "Usuario bloqueado y eliminado de sus amigos.",
    UiTextKey.FriendsMsgBlockFailed to "Error al bloquear al usuario. Inténtelo de nuevo.",
    UiTextKey.FriendsMsgBlocked to "Usuario bloqueado.",
    UiTextKey.FriendsMsgUnblocked to "Usuario desbloqueado.",
    UiTextKey.FriendsMsgUnblockFailed to "Error al desbloquear al usuario. Inténtelo de nuevo.",
    UiTextKey.ChatMsgLoadFailed to "Error al cargar los mensajes. Inténtelo de nuevo.",
    UiTextKey.ChatMsgTooLong to "El mensaje no debe superar los {max} caracteres",
    UiTextKey.ChatMsgTooFast to "Está enviando mensajes demasiado rápido. Espere un momento.",
    UiTextKey.ChatMsgSendFailed to "Error al enviar el mensaje",
    UiTextKey.ChatMsgTranslateFailed to "Error en la traducción. Inténtelo de nuevo.",
    UiTextKey.MyProfileMsgLoadFailed to "Error al cargar el perfil. Inténtelo de nuevo.",
    UiTextKey.MyProfileMsgNeedUsername to "Establezca un nombre de usuario antes de hacer público su perfil.",
    UiTextKey.MyProfileMsgPublic to "Perfil configurado como público",
    UiTextKey.MyProfileMsgPrivate to "Perfil configurado como privado",
    UiTextKey.MyProfileMsgVisibilityFailed to "Error al actualizar la visibilidad. Inténtelo de nuevo.",
    UiTextKey.SharedMsgAdded to "Añadido a su colección",
    UiTextKey.SharedMsgDeleted to "Elemento eliminado",
    UiTextKey.SharedMsgDismissed to "Elemento descartado",
    UiTextKey.SharedMsgAcceptFailed to "Error al aceptar el elemento",
    UiTextKey.SharedMsgDeleteFailed to "Error al eliminar el elemento",
    UiTextKey.SharedMsgDismissFailed to "Error al descartar el elemento",
    UiTextKey.SharedMsgNoItemId to "Sin ID de elemento",
    UiTextKey.SharedMsgLoadFailed to "Error al cargar el material compartido. Inténtelo de nuevo.",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "El mensaje no puede estar vacío",
    UiTextKey.FeedbackMsgTooShort to "Los comentarios deben tener al menos {min} caracteres",
    UiTextKey.FeedbackMsgTooLong to "Los comentarios no deben superar los {max} caracteres",
    UiTextKey.FeedbackMsgRateLimited to
        "Has enviado demasiados comentarios recientemente. Inténtalo de nuevo más tarde.",
    UiTextKey.FeedbackMsgSubmitFailed to "No se pudieron enviar los comentarios. Comprueba tu conexión a Internet.",
    UiTextKey.ShopMsgLoadFailed to "No se pudieron cargar los datos de la tienda",
    UiTextKey.ShopMsgPurchaseFailed to "La compra ha fallado",
    UiTextKey.ShopMsgHistoryExpanded to "¡Límite del historial ampliado a {limit} registros!",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "La paleta ya está desbloqueada",
    UiTextKey.ShopMsgUnlockFailed to "No se pudo desbloquear la paleta",
    UiTextKey.ShopMsgPaletteUnlocked to "¡Paleta desbloqueada!",
    UiTextKey.ShopMsgPaletteSelectFailed to "No se pudo cambiar la paleta de colores. Inténtalo de nuevo.",
    UiTextKey.ProfileMsgLoadFailed to "No se pudo cargar el perfil",
    UiTextKey.ProfileMsgUsernameTooShort to "El nombre de usuario debe tener al menos {min} caracteres",
    UiTextKey.ProfileMsgUsernameTooLong to "El nombre de usuario no debe superar los {max} caracteres",
    UiTextKey.ProfileMsgUsernameInvalidChars to
        "El nombre de usuario solo puede contener letras, números y guiones bajos",
    UiTextKey.ProfileMsgVerifyFailed to "No se pudo verificar el estado de la cuenta. Inténtalo de nuevo.",
    UiTextKey.ProfileMsgUsernameTaken to "El nombre de usuario ya está en uso",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to
        "Nombre de usuario actualizado. Tu lista de amigos puede tardar un momento en actualizarse.",
    UiTextKey.ProfileMsgUsernameUpdated to "Nombre de usuario actualizado correctamente",
    UiTextKey.ProfileMsgUpdateFailed to "No se pudo actualizar el perfil",
    UiTextKey.ProfileMsgSetUsernameFailed to "No se pudo establecer el nombre de usuario",
    UiTextKey.ProfileMsgDeleteFailed to "No se pudo eliminar la cuenta",
    UiTextKey.ProfileMsgInvalidPassword to "Contraseña incorrecta. Inténtalo de nuevo.",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Falló la reautenticación con Google. Inténtalo de nuevo.",
    UiTextKey.ProfileMsgGoogleNoToken to "Falló el inicio de sesión con Google: no hay token de ID.",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Falló el inicio de sesión con Google. Inténtalo de nuevo.",
    UiTextKey.ProfileGoogleReauthHint to "Vuelve a autenticarte con tu cuenta de Google para confirmar.",
    UiTextKey.ProfileContinueWithGoogle to "Continuar con Google",
    UiTextKey.SettingsMsgLanguageSaveFailed to "No se pudo guardar el idioma. Inténtalo de nuevo.",
    UiTextKey.SettingsMsgFontSaveFailed to "No se pudo guardar el tamaño de letra. Inténtalo de nuevo.",
    UiTextKey.SettingsMsgThemeSaveFailed to "No se pudo guardar el tema. Inténtalo de nuevo.",
    UiTextKey.SettingsMsgAutoThemeFailed to "No se pudo desactivar el tema automático. Inténtalo de nuevo.",
    UiTextKey.SettingsMsgVoiceSaveFailed to "No se pudo guardar la voz. Inténtalo de nuevo.",
    UiTextKey.SettingsMsgNotificationSaveFailed to "No se pudieron guardar las notificaciones. Inténtalo de nuevo.",
    UiTextKey.AuthMsgEmailEmpty to "El correo no puede estar vacío",
    UiTextKey.AuthMsgEmailInvalid to "Formato de correo no válido",
    UiTextKey.AuthMsgTooManyLogins to "Demasiados intentos de inicio de sesión. Inténtalo de nuevo más tarde.",
    UiTextKey.AuthMsgTooManyResets to "Demasiados intentos de restablecer la contraseña. Inténtalo de nuevo más tarde.",
    UiTextKey.AuthMsgGoogleEmptyToken to "Falló el inicio de sesión con Google: token de ID vacío.",
    UiTextKey.AuthMsgGoogleNoToken to "Falló el inicio de sesión con Google: no se recibió el token de ID.",
    UiTextKey.AuthMsgGoogleFailedCode to "Falló el inicio de sesión con Google (código {code}).",
    UiTextKey.AuthMsgGoogleNotConfigured to "El inicio de sesión con Google no está configurado en esta versión.",
    UiTextKey.ErrUnknown to "Se ha producido un error desconocido.",
    UiTextKey.ErrNetworkFailed to "Falló la conexión de red. Comprueba tu conexión a Internet.",
    UiTextKey.ErrOperationTimedOut to "La operación ha caducado. Inténtalo de nuevo.",
    UiTextKey.ErrCancelled to "La operación se ha cancelado.",
    UiTextKey.ErrUnexpected to "Se ha producido un error inesperado. Inténtalo de nuevo.",
    UiTextKey.ErrAuthInvalidEmail to "La dirección de correo tiene un formato incorrecto.",
    UiTextKey.ErrAuthWrongPassword to "Contraseña incorrecta.",
    UiTextKey.ErrAuthUserNotFound to "No se encontró ninguna cuenta con este correo.",
    UiTextKey.ErrAuthUserDisabled to "Esta cuenta ha sido desactivada.",
    UiTextKey.ErrAuthTooManyRequests to "Demasiadas solicitudes. Inténtalo de nuevo más tarde.",
    UiTextKey.ErrAuthEmailInUse to "Esta dirección de correo ya la usa otra cuenta.",
    UiTextKey.ErrAuthFailed to "Falló la autenticación. Inténtalo de nuevo.",
    UiTextKey.ErrDbPermission to "No tienes permiso para acceder a estos datos.",
    UiTextKey.ErrDbUnavailable to "El servicio no está disponible en este momento. Inténtalo de nuevo más tarde.",
    UiTextKey.ErrDbGeneric to "Error de la base de datos. Inténtalo de nuevo.",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "No se pudieron cargar las hojas de aprendizaje.",
    UiTextKey.LearningMsgSheetLoadFailed to "No se pudo cargar la hoja de aprendizaje.",
    UiTextKey.LearningMsgSheetGenerateCancelled to "Generación de la hoja de aprendizaje cancelada.",
    UiTextKey.LearningMsgSheetGenerateFailed to "No se pudo generar la hoja de aprendizaje. Inténtalo de nuevo.",
    UiTextKey.LearningMsgQuizParseIncomplete to
        "El cuestionario solo tiene {parsed} de {total} preguntas. Vuelve a generarlo.",
    UiTextKey.LearningMsgQuizGenerateCancelled to "Generación del cuestionario cancelada.",
    UiTextKey.LearningMsgQuizGenerateFailed to "No se pudo generar el cuestionario. Inténtalo de nuevo.",
    UiTextKey.LearningMsgShareNotReady to "El contenido de la hoja aún no está listo. Espera a que se cargue.",
    UiTextKey.QuizMsgNotGenerated to "Aún no se ha generado ningún cuestionario.",
    UiTextKey.QuizMsgCorrupted to "El cuestionario guardado está dañado. Vuelve a generarlo.",
    UiTextKey.QuizMsgLoadFailed to "No se pudo cargar el cuestionario.",
    UiTextKey.QuizMsgSubmitFailed to "No se pudo enviar el cuestionario. Inténtalo de nuevo.",
    UiTextKey.ShareMsgFailed to "No se pudo compartir. Inténtalo de nuevo.",
    UiTextKey.WordBankMsgLoadFailed to "No se pudo cargar el banco de palabras.",
    UiTextKey.WordBankMsgDeleteFailed to "No se pudo eliminar la palabra. Inténtalo de nuevo.",
    UiTextKey.WordBankMsgNeedMoreRecords to "Se necesitan {count} registros más para actualizar el banco de palabras",
    UiTextKey.WordBankMsgNoHistory to "No hay historial de traducción para este idioma",
    UiTextKey.WordBankMsgGenerateFailed to "No se pudo generar el banco de palabras. Inténtalo de nuevo.",
    UiTextKey.WordBankMsgShareIncomplete to
        "Los datos de la palabra están incompletos. Actualiza e inténtalo de nuevo.",
    UiTextKey.CustomWordsMsgOriginalRequired to "La palabra original es obligatoria",
    UiTextKey.CustomWordsMsgOriginalTooLong to "La palabra original no debe superar los {max} caracteres",
    UiTextKey.CustomWordsMsgTranslatedRequired to "La palabra traducida es obligatoria",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "La palabra traducida no debe superar los {max} caracteres",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "La pronunciación no debe superar los {max} caracteres",
    UiTextKey.CustomWordsMsgExampleTooLong to "El ejemplo no debe superar los {max} caracteres",
    UiTextKey.CustomWordsMsgDuplicate to "Esta palabra ya existe en tu banco de palabras personalizado",
    UiTextKey.CustomWordsMsgAddFailed to "No se pudo añadir la palabra",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "Solicitud de actualización de idioma no válida",
    UiTextKey.CustomWordsMsgTranslateFailed to "Error de traducción: {detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "No se pudo actualizar el idioma de la palabra",
    UiTextKey.CustomWordsMsgLoadFailed to "No se pudieron cargar las palabras personalizadas",
    UiTextKey.FavoritesMsgLoadFailed to "No se pudieron cargar los favoritos",
    UiTextKey.FavoritesMsgLoadMoreFailed to "No se pudieron cargar más favoritos",
    UiTextKey.FavoritesMsgRefreshFailed to "No se pudieron actualizar los favoritos",
    UiTextKey.FavoritesMsgRemoveFailed to "No se pudo quitar el favorito",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "No se pudieron eliminar los elementos seleccionados",
    UiTextKey.FavoritesLoadMore to "Cargar más",
    UiTextKey.A11yConfirmDelete to "Confirmar eliminación",
    UiTextKey.A11yDeleteMode to "Modo de eliminación",
    UiTextKey.A11yExpand to "Expandir",
    UiTextKey.A11yCollapse to "Contraer",
    UiTextKey.EmptyNoHistoryTitle to "Aún no hay historial",
    UiTextKey.EmptyNoFavoritesTitle to "No hay favoritos",
    UiTextKey.EmptyNoLearningTitle to "No hay materiales de aprendizaje",
    UiTextKey.EmptySharedItemsMessage to "Aún no han compartido elementos contigo",
    UiTextKey.SharedMaterialLoadingContent to "Cargando contenido...",
    UiTextKey.HelpVersionTemplate to "Versión: {version}",
    UiTextKey.NavSignInToUse to "Inicia sesión para usar {feature}.",
    UiTextKey.NavSignInAction to "Iniciar sesión",
    UiTextKey.NavTabLocked to "Bloqueado",
    UiTextKey.HomeRecentTitle to "Traducciones recientes",
    UiTextKey.HomeRecentEmpty to "Tus últimas traducciones aparecerán aquí.",
    UiTextKey.HomeSeeAll to "Ver todo",
    UiTextKey.HomeQuickActionsTitle to "Empieza a traducir",
    UiTextKey.HomeGuestTitle to "Inicia sesión para más",
    UiTextKey.TranslateSwapLanguages to "Intercambiar idiomas",
    UiTextKey.TranslateShare to "Compartir",
    UiTextKey.TranslateSaveFavorite to "Guardar en favoritos",
    UiTextKey.TranslateAddToWords to "Añadir a mis palabras",
    UiTextKey.TranslateCopied to "Copiado",
    UiTextKey.TranslateSavedFavorite to "Guardado en favoritos",
    UiTextKey.TranslateAlreadyFavorite to "Ya está en tus favoritos",
    UiTextKey.TranslateAddedToWords to "Añadido a mis palabras",
    UiTextKey.TranslateFavoritesFull to "Favoritos está lleno. Quita uno para guardar otro.",
    UiTextKey.TranslateAutoTranslate to "Traducir al terminar de hablar",
    UiTextKey.FavoritesAddNote to "Añadir nota",
    UiTextKey.FavoritesEditNote to "Editar nota",
    UiTextKey.FavoritesNoteLabel to "Nota",
    UiTextKey.FavoritesNoteSaved to "Nota guardada",
    UiTextKey.FavoritesNoteSaveFailed to "No se pudo guardar la nota. Inténtalo de nuevo.",
    UiTextKey.FavoritesFilterAll to "Todo",
    UiTextKey.QuizFeedbackCorrect to "¡Correcto!",
    UiTextKey.QuizFeedbackWrong to "No del todo",
    UiTextKey.QuizStateCorrectAnswer to "Respuesta correcta",
    UiTextKey.QuizStateWrongAnswer to "Respuesta incorrecta",
    UiTextKey.QuizUnansweredTitle to "Hay preguntas sin responder",
    UiTextKey.QuizUnansweredMessage to "{count} preguntas no tienen respuesta. Contarán como incorrectas.",
    UiTextKey.QuizSubmitAnyway to "Enviar de todos modos",
    UiTextKey.QuizGoToUnanswered to "Responderlas",
    UiTextKey.QuizResultExcellent to "¡Excelente trabajo!",
    UiTextKey.QuizResultGood to "¡Buen esfuerzo!",
    UiTextKey.QuizResultKeepPractising to "¡Sigue practicando!",
    UiTextKey.QuizPracticeWrong to "Practicar las incorrectas",
    UiTextKey.QuizPracticeNoCoins to "Ronda de práctica: no se dan monedas.",
    UiTextKey.LearningSheetStartQuiz to "Empezar el quiz",
    UiTextKey.LearningCardCountTemplate to "{count} traducciones",
    UiTextKey.LearningCardWaitOther to "Se está generando otra hoja. Espera, por favor.",
    UiTextKey.LearningCardReadyFirst to "Listo para generar tu primera hoja.",
    UiTextKey.LearningCardReadyRegen to "Hay suficientes traducciones nuevas para una hoja nueva.",
    UiTextKey.LearningCardOpenSheet to "Abrir hoja",
    UiTextKey.ReviewTitle to "Repaso",
    UiTextKey.ReviewShowAnswer to "Mostrar respuesta",
    UiTextKey.ReviewGradeAgain to "Otra vez",
    UiTextKey.ReviewGradeHard to "Difícil",
    UiTextKey.ReviewGradeGood to "Bien",
    UiTextKey.ReviewGradeEasy to "Fácil",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} d",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "Nueva",
    UiTextKey.ReviewTapToFlip to "Toca la tarjeta para ver la respuesta",
    UiTextKey.ReviewListen to "Escuchar",
    UiTextKey.ReviewEmptyTitle to "Aún no hay palabras para repasar",
    UiTextKey.ReviewEmptyMessage to "Primero genera un banco de palabras o añade tus propias palabras.",
    UiTextKey.ReviewOpenWordBank to "Abrir banco de palabras",
    UiTextKey.ReviewCaughtUpTitle to "¡Todo al día!",
    UiTextKey.ReviewCaughtUpTomorrow to "Vuelve mañana para tu próximo repaso.",
    UiTextKey.ReviewCaughtUpTemplate to "Tu próximo repaso es en {days} días.",
    UiTextKey.ReviewFinishedTitle to "Sesión completada",
    UiTextKey.ReviewFinishedTemplate to "Tarjetas repasadas: {count}",
    UiTextKey.ReviewLoadError to "No se pudieron cargar tus palabras. Revisa tu conexión e inténtalo de nuevo.",
    UiTextKey.ReviewDoneButton to "Hecho",
    UiTextKey.LearningCardReview to "Repasar palabras",
    UiTextKey.ReviewAnswerLabel to "Significado",
    UiTextKey.ReviewGradePrompt to "¿Qué tan bien lo recordaste?",
    UiTextKey.StatsTitle to "Tu progreso",
    UiTextKey.StatsCurrentStreak to "Racha actual",
    UiTextKey.StatsBestStreak to "Mejor racha",
    UiTextKey.StatsToday to "Hoy",
    UiTextKey.StatsDaysUnit to "días",
    UiTextKey.StatsDailyGoalTitle to "Meta diaria",
    UiTextKey.StatsDailyGoalHint to "Cada traducción, tarjeta repasada y respuesta de quiz cuenta 1.",
    UiTextKey.StatsWeekTitle to "Últimos 7 días",
    UiTextKey.StatsWeekSummaryTemplate to "{count} acciones en los últimos 7 días",
    UiTextKey.StatsCalendarTitle to "Últimas 12 semanas",
    UiTextKey.StatsCalendarSummaryTemplate to "Activo {count} de los últimos 84 días",
    UiTextKey.StatsCalendarLess to "Menos",
    UiTextKey.StatsCalendarMore to "Más",
    UiTextKey.StatsQuizTitle to "Puntuaciones de quiz",
    UiTextKey.StatsQuizEmpty to "Termina un quiz para ver aquí tus puntuaciones.",
    UiTextKey.StatsQuizSummaryTemplate to "Última puntuación {latest}%, media {average}%",
    UiTextKey.StatsLanguagesTitle to "Traducciones por idioma",
    UiTextKey.StatsLanguagesEmpty to "Aún no hay traducciones.",
    UiTextKey.HomeTodayTitle to "Meta de hoy",
    UiTextKey.HomeGoalTemplate to "{done} de {goal} hechas",
    UiTextKey.HomeGoalReached to "Meta cumplida. ¡Bien hecho!",
    UiTextKey.HomeStreakTemplate to "Días seguidos: {days}",
    UiTextKey.HomeSeeProgress to "Ver tu progreso",
    UiTextKey.WordBankSearchHint to "Buscar palabras",
    UiTextKey.WordBankClearSearch to "Borrar búsqueda",
    UiTextKey.WordBankFilterAll to "Todas",
    UiTextKey.WordBankLevelBeginner to "Principiante",
    UiTextKey.WordBankLevelIntermediate to "Intermedio",
    UiTextKey.WordBankLevelAdvanced to "Avanzado",
    UiTextKey.WordBankShowingTemplate to "{shown} de {total} palabras",
    UiTextKey.WordBankClearFilters to "Quitar filtros",
    UiTextKey.ChatDateToday to "Hoy",
    UiTextKey.ChatDateYesterday to "Ayer",
    UiTextKey.ChatHideOriginal to "Ocultar original",
    UiTextKey.ChatJumpToLatest to "Ir a los mensajes más recientes",
    UiTextKey.ChatEmptyHint to "Consejo: toca Traducir para leer los mensajes de tu amigo en tu idioma.",
    UiTextKey.ShareNewLabel to "Nuevo",
    UiTextKey.ShareAddToMyWords to "Añadir a mis palabras",
    UiTextKey.FriendsSearchHint to "Buscar personas por nombre de usuario",
    UiTextKey.FriendsMoreOptions to "Más opciones para {username}",
    UiTextKey.FriendsRemoveSelectedTemplate to "Eliminar ({count})",
    UiTextKey.ShareSendToFriend to "Enviar a un amigo",
    UiTextKey.ShareSentTemplate to "Enviado a {username}",
    UiTextKey.SettingsAccountTitle to "Cuenta",
    UiTextKey.SettingsAppearanceTitle to "Apariencia",
    UiTextKey.SettingsLearningTitle to "Aprendizaje",
    UiTextKey.SettingsAppearanceGuestDesc to "Solo se guarda en este dispositivo. Inicia sesión para conservarlo en tu cuenta.",
    UiTextKey.A11yShowPassword to "Mostrar contraseña",
    UiTextKey.A11yHidePassword to "Ocultar contraseña",
    UiTextKey.A11yLoading to "Cargando",
    UiTextKey.PermissionOpenSettings to "Abrir ajustes",
    UiTextKey.PermissionBlockedMessage to "Este permiso está desactivado. Abre Ajustes, ve a Permisos y actívalo.",
    UiTextKey.MicPermissionTitle to "Usar el micrófono",
    UiTextKey.NotifPermissionTitle to "¿Activar las notificaciones?",
    UiTextKey.NotifPermissionMessage to "Recibe un aviso cuando un amigo te envíe un mensaje, una solicitud de amistad o un " +
            "elemento compartido. Puedes desactivarlo cuando quieras en los ajustes del teléfono.",
    UiTextKey.ActionNotNow to "Ahora no",
    UiTextKey.OnboardingLanguageTitle to "Elige tu idioma",
    UiTextKey.OnboardingLanguageDesc to "La app mostrará sus textos en este idioma. Puedes cambiarlo más tarde en Configuración.",
    UiTextKey.OnboardingPageIndicator to "Página {current} de {total}",
    UiTextKey.ShopCoinsHowTitle to "Cómo ganar monedas",
    UiTextKey.ShopCoinsSpendLine to "• Gasta monedas aquí en más registros del historial y nuevos temas de color",
    UiTextKey.ErrSpeechTimedOut to "Se agotó el tiempo de reconocimiento. Inténtalo de nuevo.",
    UiTextKey.ErrSpeechNoMatch to "No se detectó voz. Habla con claridad e inténtalo de nuevo.",
    UiTextKey.ErrSpeechBadRequest to "Solicitud no válida. Revisa tus ajustes.",
    UiTextKey.ErrSpeechFailed to "Falló el reconocimiento de voz. Inténtalo de nuevo.",
    UiTextKey.ErrTranslationTimedOut to "Se agotó el tiempo de traducción. Inténtalo de nuevo.",
    UiTextKey.ErrServiceBusy to "Servicio no disponible temporalmente. Inténtalo más tarde.",
    UiTextKey.ErrTranslationUnavailable to "El servicio de traducción no está disponible. Reinicia la app e inténtalo de nuevo.",
    UiTextKey.ErrTranslationInvalidInput to "Entrada no válida. Revisa tu texto e inténtalo de nuevo.",
    UiTextKey.ErrTranslationFailed to "Falló la traducción. Inténtalo de nuevo.",
    UiTextKey.ErrLanguageNotSupported to "El idioma seleccionado no es compatible.",
    UiTextKey.ErrOcrNoText to "No se detectó texto en la imagen. Prueba con una imagen más nítida.",
    UiTextKey.ErrOcrLoadFailed to "No se pudo cargar la imagen. Inténtalo de nuevo.",
    UiTextKey.ErrOcrFailed to "Falló el reconocimiento de la imagen. Inténtalo de nuevo.",
    UiTextKey.ErrTtsFailed to "Falló la síntesis de voz. Inténtalo de nuevo.",
    UiTextKey.ErrTtsNoText to "No hay texto para leer.",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "Idiomas sin conexión",
    UiTextKey.OfflineLanguagesRowDesc to "Traduce texto escrito sin internet",
    UiTextKey.OfflineLanguagesIntro to "Descarga un idioma para traducir texto escrito sin internet. La voz y la lectura en voz " +
        "alta siguen necesitando internet.",
    UiTextKey.OfflineLangChinese to "Chino (cantonés, tradicional, simplificado)",
    UiTextKey.OfflineLangEnglishNote to "Necesario para todos los idiomas sin conexión",
    UiTextKey.OfflinePackSize to "Unos {size} MB",
    UiTextKey.OfflinePackDownload to "Descargar",
    UiTextKey.OfflinePackDownloading to "Descargando…",
    UiTextKey.OfflinePackWaitingWifi to "Esperando Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "Descargado",
    UiTextKey.OfflinePackFailed to "Error en la descarga",
    UiTextKey.OfflinePackDeleteTitle to "¿Eliminar {language}?",
    UiTextKey.OfflinePackDeleteMessage to "Puedes volver a descargarlo más tarde.",
    UiTextKey.OfflinePackDeleteFailed to "No se pudo eliminar el idioma. Inténtalo de nuevo.",
    UiTextKey.OfflineWifiOnly to "Descargar solo con Wi-Fi",
    UiTextKey.OfflineCantoneseNote to "Sin internet, el cantonés da chino escrito estándar con caracteres de Hong Kong, no " +
        "cantonés escrito.",
    UiTextKey.OfflineByGoogle to "Traducción sin conexión de Google",
    UiTextKey.OfflineNeedsInternet to "Necesita internet",
    UiTextKey.OfflinePackMissing to "Para traducir este par sin internet, descarga sus idiomas en Idiomas sin conexión.",
    UiTextKey.OfflineNeedSourceLanguage to "Sin internet, elige el idioma de origen.",
    UiTextKey.OfflineLanguageNotAvailable to "Sin internet, solo se pueden traducir inglés, chino y japonés.",
    UiTextKey.OfflineTranslationFailed to "La traducción sin conexión falló. Inténtalo de nuevo.",
    UiTextKey.HelpOfflineBody to "El texto escrito se puede traducir sin internet cuando descargas sus idiomas en Ajustes > " +
        "Idiomas sin conexión. Los resultados sin conexión son menos precisos y el cantonés da " +
        "chino escrito estándar. La voz y la lectura en voz alta siguen necesitando internet. " +
        "Traducción sin conexión de Google.",
    UiTextKey.OfflineWifiOnlyActiveNote to "Las descargas ya iniciadas conservan su ajuste; los cambios se aplican a las nuevas descargas.",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "Traducción de fotos",
    UiTextKey.PhotoReading to "Leyendo el texto…",
    UiTextKey.PhotoTranslating to "Traduciendo…",
    UiTextKey.PhotoShowTranslated to "Traducido",
    UiTextKey.PhotoShowOriginal to "Original",
    UiTextKey.PhotoTextList to "Lista de texto",
    UiTextKey.PhotoShowPhoto to "Mostrar foto",
    UiTextKey.PhotoTapHint to "Toca un bloque para copiarlo, escucharlo o guardarlo.",
    UiTextKey.PhotoTranslationLabel to "Traducción",
    UiTextKey.PhotoUseAllText to "Usar todo el texto en Traducir",
    UiTextKey.PhotoUseInTranslate to "Usar en Traducir",
    UiTextKey.PhotoSaveToHistory to "Guardar en el historial",
    UiTextKey.PhotoSavedToHistory to "Guardado en el historial",
    UiTextKey.PhotoSaveFailed to "No se pudo guardar. Inténtalo de nuevo.",
    UiTextKey.PhotoSaveNeedsLanguage to "Elige el idioma de origen para guardarlo.",
    UiTextKey.PhotoTranslateFailed to "No se pudo traducir esta foto. Inténtalo de nuevo.",
    UiTextKey.HelpPhotoBody to
        "Haz o elige una foto en Traducir para ver la traducción " +
        "sobre la propia foto. Cambia entre Traducido y Original, " +
        "pellizca para ampliar y toca un bloque para copiarlo, " +
        "escucharlo, guardarlo o usarlo. La lista de texto muestra " +
        "cada bloque como texto. El texto sobre fondos curvos o " +
        "recargados puede no cubrirse bien.",
)
