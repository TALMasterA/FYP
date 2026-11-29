package com.translator.TalknLearn.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes

/**
 * Material 3 shape scale for the app. Components pick a size by role:
 * chips and small buttons use `small`, cards use `medium` or `large`,
 * sheets and dialogs use `extraLarge`. Values come from [AppCorners].
 */
val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(AppCorners.extraSmall),
    small = RoundedCornerShape(AppCorners.small),
    medium = RoundedCornerShape(AppCorners.medium),
    large = RoundedCornerShape(AppCorners.large),
    extraLarge = RoundedCornerShape(AppCorners.extraLarge),
)
