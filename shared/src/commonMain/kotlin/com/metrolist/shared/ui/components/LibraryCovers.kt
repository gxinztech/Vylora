package com.metrolist.shared.ui.components

import com.metrolist.shared.model.BuiltinPlaylist
import com.metrolist.shared.model.PlaylistItem
import com.metrolist.shared.settings.Settings
import org.jetbrains.compose.resources.DrawableResource

// sampul bawaan Metrolist sudah dibuang; ikon playlist bawaan digambar di AutoPlaylistThumbnail
@Suppress("UNUSED_PARAMETER")
fun libraryCover(identifier: String?): DrawableResource? = null

fun libraryCover(playlist: PlaylistItem): DrawableResource? {
    if (!playlist.customThumbnail.isNullOrBlank()) return null
    val builtin = BuiltinPlaylist.fromId(playlist.id.removePrefix("local:")) ?: return null
    if (builtin.collectionType?.let { Settings.shared.collectionCovers[it] } != null) return null
    return libraryCover(builtin.icon)
}

fun libraryArtwork(
    id: String,
    thumbnail: String? = null,
    customThumbnail: String? = null,
): String? {
    val builtin = BuiltinPlaylist.fromId(id.removePrefix("local:")) ?: return customThumbnail ?: thumbnail
    return customThumbnail ?: builtin.collectionType?.let { Settings.shared.collectionCovers[it] } ?: builtin.icon
}
