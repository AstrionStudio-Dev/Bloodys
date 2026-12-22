package com.lastwave.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import com.google.android.material.color.utilities.DynamicScheme
import com.google.android.material.color.utilities.Hct
import com.google.android.material.color.utilities.MaterialDynamicColors
import com.google.android.material.color.utilities.SchemeTonalSpot
import com.google.android.material.color.utilities.TonalPalette
import com.google.android.material.color.utilities.Variant
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Builds Material Design 3 color schemes using the SchemeNeutral (reduced-chroma)
 * dynamic theming architecture from SleepTracker, tuned to deeply muted, dark obsidian
 * tones while preserving 100% cover art direction and contrast accessibility.
 */
object Md3SchemeBuilder {

    private val mdc = MaterialDynamicColors()

    // Deep obsidian dark surfaces (standard dark mode)
    private val DarkBackground = Color(0xFF0C0C0E)
    private val DarkSurface = Color(0xFF0C0C0E)
    private val DarkSurfaceDim = Color(0xFF0C0C0E)
    private val DarkSurfaceContainerLowest = Color(0xFF070709)
    private val DarkSurfaceContainerLow = Color(0xFF111113)
    private val DarkSurfaceContainer = Color(0xFF161619)
    private val DarkSurfaceContainerHigh = Color(0xFF1C1C20)
    private val DarkSurfaceContainerHighest = Color(0xFF232328)
    private val DarkSurfaceVariant = Color(0xFF1E1E23)
    private val DarkSurfaceBright = Color(0xFF2A2A30)

    // AMOLED tokens matching SleepTracker (deep true black)
    private val AmoledBlack = Color(0xFF000000)
    private val AmoledSurfaceContainerLow = Color(0xFF070707)
    private val AmoledSurfaceContainer = Color(0xFF0D0D0D)
    private val AmoledSurfaceContainerHigh = Color(0xFF141414)
    private val AmoledSurfaceContainerHighest = Color(0xFF1A1A1A)
    private val AmoledSurfaceVariant = Color(0xFF141414)
    private val AmoledSurfaceBright = Color(0xFF222222)

    private fun parseColor(hex: String, fallback: Int = 0xFFE03030.toInt()): Int {
        val clean = hex.trim()
        val formatted = if (clean.startsWith("#")) clean else "#$clean"
        return runCatching { android.graphics.Color.parseColor(formatted) }.getOrDefault(fallback)
    }

    /** Extracts just the hue (0-360) from a hex color. */
    fun hueOf(hex: String): Int {
        val clean = hex.removePrefix("#")
        if (clean.length < 6) return 0
        val rgb = clean.take(6).toIntOrNull(16) ?: return 0
        val r = ((rgb ushr 16) and 0xFF) / 255f
        val g = ((rgb ushr 8) and 0xFF) / 255f
        val b = (rgb and 0xFF) / 255f
        val max = maxOf(r, g, b)
        val min = minOf(r, g, b)
        if (max == min) return 0
        val d = max - min
        val h = when (max) {
            r -> ((g - b) / d + (if (g < b) 6f else 0f))
            g -> ((b - r) / d + 2f)
            else -> ((r - g) / d + 4f)
        } / 6f
        return (h * 360f).roundToInt().let { ((it % 360) + 360) % 360 }
    }

    /** HSL saturation (0-1) of a hex colour; 0 for anything unparseable. */
    private fun saturationOf(hex: String): Float {
        val rgb = hex.removePrefix("#").take(6).toIntOrNull(16) ?: return 0f
        val r = ((rgb ushr 16) and 0xFF) / 255f
        val g = ((rgb ushr 8) and 0xFF) / 255f
        val b = (rgb and 0xFF) / 255f
        val max = maxOf(r, g, b)
        val min = minOf(r, g, b)
        val span = 1f - abs(max + min - 1f)
        return if (span <= 0f) 0f else (max - min) / span
    }

    /** True for grey/black/white seeds: their hue is meaningless ([hueOf] gives 0, red). */
    fun isAchromatic(hex: String): Boolean = saturationOf(hex) < 0.1f

    private fun DynamicScheme.toComposeColorScheme(useLegacyColors: Boolean = false): ColorScheme {
        return if (this.isDark) {
            val bg = if (useLegacyColors) Color(mdc.background().getArgb(this)) else DarkBackground
            val surf = if (useLegacyColors) Color(mdc.surface().getArgb(this)) else DarkSurface
            val surfDim = if (useLegacyColors) Color(mdc.surfaceDim().getArgb(this)) else DarkSurfaceDim
            val surfBright = if (useLegacyColors) Color(mdc.surfaceBright().getArgb(this)) else DarkSurfaceBright
            val surfContainerLowest = if (useLegacyColors) Color(mdc.surfaceContainerLowest().getArgb(this)) else DarkSurfaceContainerLowest
            val surfContainerLow = if (useLegacyColors) Color(mdc.surfaceContainerLow().getArgb(this)) else DarkSurfaceContainerLow
            val surfContainer = if (useLegacyColors) Color(mdc.surfaceContainer().getArgb(this)) else DarkSurfaceContainer
            val surfContainerHigh = if (useLegacyColors) Color(mdc.surfaceContainerHigh().getArgb(this)) else DarkSurfaceContainerHigh
            val surfContainerHighest = if (useLegacyColors) Color(mdc.surfaceContainerHighest().getArgb(this)) else DarkSurfaceContainerHighest
            val surfVariant = if (useLegacyColors) Color(mdc.surfaceVariant().getArgb(this)) else DarkSurfaceVariant
            ColorScheme(
                primary = Color(mdc.primary().getArgb(this)),
                onPrimary = Color(mdc.onPrimary().getArgb(this)),
                primaryContainer = Color(mdc.primaryContainer().getArgb(this)),
                onPrimaryContainer = Color(mdc.onPrimaryContainer().getArgb(this)),
                inversePrimary = Color(mdc.inversePrimary().getArgb(this)),
                secondary = Color(mdc.secondary().getArgb(this)),
                onSecondary = Color(mdc.onSecondary().getArgb(this)),
                secondaryContainer = Color(mdc.secondaryContainer().getArgb(this)),
                onSecondaryContainer = Color(mdc.onSecondaryContainer().getArgb(this)),
                tertiary = Color(mdc.tertiary().getArgb(this)),
                onTertiary = Color(mdc.onTertiary().getArgb(this)),
                tertiaryContainer = Color(mdc.tertiaryContainer().getArgb(this)),
                onTertiaryContainer = Color(mdc.onTertiaryContainer().getArgb(this)),
                background = bg,
                onBackground = Color(mdc.onBackground().getArgb(this)),
                surface = surf,
                onSurface = Color(mdc.onSurface().getArgb(this)),
                surfaceVariant = surfVariant,
                onSurfaceVariant = Color(mdc.onSurfaceVariant().getArgb(this)),
                surfaceTint = Color(mdc.primary().getArgb(this)),
                inverseSurface = Color(mdc.inverseSurface().getArgb(this)),
                inverseOnSurface = Color(mdc.inverseOnSurface().getArgb(this)),
                error = Color(mdc.error().getArgb(this)),
                onError = Color(mdc.onError().getArgb(this)),
                errorContainer = Color(mdc.errorContainer().getArgb(this)),
                onErrorContainer = Color(mdc.onErrorContainer().getArgb(this)),
                outline = Color(mdc.outline().getArgb(this)),
                outlineVariant = Color(mdc.outlineVariant().getArgb(this)),
                scrim = Color.Black,
                surfaceBright = surfBright,
                surfaceContainer = surfContainer,
                surfaceContainerHigh = surfContainerHigh,
                surfaceContainerHighest = surfContainerHighest,
                surfaceContainerLow = surfContainerLow,
                surfaceContainerLowest = surfContainerLowest,
                surfaceDim = surfDim,
            )
        } else {
            ColorScheme(
                primary = Color(mdc.primary().getArgb(this)),
                onPrimary = Color(mdc.onPrimary().getArgb(this)),
                primaryContainer = Color(mdc.primaryContainer().getArgb(this)),
                onPrimaryContainer = Color(mdc.onPrimaryContainer().getArgb(this)),
                inversePrimary = Color(mdc.inversePrimary().getArgb(this)),
                secondary = Color(mdc.secondary().getArgb(this)),
                onSecondary = Color(mdc.onSecondary().getArgb(this)),
                secondaryContainer = Color(mdc.secondaryContainer().getArgb(this)),
                onSecondaryContainer = Color(mdc.onSecondaryContainer().getArgb(this)),
                tertiary = Color(mdc.tertiary().getArgb(this)),
                onTertiary = Color(mdc.onTertiary().getArgb(this)),
                tertiaryContainer = Color(mdc.tertiaryContainer().getArgb(this)),
                onTertiaryContainer = Color(mdc.onTertiaryContainer().getArgb(this)),
                background = Color(mdc.background().getArgb(this)),
                onBackground = Color(mdc.onBackground().getArgb(this)),
                surface = Color(mdc.surface().getArgb(this)),
                onSurface = Color(mdc.onSurface().getArgb(this)),
                surfaceVariant = Color(mdc.surfaceVariant().getArgb(this)),
                onSurfaceVariant = Color(mdc.onSurfaceVariant().getArgb(this)),
                surfaceTint = Color(mdc.primary().getArgb(this)),
                inverseSurface = Color(mdc.inverseSurface().getArgb(this)),
                inverseOnSurface = Color(mdc.inverseOnSurface().getArgb(this)),
                error = Color(mdc.error().getArgb(this)),
                onError = Color(mdc.onError().getArgb(this)),
                errorContainer = Color(mdc.errorContainer().getArgb(this)),
                onErrorContainer = Color(mdc.onErrorContainer().getArgb(this)),
                outline = Color(mdc.outline().getArgb(this)),
                outlineVariant = Color(mdc.outlineVariant().getArgb(this)),
                scrim = Color.Black,
                surfaceBright = Color(mdc.surfaceBright().getArgb(this)),
                surfaceContainer = Color(mdc.surfaceContainer().getArgb(this)),
                surfaceContainerHigh = Color(mdc.surfaceContainerHigh().getArgb(this)),
                surfaceContainerHighest = Color(mdc.surfaceContainerHighest().getArgb(this)),
                surfaceContainerLow = Color(mdc.surfaceContainerLow().getArgb(this)),
                surfaceContainerLowest = Color(mdc.surfaceContainerLowest().getArgb(this)),
                surfaceDim = Color(mdc.surfaceDim().getArgb(this)),
            )
        }
    }

    private fun generateDynamicScheme(
        seedHex: String,
        isDark: Boolean,
    ): DynamicScheme {
        val argb = parseColor(seedHex)
        if (isAchromatic(seedHex)) {
            val greyHct = Hct.fromInt(argb)
            return DynamicScheme(
                greyHct, Variant.NEUTRAL, isDark, 0.0,
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
            )
        }
        val hct = Hct.fromInt(argb)
        val baseScheme = SchemeTonalSpot(hct, isDark, 0.0)
        val priChroma = hct.chroma.coerceIn(16.0, 48.0)
        val priPalette = TonalPalette.fromHueAndChroma(hct.hue, priChroma)

        return DynamicScheme(
            baseScheme.sourceColorHct,
            baseScheme.variant,
            baseScheme.isDark,
            baseScheme.contrastLevel,
            priPalette,
            baseScheme.secondaryPalette,
            baseScheme.tertiaryPalette,
            baseScheme.neutralPalette,
            baseScheme.neutralVariantPalette,
        )
    }

    fun applyDarkSurfaces(scheme: ColorScheme): ColorScheme = scheme.copy(
        background = DarkBackground,
        surface = DarkSurface,
        surfaceDim = DarkSurfaceDim,
        surfaceContainerLowest = DarkSurfaceContainerLowest,
        surfaceContainerLow = DarkSurfaceContainerLow,
        surfaceContainer = DarkSurfaceContainer,
        surfaceContainerHigh = DarkSurfaceContainerHigh,
        surfaceContainerHighest = DarkSurfaceContainerHighest,
        surfaceVariant = DarkSurfaceVariant,
        surfaceBright = DarkSurfaceBright,
    )

    fun applyAmoledTheme(scheme: ColorScheme): ColorScheme = scheme.copy(
        background = AmoledBlack,
        surface = AmoledBlack,
        surfaceDim = AmoledBlack,
        surfaceContainerLowest = AmoledBlack,
        surfaceContainerLow = lerp(scheme.surfaceContainerLow, AmoledBlack, 0.72f),
        surfaceContainer = lerp(scheme.surfaceContainer, AmoledBlack, 0.56f),
        surfaceContainerHigh = lerp(scheme.surfaceContainerHigh, AmoledBlack, 0.40f),
        surfaceContainerHighest = lerp(scheme.surfaceContainerHighest, AmoledBlack, 0.25f),
        surfaceVariant = lerp(scheme.surfaceVariant, AmoledBlack, 0.50f),
        surfaceBright = lerp(scheme.surfaceBright, AmoledBlack, 0.40f),
    )

    /**
     * (dark, light) schemes for now-playing artwork using a single major dominant color.
     */
    fun buildArtworkSchemes(
        seed: String,
        @Suppress("UNUSED_PARAMETER") second: String? = null,
        amoled: Boolean,
        useLegacyColors: Boolean = false,
    ): Pair<ColorScheme, ColorScheme> {
        val darkScheme = generateDynamicScheme(seed, isDark = true).toComposeColorScheme(useLegacyColors).let {
            if (amoled) applyAmoledTheme(it) else it
        }
        val lightScheme = generateDynamicScheme(seed, isDark = false).toComposeColorScheme(useLegacyColors)
        return darkScheme to lightScheme
    }

    /** Full dynamic dark scheme, seeded from [hex]. */
    @Suppress("UNUSED_PARAMETER")
    fun buildScheme(hex: String, amoled: Boolean, liquidGlass: Boolean = false, useLegacyColors: Boolean = false): ColorScheme =
        buildDarkScheme(hex, amoled, liquidGlass, useLegacyColors)

    /** Dark scheme, seeded from [hex]. */
    @Suppress("UNUSED_PARAMETER")
    fun buildDarkScheme(hex: String, amoled: Boolean, liquidGlass: Boolean = false, useLegacyColors: Boolean = false): ColorScheme {
        val darkScheme = generateDynamicScheme(hex, isDark = true).toComposeColorScheme(useLegacyColors)
        return if (amoled) applyAmoledTheme(darkScheme) else darkScheme
    }

    /** Full dynamic light scheme, seeded from [hex]. */
    @Suppress("UNUSED_PARAMETER")
    fun buildLightScheme(hex: String, liquidGlass: Boolean = false): ColorScheme =
        generateDynamicScheme(hex, isDark = false).toComposeColorScheme()

    /** Pure grayscale dark scheme. */
    @Suppress("UNUSED_PARAMETER")
    fun buildMonochromeScheme(amoled: Boolean, liquidGlass: Boolean = false, useLegacyColors: Boolean = false): ColorScheme =
        buildMonochromeDarkScheme(amoled, liquidGlass, useLegacyColors)

    /** Pure grayscale dark scheme. */
    @Suppress("UNUSED_PARAMETER")
    fun buildMonochromeDarkScheme(amoled: Boolean, liquidGlass: Boolean = false, useLegacyColors: Boolean = false): ColorScheme =
        buildDarkScheme("#777777", amoled, liquidGlass, useLegacyColors)

    /** Pure grayscale light scheme. */
    @Suppress("UNUSED_PARAMETER")
    fun buildMonochromeLightScheme(liquidGlass: Boolean = false): ColorScheme =
        buildLightScheme("#777777", liquidGlass)

    /**
     * Bloody's World Signature Dark Scheme: Cherry Cola & Deep Rose aesthetic.
     */
    fun buildLastWaveDarkScheme(
        amoled: Boolean,
        @Suppress("UNUSED_PARAMETER") liquidGlass: Boolean = false,
        useLegacyColors: Boolean = false,
    ): ColorScheme {
        // Cherry Cola palette
        val cherryBg = Color(0xFF2B010B)
        val cherrySurfaceHigh = Color(0xFF540012)
        val cherryContainer = Color(0xFF8F001A)
        val cherryAccent = Color(0xFFD4193C)
        val cherryGlow = Color(0xFFFF6B7A)
        val cherryText = Color(0xFFFFE7EA)

        // Deep Rose palette
        val deepRoseLowest = Color(0xFF1D1015)
        val deepRoseCard = Color(0xFF421B29)
        val deepRoseMuted = Color(0xFF702B40)
        val deepRoseOutline = Color(0xFFA64C61)
        val deepRoseSecondary = Color(0xFFD28B96)
        val deepRoseHighlight = Color(0xFFF1DDE0)

        val backgroundCol = if (amoled) Color.Black else cherryBg
        val surfaceCol = if (amoled) Color.Black else cherryBg
        val surfaceLowCol = if (amoled) Color.Black else deepRoseCard
        val surfaceLowestCol = if (amoled) Color.Black else deepRoseLowest

        return darkColorScheme(
            primary = cherryGlow,
            onPrimary = cherryBg,
            primaryContainer = cherryContainer,
            onPrimaryContainer = cherryText,

            secondary = deepRoseSecondary,
            onSecondary = cherryBg,
            secondaryContainer = cherrySurfaceHigh,
            onSecondaryContainer = deepRoseHighlight,

            tertiary = cherryAccent,
            onTertiary = cherryText,
            tertiaryContainer = deepRoseMuted,
            onTertiaryContainer = deepRoseHighlight,

            error = Color(0xFFFFB4AB),
            errorContainer = cherryContainer,
            onErrorContainer = cherryText,
            onError = cherryBg,

            background = backgroundCol,
            onBackground = cherryText,
            surface = surfaceCol,
            onSurface = cherryText,
            surfaceContainer = if (amoled) AmoledSurfaceContainer else deepRoseCard,
            surfaceContainerHigh = if (amoled) AmoledSurfaceContainerHigh else cherrySurfaceHigh,
            surfaceContainerHighest = if (amoled) AmoledSurfaceContainerHighest else deepRoseMuted,
            surfaceContainerLow = surfaceLowCol,
            surfaceContainerLowest = surfaceLowestCol,
            surfaceVariant = if (amoled) AmoledSurfaceVariant else deepRoseMuted,
            onSurfaceVariant = deepRoseSecondary,

            outline = deepRoseOutline,
            outlineVariant = deepRoseMuted,

            inverseSurface = deepRoseHighlight,
            inverseOnSurface = deepRoseLowest,
            inversePrimary = cherryAccent,
            scrim = Color.Black,
        )
    }

    /**
     * Bloody's World Signature Light Scheme: Cherry Cola blush & Deep Rose tones.
     */
    fun buildLastWaveLightScheme(@Suppress("UNUSED_PARAMETER") liquidGlass: Boolean = false): ColorScheme {
        val cherryBgDark = Color(0xFF2B010B)
        val cherrySurfaceDark = Color(0xFF540012)
        val cherryPrimary = Color(0xFF8F001A)
        val cherryAccent = Color(0xFFD4193C)
        val cherryGlow = Color(0xFFFF6B7A)
        val cherryLight = Color(0xFFFFE7EA)

        val deepRoseDark = Color(0xFF1D1015)
        val deepRoseDeep = Color(0xFF421B29)
        val deepRoseMuted = Color(0xFF702B40)
        val deepRoseOutline = Color(0xFFA64C61)
        val deepRoseMid = Color(0xFFD28B96)
        val deepRoseLight = Color(0xFFF1DDE0)

        return lightColorScheme(
            primary = cherryPrimary,
            onPrimary = cherryLight,
            primaryContainer = cherryGlow,
            onPrimaryContainer = cherryBgDark,

            secondary = deepRoseMuted,
            onSecondary = deepRoseLight,
            secondaryContainer = deepRoseMid,
            onSecondaryContainer = deepRoseDark,

            tertiary = cherryAccent,
            onTertiary = cherryLight,
            tertiaryContainer = cherrySurfaceDark,
            onTertiaryContainer = cherryLight,

            error = Color(0xFFBA1A1A),
            errorContainer = cherryLight,
            onErrorContainer = cherryBgDark,
            onError = cherryLight,

            background = cherryLight,
            onBackground = cherryBgDark,
            surface = cherryLight,
            onSurface = deepRoseDark,
            surfaceContainer = deepRoseLight,
            surfaceContainerHigh = Color(0xFFEAD0D5),
            surfaceContainerHighest = deepRoseMid,
            surfaceContainerLow = Color(0xFFFFEFF1),
            surfaceContainerLowest = Color(0xFFFFF7F8),
            surfaceVariant = deepRoseLight,
            onSurfaceVariant = deepRoseDeep,

            outline = deepRoseOutline,
            outlineVariant = deepRoseMid,

            inverseSurface = cherryBgDark,
            inverseOnSurface = cherryLight,
            inversePrimary = cherryGlow,
            scrim = Color.Black,
        )
    }

    internal fun contrast(a: Color, b: Color): Double {
        val la = a.luminance() + 0.05
        val lb = b.luminance() + 0.05
        return maxOf(la, lb) / minOf(la, lb)
    }
}

/** Kept for readability at call sites that only care about hue distance. */
internal fun hueDelta(a: Int, b: Int): Int = abs(a - b).let { minOf(it, 360 - it) }
