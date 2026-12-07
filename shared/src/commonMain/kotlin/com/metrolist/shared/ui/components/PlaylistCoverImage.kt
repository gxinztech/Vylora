package com.metrolist.shared.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import com.metrolist.shared.model.PlaylistItem
import com.metrolist.shared.model.isPodcastBrowseId
import com.metrolist.shared.ui.components.images.AsyncImage
import com.metrolist.shared.ui.icons.VyloraPencil
import com.metrolist.shared.ui.icons.VyloraPodcast

@Composable
fun PlaylistCoverImage(
    playlist: PlaylistItem,
    modifier: Modifier = Modifier,
) {
    PlaylistCoverImage(
        url = libraryArtwork(playlist.id, playlist.thumbnail, playlist.customThumbnail),
        modifier = modifier,
        glyph = coverGlyphFor(playlist.id),
    )
}

// ikon sampul kosong disesuaikan jenisnya: podcast pakai ikon podcast, sisanya pensil
fun coverGlyphFor(id: String?): ImageVector {
    val bare = id?.removePrefix("auto:")?.removePrefix("VL")
    return if (id.isPodcastBrowseId() || bare == "SE" || bare == "podcasts") VyloraPodcast else VyloraPencil
}

@Composable
fun PlaylistCoverImage(
    url: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    previewUrl: String? = null,
    glyph: ImageVector = VyloraPencil,
) {
    Box(
        modifier = modifier.background(MaterialTheme.colorScheme.secondaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        if (url.isAutoPlaylistIcon()) {
            AutoPlaylistThumbnail(url, Modifier.fillMaxSize())
        } else {
            // ikon ada di bawah gambar: kelihatan saat gambar kosong, lagi dimuat, atau gagal dimuat
            Icon(
                glyph,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.fillMaxSize(0.42f),
            )
            if (!url.isNullOrBlank()) {
                AsyncImage(
                    url = url,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = contentScale,
                    previewUrl = previewUrl,
                )
            }
        }
    }
}
