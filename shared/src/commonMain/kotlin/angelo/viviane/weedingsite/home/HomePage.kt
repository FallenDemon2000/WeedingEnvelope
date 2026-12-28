package angelo.viviane.weedingsite.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import angelo.viviane.weedingsite.content.WeddingContent
import angelo.viviane.weedingsite.i18n.Language
import angelo.viviane.weedingsite.i18n.UiText
import angelo.viviane.weedingsite.i18n.text
import angelo.viviane.weedingsite.navigation.RSVP_HASH_ID
import angelo.viviane.weedingsite.navigation.Section
import angelo.viviane.weedingsite.platform.replaceUrlHash
import angelo.viviane.weedingsite.rsvp.RsvpDialog
import angelo.viviane.weedingsite.rsvp.RsvpFormState
import angelo.viviane.weedingsite.ui.LanguageToggle
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

/**
 * Single scrollable page: one list item per [Section] (in enum order) plus a footer.
 * The sticky menu jumps to sections, and the URL hash follows the section in view.
 */
@Composable
internal fun HomePage(
    initialSection: Section?,
    openRsvpOnStart: Boolean,
    rsvpState: RsvpFormState,
    onReplayEnvelope: () -> Unit,
    onLanguageSelect: (Language) -> Unit,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = initialSection?.ordinal ?: 0)
    val scope = rememberCoroutineScope()
    var showRsvp by remember { mutableStateOf(openRsvpOnStart) }
    val currentSection by remember { derivedStateOf { sectionInView(listState, initialSection) } }

    LaunchedEffect(listState) {
        snapshotFlow { if (showRsvp) RSVP_HASH_ID else currentSection.id.takeUnless { currentSection == Section.Invitation } }
            .distinctUntilChanged()
            .collect { replaceUrlHash(it) }
    }

    val buttonMargin = 16.dp
    Surface(modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(Modifier.fillMaxSize()) {
            Column(Modifier.fillMaxSize()) {
                SectionMenu(
                    selected = currentSection,
                    onLanguageSelect = onLanguageSelect,
                    onSelect = { section -> scope.launch { listState.animateScrollToItem(section.ordinal) } },
                )
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentPadding = PaddingValues(bottom = 56.dp + buttonMargin * 2),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    items(Section.entries, key = { it.id }) { section ->
                        when (section) {
                            Section.Invitation -> InvitationSection()
                            Section.Welcome -> WelcomeSection()
                            Section.Schedule -> ScheduleSection()
                            Section.Location -> LocationSection()
                            Section.DressCode -> DressCodeSection()
                            Section.Accommodation -> AccommodationSection()
                        }
                    }
                    item(key = "footer") { Footer(onReplayEnvelope) }
                }
            }
            ExtendedFloatingActionButton(
                onClick = { showRsvp = true },
                modifier = Modifier.align(Alignment.BottomEnd).padding(end = buttonMargin, bottom = buttonMargin),
            ) {
                Text(UiText.RsvpOpen.text)
            }
            if (showRsvp) {
                RsvpDialog(state = rsvpState, onDismiss = { showRsvp = false })
            }
        }
    }
}

private fun sectionInView(listState: LazyListState, fallback: Section?): Section {
    val sections = Section.entries
    val layout = listState.layoutInfo
    val visible = layout.visibleItemsInfo
    if (visible.isEmpty()) return fallback ?: sections.first()
    val index = if (!listState.canScrollForward) {
        sections.lastIndex
    } else {
        // The active section is the last one whose top has scrolled past the upper third of the viewport.
        val threshold = layout.viewportStartOffset + (layout.viewportEndOffset - layout.viewportStartOffset) / 3
        visible.lastOrNull { it.offset <= threshold }?.index ?: listState.firstVisibleItemIndex
    }
    return sections[index.coerceIn(0, sections.lastIndex)]
}

@Composable
private fun SectionMenu(selected: Section, onLanguageSelect: (Language) -> Unit, onSelect: (Section) -> Unit) {
    val rowState = rememberLazyListState()
    LaunchedEffect(selected) { rowState.animateScrollToItem((selected.ordinal - 1).coerceAtLeast(0)) }

    Surface(color = MaterialTheme.colorScheme.background, shadowElevation = 3.dp) {
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 6.dp)) {
                Text(
                    WeddingContent.MONOGRAM,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.Center),
                )
                LanguageToggle(onLanguageSelect, Modifier.align(Alignment.CenterEnd).padding(end = 12.dp))
            }
            LazyRow(
                state = rowState,
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                contentPadding = PaddingValues(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            ) {
                items(Section.entries, key = { it.id }) { section ->
                    MenuChip(section.title.text, selected = section == selected, onClick = { onSelect(section) })
                }
            }
        }
    }
}

@Composable
private fun MenuChip(label: String, selected: Boolean, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Box(
        Modifier
            .clip(CircleShape)
            .background(if (selected) colors.primary else colors.secondaryContainer.copy(alpha = 0.6f))
            .clickable(onClick = onClick)
            .semantics {
                role = Role.Tab
                this.selected = selected
            }
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) colors.onPrimary else colors.onSecondaryContainer,
        )
    }
}
