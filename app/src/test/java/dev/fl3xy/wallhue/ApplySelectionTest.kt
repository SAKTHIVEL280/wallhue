package dev.fl3xy.wallhue

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class ApplySelectionTest {
    @Test
    fun colorsOnlyNeverUpdatesWallpaperRegardlessOfTarget() {
        for (target in WallpaperTarget.entries) {
            var colorCalls = 0
            applySelection(ApplyMode.ColorsOnly, target, { error("Wallpaper called") }) { colorCalls++ }
            assertEquals(1, colorCalls)
        }
    }

    @Test
    fun wallpaperAndColorsUsesSelectedTargetBeforeChangingColors() {
        for (target in WallpaperTarget.entries) {
            val calls = mutableListOf<String>()
            applySelection(ApplyMode.WallpaperAndColors, target, {
                assertSame(target, it)
                calls.add("wallpaper")
            }) { calls.add("colors") }
            assertEquals(listOf("wallpaper", "colors"), calls)
        }
    }

    @Test
    fun wallpaperFailureStopsColorUpdate() {
        var colorCalls = 0
        val failure = IllegalStateException("Wallpaper failed")
        val result = runCatching {
            applySelection(ApplyMode.WallpaperAndColors, WallpaperTarget.Home, { throw failure }) { colorCalls++ }
        }
        assertTrue(result.isFailure)
        assertSame(failure, result.exceptionOrNull())
        assertEquals(0, colorCalls)
    }

    @Test
    fun colorFailurePropagatesWithoutWallpaperSideEffect() {
        val failure = IllegalStateException("Color failed")
        val result = runCatching {
            applySelection(ApplyMode.ColorsOnly, WallpaperTarget.Both, { error("Wallpaper called") }) { throw failure }
        }
        assertTrue(result.isFailure)
        assertSame(failure, result.exceptionOrNull())
    }
}
