package com.translator.TalknLearn.screens.speech.photo

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.theme.AppSpacing

/** What the Photo translation screen can do; each lambda is one control. */
internal data class PhotoTranslateActions(
    val onBack: () -> Unit = {},
    val onToggleOriginal: () -> Unit = {},
    val onShowTextList: (Boolean) -> Unit = {},
    val onSelectBlock: (Int?) -> Unit = {},
    val onRetry: () -> Unit = {},
    val onUseAllText: (String) -> Unit = {},
    val onOpenOfflineLanguages: () -> Unit = {},
)

/** What a block's sheet can do. */
internal data class PhotoBlockActions(
    val onCopy: (String) -> Unit = {},
    val onListen: (PhotoBlock) -> Unit = {},
    val onSave: (PhotoBlock) -> Unit = {},
    val onUseInTranslate: (PhotoBlock) -> Unit = {},
)

/** The screen's actions, wired to [viewModel]. Using text from the photo closes the screen. */
internal fun photoActions(
    viewModel: PhotoTranslateViewModel,
    onOpenOfflineLanguages: () -> Unit,
    onUseText: (String) -> Unit,
) = PhotoTranslateActions(
    onBack = viewModel::close,
    onToggleOriginal = viewModel::toggleOriginal,
    onShowTextList = viewModel::setShowTextList,
    onSelectBlock = viewModel::selectBlock,
    onRetry = viewModel::retry,
    onUseAllText = { text ->
        onUseText(text)
        viewModel.close()
    },
    onOpenOfflineLanguages = {
        viewModel.close()
        onOpenOfflineLanguages()
    },
)

/** A block sheet's actions, wired to [viewModel]. "Use in Translate" closes the screen. */
internal fun photoBlockActions(
    viewModel: PhotoTranslateViewModel,
    copy: (String) -> Unit,
    listen: (PhotoBlock) -> Unit,
    onUseInTranslate: (PhotoBlock) -> Unit,
) = PhotoBlockActions(
    onCopy = copy,
    onListen = listen,
    onSave = { viewModel.saveBlock(it.id) },
    onUseInTranslate = { block ->
        onUseInTranslate(block)
        viewModel.close()
    },
)

/** The largest zoom a pinch can reach. */
private const val MAX_ZOOM = 5f

/**
 * Shows the Photo translation screen while [state] has a photo (plan §3.1),
 * in place of the Translate screen. Back steps out of the sheet, then the
 * text list, then closes the screen.
 */
@Composable
internal fun PhotoTranslateHost(
    state: PhotoTranslateUiState,
    viewModel: PhotoTranslateViewModel,
    t: (UiTextKey) -> String,
    isOnline: Boolean,
    actions: PhotoTranslateActions,
    blockActions: PhotoBlockActions,
) {
    AppSnackbarEffect(message = state.messageKey?.let(t), onShown = viewModel::clearMessage)
    BackHandler {
        when {
            state.selectedBlockId != null -> viewModel.selectBlock(null)
            state.showTextList -> viewModel.setShowTextList(false)
            else -> actions.onBack()
        }
    }
    state.selectedBlock?.let { block ->
        PhotoBlockSheet(
            block = block,
            isSaved = block.id in state.savedBlockIds,
            isOnline = isOnline,
            t = t,
            actions = blockActions,
            onDismiss = { viewModel.selectBlock(null) },
        )
    }
    PhotoTranslateContent(state = state, t = t, actions = actions)
}

/**
 * The screen body, with no view model, so screenshot tests can show each
 * phase: reading, the translated photo, the text list and a failure.
 */
@Composable
internal fun PhotoTranslateContent(
    state: PhotoTranslateUiState,
    t: (UiTextKey) -> String,
    actions: PhotoTranslateActions,
) {
    val ready = state.phase as? PhotoPhase.Ready
    StandardScreenScaffold(
        title = t(UiTextKey.PhotoTranslateTitle),
        onBack = actions.onBack,
        backContentDescription = t(UiTextKey.NavBack),
        hasBottomNav = true,
        actions = {
            if (ready != null) {
                IconButton(onClick = { actions.onShowTextList(!state.showTextList) }) {
                    Icon(
                        imageVector = if (state.showTextList) Icons.Filled.Image else Icons.AutoMirrored.Filled.List,
                        contentDescription = t(
                            if (state.showTextList) UiTextKey.PhotoShowPhoto else UiTextKey.PhotoTextList,
                        ),
                    )
                }
            }
        },
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (val phase = state.phase) {
                PhotoPhase.Closed -> Unit
                is PhotoPhase.Working -> WorkingBody(phase.step, t)
                is PhotoPhase.Failed -> FailedBody(phase, t, actions)
                is PhotoPhase.Ready -> ReadyBody(phase.result, state, t, actions)
            }
        }
    }
}

@Composable
private fun WorkingBody(step: PhotoStep, t: (UiTextKey) -> String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CircularProgressIndicator()
        Text(
            text = t(if (step == PhotoStep.Reading) UiTextKey.PhotoReading else UiTextKey.PhotoTranslating),
            modifier = Modifier.padding(top = AppSpacing.medium),
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@Composable
private fun FailedBody(phase: PhotoPhase.Failed, t: (UiTextKey) -> String, actions: PhotoTranslateActions) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.screenGutter),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = t(phase.key), style = MaterialTheme.typography.bodyLarge)
        if (phase.key == UiTextKey.OfflinePackMissing) {
            Button(onClick = actions.onOpenOfflineLanguages) { Text(t(UiTextKey.OfflineLanguagesTitle)) }
        } else if (phase.key != UiTextKey.ErrOcrNoText) {
            Button(onClick = actions.onRetry) { Text(t(UiTextKey.ErrorRetryButton)) }
        }
        phase.allText?.takeIf { it.isNotBlank() }?.let { text ->
            OutlinedButton(onClick = { actions.onUseAllText(text) }) { Text(t(UiTextKey.PhotoUseAllText)) }
        }
    }
}

@Composable
private fun ReadyBody(
    result: PhotoResult,
    state: PhotoTranslateUiState,
    t: (UiTextKey) -> String,
    actions: PhotoTranslateActions,
) {
    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = AppSpacing.screenGutter),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (!state.showTextList) {
                FilterChip(
                    selected = !state.showOriginal,
                    onClick = { if (state.showOriginal) actions.onToggleOriginal() },
                    label = { Text(t(UiTextKey.PhotoShowTranslated)) },
                )
                FilterChip(
                    selected = state.showOriginal,
                    onClick = { if (!state.showOriginal) actions.onToggleOriginal() },
                    label = { Text(t(UiTextKey.PhotoShowOriginal)) },
                )
            }
        }
        Box(Modifier.weight(1f).fillMaxWidth()) {
            if (state.showTextList) {
                PhotoTextList(result.blocks, t, onSelect = { actions.onSelectBlock(it.id) })
            } else {
                ZoomablePhoto(
                    bitmap = if (state.showOriginal) result.original else result.translated,
                    blocks = result.blocks,
                    onSelect = { actions.onSelectBlock(it.id) },
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.screenGutter, vertical = AppSpacing.small),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            if (result.onDevice) OnDeviceLabel(t)
            OutlinedButton(onClick = { actions.onUseAllText(result.allText) }, modifier = Modifier.fillMaxWidth()) {
                Text(t(UiTextKey.PhotoUseAllText))
            }
        }
    }
}

@Composable
private fun OnDeviceLabel(t: (UiTextKey) -> String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        Icon(Icons.Outlined.CloudOff, contentDescription = null, modifier = Modifier.size(16.dp))
        Text(
            text = t(UiTextKey.OfflineByGoogle),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/**
 * The photo, fitted to the space, with pinch zoom and pan. Each block has an
 * invisible tap target on top, which also gives TalkBack the translation,
 * because a screen reader cannot read text drawn into a picture.
 */
@Composable
private fun ZoomablePhoto(bitmap: Bitmap, blocks: List<PhotoBlock>, onSelect: (PhotoBlock) -> Unit) {
    val image = remember(bitmap) { bitmap.asImageBitmap() }
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    val zoom = rememberTransformableState { zoomChange, panChange, _ ->
        scale = (scale * zoomChange).coerceIn(1f, MAX_ZOOM)
        offset = if (scale == 1f) Offset.Zero else offset + panChange
    }
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .transformable(zoom)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationX = offset.x
                translationY = offset.y
            },
    ) {
        val density = LocalDensity.current
        val boxWidth = constraints.maxWidth.toFloat()
        val boxHeight = constraints.maxHeight.toFloat()
        val fit = minOf(boxWidth / bitmap.width, boxHeight / bitmap.height)
        val left = (boxWidth - bitmap.width * fit) / 2f
        val top = (boxHeight - bitmap.height * fit) / 2f
        Image(
            bitmap = image,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize(),
        )
        blocks.forEach { block ->
            with(density) {
                Box(
                    modifier = Modifier
                        .offset(x = (left + block.box.left * fit).toDp(), y = (top + block.box.top * fit).toDp())
                        .size(width = (block.box.width * fit).toDp(), height = (block.box.height * fit).toDp())
                        .semantics { contentDescription = block.translated.ifBlank { block.original } }
                        .clickable { onSelect(block) },
                )
            }
        }
    }
}

/** Every block as text, original then translation: the accessible view of the photo. */
@Composable
private fun PhotoTextList(blocks: List<PhotoBlock>, t: (UiTextKey) -> String, onSelect: (PhotoBlock) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = AppSpacing.screenGutter),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        items(blocks, key = { it.id }) { block ->
            Card(modifier = Modifier.fillMaxWidth().clickable { onSelect(block) }) {
                Column(
                    modifier = Modifier.padding(AppSpacing.medium),
                    verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
                ) {
                    Text(
                        text = block.original,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(text = block.translated, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        item { Text(t(UiTextKey.PhotoTapHint), style = MaterialTheme.typography.labelMedium) }
    }
}

/** One block's original, translation and actions (plan §3.1 step 4). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PhotoBlockSheet(
    block: PhotoBlock,
    isSaved: Boolean,
    isOnline: Boolean,
    t: (UiTextKey) -> String,
    actions: PhotoBlockActions,
    onDismiss: () -> Unit,
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = AppSpacing.screenGutter, vertical = AppSpacing.small),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            Text(t(UiTextKey.PhotoShowOriginal), style = MaterialTheme.typography.labelMedium)
            Text(block.original, style = MaterialTheme.typography.bodyLarge)
            Text(t(UiTextKey.PhotoTranslationLabel), style = MaterialTheme.typography.labelMedium)
            Text(block.translated, style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
                TextButton(onClick = { actions.onCopy(block.translated) }) { Text(t(UiTextKey.CopyButton)) }
                TextButton(onClick = { actions.onListen(block) }, enabled = isOnline) {
                    Text(t(if (isOnline) UiTextKey.SpeakTranslationButton else UiTextKey.OfflineNeedsInternet))
                }
            }
            OutlinedButton(
                onClick = { actions.onSave(block) },
                enabled = !isSaved,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(t(if (isSaved) UiTextKey.PhotoSavedToHistory else UiTextKey.PhotoSaveToHistory))
            }
            Button(onClick = { actions.onUseInTranslate(block) }, modifier = Modifier.fillMaxWidth()) {
                Text(t(UiTextKey.PhotoUseInTranslate))
            }
        }
    }
}
