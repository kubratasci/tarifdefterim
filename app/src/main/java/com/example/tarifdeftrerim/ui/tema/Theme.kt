package com.example.tarifdeftrerim.ui.tema

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.tarifdeftrerim.veri.VeriKaynagi

// --- KOYU TEMA AYARLARI ---
private val DarkColorScheme = darkColorScheme(
    primary = AnaRenk,           // Ana renk karanlıkta da aynı kalsın (Marka rengi)
    secondary = AnaRenk,
    tertiary = YesilYan,
    background = KoyuArkaPlan,   // Arka plan koyu gri olsun
    surface = KoyuYuzey,         // Kartlar biraz daha açık koyu olsun
    onPrimary = Color.Black,     // Ana rengin üzerindeki yazı siyah olsun (Okunabilirlik için)
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = BeyazYazi,    // Koyu zemin üzerine açık yazı
    onSurface = BeyazYazi
)

// --- AÇIK TEMA AYARLARI ---
private val LightColorScheme = lightColorScheme(
    primary = AnaRenk,
    secondary = AnaRenk,
    tertiary = YesilYan,
    background = KremArkaPlan,   // Senin seçtiğin kırık beyaz
    surface = BeyazKart,         // Kartlar beyaz
    onPrimary = Color.White,     // Turuncu üzerine beyaz yazı
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = YaziKoyu,     // Açık zemin üzerine koyu kahve yazı
    onSurface = YaziKoyu
)

@Composable
fun TarifdeftrerimTheme(
    // Sistem ayarı yerine VeriKaynagi'ndaki butona bakacak
    darkTheme: Boolean = VeriKaynagi.karanlikModuAcikMi,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            // İkon renklerini temaya göre ayarla
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}