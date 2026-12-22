package com.lastwave.app.ui.theme

import androidx.compose.ui.graphics.Color
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class LastWaveThemeTest {

    @Test
    fun lastWaveDarkScheme_usesBrandColors() {
        val scheme = Md3SchemeBuilder.buildLastWaveDarkScheme(amoled = false)

        assertThat(scheme.primary).isEqualTo(Color(0xFFFF6B7A))
        assertThat(scheme.onPrimary).isEqualTo(Color(0xFF2B010B))
        assertThat(scheme.primaryContainer).isEqualTo(Color(0xFF8F001A))
        assertThat(scheme.onPrimaryContainer).isEqualTo(Color(0xFFFFE7EA))
        assertThat(scheme.tertiary).isEqualTo(Color(0xFFD4193C))
        assertThat(scheme.surface).isEqualTo(Color(0xFF2B010B))
        assertThat(scheme.background).isEqualTo(Color(0xFF2B010B))
        assertThat(scheme.surfaceContainer).isEqualTo(Color(0xFF421B29))
        assertThat(scheme.surfaceContainerHigh).isEqualTo(Color(0xFF540012))
        assertThat(scheme.surfaceContainerLowest).isEqualTo(Color(0xFF1D1015))
        assertThat(scheme.surfaceContainerHighest).isEqualTo(Color(0xFF702B40))
        assertThat(scheme.outline).isEqualTo(Color(0xFFA64C61))
        assertThat(scheme.onSurfaceVariant).isEqualTo(Color(0xFFD28B96))
        assertThat(scheme.inverseSurface).isEqualTo(Color(0xFFF1DDE0))
        assertThat(Md3SchemeBuilder.contrast(scheme.onSurface, scheme.surface)).isAtLeast(4.5)
        assertThat(Md3SchemeBuilder.contrast(scheme.onPrimary, scheme.primary)).isAtLeast(4.5)
        assertThat(Md3SchemeBuilder.contrast(scheme.onPrimaryContainer, scheme.primaryContainer)).isAtLeast(4.5)
    }

    @Test
    fun lastWaveDarkScheme_amoled_pureBlackSurfaces() {
        val scheme = Md3SchemeBuilder.buildLastWaveDarkScheme(amoled = true)

        assertThat(scheme.primary).isEqualTo(Color(0xFFFF6B7A))
        assertThat(scheme.onPrimary).isEqualTo(Color(0xFF2B010B))
        assertThat(scheme.background).isEqualTo(Color.Black)
        assertThat(scheme.surface).isEqualTo(Color.Black)
        assertThat(scheme.surfaceContainerLowest).isEqualTo(Color.Black)
        assertThat(scheme.surfaceContainerLow).isEqualTo(Color.Black)
    }

    @Test
    fun lastWaveLightScheme_usesBrandHighlights() {
        val scheme = Md3SchemeBuilder.buildLastWaveLightScheme()

        assertThat(scheme.primary).isEqualTo(Color(0xFF8F001A))
        assertThat(scheme.onPrimary).isEqualTo(Color(0xFFFFE7EA))
        assertThat(scheme.primaryContainer).isEqualTo(Color(0xFFFF6B7A))
        assertThat(scheme.onPrimaryContainer).isEqualTo(Color(0xFF2B010B))
        assertThat(scheme.inversePrimary).isEqualTo(Color(0xFFFF6B7A))
        assertThat(scheme.inverseSurface).isEqualTo(Color(0xFF2B010B))
    }
}
