package com.translator.TalknLearn.model.ui

/**
 * Brazilian Portuguese (pt-BR) UI text map — Textos de interface em Português do Brasil.
 * All strings are hardcoded — no API translation required.
 * Order matches UiTextKey enum ordinal.
 */
val PtBrUiTexts: Map<UiTextKey, String> = mapOf(
    // Core UI
    UiTextKey.AzureRecognizeButton to "Usar microfone",
    UiTextKey.CopyButton to "Copiar",
    UiTextKey.SpeakScriptButton to "Ler original",
    UiTextKey.TranslateButton to "Traduzir",
    UiTextKey.CopyTranslationButton to "Copiar tradução",
    UiTextKey.SpeakTranslationButton to "Ler tradução",

    // Language labels
    UiTextKey.AppUiLanguageLabel to "Idioma do app",
    UiTextKey.DetectLanguageLabel to "Detectar idioma",
    UiTextKey.TranslateToLabel to "Traduzir para",

    // Language names
    UiTextKey.LangEnUs to "Inglês",
    UiTextKey.LangZhHk to "Cantonês",
    UiTextKey.LangJaJp to "Japonês",
    UiTextKey.LangZhCn to "Chinês (Simplificado)",
    UiTextKey.LangFrFr to "Francês",
    UiTextKey.LangDeDe to "Alemão",
    UiTextKey.LangKoKr to "Coreano",
    UiTextKey.LangEsEs to "Espanhol",
    UiTextKey.LangIdId to "Indonésio",
    UiTextKey.LangViVn to "Vietnamita",
    UiTextKey.LangThTh to "Tailandês",
    UiTextKey.LangFilPh to "Filipino",
    UiTextKey.LangMsMy to "Malaio",
    UiTextKey.LangPtBr to "Português",
    UiTextKey.LangItIt to "Italiano",
    UiTextKey.LangRuRu to "Russo",

    // Navigation
    UiTextKey.NavHistory to "Histórico",
    UiTextKey.NavLogin to "Entrar",
    UiTextKey.NavLogout to "Sair",
    UiTextKey.NavBack to "Voltar",
    UiTextKey.ActionCancel to "Cancelar",
    UiTextKey.ActionDelete to "Excluir",
    UiTextKey.ActionOpen to "Abrir",
    UiTextKey.ActionName to "Nomear",
    UiTextKey.ActionSave to "Salvar",
    UiTextKey.ActionConfirm to "Confirmar",


    // Speech
    UiTextKey.SpeechInputPlaceholder to "Digite aqui ou use o microfone...",

    // Pagination
    UiTextKey.PaginationPrevLabel to "Anterior",
    UiTextKey.PaginationNextLabel to "Próximo",
    UiTextKey.PaginationPageLabelTemplate to "Página {page} / {total}",

    // Toast
    UiTextKey.DisableText to "Entre para traduzir e salvar o histórico",

    // Error
    UiTextKey.ErrorRetryButton to "Tentar novamente",

    // Shop
    UiTextKey.ShopTitle to "Loja",
    UiTextKey.ShopCoinBalance to "Minhas moedas",
    UiTextKey.ShopHistoryExpansionTitle to "Expandir histórico",
    UiTextKey.ShopHistoryExpansionDesc to "Aumente o limite de histórico para ver mais traduções",
    UiTextKey.ShopCurrentLimit to "Limite atual: {limit} registros",
    UiTextKey.ShopMaxLimit to "Limite máximo:",
    UiTextKey.ShopBuyHistoryExpansion to "Comprar (+{increment} registros, {cost} moedas)",
    UiTextKey.ShopInsufficientCoins to "Moedas insuficientes",
    UiTextKey.ShopMaxLimitReached to "Limite máximo atingido",
    UiTextKey.ShopHistoryExpandedTitle to "Expandido com sucesso!",
    UiTextKey.ShopHistoryExpandedMessage to "Seu histórico agora é de {limit} registros! Você pode ver mais traduções!",
    UiTextKey.ShopColorPaletteTitle to "Temas de cores",
    UiTextKey.ShopColorPaletteDesc to "Escolha um tema de cores. 10 moedas cada",
    UiTextKey.ShopEntry to "Loja",

    // Voice settings
    UiTextKey.VoiceSettingsTitle to "Configurações de voz",
    UiTextKey.VoiceSettingsDesc to "Escolha a voz para cada idioma",

    // Instructions
    UiTextKey.SpeechInstructions to "Toque no microfone para reconhecimento de voz. Se a detecção automática não atualizar após trocar, toque em atualizar no canto superior direito",
    UiTextKey.HomeInstructions to "Selecione um recurso para começar",
    UiTextKey.ContinuousInstructions to "Escolha dois idiomas e inicie a conversa",

    // Home
    UiTextKey.HomeTitle to "Tradução Instantânea",
    UiTextKey.HelpTitle to "Ajuda",
    UiTextKey.SpeechTitle to "Tradução Rápida",
    UiTextKey.HomeStartButton to "Começar a traduzir",

    // Help
    UiTextKey.HelpCurrentTitle to "Recursos atuais",
    UiTextKey.HelpCautionTitle to "Atenção",
    UiTextKey.HelpCurrentFeatures to "Recursos atuais:\n" +
            "  • Tradução Rápida: reconhecimento de voz e tradução\n" +
            "  • Conversa Contínua: tradução de voz bilateral\n" +
            "  • Histórico: veja traduções anteriores\n" +
            "  • Materiais de Aprendizagem: crie vocabulário e quizzes\n\n" +
            "Tradução:\n" +
            "  • Reconhecimento de voz Azure AI\n" +
            "  • Serviço de Tradução Azure\n",
    UiTextKey.HelpCaution to "Atenção:\n" +
            "  • Reconhecimento de voz requer internet\n" +
            "  • Traduções em cache funcionam offline\n" +
            "  • Verifique traduções importantes com especialistas\n\n" +
            "Conta e dados:\n" +
            "  • Login necessário para histórico, aprendizagem e moedas\n" +
            "  • Armazenado com segurança no Firebase Firestore\n\n" +
            "Solução de problemas:\n" +
            "  • Se não funcionar, reinicie o app\n",
    UiTextKey.HelpNotesTitle to "Dicas",
    UiTextKey.HelpNotes to "💡 Dicas de uso:\n\n" +
            "Para melhores traduções:\n" +
            "  • Fale claramente em velocidade normal\n" +
            "  • Reduza ruído para melhor reconhecimento\n" +
            "  • Tradução rápida para frases curtas\n\n" +
            "Idioma do app:\n" +
            "  • Padrão: Inglês, outros via IA\n" +
            "  • Tradução manual para Cantonês\n" +
            "Atualizações e feedback:\n" +
            "  • Versão do app em Configurações → Sobre\n" +
            "  • Envie feedback em Configurações → Feedback\n",

    // Feedback
    UiTextKey.FeedbackTitle to "Feedback",
    UiTextKey.FeedbackDesc to "Obrigado! Compartilhe suas sugestões, bugs ou avaliações",
    UiTextKey.FeedbackMessagePlaceholder to "Digite seu feedback...",
    UiTextKey.FeedbackSubmitButton to "Enviar",
    UiTextKey.FeedbackSubmitting to "Enviando...",
    UiTextKey.FeedbackSuccessTitle to "Obrigado!",
    UiTextKey.FeedbackSuccessMessage to "Feedback enviado com sucesso. Obrigado!",
    UiTextKey.FeedbackErrorTitle to "Falha ao enviar",
    UiTextKey.FeedbackErrorMessage to "Falha ao enviar. Verifique a conexão e tente novamente",
    UiTextKey.FeedbackMessageRequired to "Mensagem de feedback obrigatória",

    // Continuous mode
    UiTextKey.ContinuousTitle to "Conversa Contínua",
    UiTextKey.ContinuousStartButton to "Iniciar conversa",
    UiTextKey.ContinuousStopButton to "Parar gravação",
    UiTextKey.ContinuousStartScreenButton to "Conversa Contínua",
    UiTextKey.ContinuousPersonALabel to "Falante A",
    UiTextKey.ContinuousPersonBLabel to "Falante B",
    UiTextKey.ContinuousCurrentStringLabel to "Texto atual:",
    UiTextKey.ContinuousSpeakerAName to "Pessoa A",
    UiTextKey.ContinuousSpeakerBName to "Pessoa B",
    UiTextKey.ContinuousTranslationSuffix to " · Tradução",
    UiTextKey.ContinuousPreparingMicText to "Preparando microfone...(não fale ainda)",
    UiTextKey.ContinuousTranslatingText to "Traduzindo...",

    // History
    UiTextKey.HistoryTitle to "Histórico",
    UiTextKey.HistoryTabDiscrete to "Tradução Rápida",
    UiTextKey.HistoryTabContinuous to "Conversa Contínua",
    UiTextKey.HistoryNoContinuousSessions to "Nenhuma sessão de conversa ainda",
    UiTextKey.HistoryNoDiscreteRecords to "Nenhuma tradução ainda",
    UiTextKey.DialogDeleteRecordTitle to "Excluir registro?",
    UiTextKey.DialogDeleteRecordMessage to "Esta ação não pode ser desfeita",
    UiTextKey.DialogDeleteSessionTitle to "Excluir sessão?",
    UiTextKey.DialogDeleteSessionMessage to "Todos os registros nesta sessão serão excluídos. Não pode ser desfeito",
    UiTextKey.HistoryDeleteSessionButton to "Excluir",
    UiTextKey.HistoryNameSessionTitle to "Nomear",
    UiTextKey.HistorySessionNameLabel to "Nome da sessão",
    UiTextKey.HistorySessionTitleTemplate to "Sessão {id}",
    UiTextKey.HistoryItemsCountTemplate to "{count} registros",

    // Filter
    UiTextKey.FilterDropdownDefault to "Todos os idiomas",
    UiTextKey.FilterTitle to "Filtrar histórico",
    UiTextKey.FilterLangDrop to "Idioma",
    UiTextKey.FilterKeyword to "Palavra-chave",
    UiTextKey.FilterApply to "Aplicar",
    UiTextKey.FilterCancel to "Cancelar",
    UiTextKey.FilterClear to "Limpar filtro",
    UiTextKey.FilterHistoryScreenTitle to "Filtro",

    // Auth
    UiTextKey.AuthLoginTitle to "Entrar",
    UiTextKey.AuthRegisterTitle to "Registrar (Suspenso)",
    UiTextKey.AuthLoginHint to "Use seu e-mail e senha registrados",
    UiTextKey.AuthRegisterRules to "Registro suspenso durante o desenvolvimento\nAviso: A senha não pode ser recuperada se o e-mail estiver errado\n" +
            "Regras de registro:\n" +
            "• Formato de e-mail válido (ex: nome@exemplo.com)\n" +
            "• Senha com pelo menos 8 caracteres\n" +
            "• Confirmação de senha deve coincidir",
    UiTextKey.AuthEmailLabel to "E-mail",
    UiTextKey.AuthPasswordLabel to "Senha",
    UiTextKey.AuthConfirmPasswordLabel to "Confirmar senha",
        UiTextKey.AuthLoginButton to "Entrar",
        UiTextKey.AuthGoogleSignInButton to "Fazer login com o Google",
    UiTextKey.AuthRegisterButton to "Registrar",
    UiTextKey.AuthToggleToRegister to "Não tem conta? Registre-se (Suspenso)",
    UiTextKey.AuthToggleToLogin to "Já tem conta? Entre",
    UiTextKey.AuthErrorPasswordsMismatch to "As senhas não coincidem",
    UiTextKey.AuthErrorPasswordTooShort to "Senha precisa de pelo menos 8 caracteres",
    UiTextKey.AuthRegistrationDisabled to "Registro suspenso durante o desenvolvimento",
    UiTextKey.AuthResetEmailSent to "E-mail de redefinição enviado (se a conta existir). Verifique sua caixa de entrada",

    // Password reset
    UiTextKey.ForgotPwText to "Esqueceu a senha?",
    UiTextKey.ResetPwTitle to "Redefinir senha",
    UiTextKey.ResetPwText to "Digite o e-mail da conta. Enviaremos um link de redefinição\nCertifique-se de que o e-mail foi registrado\n",
    UiTextKey.ResetSendingText to "Enviando...",
    UiTextKey.ResetSendText to "Enviar e-mail de redefinição",

    // Settings
    UiTextKey.SettingsTitle to "Configurações",
    UiTextKey.SettingsPrimaryLanguageTitle to "Idioma principal",
    UiTextKey.SettingsPrimaryLanguageDesc to "Usado para descrições e guias de aprendizagem",
    UiTextKey.SettingsPrimaryLanguageLabel to "Idioma principal",
    UiTextKey.SettingsFontSizeTitle to "Tamanho da fonte",
    UiTextKey.SettingsFontSizeDesc to "Ajuste o tamanho da fonte (sincronizado entre dispositivos)",
    UiTextKey.SettingsScaleTemplate to "Escala: {pct}%",
    UiTextKey.SettingsColorCostTemplate to "{cost} moedas",
    UiTextKey.SettingsColorSelectButton to "Selecionar",
    UiTextKey.SettingsColorInUse to "Em uso",
    UiTextKey.SettingsPreviewHeadline to "Título: Texto grande",
    UiTextKey.SettingsPreviewBody to "Corpo: Texto normal",
    UiTextKey.SettingsPreviewLabel to "Rótulo: Texto pequeno",
    UiTextKey.SettingsAboutTitle to "Sobre",
    UiTextKey.SettingsAppVersion to "Talk & Learn Translator v",
    UiTextKey.SettingsSyncInfo to "Conectado. Configurações salvas e sincronizadas automaticamente",
    UiTextKey.SettingsThemeTitle to "Tema",
    UiTextKey.SettingsThemeSystem to "Sistema",
    UiTextKey.SettingsThemeLight to "Claro",
    UiTextKey.SettingsThemeDark to "Escuro",
    UiTextKey.SettingsThemeScheduled to "Agendado",
    UiTextKey.SettingsResetPW to "Redefinir senha",
    UiTextKey.SettingsNotLoggedInWarning to "Entre para ver as configurações da conta. O idioma do app pode ser alterado sem login",
    UiTextKey.SettingsVoiceLanguageLabel to "Idioma",
    UiTextKey.SettingsVoiceSelectLabel to "Voz",
    UiTextKey.SettingsVoiceDefault to "Padrão",

    // Learning
    UiTextKey.LearningTitle to "Aprendizagem",
    UiTextKey.LearningHintCount to "(*) Contagem = traduções envolvendo este idioma",
    UiTextKey.LearningErrorTemplate to "Erro: %s",
    UiTextKey.LearningGenerate to "Gerar",
    UiTextKey.LearningRegenerate to "Regenerar",
    UiTextKey.LearningGenerating to "Gerando...",
    UiTextKey.LearningSheetTitleTemplate to "Material de aprendizagem {speclanguage}",
    UiTextKey.LearningSheetPrimaryTemplate to "Idioma principal: {speclanguage}",
    UiTextKey.LearningSheetHistoryCountTemplate to "Contagem atual: {nowCount} (na geração: {savedCount})",
    UiTextKey.LearningSheetNoContent to "Sem conteúdo",
    UiTextKey.LearningSheetRegenerate to "Regenerar",
    UiTextKey.LearningSheetGenerating to "Gerando...",
    UiTextKey.LearningSheetWhatIsThisTitle to "📚 O que é isto?",
    UiTextKey.LearningSheetWhatIsThisDesc to "Materiais de aprendizagem são gerados do seu histórico de traduções. Incluem vocabulário, definições, exemplos e notas gramaticais. Teste seu conhecimento com quizzes!",
    UiTextKey.LearningRegenBlockedTitle to "Não é possível regenerar",
    UiTextKey.LearningRegenBlockedMessage to "Necessário pelo menos 5 registros adicionais para regenerar. Ainda precisa de {needed}",
    UiTextKey.LearningRegenInfoTitle to "Regras de regeneração",
    UiTextKey.LearningRegenInfoMessage to "Regenerar materiais:\n\n• Primeira vez: a qualquer momento\n• Regenerar: precisa de mais 5 registros\n\nO botão ficará verde quando pronto. Se estiver cinza, faça mais traduções!\n\n💡 Dica: Se a contagem não atualizar, reinicie o app",

    // Quiz
    UiTextKey.QuizTitleTemplate to "Quiz: {language}",
    UiTextKey.QuizGenerateButton to "🔄 Gerar quiz",
    UiTextKey.QuizGenerating to "⏳ Gerando...",
    UiTextKey.QuizBlocked to "🚫 Bloqueado",
    UiTextKey.QuizWait to "⏳ Aguarde...",
    UiTextKey.QuizCanEarnCoins to "🪙 Pode ganhar moedas!",
    UiTextKey.QuizCancelButton to "Cancelar",
    UiTextKey.QuizPreviousButton to "Anterior",
    UiTextKey.QuizNextButton to "Próximo",
    UiTextKey.QuizSubmitButton to "Enviar",
    UiTextKey.QuizRetakeButton to "Refazer",
    UiTextKey.QuizBackButton to "Voltar",
    UiTextKey.QuizLoadingText to "Carregando quiz...",
    UiTextKey.QuizGeneratingText to "Gerando quiz...",
    UiTextKey.QuizNoMaterialsTitle to "Nenhum material encontrado",
    UiTextKey.QuizNoMaterialsMessage to "Gere materiais de aprendizagem primeiro antes de tentar o quiz",
    UiTextKey.QuizErrorTitle to "⚠️ Erro no quiz",
    UiTextKey.QuizErrorSuggestion to "Sugestão: Use o botão acima para gerar o quiz",
    UiTextKey.QuizCompletedTitle to "Quiz concluído!",
    UiTextKey.QuizAnswerReviewTitle to "Revisão de respostas",
    UiTextKey.QuizYourAnswerTemplate to "Sua resposta: {Answer}",
    UiTextKey.QuizCorrectAnswerTemplate to "Resposta correta: {Answer}",
    UiTextKey.QuizQuestionTemplate to "Pergunta {current} / {total}",
    UiTextKey.QuizAnotherGenInProgress to "⏳ Outra geração em andamento. Aguarde",
    UiTextKey.QuizCoinRulesTitle to "🪙 Regras de moedas",
    UiTextKey.QuizCoinRulesHowToEarn to "✅ Como ganhar:",
    UiTextKey.QuizCoinRulesRequirements to "Requisitos:",
    UiTextKey.QuizCoinRulesCurrentStatus to "Status atual:",
    UiTextKey.QuizCoinRulesCanEarn to "• ✅ Você pode ganhar moedas no próximo quiz!",
    UiTextKey.QuizCoinRulesNeedMoreTemplate to "• Precisa de mais {count} para moedas",
    UiTextKey.QuizCoinRule1Coin to "• 1 moeda por resposta correta",
    UiTextKey.QuizCoinRuleFirstAttempt to "• Apenas a primeira tentativa conta",
    UiTextKey.QuizCoinRuleMatchMaterials to "• Quiz deve corresponder aos materiais",
    UiTextKey.QuizCoinRulePlus10 to "• Pelo menos 10 registros adicionais desde a última recompensa",
    UiTextKey.QuizCoinRuleNoDelete to "• Moedas não são devolvidas se registros forem excluídos",
    UiTextKey.QuizCoinRuleMaterialsTemplate to "• Material: {count} registros",
    UiTextKey.QuizCoinRuleQuizTemplate to "• Quiz: {count} registros",
    UiTextKey.QuizCoinRuleGotIt to "Entendi!",
    UiTextKey.QuizRegenConfirmTitle to "🔄 Regenerar quiz?",
    UiTextKey.QuizRegenCanEarnCoins to "✅ Pode ganhar moedas neste quiz! (apenas primeira tentativa)",
    UiTextKey.QuizRegenCannotEarnCoins to "⚠️ Não pode ganhar moedas neste quiz",
    UiTextKey.QuizRegenNeedMoreTemplate to "Precisa de mais {count} traduções para se qualificar (mais 10 desde a última recompensa)",
    UiTextKey.QuizRegenReminder to "Dica: Pode praticar e refazer, mas moedas apenas na primeira tentativa com registros suficientes",
    UiTextKey.QuizRegenGenerateButton to "Gerar",
    UiTextKey.QuizCoinsEarnedTitle to "✨ Moedas ganhas!",
    UiTextKey.QuizCoinsEarnedMessageTemplate to "Parabéns! Você ganhou {Coins} moedas!",
    UiTextKey.QuizCoinsRule1 to "• 1 moeda por resposta correta na primeira tentativa",
    UiTextKey.QuizCoinsRule2 to "• Sem moedas em tentativas subsequentes",
    UiTextKey.QuizCoinsRule3 to "• Novo quiz requer mais 10 registros",
    UiTextKey.QuizCoinsRule4 to "• Quiz deve corresponder aos materiais",
    UiTextKey.QuizCoinsRule5 to "• Moedas fazem parte do histórico",
    UiTextKey.QuizCoinsGreatButton to "Ótimo!",
    UiTextKey.QuizRecordsLabel to "Registros",

    // History coins

    // History info
    UiTextKey.HistoryInfoTitle to "Informações do histórico",
    UiTextKey.HistoryInfoLimitMessage to "O histórico mostra os {limit} registros mais recentes. Expanda na loja!",
    UiTextKey.HistoryInfoOlderRecordsMessage to "Registros antigos são mantidos mas ocultados para desempenho",
    UiTextKey.HistoryInfoFavoritesMessage to "Se quiser guardar uma tradução, toque em ❤️ para salvar nos favoritos",
    UiTextKey.HistoryInfoViewFavoritesMessage to "Veja os salvos em Configurações → Favoritos",
    UiTextKey.HistoryInfoFilterMessage to "Use o filtro para pesquisar nos {limit} registros exibidos",
    UiTextKey.HistoryInfoGotItButton to "Entendi",

    // Word bank
    UiTextKey.WordBankTitle to "Banco de palavras",
    UiTextKey.WordBankSelectLanguage to "Selecione um idioma para ver ou gerar banco de palavras:",
    UiTextKey.WordBankNoHistory to "Nenhum histórico de tradução ainda",
    UiTextKey.WordBankNoHistoryHint to "Comece a traduzir para criar seu banco de palavras!",
    UiTextKey.WordBankWordsCount to "Palavras",
    UiTextKey.WordBankGenerating to "Gerando...",
    UiTextKey.WordBankGenerate to "Gerar banco de palavras",
    UiTextKey.WordBankRefresh to "🔄 Atualizar banco",
    UiTextKey.WordBankEmpty to "Banco de palavras vazio",
    UiTextKey.WordBankEmptyHint to "Toque acima para gerar do histórico",
    UiTextKey.WordBankExample to "Exemplo:",
    UiTextKey.WordBankDifficulty to "Nível:",
    UiTextKey.WordBankFilterNoResults to "Nenhuma palavra corresponde ao filtro",
    UiTextKey.WordBankRegenInfoTitle to "Regras de atualização",
    UiTextKey.WordBankRegenInfoMessage to "Atualizar banco de palavras:\n\n• Primeira vez: a qualquer momento\n• Atualizar: precisa de mais 20 registros\n\nO botão ficará verde quando pronto. Se estiver cinza, faça mais traduções!\n\n💡 Dica: Se a contagem não atualizar, reinicie o app",

    // Dialogs
    UiTextKey.DialogLogoutTitle to "Sair?",
    UiTextKey.DialogLogoutMessage to "Será necessário entrar novamente para traduzir e ver o histórico",
    UiTextKey.DialogGenerateOverwriteTitle to "Substituir material?",
    UiTextKey.DialogGenerateOverwriteMessageTemplate to "O material atual será substituído\nGerar material para {speclanguage}?",

    // Profile
    UiTextKey.ProfileTitle to "Perfil",
    UiTextKey.ProfileUsernameLabel to "Nome de usuário",
    UiTextKey.ProfileUsernameHint to "Digite o nome de usuário",
    UiTextKey.ProfileUpdateButton to "Atualizar perfil",

    // Account deletion
    UiTextKey.AccountDeleteTitle to "Excluir conta",
    UiTextKey.AccountDeleteWarning to "⚠️ Permanente e irreversível!",
    UiTextKey.AccountDeleteConfirmMessage to "Todos os dados serão excluídos permanentemente: histórico, banco de palavras, materiais, configurações. Digite sua senha para confirmar",
    UiTextKey.AccountDeletePasswordLabel to "Senha",
        UiTextKey.AccountDeleteButton to "Excluir minha conta e dados",

    // Favorites
    UiTextKey.FavoritesTitle to "Favoritos",
    UiTextKey.FavoritesEmpty to "Nenhum favorito ainda",
    UiTextKey.FavoritesTabRecords to "Registros",
    UiTextKey.FavoritesTabSessions to "Sessões",
    UiTextKey.FavoritesSessionsEmpty to "Nenhuma sessão favorita",
    UiTextKey.FavoritesSessionItemsTemplate to "{count} mensagens",

    // Custom words
    UiTextKey.CustomWordsTitle to "Palavras personalizadas",
    UiTextKey.CustomWordsAdd to "Adicionar palavra",
    UiTextKey.CustomWordsEdit to "Editar palavra",
    UiTextKey.CustomWordsDelete to "Excluir palavra",
    UiTextKey.CustomWordsOriginalLabel to "Original",
    UiTextKey.CustomWordsTranslatedLabel to "Tradução",
    UiTextKey.CustomWordsPronunciationLabel to "Pronúncia (opcional)",
    UiTextKey.CustomWordsExampleLabel to "Exemplo (opcional)",
    UiTextKey.CustomWordsOriginalLanguageLabel to "Idioma original",
    UiTextKey.CustomWordsTranslationLanguageLabel to "Idioma da tradução",
    UiTextKey.CustomWordsSaveButton to "Salvar",
    UiTextKey.CustomWordsCancelButton to "Cancelar",

    // Language detection
    UiTextKey.LanguageDetectAuto to "Detecção automática",

    // Image recognition
    UiTextKey.ImageRecognitionButton to "Escanear texto da imagem",
    UiTextKey.ImageRecognitionAccuracyWarning to "⚠️ Aviso: O reconhecimento de texto pode não ser totalmente preciso. Revise o texto detectado. " +
            "Suporta Latim (Inglês, etc.), Chinês, Japonês e Coreano",

    // Cache

    // Auto theme
    UiTextKey.SettingsAutoThemePreview to "O tema mudará automaticamente conforme o horário definido",

    // Offline mode
    UiTextKey.OfflineSyncPending to "Alterações serão sincronizadas quando online",

    // Image capture
    UiTextKey.ImageSourceTitle to "Escolha a fonte da imagem",
    UiTextKey.ImageSourceCamera to "Tirar foto",
    UiTextKey.ImageSourceGallery to "Escolher da galeria",
    UiTextKey.ImageSourceCancel to "Cancelar",
    UiTextKey.CameraCaptureContentDesc to "Tirar foto",

    // Friends
    UiTextKey.FriendsTitle to "Amigos",
    UiTextKey.FriendsSearchTitle to "Buscar usuário",
    UiTextKey.FriendsSearchPlaceholder to "Nome de usuário ou ID...",
    UiTextKey.FriendsSearchNoResults to "Nenhum usuário encontrado",
    UiTextKey.FriendsRequestsSection to "Solicitações ({count})",
    UiTextKey.FriendsSectionTitle to "Amigos ({count})",
    UiTextKey.FriendsAcceptButton to "Aceitar",
    UiTextKey.FriendsRejectButton to "Recusar",
    UiTextKey.FriendsSendRequestButton to "Adicionar",
    UiTextKey.FriendsCloseButton to "Fechar",
    UiTextKey.FriendsCancelButton to "Cancelar",
    UiTextKey.FriendsRemoveConfirm to "Remover",
    UiTextKey.FriendsNewRequestsTemplate to "{count} novas solicitações!",
    UiTextKey.FriendsSentRequestsSection to "Enviadas ({count})",
    UiTextKey.FriendsPendingStatus to "Pendente",
    UiTextKey.FriendsCancelRequestButton to "Cancelar solicitação",
    UiTextKey.FriendsDeleteModeButton to "Excluir amigos",
    UiTextKey.FriendsDeleteMultipleTitle to "Excluir amigos",
    UiTextKey.FriendsDeleteMultipleMessage to "Excluir {count} amigos selecionados?",
    UiTextKey.FriendsSearchMinChars3 to "Digite pelo menos 3 caracteres para nome",
    UiTextKey.FriendsSearchByUserIdHint to "Ou busque exatamente pelo User ID",
    UiTextKey.FriendsStatusAlreadyFriends to "Já são amigos",
    UiTextKey.FriendsStatusRequestSent to "Enviada — aguardando resposta",
    UiTextKey.FriendsStatusRequestReceived to "Este usuário enviou uma solicitação para você",

    // Chat
    UiTextKey.ChatTitle to "Conversa com {username}",
    UiTextKey.ChatInputPlaceholder to "Digite uma mensagem...",
    UiTextKey.ChatSendButton to "Enviar",
    UiTextKey.ChatEmpty to "Nenhuma mensagem ainda. Inicie a conversa!",
    UiTextKey.ChatUnreadBadge to "{count} não lidas",
    UiTextKey.ChatTranslateButton to "Traduzir",
    UiTextKey.ChatTranslateDialogTitle to "Traduzir chat",
    UiTextKey.ChatTranslateDialogMessage to "Traduzir mensagens do amigo para seu idioma? Cada mensagem será detectada e traduzida automaticamente",
    UiTextKey.ChatTranslateConfirm to "Traduzir tudo",
    UiTextKey.ChatShowOriginal to "Mostrar original",
    UiTextKey.ChatShowTranslation to "Mostrar tradução",
    UiTextKey.ChatTranslatedLabel to "Traduzido",

    // Sharing
    UiTextKey.ShareInboxTitle to "Caixa de compartilhamento",
    UiTextKey.ShareInboxEmpty to "Nenhum compartilhamento ainda. Amigos podem compartilhar palavras e materiais!",
    UiTextKey.ShareWordButton to "Compartilhar palavra",
    UiTextKey.ShareMaterialButton to "Compartilhar material",
    UiTextKey.ShareSelectFriendTitle to "Selecionar amigo",
    UiTextKey.ShareSelectFriendMessage to "Selecione um amigo para compartilhar:",
    UiTextKey.ShareSuccess to "Compartilhado com sucesso!",
    UiTextKey.ShareDismissButton to "Rejeitar",
    UiTextKey.ShareTypeWord to "Palavra",
    UiTextKey.ShareTypeLearningSheet to "Material de aprendizagem",
    UiTextKey.ShareReceivedFrom to "De: {username}",
    UiTextKey.ShareNewItemsTemplate to "{count} novos itens!",
    UiTextKey.ShareViewFullMaterial to "Toque em \"Ver\" para visualizar o material completo",
    UiTextKey.ShareDeleteItemTitle to "Excluir item",
    UiTextKey.ShareDeleteItemMessage to "Excluir este item compartilhado? Não pode ser desfeito",
    UiTextKey.ShareDeleteButton to "Excluir",
    UiTextKey.ShareViewButton to "Ver",
    UiTextKey.ShareItemNotFound to "Item não encontrado",
    UiTextKey.ShareNoContent to "Sem conteúdo no material",
    UiTextKey.ShareSaveToSelf to "Salvar na própria caixa",
    UiTextKey.ShareSavedToSelf to "Salvo na sua caixa!",

    // My profile
    UiTextKey.MyProfileTitle to "Meu perfil",
    UiTextKey.MyProfileUserId to "User ID",
    UiTextKey.MyProfileUsername to "Nome de usuário",
    UiTextKey.MyProfileCopyUserId to "Copiar ID",
    UiTextKey.MyProfileCopyUsername to "Copiar nome de usuário",
    UiTextKey.MyProfileShare to "Compartilhar perfil",
    UiTextKey.MyProfileCopied to "Copiado!",
    UiTextKey.MyProfilePrimaryLanguage to "Idioma principal",
    UiTextKey.MyProfileLearningLanguages to "Idiomas em aprendizagem",

    // Friends info/empty
    UiTextKey.FriendsInfoTitle to "Página de amigos",
    UiTextKey.FriendsInfoMessage to "• Deslize para atualizar lista, solicitações e status\n" +
            "• Toque no card para abrir chat\n" +
            "• Ponto vermelho (●) para mensagens não lidas; ✓✓ para todas lidas\n" +
            "• 📥 para caixa de compartilhamento; ✓✓ para limpar badges\n" +
            "• 🚫 para bloquear — remove amigo e bloqueia interações\n" +
            "• Bloquear também apaga o histórico de chat\n" +
            "• Ícone de lixeira para modo de exclusão\n" +
            "• Remover amigo apaga todas as mensagens\n" +
            "• Ícone de busca para procurar por nome ou ID\n" +
            "• Notificações desativadas por padrão — ative em Configurações\n",
    UiTextKey.FriendsEmptyTitle to "Nenhum amigo ainda",
    UiTextKey.FriendsEmptyMessage to "Toque em \"Adicionar amigo\" para buscar por nome ou ID\n",
    UiTextKey.FriendsInfoGotItButton to "Entendi",

    // Learning info/empty
    UiTextKey.LearningInfoTitle to "Página de aprendizagem",
    UiTextKey.LearningInfoMessage to "• Deslize para atualizar a lista\n" +
            "• Cada card mostra idioma e contagem\n" +
            "• \"Gerar\" para materiais (grátis na primeira vez)\n" +
            "• Regenerar precisa de 5 registros adicionais\n" +
            "• Botão de material para abrir o gerado\n" +
            "• Após gerar material, pode fazer quiz",
    UiTextKey.LearningEmptyMessage to "Comece a traduzir para criar registros\n" +
            "Materiais são gerados do histórico\n" +
            "Após traduzir, deslize para atualizar",
    UiTextKey.LearningInfoGotItButton to "Entendi",

    // Word bank info/empty
    UiTextKey.WordBankInfoTitle to "Página do banco de palavras",
    UiTextKey.WordBankInfoMessage to "• Deslize para atualizar a lista de idiomas\n" +
            "• Selecione um idioma para ver ou gerar\n" +
            "• Banco de palavras gerado do histórico\n" +
            "• Atualizar precisa de 20 registros adicionais\n" +
            "• Adicione palavras personalizadas manualmente\n" +
            "• Compartilhe palavras com amigos",
    UiTextKey.WordBankInfoGotItButton to "Entendi",

    // Shared inbox info
    UiTextKey.ShareInboxInfoTitle to "Caixa de compartilhamento",
    UiTextKey.ShareInboxInfoMessage to "• Deslize para atualizar a caixa\n" +
            "• Compartilhamentos de amigos aparecem aqui\n" +
            "• Aceite ou rejeite palavras\n" +
            "• \"Ver\" para materiais e quizzes\n" +
            "• Ponto vermelho (●) para itens novos/não lidos\n" +
            "• Confirmação antes de rejeitar palavras compartilhadas",
    UiTextKey.ShareInboxInfoGotItButton to "Entendi",

    // Profile visibility
    UiTextKey.MyProfileVisibilityLabel to "Visibilidade do perfil",
    UiTextKey.MyProfileVisibilityPublic to "Público",
    UiTextKey.MyProfileVisibilityPrivate to "Privado",
    UiTextKey.MyProfileVisibilityDescription to "Público: Qualquer um pode buscar e adicionar você\nPrivado: Não aparece nas buscas",

    // Shared word dismiss
    UiTextKey.ShareDismissWordTitle to "Rejeitar palavra",
    UiTextKey.ShareDismissWordMessage to "Rejeitar palavra compartilhada? Não pode ser desfeito",

    // Shared inbox sheet label

    // Accessibility
    UiTextKey.AccessibilityDismiss to "Dispensar",
    UiTextKey.AccessibilityWordBankExists to "Banco de palavras existe",

    // Settings hardcoded
    UiTextKey.SettingsTesterFeedback to "PT-BR.Feedback",

    // Friends notification settings
    UiTextKey.FriendsNotifSettingsButton to "Configurações de notificação",
    UiTextKey.FriendsNotifSettingsTitle to "Configurações de notificação",
    UiTextKey.FriendsNotifNewMessages to "Novas mensagens de chat",
    UiTextKey.FriendsNotifFriendRequests to "Solicitações aceitas",
    UiTextKey.FriendsNotifRequestAccepted to "Solicitações aprovadas",
    UiTextKey.FriendsNotifSharedInbox to "Novos itens compartilhados",

    // In-app badge settings
    UiTextKey.InAppBadgeSectionTitle to "Badges no app (pontos vermelhos)",
    UiTextKey.InAppBadgeMessages to "Badge de mensagens não lidas",
    UiTextKey.InAppBadgeFriendRequests to "Badge de solicitações de amizade",
    UiTextKey.InAppBadgeSharedInbox to "Badge da caixa de compartilhamento",

    // Error messages

    // Learning progress
    UiTextKey.LearningProgressNeededTemplate to "Precisa de mais {needed} traduções para gerar material",

    // Speech shortcut
    UiTextKey.SpeechSwitchToConversation to "Mudar para conversa contínua →",

    // Chat clear
    UiTextKey.ChatClearConversationTitle to "Limpar conversa",
    UiTextKey.ChatClearConversationMessage to "Ocultar todas as mensagens? Permanecerão ocultas ao reabrir. Não afeta a outra pessoa",
    UiTextKey.ChatClearConversationConfirm to "Limpar tudo",
    UiTextKey.ChatClearConversationSuccess to "Conversa limpa",

    // Block user
    UiTextKey.BlockUserButton to "Bloquear",
    UiTextKey.BlockUserTitle to "Bloquear este usuário?",
    UiTextKey.BlockUserMessage to "Bloquear {username}? Será removido da lista e bloqueado de interagir",
    UiTextKey.BlockUserConfirm to "Bloquear",
    UiTextKey.BlockedUsersTitle to "Usuários bloqueados",
    UiTextKey.BlockedUsersEmpty to "Nenhum usuário bloqueado",
    UiTextKey.UnblockUserButton to "Desbloquear",
    UiTextKey.UnblockUserTitle to "Desbloquear?",
    UiTextKey.UnblockUserMessage to "Desbloquear {username}? Poderão enviar solicitações novamente",
    UiTextKey.BlockedUsersManageButton to "Gerenciar bloqueados",

    // Friend request note
    UiTextKey.FriendsRequestNoteLabel to "Nota da solicitação (opcional)",
    UiTextKey.FriendsRequestNotePlaceholder to "Adicionar nota breve...",

    // Generation banners
    UiTextKey.GenerationBannerSheet to "Material pronto! Toque para abrir",
    UiTextKey.GenerationBannerWordBank to "Banco de palavras pronto! Toque para ver",
    UiTextKey.GenerationBannerQuiz to "Quiz pronto! Toque para começar",

    // Notification settings quick link

    // Language name for Traditional Chinese
    UiTextKey.LangZhTw to "Chinês (Tradicional)",

    // Help extra sections
    UiTextKey.HelpFriendSystemTitle to "Sistema de amigos",
    UiTextKey.HelpFriendSystemBody to "• Busque amigos por nome ou ID\n" +
            "• Envie, aceite ou recuse solicitações\n" +
            "• Converse diretamente com tradução\n" +
            "• Compartilhe palavras e materiais de aprendizagem\n" +
            "• Gerencie conteúdo compartilhado na caixa\n" +
            "• Ponto vermelho (●) para conteúdo novo/não lido\n" +
            "• Deslize para baixo para atualizar",
    UiTextKey.HelpProfileVisibilityTitle to "Visibilidade do perfil",
    UiTextKey.HelpProfileVisibilityBody to "• Configure perfil como público ou privado em Configurações\n" +
            "• Público: Qualquer um pode buscar você\n" +
            "• Privado: Não aparece nas buscas\n" +
            "• Use privado: compartilhe ID para ser adicionado",
    UiTextKey.HelpColorPalettesTitle to "Temas e moedas",
    UiTextKey.HelpColorPalettesBody to "• 1 tema grátis: Sky Blue (padrão)\n" +
            "• 10 temas desbloqueáveis por 10 moedas cada\n" +
            "• Ganhe moedas nos quizzes\n" +
            "• Use moedas para temas e expansão de histórico\n" +
            "• Tema automático: claro 6-18, escuro 18-6",
    UiTextKey.HelpPrivacyTitle to "Privacidade e dados",
    UiTextKey.HelpPrivacyBody to "• Voz usada apenas para reconhecimento, não armazenada permanentemente\n" +
            "• OCR processado no dispositivo (seguro)\n" +
            "• Pode excluir conta e dados a qualquer momento\n" +
            "• Modo privado: não aparece nas buscas\n" +
            "• Todos os dados sincronizados com segurança no Firebase",
    UiTextKey.HelpAppVersionTitle to "Versão do app",
    UiTextKey.HelpAppVersionNotes to "• Limite de histórico: 30 a 60 registros (expanda com moedas)\n" +
            "• Nomes de usuário únicos — mude para liberar o antigo\n" +
            "• Logout automático em atualizações de segurança\n" +
            "• Todas as traduções via Azure AI",

    // Onboarding
    UiTextKey.OnboardingPage1Title to "Tradução Instantânea",
    UiTextKey.OnboardingPage1Desc to "Tradução rápida para frases curtas. Conversa contínua para discussões bilaterais",
    UiTextKey.OnboardingPage2Title to "Aprenda vocabulário",
    UiTextKey.OnboardingPage2Desc to "Crie listas de palavras e quizzes do histórico",
    UiTextKey.OnboardingPage3Title to "Conecte-se com amigos",
    UiTextKey.OnboardingPage3Desc to "Converse, compartilhe palavras e aprenda juntos",
    UiTextKey.OnboardingSkipButton to "Pular",
    UiTextKey.OnboardingNextButton to "Próximo",
    UiTextKey.OnboardingGetStartedButton to "Começar",

    // Home welcome
    UiTextKey.HomeWelcomeBack to "👋 Bem-vindo de volta, {name}!",

    // Chat labels
    UiTextKey.ChatUsernameLabel to "Usuário:",
    UiTextKey.ChatUserIdLabel to "User ID:",
    UiTextKey.ChatLearningLabel to "Aprendendo:",
    UiTextKey.ChatBlockedMessage to "Não é possível enviar mensagem para este usuário",

    // Custom word bank
    UiTextKey.CustomWordsSearchPlaceholder to "Buscar",
    UiTextKey.CustomWordsEmptyState to "Nenhuma palavra personalizada ainda",
    UiTextKey.CustomWordsEmptyHint to "Toque em + para adicionar palavra",
    UiTextKey.CustomWordsNoSearchResults to "Nenhuma palavra encontrada",

    // Word bank records count
    UiTextKey.WordBankRecordsCountTemplate to "{count} registros",

    // Blocked user ID
    UiTextKey.BlockedUserIdTemplate to "ID: {id}…",

    // Profile extra
    UiTextKey.ProfileEmailTemplate to "E-mail: {email}",
    UiTextKey.ProfileUsernameHintFull to "Nome de usuário para amigos (3–20 caracteres, letras/números/_)",

    // Voice settings
    UiTextKey.VoiceSettingsNoOptions to "Sem opções de voz para este idioma",

    // Login
    UiTextKey.AuthUpdatedLoginAgain to "App atualizado. Por favor entre novamente",

    // Favorites limit/info
    UiTextKey.FavoritesLimitTitle to "Limite de favoritos atingido",
    UiTextKey.FavoritesLimitMessage to "Máximo de 20 favoritos. Exclua outros para adicionar",
    UiTextKey.FavoritesLimitGotIt to "Entendi",
    UiTextKey.FavoritesInfoTitle to "Informações de favoritos",
    UiTextKey.FavoritesInfoMessage to "Máximo de 20 favoritos (registros e sessões). Limitado para carga do banco de dados. Exclua para adicionar novos",
    UiTextKey.FavoritesInfoGotIt to "Entendi",

    // Primary language cooldown
    UiTextKey.SettingsPrimaryLanguageCooldownTitle to "Não pode ser alterado",
    UiTextKey.SettingsPrimaryLanguageCooldownMessage to "O idioma principal pode ser alterado a cada 30 dias. Faltam {days} dias",
    UiTextKey.SettingsPrimaryLanguageCooldownMessageHours to "O idioma principal pode ser alterado a cada 30 dias. Faltam {hours} horas",
    UiTextKey.SettingsPrimaryLanguageConfirmTitle to "Confirmar alteração de idioma",
    UiTextKey.SettingsPrimaryLanguageConfirmMessage to "Alterar o idioma principal não pode ser revertido por 30 dias. Continuar?",

    // Bottom navigation
    UiTextKey.NavHome to "Início",
    UiTextKey.NavTranslate to "Traduzir",
    UiTextKey.NavLearn to "Aprender",
    UiTextKey.NavFriends to "Amigos",
    UiTextKey.NavSettings to "Config.",

    // Permissions
    UiTextKey.CameraPermissionTitle to "Permissão de câmera necessária",
    UiTextKey.CameraPermissionMessage to "Permita o acesso à câmera para reconhecimento de texto",
    UiTextKey.CameraPermissionGrant to "Permitir",
    UiTextKey.MicPermissionMessage to "Permissão de microfone necessária para reconhecimento de voz",

    // Delete confirmations
    UiTextKey.FavoritesDeleteConfirm to "Excluir {count} itens selecionados? Não pode ser desfeito",
    UiTextKey.WordBankDeleteConfirm to "Excluir \"{word}\"?",

    // Friends extras
    UiTextKey.FriendsAcceptAllButton to "Aceitar todos",
    UiTextKey.FriendsRejectAllButton to "Recusar todos",
    UiTextKey.ChatBlockedCannotSend to "Não é possível enviar mensagem",

    // Shop / Unlock
    UiTextKey.ShopUnlockConfirmTitle to "Desbloquear {name}?",
    UiTextKey.ShopUnlockCost to "Custo: {cost} moedas",
    UiTextKey.ShopYourCoins to "Minhas moedas: {coins}",
    UiTextKey.ShopUnlockButton to "Desbloquear",

    // Help: Primary Language Info
    UiTextKey.HelpPrimaryLanguageTitle to "Idioma principal",
    UiTextKey.HelpPrimaryLanguageBody to "• O idioma principal é usado para descrições na aprendizagem\n" +
            "• Pode ser alterado a cada 30 dias para consistência\n" +
            "• Altere em Configurações\n" +
            "• A configuração é aplicada em todas as páginas",

    // Camera language hint
    UiTextKey.CameraLanguageHint to "💡 Dica: Para melhor reconhecimento, defina \"Idioma Fonte\" para o idioma do texto escaneado",

    // Username change cooldown
    UiTextKey.SettingsUsernameCooldownTitle to "Não pode ser alterado",
    UiTextKey.SettingsUsernameCooldownMessage to "O nome de usuário pode ser alterado a cada 30 dias. Faltam {days} dias",
    UiTextKey.SettingsUsernameCooldownMessageHours to "O nome de usuário pode ser alterado a cada 30 dias. Faltam {hours} horas",
    UiTextKey.SettingsUsernameConfirmTitle to "Confirmar alteração de nome de usuário",
    UiTextKey.SettingsUsernameConfirmMessage to "Alterar o nome de usuário não pode ser revertido por 30 dias. Continuar?",

    // Phase 1 fixes
    UiTextKey.SettingsPasswordManagedByGoogle to "Senha gerenciada pelo Google",
    UiTextKey.SpeechListeningLabel to "Ouvindo… fale agora",
    UiTextKey.QuizLeaveTitle to "Sair do quiz?",
    UiTextKey.QuizLeaveMessage to "Suas respostas serão perdidas.",
    UiTextKey.QuizLeaveConfirm to "Sair",
    UiTextKey.QuizLeaveStay to "Ficar",

    // Phase 1 part 2
    UiTextKey.A11yAddFavorite to "Adicionar aos favoritos",
    UiTextKey.A11yRemoveFavorite to "Remover dos favoritos",
    UiTextKey.A11yViewFriendProfile to "Ver perfil do amigo",
    UiTextKey.A11yRefreshAutoDetect to "Refazer detecção automática",
    UiTextKey.A11yInstructions to "Instruções",
    UiTextKey.A11yClearText to "Limpar texto",
    UiTextKey.A11yAddCustomWords to "Adicionar palavras próprias",
    UiTextKey.A11ySpeakOriginal to "Ouvir original",
    UiTextKey.A11ySpeakTranslation to "Ouvir tradução",
    UiTextKey.A11ySpeakExample to "Ouvir exemplo",
    UiTextKey.A11yCoinRules to "Regras de moedas",
    UiTextKey.StatusWaiting to "Aguardando…",
    UiTextKey.ErrorNotLoggedIn to "Não conectado",
    UiTextKey.HistoryErrorDeleteFailed to "Falha ao excluir. Tente novamente.",
    UiTextKey.HistoryErrorRenameFailed to "Falha ao renomear. Tente novamente.",
    UiTextKey.HistoryErrorDeleteSessionFailed to "Não foi possível excluir a sessão. Tente novamente.",
    UiTextKey.HistoryErrorLoadMoreFailed to "Não foi possível carregar mais registros.",
    UiTextKey.HistoryErrorRemoveFavoriteFailed to "Não foi possível remover dos favoritos.",
    UiTextKey.HistoryErrorAddFavoriteFailed to "Não foi possível adicionar aos favoritos.",
    UiTextKey.HistoryErrorFavoriteSessionFailed to "Não foi possível salvar a sessão nos favoritos.",
    UiTextKey.HistoryErrorUnfavoriteSessionFailed to "Não foi possível remover a sessão dos favoritos.",
    UiTextKey.TtsSpeaking to "Falando…",
    UiTextKey.TtsSpeakingTranslation to "Falando a tradução…",
    UiTextKey.TtsSpoken to "✓ Falado",
    UiTextKey.TtsError to "✗ {detail}",
    UiTextKey.SpeechStatusRecognitionError to "Erro de reconhecimento: {detail}",
    UiTextKey.SpeechStatusAutoDetecting to "Detectando idioma automaticamente…",
    UiTextKey.SpeechStatusDetected to "Detectado: {language}",
    UiTextKey.SpeechStatusDetectedConfidence to "Detectado: {language} ({confidence}% de confiança)",
    UiTextKey.SpeechStatusEnterText to "Digite ou fale o texto para traduzir.",
    UiTextKey.SpeechStatusLoginRequired to "É preciso entrar para usar a tradução.",
    UiTextKey.SpeechStatusDetectFailed to "Não foi possível detectar o idioma de origem. Selecione manualmente.",
    UiTextKey.SpeechStatusTranslationError to "Erro de tradução: {detail}",
    UiTextKey.SpeechStatusScanningImage to "Procurando texto na imagem…",
    UiTextKey.SpeechStatusTextExtracted to "Texto extraído com sucesso",
    UiTextKey.SpeechStatusOcrError to "Erro ao escanear a imagem: {detail}",
    UiTextKey.SpeechStatusEnterTextFirst to "Digite ou fale um texto primeiro.",
    UiTextKey.SpeechStatusDetectFailedForSpeech to "Não foi possível detectar o idioma de origem da fala. Selecione um idioma de origem.",
    UiTextKey.SpeechStatusRefreshed to "Atualizado. A detecção automática será refeita na próxima tradução ou leitura.",
    UiTextKey.ContinuousStatusLoginRequired to "Entre para usar a tradução contínua.",
    UiTextKey.ContinuousStatusPreparingMic to "Preparando microfone…",
    UiTextKey.ContinuousStatusTranslationError to "Erro de tradução contínua: {detail}",
    UiTextKey.ContinuousStatusRateLimited to "{detail} O modo contínuo foi interrompido para evitar falhas repetidas.",
    UiTextKey.ContinuousStatusRecognitionError to "Erro de reconhecimento contínuo: {detail}",
    UiTextKey.ContinuousStatusStartError to "Não foi possível iniciar o modo contínuo: {detail}",

    // Phase 1 part 3: social area messages
    UiTextKey.StatusRaw to "{detail}",
    UiTextKey.ErrGeneric to "Algo deu errado. Tente novamente.",
    UiTextKey.ErrNoInternet to "Sem conexão com a internet. Verifique sua rede e tente novamente.",
    UiTextKey.ErrPermissionDenied to "Você não tem permissão para realizar esta ação.",
    UiTextKey.ErrSessionExpired to "Sua sessão expirou. Entre novamente.",
    UiTextKey.ErrItemNotFound to "O item solicitado não foi encontrado. Ele pode ter sido excluído.",
    UiTextKey.ErrAccessDenied to "Acesso negado.",
    UiTextKey.ErrAlreadyFriends to "Você já é amigo deste usuário.",
    UiTextKey.ErrUserMaybeBlocked to "Não foi possível concluir esta ação. O usuário pode estar bloqueado.",
    UiTextKey.ErrRequestGone to "Esta solicitação de amizade não existe mais.",
    UiTextKey.ErrRequestHandled to "Esta solicitação já foi tratada por outra pessoa.",
    UiTextKey.ErrNotAuthorized to "Você não está autorizado a realizar esta ação.",
    UiTextKey.ErrTooManyRequests to "Muitas solicitações. Aguarde um momento e tente novamente.",
    UiTextKey.ErrInvalidInput to "Entrada inválida. Verifique e tente novamente.",
    UiTextKey.ErrCannotCompleteNow to "Não é possível concluir a operação agora.",
    UiTextKey.ErrTimedOut to "A operação expirou. Tente novamente.",
    UiTextKey.FriendsMsgRemoved to "Amigo removido com sucesso.",
    UiTextKey.FriendsMsgRemoveFailed to "Não foi possível remover o amigo. Verifique sua conexão e tente novamente.",
    UiTextKey.FriendsMsgRemovedMany to "Amigo(s) removido(s).",
    UiTextKey.FriendsMsgNeedUsername to
        "Defina um nome de usuário no seu perfil antes de gerenciar solicitações de amizade.",
    UiTextKey.FriendsMsgMaxPending to
        "Você atingiu o máximo de {limit} solicitações de amizade pendentes. Aguarde algumas serem aceitas ou " +
            "cancele algumas antes de enviar mais.",
    UiTextKey.FriendsMsgRateLimit to
        "Limite excedido. Você pode enviar até {limit} solicitações de amizade por hora. Tente novamente em cerca" +
            " de {minutes} minuto(s).",
    UiTextKey.FriendsMsgNoteTooLong to "A nota não pode ter mais de {max} caracteres",
    UiTextKey.FriendsMsgRequestSent to "Solicitação de amizade enviada! A pessoa será notificada.",
    UiTextKey.FriendsMsgAlreadyFriends to "Você já é amigo deste usuário.",
    UiTextKey.FriendsMsgRequestPending to "Você já tem uma solicitação pendente para este usuário. Aguarde a resposta.",
    UiTextKey.FriendsMsgProfileMissing to
        "Não foi possível encontrar o perfil do usuário. Ele pode ter excluído a conta.",
    UiTextKey.FriendsMsgYouBlocked to "Você bloqueou este usuário. Desbloqueie-o primeiro.",
    UiTextKey.FriendsMsgUnableToSend to "Não foi possível enviar a solicitação de amizade.",
    UiTextKey.FriendsMsgSendFailed to "Falha ao enviar a solicitação de amizade. Tente novamente.",
    UiTextKey.FriendsMsgAccepted to "Solicitação de amizade aceita! Agora vocês são amigos.",
    UiTextKey.FriendsMsgAcceptGone to "Esta solicitação não existe mais — ela pode ter sido cancelada.",
    UiTextKey.FriendsMsgAcceptNotAuthorized to "Você não está autorizado a aceitar esta solicitação.",
    UiTextKey.FriendsMsgAcceptFailed to "Falha ao aceitar a solicitação. Tente novamente.",
    UiTextKey.FriendsMsgDeclined to "Solicitação recusada.",
    UiTextKey.FriendsMsgDeclineGone to "Esta solicitação não existe mais.",
    UiTextKey.FriendsMsgDeclineFailed to "Falha ao recusar a solicitação. Tente novamente.",
    UiTextKey.FriendsMsgCancelled to "Solicitação de amizade cancelada.",
    UiTextKey.FriendsMsgCancelGone to "Esta solicitação não existe mais — ela pode já ter sido aceita ou recusada.",
    UiTextKey.FriendsMsgCancelFailed to "Falha ao cancelar a solicitação. Tente novamente.",
    UiTextKey.FriendsMsgBatchAcceptAll to "Todas as {count} solicitações de amizade foram aceitas!",
    UiTextKey.FriendsMsgBatchAcceptFailed to "Falha ao aceitar as solicitações. Tente novamente.",
    UiTextKey.FriendsMsgBatchAcceptMixed to "{success} aceitas, {failed} com falha. Tente novamente as que falharam.",
    UiTextKey.FriendsMsgBatchAcceptStoppedAt to
        "Aceitação em lote cancelada após {processed}/{total} solicitação(ões).",
    UiTextKey.FriendsMsgBatchAcceptStopped to "Aceitação em lote cancelada.",
    UiTextKey.FriendsMsgBatchDeclined to "{count} solicitação(ões) recusada(s).",
    UiTextKey.FriendsMsgBatchDeclineStoppedAt to "Recusa em lote cancelada após {processed}/{total} solicitação(ões).",
    UiTextKey.FriendsMsgBatchDeclineStopped to "Recusa em lote cancelada.",
    UiTextKey.FriendsMsgBlockedRemoved to "Usuário bloqueado e removido dos amigos.",
    UiTextKey.FriendsMsgBlockFailed to "Falha ao bloquear o usuário. Tente novamente.",
    UiTextKey.FriendsMsgBlocked to "Usuário bloqueado.",
    UiTextKey.FriendsMsgUnblocked to "Usuário desbloqueado.",
    UiTextKey.FriendsMsgUnblockFailed to "Falha ao desbloquear o usuário. Tente novamente.",
    UiTextKey.ChatMsgLoadFailed to "Falha ao carregar as mensagens. Tente novamente.",
    UiTextKey.ChatMsgTooLong to "A mensagem não pode ter mais de {max} caracteres",
    UiTextKey.ChatMsgTooFast to "Você está enviando mensagens rápido demais. Aguarde um momento.",
    UiTextKey.ChatMsgSendFailed to "Falha ao enviar a mensagem",
    UiTextKey.ChatMsgTranslateFailed to "Falha na tradução. Tente novamente.",
    UiTextKey.MyProfileMsgLoadFailed to "Falha ao carregar o perfil. Tente novamente.",
    UiTextKey.MyProfileMsgNeedUsername to "Defina um nome de usuário antes de tornar seu perfil público.",
    UiTextKey.MyProfileMsgPublic to "Perfil definido como público",
    UiTextKey.MyProfileMsgPrivate to "Perfil definido como privado",
    UiTextKey.MyProfileMsgVisibilityFailed to "Falha ao atualizar a visibilidade. Tente novamente.",
    UiTextKey.SharedMsgAdded to "Adicionado à sua coleção",
    UiTextKey.SharedMsgDeleted to "Item excluído",
    UiTextKey.SharedMsgDismissed to "Item dispensado",
    UiTextKey.SharedMsgAcceptFailed to "Falha ao aceitar o item",
    UiTextKey.SharedMsgDeleteFailed to "Falha ao excluir o item",
    UiTextKey.SharedMsgDismissFailed to "Falha ao dispensar o item",
    UiTextKey.SharedMsgNoItemId to "Sem ID do item",
    UiTextKey.SharedMsgLoadFailed to "Falha ao carregar o material compartilhado. Tente novamente.",

    // Phase 1 part 4: settings, shop, profile, login and feedback messages
    UiTextKey.FeedbackMsgEmpty to "A mensagem não pode ficar vazia",
    UiTextKey.FeedbackMsgTooShort to "O feedback deve ter pelo menos {min} caracteres",
    UiTextKey.FeedbackMsgTooLong to "O feedback não pode passar de {max} caracteres",
    UiTextKey.FeedbackMsgRateLimited to "Você enviou feedback demais recentemente. Tente novamente mais tarde.",
    UiTextKey.FeedbackMsgSubmitFailed to "Falha ao enviar o feedback. Verifique sua conexão com a internet.",
    UiTextKey.ShopMsgLoadFailed to "Falha ao carregar os dados da loja",
    UiTextKey.ShopMsgPurchaseFailed to "Falha na compra",
    UiTextKey.ShopMsgHistoryExpanded to "Limite do histórico ampliado para {limit} registros!",
    UiTextKey.ShopMsgPaletteAlreadyUnlocked to "Paleta já desbloqueada",
    UiTextKey.ShopMsgUnlockFailed to "Falha ao desbloquear a paleta",
    UiTextKey.ShopMsgPaletteUnlocked to "Paleta desbloqueada!",
    UiTextKey.ShopMsgPaletteSelectFailed to "Falha ao mudar a paleta de cores. Tente novamente.",
    UiTextKey.ProfileMsgLoadFailed to "Falha ao carregar o perfil",
    UiTextKey.ProfileMsgUsernameTooShort to "O nome de usuário deve ter pelo menos {min} caracteres",
    UiTextKey.ProfileMsgUsernameTooLong to "O nome de usuário não pode passar de {max} caracteres",
    UiTextKey.ProfileMsgUsernameInvalidChars to "O nome de usuário só pode ter letras, números e sublinhados",
    UiTextKey.ProfileMsgVerifyFailed to "Não foi possível verificar o status da conta. Tente novamente.",
    UiTextKey.ProfileMsgUsernameTaken to "Nome de usuário já em uso",
    UiTextKey.ProfileMsgUsernameUpdatedSyncing to
        "Nome de usuário atualizado. Sua lista de amigos pode levar um momento para atualizar.",
    UiTextKey.ProfileMsgUsernameUpdated to "Nome de usuário atualizado com sucesso",
    UiTextKey.ProfileMsgUpdateFailed to "Falha ao atualizar o perfil",
    UiTextKey.ProfileMsgSetUsernameFailed to "Falha ao definir o nome de usuário",
    UiTextKey.ProfileMsgDeleteFailed to "Falha ao excluir a conta",
    UiTextKey.ProfileMsgInvalidPassword to "Senha incorreta. Tente novamente.",
    UiTextKey.ProfileMsgGoogleReauthFailed to "Falha na nova autenticação com o Google. Tente novamente.",
    UiTextKey.ProfileMsgGoogleNoToken to "Falha no login com o Google: nenhum token de ID.",
    UiTextKey.ProfileMsgGoogleSignInFailed to "Falha no login com o Google. Tente novamente.",
    UiTextKey.ProfileGoogleReauthHint to "Autentique-se novamente com sua conta do Google para confirmar.",
    UiTextKey.ProfileContinueWithGoogle to "Continuar com o Google",
    UiTextKey.SettingsMsgLanguageSaveFailed to "Falha ao salvar o idioma. Tente novamente.",
    UiTextKey.SettingsMsgFontSaveFailed to "Falha ao salvar o tamanho da fonte. Tente novamente.",
    UiTextKey.SettingsMsgThemeSaveFailed to "Falha ao salvar o tema. Tente novamente.",
    UiTextKey.SettingsMsgAutoThemeFailed to "Falha ao desativar o tema automático. Tente novamente.",
    UiTextKey.SettingsMsgVoiceSaveFailed to "Falha ao salvar a voz. Tente novamente.",
    UiTextKey.SettingsMsgNotificationSaveFailed to "Falha ao salvar as notificações. Tente novamente.",
    UiTextKey.AuthMsgEmailEmpty to "O e-mail não pode ficar vazio",
    UiTextKey.AuthMsgEmailInvalid to "Formato de e-mail inválido",
    UiTextKey.AuthMsgTooManyLogins to "Muitas tentativas de login. Tente novamente mais tarde.",
    UiTextKey.AuthMsgTooManyResets to "Muitas tentativas de redefinir a senha. Tente novamente mais tarde.",
    UiTextKey.AuthMsgGoogleEmptyToken to "Falha no login com o Google: token de ID vazio.",
    UiTextKey.AuthMsgGoogleNoToken to "Falha no login com o Google: nenhum token de ID recebido.",
    UiTextKey.AuthMsgGoogleFailedCode to "Falha no login com o Google (código {code}).",
    UiTextKey.AuthMsgGoogleNotConfigured to "O login com o Google não está configurado nesta versão.",
    UiTextKey.ErrUnknown to "Ocorreu um erro desconhecido.",
    UiTextKey.ErrNetworkFailed to "Falha na conexão de rede. Verifique sua conexão com a internet.",
    UiTextKey.ErrOperationTimedOut to "A operação expirou. Tente novamente.",
    UiTextKey.ErrCancelled to "A operação foi cancelada.",
    UiTextKey.ErrUnexpected to "Ocorreu um erro inesperado. Tente novamente.",
    UiTextKey.ErrAuthInvalidEmail to "O endereço de e-mail está mal formatado.",
    UiTextKey.ErrAuthWrongPassword to "Senha incorreta.",
    UiTextKey.ErrAuthUserNotFound to "Nenhuma conta encontrada com este e-mail.",
    UiTextKey.ErrAuthUserDisabled to "Esta conta foi desativada.",
    UiTextKey.ErrAuthTooManyRequests to "Muitas solicitações. Tente novamente mais tarde.",
    UiTextKey.ErrAuthEmailInUse to "Este endereço de e-mail já está em uso por outra conta.",
    UiTextKey.ErrAuthFailed to "Falha na autenticação. Tente novamente.",
    UiTextKey.ErrDbPermission to "Você não tem permissão para acessar estes dados.",
    UiTextKey.ErrDbUnavailable to "Serviço indisponível no momento. Tente novamente mais tarde.",
    UiTextKey.ErrDbGeneric to "Erro no banco de dados. Tente novamente.",

    // Phase 1 part 5: learning, word bank, custom words, favorites and empty states
    UiTextKey.LearningMsgLoadFailed to "Falha ao carregar as fichas de estudo.",
    UiTextKey.LearningMsgSheetLoadFailed to "Falha ao carregar a ficha de estudo.",
    UiTextKey.LearningMsgSheetGenerateCancelled to "Geração da ficha de estudo cancelada.",
    UiTextKey.LearningMsgSheetGenerateFailed to "Falha ao gerar a ficha de estudo. Tente novamente.",
    UiTextKey.LearningMsgQuizParseIncomplete to "O quiz tem apenas {parsed} de {total} perguntas. Gere-o novamente.",
    UiTextKey.LearningMsgQuizGenerateCancelled to "Geração do quiz cancelada.",
    UiTextKey.LearningMsgQuizGenerateFailed to "Falha ao gerar o quiz. Tente novamente.",
    UiTextKey.LearningMsgShareNotReady to "O conteúdo da ficha ainda não está pronto. Aguarde o carregamento.",
    UiTextKey.QuizMsgNotGenerated to "Nenhum quiz gerado ainda.",
    UiTextKey.QuizMsgCorrupted to "O quiz salvo está corrompido. Gere-o novamente.",
    UiTextKey.QuizMsgLoadFailed to "Falha ao carregar o quiz.",
    UiTextKey.QuizMsgSubmitFailed to "Falha ao enviar o quiz. Tente novamente.",
    UiTextKey.ShareMsgFailed to "Falha ao compartilhar. Tente novamente.",
    UiTextKey.WordBankMsgLoadFailed to "Falha ao carregar o banco de palavras.",
    UiTextKey.WordBankMsgDeleteFailed to "Falha ao excluir a palavra. Tente novamente.",
    UiTextKey.WordBankMsgNeedMoreRecords to "São necessários mais {count} registros para atualizar o banco de palavras",
    UiTextKey.WordBankMsgNoHistory to "Nenhum histórico de tradução para este idioma",
    UiTextKey.WordBankMsgGenerateFailed to "Falha ao gerar o banco de palavras. Tente novamente.",
    UiTextKey.WordBankMsgShareIncomplete to "Os dados da palavra estão incompletos. Atualize e tente novamente.",
    UiTextKey.CustomWordsMsgOriginalRequired to "A palavra original é obrigatória",
    UiTextKey.CustomWordsMsgOriginalTooLong to "A palavra original não pode ter mais de {max} caracteres",
    UiTextKey.CustomWordsMsgTranslatedRequired to "A palavra traduzida é obrigatória",
    UiTextKey.CustomWordsMsgTranslatedTooLong to "A palavra traduzida não pode ter mais de {max} caracteres",
    UiTextKey.CustomWordsMsgPronunciationTooLong to "A pronúncia não pode ter mais de {max} caracteres",
    UiTextKey.CustomWordsMsgExampleTooLong to "O exemplo não pode ter mais de {max} caracteres",
    UiTextKey.CustomWordsMsgDuplicate to "Esta palavra já existe no seu banco de palavras personalizado",
    UiTextKey.CustomWordsMsgAddFailed to "Falha ao adicionar a palavra",
    UiTextKey.CustomWordsMsgInvalidLanguageUpdate to "Solicitação de atualização de idioma inválida",
    UiTextKey.CustomWordsMsgTranslateFailed to "Falha na tradução: {detail}",
    UiTextKey.CustomWordsMsgUpdateLanguageFailed to "Falha ao atualizar o idioma da palavra",
    UiTextKey.CustomWordsMsgLoadFailed to "Falha ao carregar as palavras personalizadas",
    UiTextKey.FavoritesMsgLoadFailed to "Falha ao carregar os favoritos",
    UiTextKey.FavoritesMsgLoadMoreFailed to "Falha ao carregar mais favoritos",
    UiTextKey.FavoritesMsgRefreshFailed to "Falha ao atualizar os favoritos",
    UiTextKey.FavoritesMsgRemoveFailed to "Falha ao remover o favorito",
    UiTextKey.FavoritesMsgDeleteSelectedFailed to "Falha ao excluir os itens selecionados",
    UiTextKey.FavoritesLoadMore to "Carregar mais",
    UiTextKey.A11yConfirmDelete to "Confirmar exclusão",
    UiTextKey.A11yDeleteMode to "Modo de exclusão",
    UiTextKey.A11yExpand to "Expandir",
    UiTextKey.A11yCollapse to "Recolher",
    UiTextKey.EmptyNoHistoryTitle to "Nenhum histórico ainda",
    UiTextKey.EmptyNoFavoritesTitle to "Nenhum favorito",
    UiTextKey.EmptyNoLearningTitle to "Nenhum material de estudo",
    UiTextKey.EmptySharedItemsMessage to "Nenhum item compartilhado com você ainda",
    UiTextKey.SharedMaterialLoadingContent to "Carregando conteúdo...",
    UiTextKey.HelpVersionTemplate to "Versão: {version}",
    UiTextKey.NavSignInToUse to "Entre para usar {feature}.",
    UiTextKey.NavSignInAction to "Entrar",
    UiTextKey.NavTabLocked to "Bloqueado",
    UiTextKey.HomeRecentTitle to "Traduções recentes",
    UiTextKey.HomeRecentEmpty to "Suas traduções mais recentes aparecerão aqui.",
    UiTextKey.HomeSeeAll to "Ver tudo",
    UiTextKey.HomeQuickActionsTitle to "Comece a traduzir",
    UiTextKey.HomeGuestTitle to "Entre para ter mais",
    UiTextKey.TranslateSwapLanguages to "Trocar idiomas",
    UiTextKey.TranslateShare to "Compartilhar",
    UiTextKey.TranslateSaveFavorite to "Salvar nos favoritos",
    UiTextKey.TranslateAddToWords to "Adicionar às minhas palavras",
    UiTextKey.TranslateCopied to "Copiado",
    UiTextKey.TranslateSavedFavorite to "Salvo nos favoritos",
    UiTextKey.TranslateAlreadyFavorite to "Já está nos seus favoritos",
    UiTextKey.TranslateAddedToWords to "Adicionado às minhas palavras",
    UiTextKey.TranslateFavoritesFull to "Os favoritos estão cheios. Remova um para salvar outro.",
    UiTextKey.TranslateAutoTranslate to "Traduzir depois de falar",
    UiTextKey.FavoritesAddNote to "Adicionar nota",
    UiTextKey.FavoritesEditNote to "Editar nota",
    UiTextKey.FavoritesNoteLabel to "Nota",
    UiTextKey.FavoritesNoteSaved to "Nota salva",
    UiTextKey.FavoritesNoteSaveFailed to "Não foi possível salvar a nota. Tente novamente.",
    UiTextKey.FavoritesFilterAll to "Todos",
    UiTextKey.QuizFeedbackCorrect to "Correto!",
    UiTextKey.QuizFeedbackWrong to "Quase",
    UiTextKey.QuizStateCorrectAnswer to "Resposta correta",
    UiTextKey.QuizStateWrongAnswer to "Resposta errada",
    UiTextKey.QuizUnansweredTitle to "Algumas perguntas estão sem resposta",
    UiTextKey.QuizUnansweredMessage to "{count} perguntas estão sem resposta. Elas contarão como erradas.",
    UiTextKey.QuizSubmitAnyway to "Enviar mesmo assim",
    UiTextKey.QuizGoToUnanswered to "Responder",
    UiTextKey.QuizResultExcellent to "Excelente trabalho!",
    UiTextKey.QuizResultGood to "Bom esforço!",
    UiTextKey.QuizResultKeepPractising to "Continue praticando!",
    UiTextKey.QuizPracticeWrong to "Praticar as erradas",
    UiTextKey.QuizPracticeNoCoins to "Rodada de prática: nenhuma moeda é dada.",
    UiTextKey.LearningSheetStartQuiz to "Começar o quiz",
    UiTextKey.LearningCardCountTemplate to "{count} traduções",
    UiTextKey.LearningCardWaitOther to "Outra folha está sendo gerada. Aguarde.",
    UiTextKey.LearningCardReadyFirst to "Pronto para gerar sua primeira folha.",
    UiTextKey.LearningCardReadyRegen to "Há traduções novas suficientes para uma nova folha.",
    UiTextKey.LearningCardOpenSheet to "Abrir folha",
    UiTextKey.ReviewTitle to "Revisão",
    UiTextKey.ReviewShowAnswer to "Mostrar resposta",
    UiTextKey.ReviewGradeAgain to "De novo",
    UiTextKey.ReviewGradeHard to "Difícil",
    UiTextKey.ReviewGradeGood to "Bom",
    UiTextKey.ReviewGradeEasy to "Fácil",
    UiTextKey.ReviewIntervalDaysTemplate to "{days} d",
    UiTextKey.ReviewProgressTemplate to "{current} / {total}",
    UiTextKey.ReviewNewBadge to "Nova",
    UiTextKey.ReviewTapToFlip to "Toque no cartão para ver a resposta",
    UiTextKey.ReviewListen to "Ouvir",
    UiTextKey.ReviewEmptyTitle to "Ainda não há palavras para revisar",
    UiTextKey.ReviewEmptyMessage to "Gere um banco de palavras ou adicione suas próprias palavras primeiro.",
    UiTextKey.ReviewOpenWordBank to "Abrir banco de palavras",
    UiTextKey.ReviewCaughtUpTitle to "Tudo em dia!",
    UiTextKey.ReviewCaughtUpTomorrow to "Volte amanhã para a próxima revisão.",
    UiTextKey.ReviewCaughtUpTemplate to "Sua próxima revisão é em {days} dias.",
    UiTextKey.ReviewFinishedTitle to "Sessão concluída",
    UiTextKey.ReviewFinishedTemplate to "Cartões revisados: {count}",
    UiTextKey.ReviewLoadError to "Não foi possível carregar suas palavras. Verifique a conexão e tente novamente.",
    UiTextKey.ReviewDoneButton to "Concluir",
    UiTextKey.LearningCardReview to "Revisar palavras",
    UiTextKey.ReviewAnswerLabel to "Significado",
    UiTextKey.ReviewGradePrompt to "Quão bem você lembrou?",
    UiTextKey.StatsTitle to "Seu progresso",
    UiTextKey.StatsCurrentStreak to "Sequência atual",
    UiTextKey.StatsBestStreak to "Melhor sequência",
    UiTextKey.StatsToday to "Hoje",
    UiTextKey.StatsDaysUnit to "dias",
    UiTextKey.StatsDailyGoalTitle to "Meta diária",
    UiTextKey.StatsDailyGoalHint to "Cada tradução, cartão revisado e resposta de quiz conta 1.",
    UiTextKey.StatsWeekTitle to "Últimos 7 dias",
    UiTextKey.StatsWeekSummaryTemplate to "{count} ações nos últimos 7 dias",
    UiTextKey.StatsCalendarTitle to "Últimas 12 semanas",
    UiTextKey.StatsCalendarSummaryTemplate to "Ativo em {count} dos últimos 84 dias",
    UiTextKey.StatsCalendarLess to "Menos",
    UiTextKey.StatsCalendarMore to "Mais",
    UiTextKey.StatsQuizTitle to "Pontuações dos quizzes",
    UiTextKey.StatsQuizEmpty to "Termine um quiz para ver suas pontuações aqui.",
    UiTextKey.StatsQuizSummaryTemplate to "Última pontuação {latest}%, média {average}%",
    UiTextKey.StatsLanguagesTitle to "Traduções por idioma",
    UiTextKey.StatsLanguagesEmpty to "Ainda não há traduções.",
    UiTextKey.HomeTodayTitle to "Meta de hoje",
    UiTextKey.HomeGoalTemplate to "{done} de {goal} feitos",
    UiTextKey.HomeGoalReached to "Meta alcançada. Muito bem!",
    UiTextKey.HomeStreakTemplate to "Dias seguidos: {days}",
    UiTextKey.HomeSeeProgress to "Ver seu progresso",
    UiTextKey.WordBankSearchHint to "Buscar palavras",
    UiTextKey.WordBankClearSearch to "Limpar busca",
    UiTextKey.WordBankFilterAll to "Todas",
    UiTextKey.WordBankLevelBeginner to "Iniciante",
    UiTextKey.WordBankLevelIntermediate to "Intermediário",
    UiTextKey.WordBankLevelAdvanced to "Avançado",
    UiTextKey.WordBankShowingTemplate to "{shown} de {total} palavras",
    UiTextKey.WordBankClearFilters to "Limpar filtros",
    UiTextKey.ChatDateToday to "Hoje",
    UiTextKey.ChatDateYesterday to "Ontem",
    UiTextKey.ChatHideOriginal to "Ocultar original",
    UiTextKey.ChatJumpToLatest to "Ir para as mensagens mais recentes",
    UiTextKey.ChatEmptyHint to "Dica: toque em Traduzir para ler as mensagens do seu amigo no seu idioma.",
    UiTextKey.ShareNewLabel to "Novo",
    UiTextKey.ShareAddToMyWords to "Adicionar às minhas palavras",
    UiTextKey.FriendsSearchHint to "Encontrar pessoas pelo nome de usuário",
    UiTextKey.FriendsMoreOptions to "Mais opções para {username}",
    UiTextKey.FriendsRemoveSelectedTemplate to "Remover ({count})",
    UiTextKey.ShareSendToFriend to "Enviar para um amigo",
    UiTextKey.ShareSentTemplate to "Enviado para {username}",
    UiTextKey.SettingsAccountTitle to "Conta",
    UiTextKey.SettingsAppearanceTitle to "Aparência",
    UiTextKey.SettingsLearningTitle to "Aprendizado",
    UiTextKey.SettingsAppearanceGuestDesc to "Salvo apenas neste dispositivo. Entre para manter na sua conta.",
    UiTextKey.A11yShowPassword to "Mostrar senha",
    UiTextKey.A11yHidePassword to "Ocultar senha",
    UiTextKey.A11yLoading to "Carregando",
    UiTextKey.PermissionOpenSettings to "Abrir configurações",
    UiTextKey.PermissionBlockedMessage to "Esta permissão está desativada. Abra Configurações, vá em Permissões e permita.",
    UiTextKey.MicPermissionTitle to "Usar o microfone",
    UiTextKey.NotifPermissionTitle to "Ativar notificações?",
    UiTextKey.NotifPermissionMessage to "Receba um aviso quando um amigo enviar uma mensagem, um pedido de amizade ou um item " +
            "compartilhado. Você pode desativar a qualquer momento nas configurações do celular.",
    UiTextKey.ActionNotNow to "Agora não",
    UiTextKey.OnboardingLanguageTitle to "Escolha seu idioma",
    UiTextKey.OnboardingLanguageDesc to "O app vai mostrar os textos neste idioma. Você pode mudar depois em Configurações.",
    UiTextKey.OnboardingPageIndicator to "Página {current} de {total}",
    UiTextKey.ShopCoinsHowTitle to "Como ganhar moedas",
    UiTextKey.ShopCoinsSpendLine to "• Gaste moedas aqui em mais registros de histórico e novos temas de cores",
    UiTextKey.ErrSpeechTimedOut to "O reconhecimento expirou. Tente novamente.",
    UiTextKey.ErrSpeechNoMatch to "Nenhuma fala detectada. Fale com clareza e tente novamente.",
    UiTextKey.ErrSpeechBadRequest to "Solicitação inválida. Verifique suas configurações.",
    UiTextKey.ErrSpeechFailed to "Falha no reconhecimento de voz. Tente novamente.",
    UiTextKey.ErrTranslationTimedOut to "A tradução expirou. Tente novamente.",
    UiTextKey.ErrServiceBusy to "Serviço temporariamente indisponível. Tente novamente mais tarde.",
    UiTextKey.ErrTranslationUnavailable to "Serviço de tradução indisponível. Reinicie o app e tente novamente.",
    UiTextKey.ErrTranslationInvalidInput to "Entrada inválida. Verifique seu texto e tente novamente.",
    UiTextKey.ErrTranslationFailed to "Falha na tradução. Tente novamente.",
    UiTextKey.ErrLanguageNotSupported to "O idioma selecionado não é compatível.",
    UiTextKey.ErrOcrNoText to "Nenhum texto detectado na imagem. Tente uma imagem mais nítida.",
    UiTextKey.ErrOcrLoadFailed to "Não foi possível carregar a imagem. Tente novamente.",
    UiTextKey.ErrOcrFailed to "Falha no reconhecimento da imagem. Tente novamente.",
    UiTextKey.ErrTtsFailed to "Falha na síntese de voz. Tente novamente.",
    UiTextKey.ErrTtsNoText to "Não há texto para ler.",

    // Extended Error Messages


    // Offline translation (ADR 0009)
    UiTextKey.OfflineLanguagesTitle to "Idiomas offline",
    UiTextKey.OfflineLanguagesRowDesc to "Traduza texto digitado sem internet",
    UiTextKey.OfflineLanguagesIntro to "Baixe um idioma para traduzir texto digitado sem internet. Voz e leitura em voz alta " +
        "ainda precisam de internet.",
    UiTextKey.OfflineLangChinese to "Chinês (cantonês, tradicional, simplificado)",
    UiTextKey.OfflineLangEnglishNote to "Necessário para todos os idiomas offline",
    UiTextKey.OfflinePackSize to "Cerca de {size} MB",
    UiTextKey.OfflinePackDownload to "Baixar",
    UiTextKey.OfflinePackDownloading to "Baixando…",
    UiTextKey.OfflinePackWaitingWifi to "Aguardando Wi-Fi",
    UiTextKey.OfflinePackDownloaded to "Baixado",
    UiTextKey.OfflinePackFailed to "Falha no download",
    UiTextKey.OfflinePackDeleteTitle to "Excluir {language}?",
    UiTextKey.OfflinePackDeleteMessage to "Você pode baixá-lo de novo depois.",
    UiTextKey.OfflinePackDeleteFailed to "Não foi possível excluir o idioma. Tente novamente.",
    UiTextKey.OfflineWifiOnly to "Baixar somente por Wi-Fi",
    UiTextKey.OfflineCantoneseNote to "Sem internet, o cantonês gera chinês escrito padrão com caracteres de Hong Kong, e não " +
        "cantonês escrito.",
    UiTextKey.OfflineByGoogle to "Tradução offline do Google",
    UiTextKey.OfflineNeedsInternet to "Precisa de internet",
    UiTextKey.OfflinePackMissing to "Para traduzir este par sem internet, baixe os idiomas dele em Idiomas offline.",
    UiTextKey.OfflineNeedSourceLanguage to "Sem internet, escolha o idioma de origem.",
    UiTextKey.OfflineLanguageNotAvailable to "Sem internet, só é possível traduzir inglês, chinês e japonês.",
    UiTextKey.OfflineTranslationFailed to "A tradução offline falhou. Tente novamente.",
    UiTextKey.HelpOfflineBody to "O texto digitado pode ser traduzido sem internet depois que você baixa os idiomas em " +
        "Configurações > Idiomas offline. Os resultados offline são menos precisos, e o cantonês " +
        "gera chinês escrito padrão. Voz e leitura em voz alta ainda precisam de internet. " +
        "Tradução offline do Google.",
    UiTextKey.OfflineWifiOnlyActiveNote to "Os downloads já iniciados mantêm sua configuração; as alterações valem para novos downloads.",

    // Photo translation (Round 2)
    UiTextKey.PhotoTranslateTitle to "Tradução de foto",
    UiTextKey.PhotoReading to "Lendo o texto…",
    UiTextKey.PhotoTranslating to "Traduzindo…",
    UiTextKey.PhotoShowTranslated to "Traduzido",
    UiTextKey.PhotoShowOriginal to "Original",
    UiTextKey.PhotoTextList to "Lista de texto",
    UiTextKey.PhotoShowPhoto to "Mostrar foto",
    UiTextKey.PhotoTapHint to "Toque em um bloco para copiar, ouvir ou salvar.",
    UiTextKey.PhotoTranslationLabel to "Tradução",
    UiTextKey.PhotoUseAllText to "Usar todo o texto em Traduzir",
    UiTextKey.PhotoUseInTranslate to "Usar em Traduzir",
    UiTextKey.PhotoSaveToHistory to "Salvar no histórico",
    UiTextKey.PhotoSavedToHistory to "Salvo no histórico",
    UiTextKey.PhotoSaveFailed to "Não foi possível salvar. Tente novamente.",
    UiTextKey.PhotoSaveNeedsLanguage to "Escolha o idioma de origem para salvar.",
    UiTextKey.PhotoTranslateFailed to "Não foi possível traduzir esta foto. Tente novamente.",
    UiTextKey.HelpPhotoBody to
        "Tire ou escolha uma foto em Traduzir para ver a tradução na " +
        "própria foto. Alterne entre Traduzido e Original, faça " +
        "pinça para ampliar e toque em um bloco para copiar, ouvir, " +
        "salvar ou usar. A lista de texto mostra cada bloco como " +
        "texto. Textos em fundos curvos ou carregados podem não " +
        "ficar bem cobertos.",
)
