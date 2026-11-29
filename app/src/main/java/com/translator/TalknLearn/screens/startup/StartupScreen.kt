package com.translator.TalknLearn.screens.startup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.translator.TalknLearn.R
import com.translator.TalknLearn.core.rememberTranslator
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import kotlinx.coroutines.delay

/**
 * Compose startup / splash screen shown immediately after the OS splash screen.
 * Replicates the full design (text, accent elements, decorations) that the
 * Android SplashScreen API cannot display on its own.
 * Automatically navigates away after [DISPLAY_DURATION_MS] ms.
 *
 * Colours come from the theme (ADR 0007), so the screen follows the chosen
 * palette and dark mode instead of always showing a fixed light design.
 */
@Composable
fun StartupScreen(appLanguageState: AppLanguageState, onFinished: () -> Unit) {
    val t = rememberTranslator(appLanguageState)
    LaunchedEffect(Unit) {
        delay(DISPLAY_DURATION_MS)
        onFinished()
    }

    val statusBarPadding = WindowInsets.statusBars.asPaddingValues()
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.surface)
    ) {
        // ── Top navy accent bar (below status bar) ─────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarPadding.calculateTopPadding())
                .height(8.dp)
                .background(colors.primary)
                .align(Alignment.TopStart)
        )

        // ── Subtle top-left decoration circle ─────────────────────────────
        Box(
            modifier = Modifier
                .padding(start = 40.dp, top = 100.dp + statusBarPadding.calculateTopPadding())
                .size(20.dp)
                .clip(CircleShape)
                .background(colors.primaryContainer.copy(alpha = 0.4f))
                .align(Alignment.TopStart)
        )

        // ── Gold sparkle diamond near the logo ────────────────────────────
        Box(
            modifier = Modifier
                .padding(end = 104.dp, top = 192.dp + statusBarPadding.calculateTopPadding())
                .size(10.dp)
                .rotate(45f)
                .background(colors.tertiary)
                .align(Alignment.TopEnd)
        )

        // ── Large faint decoration circle – bottom-right ──────────────────
        Box(
            modifier = Modifier
                .padding(end = 0.dp, bottom = 80.dp)
                .offset(x = 50.dp)
                .size(100.dp)
                .clip(CircleShape)
                .background(colors.primary.copy(alpha = 0.06f))
                .align(Alignment.BottomEnd)
        )

        // ── Main content: circle logo + text ──────────────────────────────
        StartupBranding(
            t = t,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
        )

        // ── Bottom: three accent dots + short navy bar ────────────────────
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 56.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(8.dp).clip(CircleShape).background(colors.primaryContainer))
                Box(Modifier.size(8.dp).clip(CircleShape).background(colors.primary))
                Box(Modifier.size(8.dp).clip(CircleShape).background(colors.tertiary))
            }

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .width(180.dp)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(colors.primary)
            )
        }
    }
}

private const val DISPLAY_DURATION_MS = 1800L

/** Logo, app name and tagline in the middle of the startup screen. */
@Composable
private fun StartupBranding(t: (UiTextKey) -> String, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        // Navy circle with speech bubbles (ic_splash_logo vector)
        Icon(
            painter = painterResource(id = R.drawable.ic_splash_logo),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(160.dp)
        )

        Spacer(modifier = Modifier.height(36.dp))

        Text(
            text = t(UiTextKey.HomeTitle),
            fontSize = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = t(UiTextKey.StartupTagline),
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(48.dp))
    }
}
