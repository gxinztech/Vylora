@file:OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalSharedTransitionApi::class)

package com.metrolist.shared.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.BoundsTransform
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import com.metrolist.shared.ui.icons.VyloraArrowDown
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.draw.rotate
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.horizontalScroll
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ToggleButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.round
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.metrolist.shared.constants.AlbumFilter
import com.metrolist.shared.constants.GridRowSpacing
import com.metrolist.shared.constants.GridScreenPadding
import com.metrolist.shared.constants.GridTileSpacing
import com.metrolist.shared.constants.currentGridCells
import com.metrolist.shared.constants.gridTileColumns
import com.metrolist.shared.generated.resources.Res
import com.metrolist.shared.generated.resources.display_density
import com.metrolist.shared.generated.resources.filter_downloaded
import com.metrolist.shared.generated.resources.filter_library
import com.metrolist.shared.generated.resources.library_albums_liked_empty
import com.metrolist.shared.generated.resources.library_load_failed
import com.metrolist.shared.generated.resources.liked
import com.metrolist.shared.generated.resources.playlist_direction_ascending
import com.metrolist.shared.generated.resources.playlist_direction_descending
import com.metrolist.shared.generated.resources.song_count
import com.metrolist.shared.generated.resources.try_again
import com.metrolist.shared.generated.resources.you
import com.metrolist.shared.model.AlbumItem
import com.metrolist.shared.model.ArtistItem
import com.metrolist.shared.model.EpisodeItem
import com.metrolist.shared.model.PlaylistItem
import com.metrolist.shared.model.PodcastItem
import com.metrolist.shared.model.SongItem
import com.metrolist.shared.model.SortDirection
import com.metrolist.shared.model.YTItem
import com.metrolist.shared.model.displayThumbnailUrl
import com.metrolist.shared.model.filterForLibrarySearch
import com.metrolist.shared.model.isPodcast
import com.metrolist.shared.model.isSystemPlaylist
import com.metrolist.shared.model.parseDisplayCount
import com.metrolist.shared.model.thumbnailAspectRatio
import com.metrolist.shared.settings.ArtistNameAliases
import com.metrolist.shared.settings.BlockedContent
import com.metrolist.shared.settings.HiddenLibraryItem
import com.metrolist.shared.settings.HiddenLibraryItemKey
import com.metrolist.shared.settings.HiddenLibraryItemType
import com.metrolist.shared.settings.LibraryContentSort
import com.metrolist.shared.settings.LibraryFilterType
import com.metrolist.shared.settings.LibraryGridColumnsRange
import com.metrolist.shared.settings.LibraryGridPinch
import com.metrolist.shared.settings.LibrarySorting
import com.metrolist.shared.settings.Settings
import com.metrolist.shared.settings.displayName
import com.metrolist.shared.settings.displayTitle
import com.metrolist.shared.settings.moveLibraryItems
import com.metrolist.shared.settings.orderLibraryItems
import com.metrolist.shared.ui.components.ChipShelf
import com.metrolist.shared.ui.components.CollectionPreviews
import com.metrolist.shared.ui.components.ContainedLoadingIndicator
import com.metrolist.shared.ui.components.ExpandableSearchBar
import com.metrolist.shared.ui.components.GridCard
import com.metrolist.shared.ui.components.ListCard
import com.metrolist.shared.ui.components.ReorderMenu
import com.metrolist.shared.ui.components.albumPlayOverlay
import com.metrolist.shared.ui.components.libraryArtwork
import com.metrolist.shared.ui.components.libraryCover
import com.metrolist.shared.ui.components.menuAnchorSemantics
import com.metrolist.shared.ui.components.rememberItemPlayback
import com.metrolist.shared.ui.haptics.HapticEvent
import com.metrolist.shared.ui.haptics.rememberMetrolistHaptics
import com.metrolist.shared.ui.icons.MetrolistIcons
import com.metrolist.shared.ui.icons.SongStatusIcons
import com.metrolist.shared.ui.icons.VyloraMark
import com.metrolist.shared.ui.icons.VyloraPodcast
import com.metrolist.shared.ui.menu.ExpressiveSelectionMenu
import com.metrolist.shared.ui.menu.trackPressPosition
import com.metrolist.shared.ui.navigation.AdaptiveWidthBreakpoint
import com.metrolist.shared.ui.navigation.LocalRootContentActive
import com.metrolist.shared.ui.navigation.LocalUseDesktopUi
import com.metrolist.shared.ui.navigation.blockInput
import com.metrolist.shared.ui.navigation.navigationPopupSource
import com.metrolist.shared.ui.navigation.widthBreakpoint
import com.metrolist.shared.ui.player.staticConnectedLeadingButtonShapes
import com.metrolist.shared.ui.player.staticConnectedTrailingButtonShapes
import com.metrolist.shared.ui.tv.tvFocusHighlight
import com.metrolist.shared.ui.utils.DragScrollableGrid
import com.metrolist.shared.ui.utils.desktopArrowScroll
import com.metrolist.shared.utils.isDesktop
import com.metrolist.shared.viewmodels.LibraryPresentation
import com.metrolist.shared.viewmodels.LibraryPresentationInput
import kotlinx.coroutines.flow.distinctUntilChanged
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import sh.calvin.reorderable.DragGestureDetector
import sh.calvin.reorderable.ReorderableItem
import sh.calvin.reorderable.ScrollMoveMode
import sh.calvin.reorderable.rememberReorderableLazyGridState

enum class LibraryFilter {
    TRACKS,
    PLAYLISTS,
    ARTISTS,
    ALBUMS,
    PODCASTS,
}

enum class LibrarySortType {
    DOWNLOADED,
    RECENTLY_ADDED,
    NAME,
    LAST_UPDATED,
    ARTIST,
    YEAR,
    SONG_COUNT,
    LENGTH,
    PLAYTIME,
    MANUAL,
}

@Immutable
data class LibraryContentText(
    val filterLabels: Map<LibraryFilter, String>,
    val sortLabels: Map<LibrarySortType, String>,
    val empty: String,
    val sortOptions: String,
    val grid: String,
    val list: String,
    val artist: String,
    val loading: String,
    val search: String,
    val searchPlaceholder: String,
    val searchNoResults: String,
)

data class LibraryAutoPlaylist(
    val type: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val badge: String? = null,
)

@Composable
fun rememberLibrarySearchScrollState(
    query: String,
    unfilteredState: LazyGridState,
): LazyGridState {
    val filteredState = rememberLazyGridState()
    return if (query.isBlank()) unfilteredState else filteredState
}

internal class LibraryReorderScrollConnection(
    private val isDragging: () -> Boolean,
) : NestedScrollConnection {
    // Auto-scroll at the grid edge must not pull the enclosing refresh indicator.
    override fun onPostScroll(
        consumed: Offset,
        available: Offset,
        source: NestedScrollSource,
    ): Offset = if (isDragging()) Offset(0f, available.y) else Offset.Zero
}

@Composable
fun LibraryContent(
    text: LibraryContentText,
    items: List<YTItem>,
    autoPlaylists: List<LibraryAutoPlaylist>,
    hiddenItemKeys: Set<HiddenLibraryItemKey>,
    isLoading: Boolean,
    error: Boolean = false,
    onRetry: (() -> Unit)? = null,
    isGridView: Boolean,
    selectedFilter: LibraryFilter?,
    manualOrder: String,
    topPadding: Dp,
    useGridItemSize: Boolean = true,
    onFilterChange: (LibraryFilter?) -> Unit,
    onGridViewChange: (Boolean) -> Unit,
    onManualOrderChange: (String) -> Unit,
    onItemClick: (YTItem) -> Unit,
    onPlaySongs: (List<SongItem>, Int) -> Unit,
    currentSongId: String?,
    isPlaying: Boolean,
    onAutoPlaylistClick: (String) -> Unit,
    itemContainer: @Composable (HiddenLibraryItem, YTItem?, Boolean, () -> Unit, @Composable () -> Unit) -> Unit,
    bottomPadding: Dp = 0.dp,
    extraBottomPadding: Dp = 96.dp,
    scrollState: LazyGridState,
    modifier: Modifier = Modifier,
    searchQuery: String = "",
    isSearchOpen: Boolean = false,
    onSearchQueryChange: ((String) -> Unit)? = null,
    onSearchToggle: () -> Unit = {},
    contentMatchedSongs: List<SongItem> = emptyList(),
    contentSearchHasMore: Boolean = false,
    onLoadMoreContentMatches: () -> Unit = {},
    onSearchDescendingChange: (Boolean) -> Unit = {},
    onPlayAlbum: ((AlbumItem) -> Unit)? = null,
    presentation: LibraryPresentation = remember { LibraryPresentation() },
    albumItems: List<AlbumItem>? = null,
    onEmptyAction: (LibraryFilter) -> Unit = {},
    emptyActionPopup: @Composable (LibraryFilter) -> Unit = {},
) {
    val currentSongIdState = rememberUpdatedState(currentSongId)
    val isPlayingState = rememberUpdatedState(isPlaying)
    val rootActive = LocalRootContentActive.current

    val sortingFilter = selectedFilter?.let { LibraryFilterType.valueOf(it.name) } ?: LibraryFilterType.ALL
    val sorting = Settings.shared.librarySorting(sortingFilter)
    val sortType = LibrarySortType.valueOf(sorting.sort.name)
    val sortDirection = sorting.direction
    val gridColumns = Settings.shared.libraryGridColumns
    val useDesktopUi = LocalUseDesktopUi.current
    val pinchColumns = if (useGridItemSize && !useDesktopUi) Settings.shared.libraryPinchColumns else 0
    val contentFilterVersion by BlockedContent.version.collectAsStateWithLifecycle()
    val effectiveFilter = selectedFilter.takeUnless { it == LibraryFilter.PODCASTS && Settings.shared.hidePodcasts }
    val effectiveSortType = sortType.takeIf { it.isAvailableFor(effectiveFilter) } ?: LibrarySortType.RECENTLY_ADDED
    val contentItems = albumItems?.takeIf { effectiveFilter == LibraryFilter.ALBUMS } ?: items
    val showsLikedAlbums = effectiveFilter == LibraryFilter.ALBUMS && Settings.shared.albumFilter == AlbumFilter.LIKED
    val orderableItems =
        remember(items, contentItems, effectiveSortType) {
            if (effectiveSortType == LibrarySortType.MANUAL) {
                // Keep every library key available so moving an album preserves the other items' saved positions.
                (items + contentItems)
                    .distinctBy { HiddenLibraryItem.from(it).key }
                    .filterNot { it is EpisodeItem || (it is SongItem && it.isPodcast) }
            } else {
                emptyList()
            }
        }
    val reorderOrderState = remember(manualOrder) { mutableStateOf(manualOrder) }
    var reorderOrder by reorderOrderState
    val pendingOrderState by rememberUpdatedState(reorderOrderState)
    val savedManualOrder by rememberUpdatedState(manualOrder)
    val saveManualOrder by rememberUpdatedState(onManualOrderChange)
    // Drags save on release; keep swaps from a drag cut short by leaving the screen.
    DisposableEffect(Unit) {
        onDispose {
            val pending = pendingOrderState.value
            if (pending != savedManualOrder) saveManualOrder(pending)
        }
    }
    val reorderEnabled = effectiveSortType == LibrarySortType.MANUAL && searchQuery.isBlank()
    val artistAliases =
        if (effectiveSortType == LibrarySortType.NAME && (effectiveFilter == null || effectiveFilter == LibraryFilter.ARTISTS)) {
            ArtistNameAliases.aliases
        } else {
            emptyMap()
        }
    val presentationInput =
        remember(
            contentItems,
            effectiveFilter,
            hiddenItemKeys,
            effectiveSortType,
            sortDirection,
            manualOrder,
            contentFilterVersion,
            searchQuery,
            contentMatchedSongs,
            artistAliases,
        ) {
            LibraryPresentationInput(
                contentItems,
                effectiveFilter,
                hiddenItemKeys,
                effectiveSortType,
                sortDirection,
                manualOrder,
                contentFilterVersion,
                searchQuery,
                contentMatchedSongs,
                artistAliases,
            )
        }
    val cachedItems = remember(presentation, presentationInput) { presentation.cached(presentationInput) }
    val preparedItems by produceState(cachedItems, presentation, presentationInput, rootActive, isLoading) {
        if (!rootActive || (isLoading && items.isEmpty())) return@produceState

        value = presentation.prepare(presentationInput)
    }
    LaunchedEffect(effectiveSortType, sortDirection) {
        onSearchDescendingChange(effectiveSortType == LibrarySortType.NAME && sortDirection == SortDirection.DESCENDING)
    }
    LaunchedEffect(
        scrollState,
        preparedItems,
        contentMatchedSongs.size,
        contentSearchHasMore,
        rootActive,
        searchQuery,
        effectiveFilter,
    ) {
        val searchesSongs = effectiveFilter == null || effectiveFilter == LibraryFilter.TRACKS
        if (!rootActive || !searchesSongs || searchQuery.trim().length < 2 || !contentSearchHasMore ||
            preparedItems == null
        ) {
            return@LaunchedEffect
        }
        snapshotFlow {
            val layout = scrollState.layoutInfo
            (layout.visibleItemsInfo.lastOrNull()?.index ?: 0) >= layout.totalItemsCount - 12
        }.distinctUntilChanged().collect { nearEnd ->
            if (nearEnd) onLoadMoreContentMatches()
        }
    }
    val visibleAutoPlaylists =
        remember(autoPlaylists, hiddenItemKeys, effectiveFilter, contentFilterVersion) {
            if (effectiveFilter == LibraryFilter.PLAYLISTS) {
                autoPlaylists.filter {
                    it.type == "liked" && HiddenLibraryItemKey(HiddenLibraryItemType.AUTO, it.type) !in hiddenItemKeys
                }
            } else if (effectiveFilter != null) {
                emptyList()
            } else {
                autoPlaylists.filterNot {
                    (Settings.shared.hidePodcasts && it.type in setOf("podcasts", "SE")) ||
                        HiddenLibraryItemKey(HiddenLibraryItemType.AUTO, it.type) in hiddenItemKeys
                }
            }
        }
    val searchedAutoPlaylists =
        remember(visibleAutoPlaylists, searchQuery) {
            if (searchQuery.isBlank()) {
                visibleAutoPlaylists
            } else {
                val term = searchQuery.trim()
                visibleAutoPlaylists.filter { it.title.contains(term, ignoreCase = true) }
            }
        }

    val toggleSearch = {
        if (isSearchOpen) onSearchQueryChange?.invoke("")
        onSearchToggle()
    }
    Box(modifier.fillMaxSize()) {
        val prepared = preparedItems
        if (prepared == null) {
            ContainedLoadingIndicator(Modifier.align(Alignment.Center))
            return@Box
        }
        val searchedItems =
            remember(prepared, reorderEnabled, reorderOrder) {
                if (reorderEnabled) orderLibraryItems(prepared, reorderOrder) else prepared
            }
        // filter tertentu: kalau sudah ada isi, kartu "Tambahkan ..." muncul di atas daftar
        val autoCards =
            if (effectiveFilter != null && searchQuery.isBlank() && !showsLikedAlbums && searchedItems.isNotEmpty()) {
                searchedAutoPlaylists + libraryAddCard(effectiveFilter)
            } else {
                searchedAutoPlaylists
            }
        val showEmpty = searchedItems.isEmpty() && (autoCards.isEmpty() || effectiveFilter != null) && !error

        val haptics = rememberMetrolistHaptics()

        fun moveItem(
            from: YTItem,
            to: YTItem,
            persist: Boolean = true,
        ) {
            scrollState.requestScrollToItem(scrollState.firstVisibleItemIndex, scrollState.firstVisibleItemScrollOffset)
            reorderOrder =
                moveLibraryItems(
                    orderableItems,
                    searchedItems,
                    reorderOrder,
                    HiddenLibraryItem.from(from).key,
                    HiddenLibraryItem.from(to).key,
                )
            haptics.perform(HapticEvent.DRAG_SNAP)
            if (persist) onManualOrderChange(reorderOrder)
        }
        val sizedGrid = isGridView && useGridItemSize && pinchColumns == 0
        val gridGap = if (isGridView) (14 - (if (pinchColumns > 0) pinchColumns else gridColumns) * 2).dp else 8.dp
        val currentLayout =
            LibraryLayout(
                isGridView,
                if (!isGridView) {
                    GridCells.Fixed(1)
                } else if (useGridItemSize) {
                    pinchColumns.takeIf { it > 0 }?.let { GridCells.Fixed(it) } ?: currentGridCells()
                } else {
                    LibraryGridCells(gridColumns)
                },
                horizontalGap = if (sizedGrid) GridTileSpacing else gridGap,
                verticalGap = if (sizedGrid) GridRowSpacing else gridGap,
            )
        val retainedScrollState = scrollState
        val motionScheme = MaterialTheme.motionScheme
        val artworkBounds = remember(motionScheme) { BoundsTransform { _, _ -> motionScheme.defaultSpatialSpec<Rect>() } }
        // The pinch sits outside the transition so a gesture survives the grid it started on being replaced.
        SharedTransitionLayout(Modifier.fillMaxSize().libraryGridPinch(isGridView && !useDesktopUi, useGridItemSize)) {
            AnimatedContent(
                targetState = currentLayout,
                transitionSpec = { fadeIn(motionScheme.defaultEffectsSpec()) togetherWith fadeOut(motionScheme.fastEffectsSpec()) },
                label = "libraryLayout",
            ) { layout ->
                val isGridView = layout.isGrid
                // Covers move to their new cell on the spatial spring while the rest of each item crossfades.
                val sharedArtwork: @Composable (String) -> Modifier = { key ->
                    Modifier.sharedElement(rememberSharedContentState(key), this@AnimatedContent, boundsTransform = artworkBounds)
                }
                val scrollState =
                    if (layout == currentLayout) {
                        retainedScrollState
                    } else {
                        remember(currentLayout, retainedScrollState) {
                            LazyGridState(retainedScrollState.firstVisibleItemIndex, retainedScrollState.firstVisibleItemScrollOffset)
                        }
                    }
                key(layout) {
                    val reorderState =
                        rememberReorderableLazyGridState(
                            scrollState,
                            scrollThresholdPadding = PaddingValues(top = topPadding, bottom = bottomPadding + extraBottomPadding),
                            scrollMoveMode = ScrollMoveMode.INSERT,
                        ) { from, to ->
                            if (reorderEnabled) {
                                val fromItem = searchedItems.firstOrNull { it.libraryReorderKey == from.key }
                                val toItem = searchedItems.firstOrNull { it.libraryReorderKey == to.key }
                                if (fromItem != null && toItem != null) moveItem(fromItem, toItem, persist = false)
                            }
                        }
                    // Saving on every swap re-prepares the list mid-drag and makes the rows jump, so save once the drag ends.
                    val dragging = reorderState.isAnyItemDragging
                    LaunchedEffect(dragging) {
                        if (!dragging && reorderOrder != manualOrder) onManualOrderChange(reorderOrder)
                    }
                    val reorderScrollConnection =
                        remember(reorderState) { LibraryReorderScrollConnection { reorderState.isAnyItemDragging } }
                    DragScrollableGrid(
                        columns = layout.columns,
                        state = scrollState,
                        modifier =
                            Modifier
                                .fillMaxSize()
                                .nestedScroll(reorderScrollConnection)
                                .blockInput(layout != currentLayout)
                                .desktopArrowScroll(scrollState),
                        contentPadding =
                            PaddingValues(
                                top = topPadding,
                                start = 16.dp,
                                end = 16.dp,
                                bottom = bottomPadding + extraBottomPadding,
                            ),
                        horizontalArrangement = Arrangement.spacedBy(layout.horizontalGap),
                        verticalArrangement = Arrangement.spacedBy(layout.verticalGap),
                    ) {
                        item(key = "library_header", contentType = "header", span = { GridItemSpan(maxLineSpan) }) {
                            LibraryHeader(
                                text = text,
                                selectedFilter = effectiveFilter,
                                isGridView = isGridView,
                                sortType = effectiveSortType,
                                isSearchOpen = isSearchOpen,
                                onSearchToggle = toggleSearch,
                                onFilterChange = onFilterChange,
                                onGridViewChange = onGridViewChange,
                                countLabel =
                                    effectiveFilter?.takeIf { searchQuery.isBlank() }?.let {
                                        "${searchedItems.size} ${libraryFilterNoun(it).lowercase()}"
                                    },
                            )
                        }
                        if (onSearchQueryChange != null) {
                            item(key = "library_search", contentType = "search", span = { GridItemSpan(maxLineSpan) }) {
                                ExpandableSearchBar(
                                    visible = isSearchOpen,
                                    query = searchQuery,
                                    onQueryChange = onSearchQueryChange,
                                    onClose = toggleSearch,
                                    placeholder = text.searchPlaceholder,
                                    modifier = Modifier.padding(top = 8.dp),
                                )
                            }
                        }
                        if (!isLoading && error) {
                            item(key = "library_error", contentType = "status", span = { GridItemSpan(maxLineSpan) }) {
                                Column(Modifier.fillMaxWidth().padding(24.dp)) {
                                    Text(stringResource(Res.string.library_load_failed), color = MaterialTheme.colorScheme.error)
                                    onRetry?.let { retry ->
                                        TextButton(onClick = retry, shapes = ButtonDefaults.shapes()) {
                                            Text(stringResource(Res.string.try_again))
                                        }
                                    }
                                }
                            }
                        }
                        if (showEmpty) {
                            item(key = "library_empty", contentType = "status", span = { GridItemSpan(maxLineSpan) }) {
                                Box(Modifier.fillMaxWidth().padding(48.dp), contentAlignment = Alignment.Center) {
                                    if (isLoading) {
                                        Column(
                                            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(12.dp),
                                        ) {
                                            ContainedLoadingIndicator(label = text.loading)
                                        }
                                    } else if (searchQuery.isBlank() && !showsLikedAlbums && effectiveFilter != null) {
                                        LibraryEmptyState(
                                            label = libraryFilterNoun(effectiveFilter),
                                            onAdd = { onEmptyAction(effectiveFilter) },
                                            popup = { emptyActionPopup(effectiveFilter) },
                                        )
                                    } else {
                                        Text(
                                            when {
                                                searchQuery.isNotBlank() -> {
                                                    text.searchNoResults
                                                }

                                                showsLikedAlbums -> {
                                                    stringResource(Res.string.library_albums_liked_empty)
                                                }

                                                else -> {
                                                    text.empty
                                                }
                                            },
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                                        )
                                    }
                                }
                            }
                        }
                        if (autoCards.isNotEmpty() && (effectiveFilter == null || showEmpty)) {
                            item(key = "koleksi_header", contentType = "header", span = { GridItemSpan(maxLineSpan) }) {
                                Text(
                                    "Koleksi",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(top = 8.dp),
                                )
                            }
                        }
                        items(
                            count = autoCards.size,
                            key = { "auto_${autoCards[it].type}" },
                            contentType = { "auto_playlist" },
                            span = { GridItemSpan(if (isGridView) 1 else maxLineSpan) },
                        ) { index ->
                            val playlist = autoCards[index]
                            val onCardClick = {
                                if (playlist.type == "add_playlist") {
                                    onEmptyAction(LibraryFilter.PLAYLISTS)
                                } else {
                                    onAutoPlaylistClick(playlist.type)
                                }
                            }
                            Box(Modifier.animateItem()) {
                                if (isGridView) {
                                    itemContainer(
                                        HiddenLibraryItem(
                                            HiddenLibraryItemType.AUTO,
                                            playlist.type,
                                            playlist.title,
                                            subtitle = playlist.subtitle,
                                        ),
                                        null,
                                        true,
                                        onCardClick,
                                    ) {
                                        AutoPlaylistItem(playlist, true, sharedArtwork("auto_${playlist.type}"))
                                    }
                                } else {
                                    Box(Modifier.clip(RoundedCornerShape(16.dp)).clickable(onClick = onCardClick)) {
                                        AutoPlaylistItem(playlist, false, sharedArtwork("auto_${playlist.type}"))
                                    }
                                }
                                if (playlist.type == "add_playlist") emptyActionPopup(LibraryFilter.PLAYLISTS)
                            }
                        }
                        if (!showEmpty) {
                            items(
                                count = searchedItems.size,
                                key = { index -> searchedItems[index].libraryReorderKey },
                                contentType = { index -> searchedItems[index]::class },
                                span = { GridItemSpan(if (isGridView) 1 else maxLineSpan) },
                            ) { index ->
                                val item = searchedItems[index]
                                val playback by rememberItemPlayback(item.id, currentSongIdState, isPlayingState)

                                fun moveTo(targetIndex: Int): (() -> Unit)? =
                                    searchedItems
                                        .getOrNull(targetIndex)
                                        ?.takeIf { targetIndex != index }
                                        ?.let { { moveItem(item, it) } }
                                ReorderableItem(reorderState, key = item.libraryReorderKey, enabled = reorderEnabled) {
                                    val dragHandleModifier =
                                        Modifier.draggableHandle(
                                            enabled = reorderEnabled,
                                            onDragStarted = { haptics.perform(HapticEvent.DRAG_START) },
                                            dragGestureDetector =
                                                if (isDesktop) DragGestureDetector.Press else DragGestureDetector.LongPress,
                                        )
                                    itemContainer(
                                        HiddenLibraryItem.from(item),
                                        item,
                                        isGridView,
                                        {
                                            dispatchLibraryItemClick(searchedItems, index, onPlaySongs, onItemClick)
                                        },
                                    ) {
                                        LibraryItem(
                                            artistLabel = text.artist,
                                            item = item,
                                            isGridView = isGridView,
                                            artworkModifier = sharedArtwork(item.libraryReorderKey),
                                            isCurrent = item is SongItem && playback.isCurrent,
                                            isPlaying = playback.isPlaying,
                                            onAlbumPlay =
                                                (item as? AlbumItem)?.let { album ->
                                                    onPlayAlbum?.let { play -> { play(album) } }
                                                },
                                            reorderHandle =
                                                if (reorderEnabled && searchedItems.size > 1) {
                                                    { modifier ->
                                                        ReorderMenu(
                                                            onMoveUp = moveTo(index - 1),
                                                            onMoveDown = moveTo(index + 1),
                                                            onMoveToTop = moveTo(0),
                                                            onMoveToBottom = moveTo(searchedItems.lastIndex),
                                                            modifier = modifier,
                                                            dragHandleModifier = dragHandleModifier,
                                                            onArtwork = true,
                                                        )
                                                    }
                                                } else {
                                                    null
                                                },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun Modifier.libraryGridPinch(
    enabled: Boolean,
    useGridItemSize: Boolean,
): Modifier =
    pointerInput(enabled, useGridItemSize) {
        if (!enabled) return@pointerInput
        awaitEachGesture {
            awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
            var pinch: LibraryGridPinch? = null
            do {
                val event = awaitPointerEvent(PointerEventPass.Initial)
                if (event.changes.count { it.pressed } >= 2) {
                    pinch =
                        pinch ?: LibraryGridPinch(
                            if (useGridItemSize) {
                                Settings.shared.libraryPinchColumns.takeIf { it > 0 }
                                    ?: gridTileColumns(size.width.toDp() - GridScreenPadding * 2, Settings.shared.gridItemSize)
                            } else {
                                Settings.shared.libraryGridColumns
                            },
                        )
                    val previousColumns = pinch.columns
                    val columns = pinch.zoomBy(event.calculateZoom())
                    if (columns != previousColumns && useGridItemSize) {
                        Settings.shared.libraryPinchColumns = columns
                    } else if (columns != previousColumns) {
                        Settings.shared.libraryGridColumns = columns
                    }
                }
                if (pinch != null) event.changes.forEach { it.consume() }
            } while (event.changes.any { it.pressed })
        }
    }

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun LibraryHeader(
    text: LibraryContentText,
    selectedFilter: LibraryFilter?,
    isGridView: Boolean,
    sortType: LibrarySortType,
    isSearchOpen: Boolean,
    onSearchToggle: () -> Unit,
    onFilterChange: (LibraryFilter?) -> Unit,
    onGridViewChange: (Boolean) -> Unit,
    countLabel: String? = null,
) {
    var sortExpanded by remember { mutableStateOf(false) }
    var sortMenuOffset by remember { mutableStateOf(IntOffset.Zero) }
    var gridSizeExpanded by remember { mutableStateOf(false) }
    var gridSizeMenuOffset by remember { mutableStateOf(IntOffset.Zero) }
    val sortingFilter = selectedFilter?.let { LibraryFilterType.valueOf(it.name) } ?: LibraryFilterType.ALL
    val sorting = Settings.shared.librarySorting(sortingFilter)
    val ascending = sorting.direction == SortDirection.ASCENDING
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        val tabFilters =
            LibraryFilter.entries.filterNot {
                it == LibraryFilter.TRACKS || (it == LibraryFilter.PODCASTS && Settings.shared.hidePodcasts)
            }
        val tabOptions = listOf<LibraryFilter?>(null) + tabFilters
        LibraryTabs(
            labels = tabOptions.map { filter -> filter?.let { text.filterLabels.getValue(it) } ?: "Semua" },
            selectedIndex = tabOptions.indexOf(selectedFilter).coerceAtLeast(0),
            onSelect = { onFilterChange(tabOptions[it]) },
        )
        if (selectedFilter == LibraryFilter.ALBUMS) {
            ChipShelf(
                options = AlbumFilter.entries,
                selectedOption = Settings.shared.albumFilter,
                onSelectionChange = { filter -> filter?.let { Settings.shared.albumFilter = it } },
                label = {
                    stringResource(
                        when (it) {
                            AlbumFilter.LIKED -> Res.string.liked
                            AlbumFilter.LIBRARY -> Res.string.filter_library
                        },
                    )
                },
                selectionRequired = true,
                contentPadding = PaddingValues(horizontal = 2.dp),
            )
        }
        Row(
            Modifier.fillMaxWidth().height(56.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (isDesktop && isGridView) {
                Box(Modifier.trackPressPosition { gridSizeMenuOffset = it.round() }) {
                    IconButton(
                        onClick = { gridSizeExpanded = true },
                        modifier = Modifier.size(52.dp).tvFocusHighlight(CircleShape).menuAnchorSemantics(gridSizeExpanded),
                    ) {
                        Icon(MetrolistIcons.Outlined.Tune, contentDescription = stringResource(Res.string.display_density))
                    }
                    ExpressiveSelectionMenu(
                        expanded = gridSizeExpanded,
                        onDismissRequest = { gridSizeExpanded = false },
                        anchorOffset = gridSizeMenuOffset,
                        options = LibraryGridColumnsRange.toList(),
                        selectedOption = Settings.shared.libraryGridColumns,
                        optionLabel = { it.toString() },
                        onOptionSelected = { Settings.shared.libraryGridColumns = it },
                    )
                }
            }
            val arrowTurn by animateFloatAsState(if (ascending) 180f else 0f, label = "sortArrow")
            Box(Modifier.trackPressPosition { sortMenuOffset = it.round() }) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.height(40.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Row(
                            Modifier
                                .fillMaxHeight()
                                .clickable { sortExpanded = true }
                                .menuAnchorSemantics(sortExpanded)
                                .padding(start = 16.dp, end = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(text.sortLabels.getValue(sortType), style = MaterialTheme.typography.labelLarge)
                            Icon(
                                MetrolistIcons.Outlined.KeyboardArrowDown,
                                contentDescription = text.sortOptions,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Box(
                            Modifier
                                .fillMaxHeight()
                                .clickable(enabled = sortType != LibrarySortType.MANUAL) {
                                    Settings.shared.setLibrarySorting(
                                        sortingFilter,
                                        sorting.copy(direction = if (ascending) SortDirection.DESCENDING else SortDirection.ASCENDING),
                                    )
                                }.padding(horizontal = 12.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(VyloraArrowDown, contentDescription = null, modifier = Modifier.size(18.dp).rotate(arrowTurn))
                        }
                    }
                }
                ExpressiveSelectionMenu(
                    expanded = sortExpanded,
                    onDismissRequest = { sortExpanded = false },
                    anchorOffset = sortMenuOffset,
                    options = LibrarySortType.entries.filter { it.isAvailableFor(selectedFilter) },
                    selectedOption = sortType,
                    optionLabel = { text.sortLabels.getValue(it) },
                    onOptionSelected = { option ->
                        // pilih opsi yang sama lagi = balik arah urutan (asc/desc)
                        if (option == sortType && sortType != LibrarySortType.MANUAL) {
                            Settings.shared.setLibrarySorting(
                                sortingFilter,
                                sorting.copy(direction = if (ascending) SortDirection.DESCENDING else SortDirection.ASCENDING),
                            )
                        } else {
                            Settings.shared.setLibrarySorting(
                                sortingFilter,
                                LibrarySorting(LibraryContentSort.valueOf(option.name), option.defaultDirection),
                            )
                        }
                    },
                )
            }
            Spacer(Modifier.weight(1f))
            countLabel?.let {
                Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            IconButton(
                onClick = { onGridViewChange(!isGridView) },
                modifier = Modifier.size(48.dp).tvFocusHighlight(CircleShape),
            ) {
                Icon(
                    if (isGridView) MetrolistIcons.AutoMirrored.Outlined.List else MetrolistIcons.Default.GridView,
                    contentDescription = if (isGridView) text.list else text.grid,
                    modifier = Modifier.size(26.dp),
                )
            }
        }
    }
}

private fun LibrarySortType.isAvailableFor(filter: LibraryFilter?): Boolean =
    when (this) {
        LibrarySortType.DOWNLOADED -> {
            filter == LibraryFilter.TRACKS
        }

        LibrarySortType.ARTIST, LibrarySortType.YEAR, LibrarySortType.LENGTH -> {
            filter == LibraryFilter.ALBUMS
        }

        LibrarySortType.SONG_COUNT -> {
            filter in
                setOf(LibraryFilter.ARTISTS, LibraryFilter.ALBUMS, LibraryFilter.PLAYLISTS, null)
        }

        LibrarySortType.PLAYTIME -> {
            filter in
                setOf(LibraryFilter.ARTISTS, LibraryFilter.ALBUMS, LibraryFilter.PLAYLISTS, null)
        }

        else -> {
            true
        }
    }

@Composable
private fun AutoPlaylistItem(
    playlist: LibraryAutoPlaylist,
    isGridView: Boolean,
    artworkModifier: Modifier,
) {
    if (!isGridView) {
        // baris polos seperti daftar Koleksi: ikon, judul, panah
        Row(
            modifier = Modifier.fillMaxWidth().height(56.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(artworkModifier.size(48.dp), contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = playlist.icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(26.dp),
                )
            }
            Text(
                playlist.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Icon(
                MetrolistIcons.Outlined.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        return
    }
    val shape = RoundedCornerShape(28.dp)
    val iconBox: @Composable (Modifier) -> Unit = { boxModifier ->
        Box(
            modifier = boxModifier.clip(RoundedCornerShape(20.dp)).background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = playlist.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(26.dp),
            )
        }
    }
    Box(Modifier.fillMaxWidth()) {
        Surface(
            shape = shape,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            contentColor = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.fillMaxWidth(),
        ) {
            if (isGridView) {
                Column(
                    modifier = Modifier.fillMaxWidth().aspectRatio(1f).padding(18.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    iconBox(artworkModifier.size(52.dp))
                    Column {
                        Text(
                            playlist.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            playlist.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth().height(96.dp).padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    iconBox(artworkModifier.size(64.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            playlist.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            playlist.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
        playlist.badge?.let {
            AutoPlaylistBadge(
                it,
                if (isGridView) Modifier.align(Alignment.TopEnd).padding(12.dp) else Modifier.align(Alignment.CenterEnd).padding(end = 12.dp),
            )
        }
    }
}

@Composable
private fun AutoPlaylistBadge(
    label: String,
    modifier: Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
        )
    }
}

@Composable
private fun LibraryItem(
    artistLabel: String,
    item: YTItem,
    isGridView: Boolean,
    artworkModifier: Modifier,
    reorderHandle: (@Composable (Modifier) -> Unit)? = null,
    onAlbumPlay: (() -> Unit)? = null,
    isCurrent: Boolean,
    isPlaying: Boolean,
) {
    val artworkOverlay: (@Composable BoxScope.() -> Unit)? =
        if (item is SongItem) {
            null
        } else {
            albumPlayOverlay(onAlbumPlay)
        }
    val subtitle =
        when (item) {
            is SongItem -> {
                item.artists.joinToString { it.displayName }
            }

            is AlbumItem -> {
                item.artists.joinToString { it.displayName }
            }

            is ArtistItem -> {
                artistLabel
            }

            is PlaylistItem -> {
                listOfNotNull(
                    parseDisplayCount(item.songCount)?.let { pluralStringResource(Res.plurals.song_count, it, it) },
                    if (item.isLocal) {
                        stringResource(Res.string.you)
                    } else {
                        item.author?.let { ArtistNameAliases.resolve(null, it) }?.takeIf(String::isNotBlank)
                    },
                ).joinToString(" • ")
            }

            is PodcastItem -> {
                item.author?.let { ArtistNameAliases.resolve(null, it) }.orEmpty()
            }

            is EpisodeItem -> {
                item.author?.displayName.orEmpty()
            }

            else -> {
                ""
            }
        }
    val isDownloaded = (item as? PlaylistItem)?.isDownloaded == true || (item as? AlbumItem)?.isDownloaded == true
    val artistId = (item as? ArtistItem)?.id
    val localArtwork =
        (item as? PlaylistItem)
            ?.takeIf { it.isLocal && it.customThumbnail.isNullOrBlank() }
            ?.artworkThumbnails
    if (isGridView) {
        Box {
            GridCard(
                cover = (item as? PlaylistItem)?.let(::libraryCover),
                title = item.displayTitle,
                subtitle = subtitle,
                thumbnail =
                    (item as? PlaylistItem)?.let { libraryArtwork(it.id, it.thumbnail, it.customThumbnail) } ?: item.displayThumbnailUrl,
                localArtwork = localArtwork,
                isPlaylistArtwork = item is PlaylistItem,
                icon = if (item.isPodcast) VyloraPodcast else null,
                artistId = artistId,
                artworkModifier = artworkModifier,
                artworkOverlay = artworkOverlay,
                artworkAspectRatio = item.thumbnailAspectRatio,
                isCurrent = isCurrent,
                isPlaying = isPlaying,
            )
            if (isDownloaded) DownloadedCollectionIcon(Modifier.align(Alignment.TopEnd).padding(8.dp))
            reorderHandle?.invoke(Modifier.align(Alignment.TopStart))
        }
    } else {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f)) {
                ListCard(
                    cover = (item as? PlaylistItem)?.let(::libraryCover),
                    title = item.displayTitle,
                    subtitle = subtitle,
                    thumbnail =
                        (item as? PlaylistItem)?.let {
                            libraryArtwork(
                                it.id,
                                it.thumbnail,
                                it.customThumbnail,
                            )
                        } ?: item.displayThumbnailUrl,
                    localArtwork = localArtwork,
                    isPlaylistArtwork = item is PlaylistItem,
                    icon = if (item.isPodcast) VyloraPodcast else null,
                    artistId = artistId,
                    artworkModifier = artworkModifier,
                    artworkOverlay = artworkOverlay,
                    artworkAspectRatio = item.thumbnailAspectRatio,
                    isCurrent = isCurrent,
                    isPlaying = isPlaying,
                )
            }
            if (isDownloaded) DownloadedCollectionIcon(Modifier.padding(horizontal = 8.dp))
            reorderHandle?.invoke(Modifier)
        }
    }
}

private data class LibraryLayout(
    val isGrid: Boolean,
    val columns: GridCells,
    val horizontalGap: Dp,
    val verticalGap: Dp,
)

private val YTItem.libraryReorderKey: String
    get() = "${this::class.simpleName}_$id"

internal fun List<YTItem>.filterForLibrary(
    filter: LibraryFilter?,
    hiddenItemKeys: Set<HiddenLibraryItemKey>,
): List<YTItem> =
    filter { item -> (item !is PlaylistItem || !item.isSystemPlaylist()) && HiddenLibraryItem.from(item).key !in hiddenItemKeys }
        .let { visible ->
            when (filter) {
                LibraryFilter.TRACKS -> {
                    visible.filterIsInstance<SongItem>().filterNot { it.isPodcast }
                }

                LibraryFilter.PLAYLISTS -> {
                    visible.filterIsInstance<PlaylistItem>()
                }

                LibraryFilter.ARTISTS -> {
                    visible.filterIsInstance<ArtistItem>()
                }

                LibraryFilter.ALBUMS -> {
                    visible.filterIsInstance<AlbumItem>()
                }

                LibraryFilter.PODCASTS -> {
                    visible.filterIsInstance<PodcastItem>()
                }

                null -> {
                    visible
                }
            }
        }

internal fun sortLibraryItems(
    items: List<YTItem>,
    sort: LibrarySortType,
    manualOrder: String,
    direction: SortDirection = sort.defaultDirection,
    artistAliases: Map<String, String> = emptyMap(),
): List<YTItem> =
    when (sort) {
        LibrarySortType.DOWNLOADED -> {
            items.sortedByLibraryMetadata(direction) { (it as? SongItem)?.downloadedAt }
        }

        LibrarySortType.RECENTLY_ADDED -> {
            items.sortedByLibraryMetadata(direction, YTItem::libraryAddedAt)
        }

        LibrarySortType.NAME -> {
            items.sortedByLibraryMetadata(direction) { item ->
                val title = if (item is ArtistItem) ArtistNameAliases.resolve(artistAliases, item.id, item.title) else item.title
                title.lowercase()
            }
        }

        LibrarySortType.LAST_UPDATED -> {
            items.sortedByLibraryMetadata(direction, YTItem::libraryUpdatedAt)
        }

        LibrarySortType.ARTIST -> {
            items.sortedByLibraryMetadata(direction) {
                (it as? AlbumItem)
                    ?.artists
                    ?.firstOrNull()
                    ?.name
                    ?.lowercase()
            }
        }

        LibrarySortType.YEAR -> {
            items.sortedByLibraryMetadata(direction) { (it as? AlbumItem)?.year?.toIntOrNull() }
        }

        LibrarySortType.SONG_COUNT -> {
            items.sortedByLibraryMetadata(direction, ::librarySongCount)
        }

        LibrarySortType.LENGTH -> {
            items.sortedByLibraryMetadata(direction) { (it as? AlbumItem)?.duration }
        }

        LibrarySortType.PLAYTIME -> {
            items.sortedByLibraryMetadata(direction, ::libraryPlaytime)
        }

        LibrarySortType.MANUAL -> {
            orderLibraryItems(items, manualOrder)
        }
    }

internal fun <T : Comparable<T>> List<YTItem>.sortedByLibraryMetadata(
    direction: SortDirection,
    value: (YTItem) -> T?,
): List<YTItem> =
    map { it to value(it) }
        .sortedWith { first, second ->
            val left = first.second
            val right = second.second
            when {
                left == null && right == null -> 0
                left == null -> 1
                right == null -> -1
                direction == SortDirection.ASCENDING -> left.compareTo(right)
                else -> right.compareTo(left)
            }
        }.map { it.first }

internal val LibrarySortType.defaultDirection: SortDirection
    get() =
        if (this in
            setOf(LibrarySortType.RECENTLY_ADDED, LibrarySortType.LAST_UPDATED, LibrarySortType.DOWNLOADED)
        ) {
            SortDirection.DESCENDING
        } else {
            SortDirection.ASCENDING
        }

private fun librarySongCount(item: YTItem): Int? =
    when (item) {
        is ArtistItem -> item.songCount
        is AlbumItem -> item.songCount
        is PlaylistItem -> parseDisplayCount(item.songCount)
        else -> null
    }

private fun libraryPlaytime(item: YTItem): Long? =
    when (item) {
        is ArtistItem -> item.playtime
        is AlbumItem -> item.playtime
        is PlaylistItem -> item.playtime
        else -> null
    }

@Composable
private fun DownloadedCollectionIcon(modifier: Modifier = Modifier) {
    Icon(
        imageVector = SongStatusIcons.Downloaded,
        contentDescription = stringResource(Res.string.filter_downloaded),
        tint = MaterialTheme.colorScheme.primary,
        modifier = modifier.size(20.dp),
    )
}

internal fun prepareLibraryItems(
    items: List<YTItem>,
    filter: LibraryFilter?,
    hiddenItemKeys: Set<HiddenLibraryItemKey>,
    sort: LibrarySortType,
    manualOrder: String,
    direction: SortDirection,
    query: String,
    contentMatchedSongs: List<SongItem>,
    artistAliases: Map<String, String> = emptyMap(),
): List<YTItem> {
    val visibleItems =
        items
            .filterNot { it is EpisodeItem || (it is SongItem && filter != LibraryFilter.TRACKS) }
            .filterForLibrary(filter, hiddenItemKeys)
    val matches =
        if (query.isBlank()) {
            visibleItems
        } else {
            visibleItems.filterForLibrarySearch(query) + contentMatchedSongs.filterForLibrary(filter, hiddenItemKeys)
        }
    return sortLibraryItems(matches.distinctBy { it::class to it.id }, sort, manualOrder, direction, artistAliases)
}

internal fun dispatchLibraryItemClick(
    displayedItems: List<YTItem>,
    index: Int,
    onPlaySongs: (List<SongItem>, Int) -> Unit,
    onOpenItem: (YTItem) -> Unit,
) {
    val item = displayedItems.getOrNull(index) ?: return
    if (item is SongItem) {
        val songs = displayedItems.filterIsInstance<SongItem>()
        onPlaySongs(songs, songs.indexOf(item))
    } else {
        CollectionPreviews.record(item)
        onOpenItem(item)
    }
}

/** Fixed columns fill a compact-width grid; wider grids keep the same cell size and add columns instead. */
private data class LibraryGridCells(
    private val columns: Int,
) : GridCells {
    override fun Density.calculateCrossAxisCellSizes(
        availableSize: Int,
        spacing: Int,
    ): List<Int> {
        val cells =
            if (availableSize.toDp().widthBreakpoint == AdaptiveWidthBreakpoint.COMPACT) {
                GridCells.Fixed(columns)
            } else {
                GridCells.Adaptive((360f / columns).dp)
            }
        return with(cells) { calculateCrossAxisCellSizes(availableSize, spacing) }
    }
}

@Composable
fun LibraryEmptyState(
    label: String,
    onAdd: () -> Unit,
    popup: @Composable () -> Unit = {},
) {
    Column(
        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Icon(
            VyloraMark,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
            modifier = Modifier.size(96.dp),
        )
        Text(
            "Belum ada $label Kamu",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
        )
        Box {
            FilledTonalButton(onClick = onAdd, modifier = Modifier.navigationPopupSource(ButtonDefaults.shape)) {
                Text("Tambahkan $label")
            }
            popup()
        }
    }
}

// nama jenis koleksi buat teks kosong
private fun libraryFilterNoun(filter: LibraryFilter): String =
    when (filter) {
        LibraryFilter.TRACKS -> "Lagu"
        LibraryFilter.PLAYLISTS -> "Playlist"
        LibraryFilter.ARTISTS -> "Artis"
        LibraryFilter.ALBUMS -> "Album"
        LibraryFilter.PODCASTS -> "Podcast"
    }

private fun libraryAddCard(filter: LibraryFilter): LibraryAutoPlaylist =
    when (filter) {
        LibraryFilter.TRACKS -> LibraryAutoPlaylist("add_song", "Tambahkan lagu", "Cari lagu favoritmu", MetrolistIcons.Filled.Add)
        LibraryFilter.PLAYLISTS -> LibraryAutoPlaylist("add_playlist", "Tambahkan playlist", "Buat atau impor playlist", MetrolistIcons.Filled.Add)
        LibraryFilter.ARTISTS -> LibraryAutoPlaylist("add_artist", "Tambahkan artis", "Temukan artis favoritmu", MetrolistIcons.Filled.Add)
        LibraryFilter.ALBUMS -> LibraryAutoPlaylist("add_album", "Tambahkan album", "Temukan album favoritmu", MetrolistIcons.Filled.Add)
        LibraryFilter.PODCASTS -> LibraryAutoPlaylist("add_podcast", "Tambahkan podcast", "Jelajahi podcast", MetrolistIcons.Filled.Add)
    }

@Composable
private fun LibraryTabs(
    labels: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
) {
    val density = LocalDensity.current
    val positions = remember { mutableStateMapOf<Int, Pair<Float, Float>>() }
    val target = positions[selectedIndex]
    // garis bawah langsung loncat ke tab awal, baru setelah itu bergeser halus
    var animate by remember { mutableStateOf(false) }
    LaunchedEffect(target != null) { if (target != null) animate = true }
    val spec = if (animate) tween<Dp>(260) else snap()
    val lineX by animateDpAsState(with(density) { (target?.first ?: 0f).toDp() }, spec, label = "tabX")
    val lineWidth by animateDpAsState(with(density) { (target?.second ?: 0f).toDp() }, spec, label = "tabWidth")
    Box(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
        Row(horizontalArrangement = Arrangement.spacedBy(22.dp)) {
            labels.forEachIndexed { index, label ->
                val selected = index == selectedIndex
                Text(
                    label,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    color = if (selected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier =
                        Modifier
                            .onGloballyPositioned { positions[index] = it.positionInParent().x to it.size.width.toFloat() }
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                role = Role.Tab,
                            ) { onSelect(index) }
                            .padding(top = 8.dp, bottom = 12.dp),
                )
            }
        }
        if (target != null) {
            Box(
                Modifier
                    .align(Alignment.BottomStart)
                    .offset(x = lineX)
                    .width(lineWidth)
                    .height(3.dp)
                    .clip(RoundedCornerShape(50))
                    .background(MaterialTheme.colorScheme.primary),
            )
        }
    }
}
