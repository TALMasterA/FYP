package com.translator.TalknLearn.model.ui

// Auto-split from UiTextScreens.kt — order must match UiTextKey enum
val OnboardingExtrasScreenTexts: List<String> = listOf(
    // --- Chat Extra Labels ---
    // ChatUsernameLabel
    "Username: ",
    // ChatUserIdLabel
    "User ID: ",
    // ChatLearningLabel
    "Learning: ",
    // ChatBlockedMessage
    "You cannot send messages to this user.",

    // --- Custom Word Bank Extra ---
    // CustomWordsSearchPlaceholder
    "Search",
    // CustomWordsEmptyState
    "No custom words yet",
    // CustomWordsEmptyHint
    "Tap + to add your own words",
    // CustomWordsNoSearchResults
    "No words match your search",

    // --- Word Bank Records Count ---
    // WordBankRecordsCountTemplate
    "{count} records",

    // --- Blocked Users ID ---
    // BlockedUserIdTemplate
    "ID: {id}…",

    // --- Profile Extra ---
    // ProfileEmailTemplate
    "Email: {email}",
    // ProfileUsernameHintFull
    "Username for friends to find you (3-20 characters, letters/numbers/_)",

    // --- Voice Settings ---
    // VoiceSettingsNoOptions
    "No voice options available for this language",

    // --- Login ---
    // AuthUpdatedLoginAgain
    "App updated, please log in again",

    // --- Primary Language Cooldown ---
    // SettingsPrimaryLanguageCooldownTitle
    "Language Change Unavailable",
    // SettingsPrimaryLanguageCooldownMessage
    "Your primary language can only be changed once every 30 days. Please try again in {days} days.",
    // SettingsPrimaryLanguageCooldownMessageHours
    "Your primary language can only be changed once every 30 days. Please try again in {hours} hours.",
    // SettingsPrimaryLanguageConfirmTitle
    "Confirm Language Change",
    // SettingsPrimaryLanguageConfirmMessage
    "Changing your primary language will start a 30-day cooldown before you can change it again. Continue?",

    // --- Bottom Navigation ---
    // NavHome
    "Home",
    // NavTranslate
    "Translate",
    // NavLearn
    "Learn",
    // NavFriends
    "Friends",
    // NavSettings
    "Settings",

    // --- Permissions ---
    // CameraPermissionTitle
    "Camera Permission Required",
    // CameraPermissionMessage
    "This feature requires camera access to capture images for text recognition. Please grant camera permission to continue.",
    // CameraPermissionGrant
    "Grant Permission",
    // MicPermissionMessage
    "Microphone permission is needed for speech recognition. Please grant the permission.",

    // --- Delete Confirmations ---
    // FavoritesDeleteConfirm
    "Delete {count} selected item(s)? This cannot be undone.",
    // WordBankDeleteConfirm
    "Are you sure you want to delete \"{word}\"?",

    // --- Friends Extras ---
    // FriendsAcceptAllButton
    "Accept All",
    // FriendsRejectAllButton
    "Reject All",
    // ChatBlockedCannotSend
    "Cannot send messages",

    // --- Shop / Unlock ---
    // ShopUnlockConfirmTitle
    "Unlock {name}?",
    // ShopUnlockCost
    "Cost: {cost} coins",
    // ShopYourCoins
    "Your coins: {coins}",
    // ShopUnlockButton
    "Unlock",

    // --- Help: Primary Language Info ---
    // HelpPrimaryLanguageTitle
    "Primary Language",
    // HelpPrimaryLanguageBody
    "• Your primary language is used for learning sheet explanations and recommendations\n" +
            "• It can only be changed once every 30 days to maintain learning consistency\n" +
            "• You can change your primary language in Settings\n" +
            "• The primary language setting is global and applies to all screens",

    // --- Camera Language Hint ---
    // CameraLanguageHint
    "💡 Tip: For best accuracy, set the \"From\" language to match the text you are scanning.",

    // --- Username Change Cooldown ---
    // SettingsUsernameCooldownTitle
    "Username Change Unavailable",
    // SettingsUsernameCooldownMessage
    "Your username can only be changed once every 30 days. Please try again in {days} days.",
    // SettingsUsernameCooldownMessageHours
    "Your username can only be changed once every 30 days. Please try again in {hours} hours.",
    // SettingsUsernameConfirmTitle
    "Confirm Username Change",
    // SettingsUsernameConfirmMessage
    "Changing your username will start a 30-day cooldown before you can change it again. Continue?",

    // --- Phase 1 fixes ---
    // SettingsPasswordManagedByGoogle
    "Password managed by Google",
    // SpeechListeningLabel
    "Listening… speak now",
    // QuizLeaveTitle
    "Leave quiz?",
    // QuizLeaveMessage
    "Your answers will be lost.",
    // QuizLeaveConfirm
    "Leave",
    // QuizLeaveStay
    "Stay",

    // --- Phase 1 part 2: a11y labels and status text ---
    // A11yAddFavorite
    "Add to favorites",
    // A11yRemoveFavorite
    "Remove from favorites",
    // A11yViewFriendProfile
    "View friend profile",
    // A11yRefreshAutoDetect
    "Refresh auto-detect",
    // A11yInstructions
    "Instructions",
    // A11yClearText
    "Clear text",
    // A11yAddCustomWords
    "Add custom words",
    // A11ySpeakOriginal
    "Speak original",
    // A11ySpeakTranslation
    "Speak translation",
    // A11ySpeakExample
    "Speak example",
    // A11yCoinRules
    "Coin rules",
    // StatusWaiting
    "Waiting…",
    // ErrorNotLoggedIn
    "Not logged in",
    // HistoryErrorDeleteFailed
    "Delete failed. Please try again.",
    // HistoryErrorRenameFailed
    "Rename failed. Please try again.",
    // HistoryErrorDeleteSessionFailed
    "Could not delete the session. Please try again.",
    // HistoryErrorLoadMoreFailed
    "Could not load more records.",
    // HistoryErrorRemoveFavoriteFailed
    "Could not remove from favorites.",
    // HistoryErrorAddFavoriteFailed
    "Could not add to favorites.",
    // HistoryErrorFavoriteSessionFailed
    "Could not save the session to favorites.",
    // HistoryErrorUnfavoriteSessionFailed
    "Could not remove the session from favorites.",
    // TtsSpeaking
    "Speaking…",
    // TtsSpeakingTranslation
    "Speaking translation…",
    // TtsSpoken
    "✓ Spoken",
    // TtsError
    "✗ {detail}",
    // SpeechStatusRecognitionError
    "Recognition error: {detail}",
    // SpeechStatusAutoDetecting
    "Auto-detecting language…",
    // SpeechStatusDetected
    "Detected: {language}",
    // SpeechStatusDetectedConfidence
    "Detected: {language} ({confidence}% confidence)",
    // SpeechStatusEnterText
    "Please enter or speak text to translate.",
    // SpeechStatusLoginRequired
    "Login is required to use translation.",
    // SpeechStatusDetectFailed
    "Could not detect the source language. Please select it manually.",
    // SpeechStatusTranslationError
    "Translation error: {detail}",
    // SpeechStatusScanningImage
    "Scanning image for text…",
    // SpeechStatusTextExtracted
    "Text extracted successfully",
    // SpeechStatusOcrError
    "Image scan error: {detail}",
    // SpeechStatusEnterTextFirst
    "Please enter or speak text first.",
    // SpeechStatusDetectFailedForSpeech
    "Could not detect the source language for speech. Please select a source language.",
    // SpeechStatusRefreshed
    "Refreshed. Auto-detect will run again on your next translate or speak action.",
    // ContinuousStatusLoginRequired
    "Please log in to use continuous translation.",
    // ContinuousStatusPreparingMic
    "Preparing mic…",
    // ContinuousStatusTranslationError
    "Continuous translation error: {detail}",
    // ContinuousStatusRateLimited
    "{detail} Continuous mode stopped to avoid repeated failed requests.",
    // ContinuousStatusRecognitionError
    "Continuous recognition error: {detail}",
    // ContinuousStatusStartError
    "Could not start continuous mode: {detail}",

    // --- Phase 1 part 3: social area messages ---
    // StatusRaw
    "{detail}",
    // ErrGeneric
    "Something went wrong. Please try again.",
    // ErrNoInternet
    "No internet connection. Please check your network and try again.",
    // ErrPermissionDenied
    "You don't have permission to perform this action.",
    // ErrSessionExpired
    "Your session has expired. Please sign in again.",
    // ErrItemNotFound
    "The requested item was not found. It may have been deleted.",
    // ErrAccessDenied
    "Access denied.",
    // ErrAlreadyFriends
    "You're already friends with this user.",
    // ErrUserMaybeBlocked
    "Unable to complete this action. The user may be blocked.",
    // ErrRequestGone
    "This friend request no longer exists.",
    // ErrRequestHandled
    "This request has already been handled by someone else.",
    // ErrNotAuthorized
    "You're not authorized to perform this action.",
    // ErrTooManyRequests
    "Too many requests. Please wait a moment and try again.",
    // ErrInvalidInput
    "Invalid input. Please check and try again.",
    // ErrCannotCompleteNow
    "Operation cannot be completed right now.",
    // ErrTimedOut
    "The operation timed out. Please try again.",
    // FriendsMsgRemoved
    "Friend removed successfully.",
    // FriendsMsgRemoveFailed
    "Unable to remove friend. Please check your connection and try again.",
    // FriendsMsgRemovedMany
    "Friend(s) removed.",
    // FriendsMsgNeedUsername
    "Please set a username in your profile before managing friend requests.",
    // FriendsMsgMaxPending
    "You have reached the maximum of {limit} pending friend requests. Please wait for some to be accepted or " +
        "cancel them before sending more.",
    // FriendsMsgRateLimit
    "Rate limit exceeded. You can send up to {limit} friend requests per hour. Try again in about {minutes} minute(s).",
    // FriendsMsgNoteTooLong
    "Note must not exceed {max} characters",
    // FriendsMsgRequestSent
    "Friend request sent! They will be notified.",
    // FriendsMsgAlreadyFriends
    "You are already friends with this user.",
    // FriendsMsgRequestPending
    "You already have a pending request to this user. Please wait for their reply.",
    // FriendsMsgProfileMissing
    "Could not find the user's profile. They may have deleted their account.",
    // FriendsMsgYouBlocked
    "You have blocked this user. Unblock them first.",
    // FriendsMsgUnableToSend
    "Unable to send friend request.",
    // FriendsMsgSendFailed
    "Failed to send friend request. Please try again.",
    // FriendsMsgAccepted
    "Friend request accepted! You are now friends.",
    // FriendsMsgAcceptGone
    "This request no longer exists — it may have been cancelled.",
    // FriendsMsgAcceptNotAuthorized
    "You are not authorized to accept this request.",
    // FriendsMsgAcceptFailed
    "Failed to accept request. Please try again.",
    // FriendsMsgDeclined
    "Request declined.",
    // FriendsMsgDeclineGone
    "This request no longer exists.",
    // FriendsMsgDeclineFailed
    "Failed to decline request. Please try again.",
    // FriendsMsgCancelled
    "Friend request cancelled.",
    // FriendsMsgCancelGone
    "This request no longer exists — it may have already been accepted or declined.",
    // FriendsMsgCancelFailed
    "Failed to cancel request. Please try again.",
    // FriendsMsgBatchAcceptAll
    "All {count} friend requests accepted!",
    // FriendsMsgBatchAcceptFailed
    "Failed to accept requests. Please try again.",
    // FriendsMsgBatchAcceptMixed
    "{success} accepted, {failed} failed. Please retry for failed ones.",
    // FriendsMsgBatchAcceptStoppedAt
    "Batch accept cancelled after {processed}/{total} request(s).",
    // FriendsMsgBatchAcceptStopped
    "Batch accept cancelled.",
    // FriendsMsgBatchDeclined
    "Declined {count} request(s).",
    // FriendsMsgBatchDeclineStoppedAt
    "Batch reject cancelled after {processed}/{total} request(s).",
    // FriendsMsgBatchDeclineStopped
    "Batch reject cancelled.",
    // FriendsMsgBlockedRemoved
    "User blocked and removed from friends.",
    // FriendsMsgBlockFailed
    "Failed to block user. Please try again.",
    // FriendsMsgBlocked
    "User blocked.",
    // FriendsMsgUnblocked
    "User unblocked.",
    // FriendsMsgUnblockFailed
    "Failed to unblock user. Please try again.",
    // ChatMsgLoadFailed
    "Failed to load messages. Please try again.",
    // ChatMsgTooLong
    "Message must not exceed {max} characters",
    // ChatMsgTooFast
    "You are sending messages too quickly. Please wait a moment.",
    // ChatMsgSendFailed
    "Failed to send message",
    // ChatMsgTranslateFailed
    "Translation failed. Please try again.",
    // MyProfileMsgLoadFailed
    "Failed to load profile. Please try again.",
    // MyProfileMsgNeedUsername
    "Set a username before making your profile public.",
    // MyProfileMsgPublic
    "Profile set to Public",
    // MyProfileMsgPrivate
    "Profile set to Private",
    // MyProfileMsgVisibilityFailed
    "Failed to update visibility. Please try again.",
    // SharedMsgAdded
    "Added to your collection",
    // SharedMsgDeleted
    "Item deleted",
    // SharedMsgDismissed
    "Item dismissed",
    // SharedMsgAcceptFailed
    "Failed to accept item",
    // SharedMsgDeleteFailed
    "Failed to delete item",
    // SharedMsgDismissFailed
    "Failed to dismiss item",
    // SharedMsgNoItemId
    "No item ID",
    // SharedMsgLoadFailed
    "Failed to load shared material. Please try again.",

    // --- Phase 1 part 4: settings, shop, profile, login and feedback messages ---
    // FeedbackMsgEmpty
    "Message cannot be empty",
    // FeedbackMsgTooShort
    "Feedback must be at least {min} characters",
    // FeedbackMsgTooLong
    "Feedback must not exceed {max} characters",
    // FeedbackMsgRateLimited
    "You have submitted too much feedback recently. Please try again later.",
    // FeedbackMsgSubmitFailed
    "Failed to submit feedback. Please check your internet connection.",
    // ShopMsgLoadFailed
    "Failed to load shop data",
    // ShopMsgPurchaseFailed
    "Purchase failed",
    // ShopMsgHistoryExpanded
    "History limit expanded to {limit} records!",
    // ShopMsgPaletteAlreadyUnlocked
    "Palette already unlocked",
    // ShopMsgUnlockFailed
    "Failed to unlock palette",
    // ShopMsgPaletteUnlocked
    "Palette unlocked!",
    // ShopMsgPaletteSelectFailed
    "Failed to change the color palette. Please try again.",
    // ProfileMsgLoadFailed
    "Failed to load profile",
    // ProfileMsgUsernameTooShort
    "Username must be at least {min} characters",
    // ProfileMsgUsernameTooLong
    "Username must not exceed {max} characters",
    // ProfileMsgUsernameInvalidChars
    "Username can only contain letters, numbers, and underscores",
    // ProfileMsgVerifyFailed
    "Unable to verify account status. Please try again.",
    // ProfileMsgUsernameTaken
    "Username already taken",
    // ProfileMsgUsernameUpdatedSyncing
    "Username updated. Your friends list may take a moment to refresh.",
    // ProfileMsgUsernameUpdated
    "Username updated successfully",
    // ProfileMsgUpdateFailed
    "Failed to update profile",
    // ProfileMsgSetUsernameFailed
    "Failed to set username",
    // ProfileMsgDeleteFailed
    "Failed to delete account",
    // ProfileMsgInvalidPassword
    "Invalid password. Please try again.",
    // ProfileMsgGoogleReauthFailed
    "Google re-authentication failed. Please try again.",
    // ProfileMsgGoogleNoToken
    "Google sign-in failed: no ID token.",
    // ProfileMsgGoogleSignInFailed
    "Google sign-in failed. Please try again.",
    // ProfileGoogleReauthHint
    "Re-authenticate with your Google account to confirm.",
    // ProfileContinueWithGoogle
    "Continue with Google",
    // SettingsMsgLanguageSaveFailed
    "Failed to save language setting. Please try again.",
    // SettingsMsgFontSaveFailed
    "Failed to save font size. Please try again.",
    // SettingsMsgThemeSaveFailed
    "Failed to save theme setting. Please try again.",
    // SettingsMsgAutoThemeFailed
    "Failed to disable auto theme. Please try again.",
    // SettingsMsgVoiceSaveFailed
    "Failed to save voice setting. Please try again.",
    // SettingsMsgNotificationSaveFailed
    "Failed to save notification setting. Please try again.",
    // AuthMsgEmailEmpty
    "Email cannot be empty",
    // AuthMsgEmailInvalid
    "Invalid email format",
    // AuthMsgTooManyLogins
    "Too many login attempts. Please try again later.",
    // AuthMsgTooManyResets
    "Too many password reset attempts. Please try again later.",
    // AuthMsgGoogleEmptyToken
    "Google sign-in failed: empty ID token.",
    // AuthMsgGoogleNoToken
    "Google sign-in failed: no ID token returned.",
    // AuthMsgGoogleFailedCode
    "Google sign-in failed (code {code}).",
    // AuthMsgGoogleNotConfigured
    "Google sign-in is not configured for this build.",
    // ErrUnknown
    "Unknown error occurred.",
    // ErrNetworkFailed
    "Network connection failed. Please check your internet connection.",
    // ErrOperationTimedOut
    "The operation timed out. Please try again.",
    // ErrCancelled
    "Operation was cancelled.",
    // ErrUnexpected
    "An unexpected error occurred. Please try again.",
    // ErrAuthInvalidEmail
    "The email address is badly formatted.",
    // ErrAuthWrongPassword
    "Invalid password.",
    // ErrAuthUserNotFound
    "No account found with this email.",
    // ErrAuthUserDisabled
    "This account has been disabled.",
    // ErrAuthTooManyRequests
    "Too many requests. Please try again later.",
    // ErrAuthEmailInUse
    "The email address is already in use by another account.",
    // ErrAuthFailed
    "Authentication failed. Please try again.",
    // ErrDbPermission
    "You do not have permission to access this data.",
    // ErrDbUnavailable
    "Service currently unavailable. Please try again later.",
    // ErrDbGeneric
    "Database error. Please try again.",

    // --- Phase 1 part 5: learning, word bank, custom words, favorites and empty states ---
    // LearningMsgLoadFailed
    "Failed to load learning sheets.",
    // LearningMsgSheetLoadFailed
    "Failed to load the learning sheet.",
    // LearningMsgSheetGenerateCancelled
    "Learning sheet generation cancelled.",
    // LearningMsgSheetGenerateFailed
    "Failed to generate the learning sheet. Please try again.",
    // LearningMsgQuizParseIncomplete
    "The quiz has only {parsed} of {total} questions. Please regenerate it.",
    // LearningMsgQuizGenerateCancelled
    "Quiz generation cancelled.",
    // LearningMsgQuizGenerateFailed
    "Failed to generate the quiz. Please try again.",
    // LearningMsgShareNotReady
    "Sheet content is not ready. Please wait for it to load.",
    // QuizMsgNotGenerated
    "No quiz generated yet.",
    // QuizMsgCorrupted
    "Stored quiz is corrupted. Please regenerate.",
    // QuizMsgLoadFailed
    "Failed to load quiz.",
    // QuizMsgSubmitFailed
    "Failed to submit quiz. Please try again.",
    // ShareMsgFailed
    "Failed to share. Please try again.",
    // WordBankMsgLoadFailed
    "Failed to load the word bank.",
    // WordBankMsgDeleteFailed
    "Failed to delete the word. Please try again.",
    // WordBankMsgNeedMoreRecords
    "Need {count} more records to refresh word bank",
    // WordBankMsgNoHistory
    "No translation history found for this language",
    // WordBankMsgGenerateFailed
    "Failed to generate word bank. Please try again.",
    // WordBankMsgShareIncomplete
    "Word data is incomplete. Refresh and try again.",
    // CustomWordsMsgOriginalRequired
    "Original word is required",
    // CustomWordsMsgOriginalTooLong
    "Original word must not exceed {max} characters",
    // CustomWordsMsgTranslatedRequired
    "Translated word is required",
    // CustomWordsMsgTranslatedTooLong
    "Translated word must not exceed {max} characters",
    // CustomWordsMsgPronunciationTooLong
    "Pronunciation must not exceed {max} characters",
    // CustomWordsMsgExampleTooLong
    "Example must not exceed {max} characters",
    // CustomWordsMsgDuplicate
    "This word already exists in your custom word bank",
    // CustomWordsMsgAddFailed
    "Failed to add word",
    // CustomWordsMsgInvalidLanguageUpdate
    "Invalid language update request",
    // CustomWordsMsgTranslateFailed
    "Translation failed: {detail}",
    // CustomWordsMsgUpdateLanguageFailed
    "Failed to update word language",
    // CustomWordsMsgLoadFailed
    "Failed to load custom words",
    // FavoritesMsgLoadFailed
    "Failed to load favorites",
    // FavoritesMsgLoadMoreFailed
    "Failed to load more favorites",
    // FavoritesMsgRefreshFailed
    "Failed to refresh favorites",
    // FavoritesMsgRemoveFailed
    "Failed to remove favorite",
    // FavoritesMsgDeleteSelectedFailed
    "Failed to delete selected items",
    // FavoritesLoadMore
    "Load More",
    // A11yConfirmDelete
    "Confirm delete",
    // A11yDeleteMode
    "Delete mode",
    // A11yExpand
    "Expand",
    // A11yCollapse
    "Collapse",
    // EmptyNoHistoryTitle
    "No History Yet",
    // EmptyNoFavoritesTitle
    "No Favorites",
    // EmptyNoLearningTitle
    "No Learning Materials",
    // EmptySharedItemsMessage
    "No items shared with you yet",
    // SharedMaterialLoadingContent
    "Loading content...",
    // HelpVersionTemplate
    "Version: {version}",

    // --- Phase 2d: guest bottom bar ---
    // NavSignInToUse
    "Sign in to use {feature}.",
    // NavSignInAction
    "Sign in",
    // NavTabLocked
    "Locked",

    // --- Phase 3: Home dashboard ---
    // HomeRecentTitle
    "Recent translations",
    // HomeRecentEmpty
    "Your latest translations will show here.",
    // HomeSeeAll
    "See all",
    // HomeQuickActionsTitle
    "Start translating",
    // HomeGuestTitle
    "Sign in to get more",

    // --- Phase 3: Translate tools ---
    // TranslateSwapLanguages
    "Swap languages",
    // TranslateShare
    "Share",
    // TranslateSaveFavorite
    "Save to favorites",
    // TranslateAddToWords
    "Add to my words",
    // TranslateCopied
    "Copied",
    // TranslateSavedFavorite
    "Saved to favorites",
    // TranslateAlreadyFavorite
    "Already in your favorites",
    // TranslateAddedToWords
    "Added to my words",
    // TranslateFavoritesFull
    "Favorites are full. Remove one to save another.",
    // TranslateAutoTranslate
    "Translate after speaking",
    // FavoritesAddNote
    "Add note",
    // FavoritesEditNote
    "Edit note",
    // FavoritesNoteLabel
    "Note",
    // FavoritesNoteSaved
    "Note saved",
    // FavoritesNoteSaveFailed
    "Could not save the note. Please try again.",
    // FavoritesFilterAll
    "All",
    // QuizFeedbackCorrect
    "Correct!",
    // QuizFeedbackWrong
    "Not quite",
    // QuizStateCorrectAnswer
    "Correct answer",
    // QuizStateWrongAnswer
    "Wrong answer",
    // QuizUnansweredTitle
    "Some questions have no answer",
    // QuizUnansweredMessage
    "{count} questions have no answer. They will count as wrong.",
    // QuizSubmitAnyway
    "Submit anyway",
    // QuizGoToUnanswered
    "Answer them",
    // QuizResultExcellent
    "Excellent work!",
    // QuizResultGood
    "Good effort!",
    // QuizResultKeepPractising
    "Keep practising!",
    // QuizPracticeWrong
    "Practice wrong answers",
    // QuizPracticeNoCoins
    "Practice round: no coins are given.",
    // LearningSheetStartQuiz
    "Start quiz",
    // LearningCardCountTemplate
    "{count} translations",
    // LearningCardWaitOther
    "Another sheet is being generated. Please wait.",
    // LearningCardReadyFirst
    "Ready to generate your first sheet.",
    // LearningCardReadyRegen
    "Enough new translations for a new sheet.",
    // LearningCardOpenSheet
    "Open sheet",
    // ReviewTitle
    "Review",
    // ReviewShowAnswer
    "Show answer",
    // ReviewGradeAgain
    "Again",
    // ReviewGradeHard
    "Hard",
    // ReviewGradeGood
    "Good",
    // ReviewGradeEasy
    "Easy",
    // ReviewIntervalDaysTemplate
    "{days}d",
    // ReviewProgressTemplate
    "{current} / {total}",
    // ReviewNewBadge
    "New",
    // ReviewTapToFlip
    "Tap the card to see the answer",
    // ReviewListen
    "Listen",
    // ReviewEmptyTitle
    "No words to review yet",
    // ReviewEmptyMessage
    "Generate a word bank or add your own words first.",
    // ReviewOpenWordBank
    "Open word bank",
    // ReviewCaughtUpTitle
    "All caught up!",
    // ReviewCaughtUpTomorrow
    "Come back tomorrow for your next review.",
    // ReviewCaughtUpTemplate
    "Your next review is in {days} days.",
    // ReviewFinishedTitle
    "Session complete",
    // ReviewFinishedTemplate
    "Cards reviewed: {count}",
    // ReviewLoadError
    "Could not load your words. Check your connection and try again.",
    // ReviewDoneButton
    "Done",
    // LearningCardReview
    "Review words",
    // ReviewAnswerLabel
    "Meaning",
    // ReviewGradePrompt
    "How well did you remember it?",
    // StatsTitle
    "Your progress",
    // StatsCurrentStreak
    "Current streak",
    // StatsBestStreak
    "Best streak",
    // StatsToday
    "Today",
    // StatsDaysUnit
    "days",
    // StatsDailyGoalTitle
    "Daily goal",
    // StatsDailyGoalHint
    "Each translation, review card and quiz answer counts as 1.",
    // StatsWeekTitle
    "Last 7 days",
    // StatsWeekSummaryTemplate
    "{count} actions in the last 7 days",
    // StatsCalendarTitle
    "Last 12 weeks",
    // StatsCalendarSummaryTemplate
    "Active on {count} of the last 84 days",
    // StatsCalendarLess
    "Less",
    // StatsCalendarMore
    "More",
    // StatsQuizTitle
    "Quiz scores",
    // StatsQuizEmpty
    "Finish a quiz to see your scores here.",
    // StatsQuizSummaryTemplate
    "Latest score {latest}%, average {average}%",
    // StatsLanguagesTitle
    "Translations by language",
    // StatsLanguagesEmpty
    "No translations yet.",
    // HomeTodayTitle
    "Today's goal",
    // HomeGoalTemplate
    "{done} of {goal} done",
    // HomeGoalReached
    "Goal reached. Well done!",
    // HomeStreakTemplate
    "Day streak: {days}",
    // HomeSeeProgress
    "See your progress",
    // WordBankSearchHint
    "Search words",
    // WordBankClearSearch
    "Clear search",
    // WordBankFilterAll
    "All",
    // WordBankLevelBeginner
    "Beginner",
    // WordBankLevelIntermediate
    "Intermediate",
    // WordBankLevelAdvanced
    "Advanced",
    // WordBankShowingTemplate
    "{shown} of {total} words",
    // WordBankClearFilters
    "Clear filters",
    // ChatDateToday
    "Today",
    // ChatDateYesterday
    "Yesterday",
    // ChatHideOriginal
    "Hide Original",
    // ChatJumpToLatest
    "Go to latest messages",
    // ChatEmptyHint
    "Tip: tap Translate to read your friend's messages in your language.",
    // ShareNewLabel
    "New",
    // ShareAddToMyWords
    "Add to my words",
    // FriendsSearchHint
    "Find people by username",
    // FriendsMoreOptions
    "More options for {username}",
    // FriendsRemoveSelectedTemplate
    "Remove ({count})",
    // ShareSendToFriend
    "Send to friend",
    // ShareSentTemplate
    "Sent to {username}",
    // SettingsAccountTitle
    "Account",
    // SettingsAppearanceTitle
    "Appearance",
    // SettingsLearningTitle
    "Learning",
    // SettingsAppearanceGuestDesc
    "Saved on this device only. Sign in to keep them in your account.",
    // A11yShowPassword
    "Show password",
    // A11yHidePassword
    "Hide password",
    // A11yLoading
    "Loading",
    // PermissionOpenSettings
    "Open settings",
    // PermissionBlockedMessage
    "This permission is turned off. Open Settings, go to Permissions and allow it.",
    // MicPermissionTitle
    "Use your microphone",
    // NotifPermissionTitle
    "Turn on notifications?",
    // NotifPermissionMessage
    "Get a notice when a friend sends you a message, a friend request or a " +
            "shared item. You can turn this off at any time in your phone's settings.",
    // ActionNotNow
    "Not now",
    // OnboardingLanguageTitle
    "Choose your language",
    // OnboardingLanguageDesc
    "The app will show its text in this language. You can change it later in Settings.",
    // OnboardingPageIndicator
    "Page {current} of {total}",
    // ShopCoinsHowTitle
    "How to earn coins",
    // ShopCoinsSpendLine
    "• Spend coins here on more history records and new color palettes",
    // ErrSpeechTimedOut
    "Recognition timed out. Please try again.",
    // ErrSpeechNoMatch
    "No speech detected. Please speak clearly and try again.",
    // ErrSpeechBadRequest
    "Invalid request. Please check your settings.",
    // ErrSpeechFailed
    "Speech recognition failed. Please try again.",
    // ErrTranslationTimedOut
    "Translation timed out. Please try again.",
    // ErrServiceBusy
    "Service temporarily unavailable. Please try again later.",
    // ErrTranslationUnavailable
    "Translation service unavailable. Please restart the app and try again.",
    // ErrTranslationInvalidInput
    "Invalid input. Please check your text and try again.",
    // ErrTranslationFailed
    "Translation failed. Please try again.",
    // ErrLanguageNotSupported
    "Selected language is not supported.",
    // ErrOcrNoText
    "No text detected in image. Please try a clearer image.",
    // ErrOcrLoadFailed
    "Failed to load image. Please try again.",
    // ErrOcrFailed
    "Image recognition failed. Please try again.",
    // ErrTtsFailed
    "Speech synthesis failed. Please try again.",
    // ErrTtsNoText
    "No text to speak.",

    // --- Extended Error Messages (localized) ---

    // --- Offline translation (Round 1, ADR 0009) ---
    // OfflineLanguagesTitle
    "Offline languages",
    // OfflineLanguagesRowDesc
    "Translate typed text without internet",
    // OfflineLanguagesIntro
    "Download a language to translate typed text without internet. Speech and listening still need internet.",
    // OfflineLangChinese
    "Chinese (Cantonese, Traditional, Simplified)",
    // OfflineLangEnglishNote
    "Needed for every offline language",
    // OfflinePackSize
    "About {size} MB",
    // OfflinePackDownload
    "Download",
    // OfflinePackDownloading
    "Downloading…",
    // OfflinePackWaitingWifi
    "Waiting for Wi-Fi",
    // OfflinePackDownloaded
    "Downloaded",
    // OfflinePackFailed
    "Download failed",
    // OfflinePackDeleteTitle
    "Delete {language}?",
    // OfflinePackDeleteMessage
    "You can download it again later.",
    // OfflinePackDeleteFailed
    "Could not delete the language. Please try again.",
    // OfflineWifiOnly
    "Download over Wi-Fi only",
    // OfflineCantoneseNote
    "Without internet, Cantonese gives standard written Chinese in Hong Kong characters, not written Cantonese.",
    // OfflineByGoogle
    "Offline translation by Google",
    // OfflineNeedsInternet
    "Needs internet",
    // OfflinePackMissing
    "To translate this pair without internet, download its languages in Offline languages.",
    // OfflineNeedSourceLanguage
    "Without internet, please choose the From language.",
    // OfflineLanguageNotAvailable
    "Without internet, only English, Chinese and Japanese can be translated.",
    // OfflineTranslationFailed
    "Offline translation failed. Please try again.",
    // HelpOfflineBody
    "Typed text can be translated without internet once you download its languages in Settings " +
        "> Offline languages. Offline results are less accurate, and Cantonese gives standard " +
        "written Chinese. Speech and listening still need internet. Offline translation by Google.",
    // OfflineWifiOnlyActiveNote
    "Downloads already started keep their setting; changes apply to new downloads.",
    // --- Photo translation (Round 2) ---
    // PhotoTranslateTitle
    "Photo translation",
    // PhotoReading
    "Reading the text…",
    // PhotoTranslating
    "Translating…",
    // PhotoShowTranslated
    "Translated",
    // PhotoShowOriginal
    "Original",
    // PhotoTextList
    "Text list",
    // PhotoShowPhoto
    "Show photo",
    // PhotoTapHint
    "Tap a block to copy, listen to or save it.",
    // PhotoTranslationLabel
    "Translation",
    // PhotoUseAllText
    "Use all text in Translate",
    // PhotoUseInTranslate
    "Use in Translate",
    // PhotoSaveToHistory
    "Save to history",
    // PhotoSavedToHistory
    "Saved to history",
    // PhotoSaveFailed
    "Could not save. Please try again.",
    // PhotoSaveNeedsLanguage
    "Choose the From language to save this.",
    // PhotoTranslateFailed
    "Could not translate this photo. Please try again.",
    // HelpPhotoBody
    "Take or choose a photo on Translate to see the translation on the photo itself. Switch " +
        "between Translated and Original, pinch to zoom, and tap a block to copy, listen to, save " +
        "or use it. Text list shows every block as text. Text on curved or busy backgrounds may not " +
        "be covered neatly.",
)
