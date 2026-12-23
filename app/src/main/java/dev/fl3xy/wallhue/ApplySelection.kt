package dev.fl3xy.wallhue

internal enum class ApplyMode(val buttonLabel: String) {
    WallpaperAndColors("Apply wallpaper & colors"),
    ColorsOnly("Apply colors only"),
}

internal enum class WallpaperTarget(val label: String) {
    Home("Home"), Lock("Lock"), Both("Both"),
}

/** Perform the explicit selection. ColorsOnly must never invoke the wallpaper operation. */
internal fun applySelection(
    mode: ApplyMode,
    target: WallpaperTarget,
    setWallpaper: (WallpaperTarget) -> Unit,
    applyColors: () -> Unit,
) {
    if (mode == ApplyMode.WallpaperAndColors) setWallpaper(target)
    applyColors()
}
