@file:Suppress("ktlint:standard:max-line-length")

package com.metrolist.shared.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.Dp

/**
 * Set ikon Vylora: garis tipis berujung bulat di kanvas 24.
 * mode 0 = garis saja, 1 = terisi saat varian Filled, 2 = selalu terisi (titik).
 */
internal object VyloraGlyphs {
    private class Glyph(
        val path: String,
        val mode: Int,
    )

    private fun g(
        path: String,
        mode: Int = 0,
    ) = Glyph(path, mode)

    private const val SPEAKER = "M4 9.5h3.5L12 5.5v13l-4.5-4H4Z"
    private const val REFRESH = "M20 12a8 8 0 1 1-2.5-5.8 M20 4v5h-5"
    private const val STACK = "M8 4h12v12H8Z M4 8v12h12"
    private const val USER = "M12 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z M4.5 20a7.5 7.5 0 0 1 15 0"
    private const val INFO_RING = "M12 21a9 9 0 1 0 0-18 9 9 0 0 0 0 18Z"
    private const val BELL = "M6 17v-6a6 6 0 0 1 12 0v6l1.5 2h-15Z M10 21h4"
    private const val CLOUD = "M7 18a4 4 0 0 1-.5-8A5.5 5.5 0 0 1 17 8.5 4.5 4.5 0 0 1 17.5 18Z"
    private const val DOC = "M6 3h8l5 5v13H6Z M14 3v5h5"
    private const val SHIELD = "M12 3l8 3v6c0 5-3.5 8-8 9-4.5-1-8-4-8-9V6Z"
    private const val PHONE = "M8 3h8a1 1 0 0 1 1 1v16a1 1 0 0 1-1 1H8a1 1 0 0 1-1-1V4a1 1 0 0 1 1-1Z M11 18h2"
    private const val MOON = "M20 14.5A8.5 8.5 0 0 1 9.5 4 8.5 8.5 0 1 0 20 14.5Z"
    private const val CLOCK_BACK = "M4 12a8 8 0 1 0 2.5-5.8 M4 4v4h4 M12 8v4l3 2"
    private const val UP_TRAY = "M12 20V9 M7 13.5l5-5 5 5 M5 4h14"
    private const val DOWN_TRAY = "M12 4v11 M7 10.5l5 5 5-5 M5 20h14"

    private val map: Map<String, Glyph> =
        mapOf(
            "ArrowBack" to g("M19 12H5 M11 6l-6 6 6 6"),
            "ArrowForward" to g("M5 12h14 M13 6l6 6-6 6"),
            "KeyboardArrowDown" to g("M6 9l6 6 6-6"),
            "KeyboardArrowUp" to g("M6 15l6-6 6 6"),
            "KeyboardArrowLeft" to g("M15 6l-6 6 6 6"),
            "KeyboardArrowRight" to g("M9 6l6 6-6 6"),
            "ChevronLeft" to g("M15 6l-6 6 6 6"),
            "ChevronRight" to g("M9 6l6 6-6 6"),
            "NavigateNext" to g("M9 6l6 6-6 6"),
            "Close" to g("M6 6l12 12 M18 6L6 18"),
            "Clear" to g("M6 6l12 12 M18 6L6 18"),
            "Add" to g("M12 5v14 M5 12h14"),
            "Remove" to g("M5 12h14"),
            "HorizontalRule" to g("M5 12h14"),
            "Check" to g("M5 12.5l4.5 4.5L19 7.5"),
            "Menu" to g("M4 7h16 M4 12h16 M4 17h16"),
            "MenuOpen" to g("M4 7h16 M4 12h9 M4 17h16 M17 9l-3 3 3 3"),
            "MoreHoriz" to g("M3.5 12a1.5 1.5 0 1 0 3 0 1.5 1.5 0 1 0-3 0Z M10.5 12a1.5 1.5 0 1 0 3 0 1.5 1.5 0 1 0-3 0Z M17.5 12a1.5 1.5 0 1 0 3 0 1.5 1.5 0 1 0-3 0Z", 2),
            "MoreVert" to g("M10.5 5a1.5 1.5 0 1 0 3 0 1.5 1.5 0 1 0-3 0Z M10.5 12a1.5 1.5 0 1 0 3 0 1.5 1.5 0 1 0-3 0Z M10.5 19a1.5 1.5 0 1 0 3 0 1.5 1.5 0 1 0-3 0Z", 2),
            "DragHandle" to g("M5 9h14 M5 15h14"),
            "DragIndicator" to g("M7.5 6a1.2 1.2 0 1 0 2.4 0 1.2 1.2 0 1 0-2.4 0Z M14.1 6a1.2 1.2 0 1 0 2.4 0 1.2 1.2 0 1 0-2.4 0Z M7.5 12a1.2 1.2 0 1 0 2.4 0 1.2 1.2 0 1 0-2.4 0Z M14.1 12a1.2 1.2 0 1 0 2.4 0 1.2 1.2 0 1 0-2.4 0Z M7.5 18a1.2 1.2 0 1 0 2.4 0 1.2 1.2 0 1 0-2.4 0Z M14.1 18a1.2 1.2 0 1 0 2.4 0 1.2 1.2 0 1 0-2.4 0Z", 2),
            "OpenInNew" to g("M14 4h6v6 M20 4l-9 9 M18 14v5a1 1 0 0 1-1 1H5a1 1 0 0 1-1-1V7a1 1 0 0 1 1-1h5"),
            "Home" to g("M4 11l8-7 8 7 M6 10v9a1 1 0 0 0 1 1h3v-6h4v6h3a1 1 0 0 0 1-1v-9", 1),
            "Search" to g("M10.5 18a7.5 7.5 0 1 1 0-15 7.5 7.5 0 0 1 0 15Z M16 16l5 5"),
            "SearchOff" to g("M10.5 18a7.5 7.5 0 1 1 0-15 7.5 7.5 0 0 1 0 15Z M16 16l5 5 M3 3l18 18"),
            "Settings" to g("M12 17.5a5.5 5.5 0 1 0 0-11 5.5 5.5 0 0 0 0 11Z M12 14.5a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5Z M12 2v2 M12 20v2 M2 12h2 M20 12h2 M4.9 4.9l1.4 1.4 M17.7 17.7l1.4 1.4 M19.1 4.9l-1.4 1.4 M6.3 17.7l-1.4 1.4"),
            "Tune" to g("M4 8h10 M18 8h2 M16 6v4 M4 16h2 M10 16h10 M8 14v4"),
            "Person" to g(USER, 1),
            "PersonAdd" to g("M10 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z M3 20a7 7 0 0 1 12 -4.500 M18 8v6 M15 11h6"),
            "PersonRemove" to g("M10 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z M3 20a7 7 0 0 1 12 -4.500 M15 11h6"),
            "PeopleOutline" to g("M9 11a3.5 3.5 0 1 0 0-7 3.5 3.5 0 0 0 0 7Z M2.5 19.5a6.5 6.5 0 0 1 13 0 M16 4.5a3.5 3.5 0 0 1 0 6.500 M18.5 14a6 6 0 0 1 3 5.500"),
            "Group" to g("M9 11a3.5 3.5 0 1 0 0-7 3.5 3.5 0 0 0 0 7Z M2.5 19.5a6.5 6.5 0 0 1 13 0 M16 4.5a3.5 3.5 0 0 1 0 6.500 M18.5 14a6 6 0 0 1 3 5.500"),
            "Groups" to g("M9 11a3.5 3.5 0 1 0 0-7 3.5 3.5 0 0 0 0 7Z M2.5 19.5a6.5 6.5 0 0 1 13 0 M16 4.5a3.5 3.5 0 0 1 0 6.500 M18.5 14a6 6 0 0 1 3 5.500"),
            "AccountCircle" to g("$INFO_RING M12 12.5a3 3 0 1 0 0-6 3 3 0 0 0 0 6Z M6.5 18.5a6 6 0 0 1 11 0"),
            "SwitchAccount" to g("M9 11a3 3 0 1 0 0-6 3 3 0 0 0 0 6Z M3 18a6 6 0 0 1 12 0 M17 8h4 M19 6l2 2-2 2 M21 15h-4 M19 13l-2 2 2 2"),
            "PlayArrow" to g("M8 5.5v13l11-6.5Z", 1),
            "Pause" to g("M7 5h3v14H7Z M14 5h3v14h-3Z", 1),
            "SkipNext" to g("M6 5.5v13l9-6.5Z M18.500 5.5v13", 1),
            "SkipPrevious" to g("M18 5.5v13l-9-6.5Z M5.500 5.5v13", 1),
            "FastForward" to g("M3 6v12l8-6Z M12 6v12l8-6Z", 1),
            "Replay" to g("M4 12a8 8 0 1 0 2.5-5.8 M4 4v4h4"),
            "Shuffle" to g("M3 7h3.5c2 0 3.2 1 4.3 2.7L13 13c1.1 1.7 2.3 2.7 4.3 2.7H21 M3 17h3.5c1.5 0 2.6-.6 3.5-1.7 M13.5 8.3C14.4 7.5 15.6 7 17.3 7H21 M18.5 4.5L21 7l-2.5 2.5 M18.5 13.5L21 16l-2.5 2.5"),
            "Repeat" to g("M4 11V9a3 3 0 0 1 3-3h13 M17 3l3 3-3 3 M20 13v2a3 3 0 0 1-3 3H4 M7 15l-3 3 3 3"),
            "RepeatOne" to g("M4 11V9a3 3 0 0 1 3-3h13 M17 3l3 3-3 3 M20 13v2a3 3 0 0 1-3 3H4 M7 15l-3 3 3 3 M11 10.5l1.500-1v5.500"),
            "Equalizer" to g("M6 20v-9 M12 20V4 M18 20v-6"),
            "Speed" to g("M4.5 18a8.5 8.5 0 1 1 15 0 M12 14l4-5"),
            "VolumeUp" to g("$SPEAKER M15.5 9a4 4 0 0 1 0 6 M18 6.5a7.5 7.5 0 0 1 0 11", 1),
            "VolumeDown" to g("$SPEAKER M15.5 9a4 4 0 0 1 0 6", 1),
            "VolumeMute" to g(SPEAKER, 1),
            "VolumeOff" to g("$SPEAKER M16 9.500l5 5 M21 9.500l-5 5", 1),
            "MusicNote" to g("M9 18V5l11-2v13 M9 18a3 3 0 1 1-6 0 3 3 0 0 1 6 0Z M20 16a3 3 0 1 1-6 0 3 3 0 0 1 6 0Z"),
            "QueueMusic" to g("M4 6h12 M4 11h12 M4 16h7 M18 20a2.5 2.5 0 1 1 0-5 2.5 2.5 0 0 1 0 5Z M20.5 17.5V7"),
            "PlaylistPlay" to g("M4 6h12 M4 11h8 M4 16h8 M15 13v7l6-3.5Z"),
            "PlaylistAdd" to g("M4 6h12 M4 11h8 M4 16h6 M17 13v7 M13.5 16.5h7"),
            "LibraryMusic" to g("$STACK M14.5 13.5a1.5 1.5 0 1 1-3 0 1.5 1.5 0 0 1 3 0Z M14.5 13.5V8.5h2.5"),
            "LibraryAdd" to g("$STACK M14 7v6 M11 10h6"),
            "LibraryAddCheck" to g("$STACK M11 10l2 2 4-4"),
            "Album" to g("$INFO_RING M12 14a2 2 0 1 0 0-4 2 2 0 0 0 0 4Z"),
            "Headphones" to g("M4 15v-3a8 8 0 0 1 16 0v3 M4 15h3v5H5a1 1 0 0 1-1-1Z M20 15h-3v5h2a1 1 0 0 0 1-1Z", 1),
            "Mic" to g("M12 3a3 3 0 0 0-3 3v6a3 3 0 0 0 6 0V6a3 3 0 0 0-3-3Z M6 11a6 6 0 0 0 12 0 M12 17v4", 1),
            "Lyrics" to g("M4 5h16v11H9l-5 4Z M8 9h8 M8 12.5h5"),
            "Translate" to g("M4 6h9 M8.5 4v2 M6 6c0 3 2.5 6 6 7 M12 6c-.5 3-3 6.5-7 8 M13 20l4-9 4 9 M14.5 17h5"),
            "ClosedCaption" to g("M3 6h18v12H3Z M10 10.5a2 2 0 1 0 0 3 M17 10.5a2 2 0 1 0 0 3"),
            "Forum" to g("M3 4h13v9H8l-5 4Z M18 9h3v10l-4-3h-6v-3"),
            "Podcasts" to g("M12 13a1.500 1.500 0 1 0 0-3 1.500 1.500 0 0 0 0 3Z M12 14.5V21 M8.5 8a5 5 0 0 1 7 0 M6 5.5a8.500 8.500 0 0 1 12 0"),
            "Radio" to g("M4 9h16v11H4Z M8 9l9-5 M8 14.5a1.500 1.500 0 1 0 0 .01 M13 13h4 M13 16h4"),
            "Sensors" to g("M12 13a1.500 1.500 0 1 0 0-3 1.500 1.500 0 0 0 0 3Z M8 8a5.500 5.500 0 0 0 0 8 M16 8a5.500 5.500 0 0 1 0 8 M5.500 5.500a9 9 0 0 0 0 13 M18.500 5.500a9 9 0 0 1 0 13"),
            "Cast" to g("M3 7V6a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2v12a2 2 0 0 1-2 2h-6 M3 11a10 10 0 0 1 10 10 M3 15.5a5.500 5.500 0 0 1 5.500 5.500 M3 20h.01"),
            "Devices" to g("M3 6h14v9H3Z M1 19h18 M19 9h3v8h-3Z"),
            "Computer" to g("M4 5h16v11H4Z M2 20h20"),
            "Tv" to g("M3 7h18v12H3Z M8 3l4 4 4-4"),
            "PhoneAndroid" to g(PHONE),
            "PhoneIphone" to g(PHONE),
            "Watch" to g("M8 7h8v10H8Z M9 7l.5-3h5L15 7 M9 17l.5 3h5L15 17"),
            "DeviceUnknown" to g("$PHONE M12 8.500a1.500 1.500 0 1 1 1 1.500c-.5.300-1 .700-1 1.500"),
            "DirectionsCar" to g("M5 14l1.500-5a2 2 0 0 1 2-1.500h7A2 2 0 0 1 17.500 9L19 14v5h-3v-2H8v2H5Z M5 14h14 M8 16.5h.01 M16 16.500h.01"),
            "Storage" to g("M4 5h16v5H4Z M4 14h16v5H4Z M7.500 7.500h.01 M7.500 16.500h.01"),
            "Share" to g("M18 8a3 3 0 1 0 0-6 3 3 0 0 0 0 6Z M6 15a3 3 0 1 0 0-6 3 3 0 0 0 0 6Z M18 22a3 3 0 1 0 0-6 3 3 0 0 0 0 6Z M8.600 10.600l6.800-4.200 M8.600 13.400l6.800 4.200"),
            "Bedtime" to g(MOON, 1),
            "DarkMode" to g(MOON, 1),
            "LightMode" to g("M12 16.500a4.500 4.500 0 1 0 0-9 4.500 4.500 0 0 0 0 9Z M12 2v2.500 M12 19.500V22 M2 12h2.500 M19.500 12H22 M4.900 4.900l1.800 1.800 M17.300 17.300l1.800 1.800 M19.100 4.900l-1.800 1.800 M6.700 17.300l-1.800 1.800"),
            "HourglassBottom" to g("M7 3h10 M7 21h10 M7 3c0 5 5 6 5 9s-5 4-5 9 M17 3c0 5-5 6-5 9s5 4 5 9"),
            "Favorite" to g("M12 20.500s-8-4.800-8-10.500a4.500 4.500 0 0 1 8-2.800 4.500 4.500 0 0 1 8 2.800c0 5.700-8 10.500-8 10.500Z", 1),
            "FavoriteBorder" to g("M12 20.500s-8-4.800-8-10.500a4.500 4.500 0 0 1 8-2.800 4.500 4.500 0 0 1 8 2.800c0 5.700-8 10.500-8 10.500Z"),
            "Star" to g("M12 3.500l2.600 5.400 5.900.8-4.300 4.100 1 5.900L12 16.900l-5.200 2.800 1-5.900L3.500 9.700l5.900-.8Z", 1),
            "ThumbDown" to g("M14 15v5a2.500 2.500 0 0 1-2.500-2.500L10 15H5.500a2 2 0 0 1-1.900-2.600l2-7A2 2 0 0 1 7.500 4H16v11Z M19 4h2v11h-2Z"),
            "Delete" to g("M4 7h16 M9 7V4h6v3 M6 7l1 13h10l1-13 M10 11v5 M14 11v5"),
            "Edit" to g("M4 20h4L19 9a2.800 2.800 0 0 0-4-4L4 16Z M13.500 6.500l4 4"),
            "ContentCopy" to g("M15 9V4H4v11h5 M9 9h11v11H9Z"),
            "Download" to g(DOWN_TRAY),
            "Upgrade" to g(UP_TRAY),
            "UploadFile" to g("$DOC M12 18v-6 M9.500 14.500l2.500-2.500 2.500 2.500"),
            "CloudUpload" to g("$CLOUD M12 17v-6 M9.500 13.500L12 11l2.500 2.500"),
            "Backup" to g("$CLOUD M12 17v-6 M9.500 13.500L12 11l2.500 2.500"),
            "Refresh" to g(REFRESH),
            "Sync" to g(REFRESH),
            "Cached" to g(REFRESH),
            "Update" to g(REFRESH),
            "SettingsBackupRestore" to g(CLOCK_BACK),
            "History" to g(CLOCK_BACK),
            "MusicHistory" to g(CLOCK_BACK),
            "Info" to g("$INFO_RING M12 11v5.500 M12 7.500h.01"),
            "Error" to g("$INFO_RING M12 7.500v5 M12 16h.01"),
            "NewReleases" to g("$INFO_RING M12 7.500v5 M12 16h.01"),
            "Warning" to g("M12 4l9.500 16h-19Z M12 10v4.500 M12 17.500h.01"),
            "QuestionMark" to g("M9.500 9a2.500 2.500 0 1 1 3.500 2.300c-.700.400-1 1-1 1.700 M12 17.500h.01"),
            "Block" to g("$INFO_RING M5.600 5.600l12.800 12.800"),
            "Lock" to g("M6 11h12v9H6Z M8.500 11V8a3.500 3.500 0 0 1 7 0v3", 1),
            "LockOpen" to g("M6 11h12v9H6Z M8.500 11V8a3.500 3.500 0 0 1 6.800-1.200"),
            "Visibility" to g("M2 12s3.500-7 10-7 10 7 10 7-3.500 7-10 7S2 12 2 12Z M12 14.500a2.500 2.500 0 1 0 0-5 2.500 2.500 0 0 0 0 5Z"),
            "VisibilityOff" to g("M2 12s3.500-7 10-7 10 7 10 7-3.500 7-10 7S2 12 2 12Z M12 14.500a2.500 2.500 0 1 0 0-5 2.500 2.500 0 0 0 0 5Z M4 4l16 16"),
            "Language" to g("$INFO_RING M3 12h18 M12 3c3 3 3 15 0 18 M12 3c-3 3-3 15 0 18"),
            "Link" to g("M10 14a4 4 0 0 0 5.500 0l3-3a4 4 0 0 0-5.500-5.500l-1 1 M14 10a4 4 0 0 0-5.500 0l-3 3a4 4 0 0 0 5.500 5.500l1-1"),
            "AddLink" to g("M10 14a4 4 0 0 0 5.500 0l3-3a4 4 0 0 0-5.500-5.500l-1 1 M14 10a4 4 0 0 0-5.500 0l-3 3a4 4 0 0 0 5.500 5.500l1-1 M19 17v4 M17 19h4"),
            "Image" to g("M4 5h16v14H4Z M4 16l5-5 4 4 3-3 4 4 M9 9.500h.01"),
            "BrokenImage" to g("M4 5h16v14H4Z M4 16l5-5 3 3 M13 19l3-5 4 3"),
            "Movie" to g("M4 5h16v14H4Z M4 9h16 M8 5l-2 4 M13 5l-2 4 M18 5l-2 4"),
            "SmartDisplay" to g("M3 5h18v12H3Z M10 8.500v5l4-2.500Z M8 20h8", 1),
            "PictureInPicture" to g("M3 5h18v14H3Z M12 12h7v5h-7Z"),
            "Fullscreen" to g("M4 9V4h5 M20 9V4h-5 M4 15v5h5 M20 15v5h-5"),
            "FullscreenExit" to g("M9 4v5H4 M15 4v5h5 M9 20v-5H4 M15 20v-5h5"),
            "Palette" to g("M12 3a9 9 0 0 0 0 18c1.500 0 2-1 1.500-2.200-.500-1.200.200-2.300 1.500-2.300H17a4 4 0 0 0 4-4C21 6.500 17 3 12 3Z M7.500 11h.01 M10 7.500h.01 M14.500 7.500h.01"),
            "Shield" to g(SHIELD, 1),
            "Security" to g(SHIELD, 1),
            "Verified" to g("$SHIELD M9 12l2 2 4-4"),
            "VpnKey" to g("M8 16a4 4 0 1 1 0-8 4 4 0 0 1 0 8Z M12 12h9 M18 12v3 M15.500 12v2"),
            "Key" to g("M8 16a4 4 0 1 1 0-8 4 4 0 0 1 0 8Z M12 12h9 M18 12v3 M15.500 12v2"),
            "Token" to g("$INFO_RING M9.500 12h5 M12 9.500v5"),
            "NotificationsNone" to g(BELL, 1),
            "AddAlert" to g("$BELL M18 3v4 M16 5h4"),
            "Extension" to g("M5 8h5V6.500a2 2 0 1 1 4 0V8h5v5h-1.500a2 2 0 1 0 0 4H19v4H5Z"),
            "Api" to g("M4 12h5 M15 12h5 M9 8h6v8H9Z"),
            "AccountTree" to g("M4 4h6v5H4Z M14 15h6v5h-6Z M14 4h6v5h-6Z M10 6.500h4 M7 9v8.500h7"),
            "Adb" to g("M8 8h8v9a4 4 0 0 1-8 0Z M9 5l1.500 3 M15 5l-1.500 3 M4 11l4 1 M20 11l-4 1"),
            "AudioCapture" to g("M12 3a3 3 0 0 0-3 3v6a3 3 0 0 0 6 0V6a3 3 0 0 0-3-3Z M6 11a6 6 0 0 0 12 0 M12 17v4"),
            "AutoAwesome" to g("M12 3l1.800 5.200L19 10l-5.200 1.800L12 17l-1.800-5.200L5 10l5.200-1.800Z M19 16l.800 2.200L22 19l-2.200.800L19 22l-.800-2.200L16 19l2.200-.800Z", 1),
            "FormatAlignCenter" to g("M4 6h16 M7 10h10 M4 14h16 M7 18h10"),
            "FormatListBulleted" to g("M9 6h11 M9 12h11 M9 18h11 M4 6h1 M4 12h1 M4 18h1"),
            "List" to g("M9 6h11 M9 12h11 M9 18h11 M4 6h1 M4 12h1 M4 18h1"),
            "GridView" to g("M4 4h7v7H4Z M13 4h7v7h-7Z M4 13h7v7H4Z M13 13h7v7h-7Z"),
            "Description" to g("$DOC M9 13h7 M9 17h7"),
            "Login" to g("M14 4h5v16h-5 M3 12h11 M10 8l4 4-4 4"),
            "Logout" to g("M10 4H5v16h5 M9 12h11 M16 8l4 4-4 4"),
            "OfflinePin" to g("$INFO_RING M8 12.500l3 3 5-6"),
            "KeepOff" to g("M9 4h6l-1 6 3 3H7l3-3Z M12 13v7 M4 4l16 16"),
            "PushPin" to g("M9 4h6l-1 6 3 3H7l3-3Z M12 13v7", 1),
            "TrendingUp" to g("M3 17l6-6 4 4 8-8 M15 7h6v6"),
            "BarChart" to g("M5 20v-8 M12 20V5 M19 20v-9"),
            "InsertChart" to g("M4 4h16v16H4Z M8 16v-4 M12 16V8 M16 16v-6"),
            "SsidChart" to g("M3 16l4-6 4 4 4-8 6 6"),
            "CropSquare" to g("M5 5h14v14H5Z"),
            "SportsEsports" to g("M7 8h10a4 4 0 0 1 4 4l-1 4a2.500 2.500 0 0 1-4.500.500L14.500 15h-5l-1 1.500A2.500 2.500 0 0 1 4 16l-1-4a4 4 0 0 1 4-4Z M8 10.500v3 M6.500 12h3 M16 11h.01 M18 13h.01"),
        )

    fun has(name: String): Boolean = map.containsKey(name.substringAfterLast('.'))

    fun vector(
        name: String,
        autoMirror: Boolean,
        defaultSize: Dp,
    ): ImageVector? {
        val glyph = map[name.substringAfterLast('.')] ?: return null
        val filled = glyph.mode == 2 || (glyph.mode == 1 && name.contains("Filled"))
        return ImageVector
            .Builder(
                name = name,
                defaultWidth = defaultSize,
                defaultHeight = defaultSize,
                viewportWidth = 24f,
                viewportHeight = 24f,
                autoMirror = autoMirror,
            ).apply {
                addPath(
                    pathData = PathParser().parsePathString(glyph.path).toNodes(),
                    fill = if (filled) SolidColor(Color.Black) else null,
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 1.75f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round,
                )
            }.build()
    }
}
