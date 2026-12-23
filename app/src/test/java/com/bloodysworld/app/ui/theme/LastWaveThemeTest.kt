package com.bloodysworld.app.ui.theme

import androidx.compose.ui.graphics.Color
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class LastWaveThemeTest {

    @Test
    fun lastWaveDarkScheme_usesBrandColors() {
        val scheme = Md3SchemeBuilder.buildLastWaveDarkScheme(amoled = false)

        assertThat(scheme.primary).isEqualTo(Color(0xFFB60016))
        assertThat(scheme.onPrimary).isEqualTo(Color.White)
        assertThat(scheme.primaryContainer).isEqualTo(Color(0xFFD00018))
        assertThat(scheme.onPrimaryContainer).isEqualTo(Color.White)
        assertThat(scheme.tertiary).isEqualTo(Color(0xFFD00018))
        assertThat(scheme.surface).isEqualTo(Color(0xFF4D0008))
        assertThat(scheme.background).isEqualTo(Color(0xFF4D0008))
        assertThat(scheme.surfaceContainer).isEqualTo(Color(0xFF830010))
        assertThat(scheme.surfaceContainerHigh).isEqualTo(Color(0xFF830010))
        assertThat(scheme.surfaceContainerLowest).isEqualTo(Color(0xFF67000B))
        assertThat(scheme.surfaceContainerHighest).isEqualTo(Color(0xFF9D0013))
        assertThat(scheme.outline).isEqualTo(Color(0xFF9D0013))
        assertThat(scheme.onSurface).isEqualTo(Color.White)
        assertThat(scheme.onSurfaceVariant).isEqualTo(Color(0xFFF2D4D7))
        assertThat(Md3SchemeBuilder.contrast(scheme.onSurface, scheme.surface)).isAtLeast(4.5)
        assertThat(Md3SchemeBuilder.contrast(scheme.onSurfaceVariant, scheme.surfaceContainer)).isAtLeast(4.5)
        assertThat(Md3SchemeBuilder.contrast(scheme.onPrimary, scheme.primary)).isAtLeast(4.5)
        assertThat(Md3SchemeBuilder.contrast(scheme.onPrimaryContainer, scheme.primaryContainer)).isAtLeast(4.5)
        assertThat(Md3SchemeBuilder.contrast(scheme.onSecondaryContainer, scheme.secondaryContainer)).isAtLeast(4.5)
    }

    @Test
    fun lastWaveDarkScheme_amoled_pureBlackSurfaces() {
        val scheme = Md3SchemeBuilder.buildLastWaveDarkScheme(amoled = true)

        assertThat(scheme.primary).isEqualTo(Color(0xFFB60016))
        assertThat(scheme.onPrimary).isEqualTo(Color.White)
        assertThat(scheme.background).isEqualTo(Color.Black)
        assertThat(scheme.surface).isEqualTo(Color.Black)
        assertThat(scheme.surfaceContainerLowest).isEqualTo(Color.Black)
        assertThat(scheme.surfaceContainerLow).isEqualTo(Color.Black)
    }

    @Test
    fun lastWaveLightScheme_usesBrandHighlights() {
        val scheme = Md3SchemeBuilder.buildLastWaveLightScheme()

        assertThat(scheme.primary).isEqualTo(Color(0xFFB60016))
        assertThat(scheme.onPrimary).isEqualTo(Color.White)
        assertThat(scheme.primaryContainer).isEqualTo(Color(0xFFD00018))
        assertThat(scheme.onPrimaryContainer).isEqualTo(Color.White)
        assertThat(scheme.inversePrimary).isEqualTo(Color(0xFFD00018))
        assertThat(scheme.inverseSurface).isEqualTo(Color(0xFF4D0008))
    }
}
