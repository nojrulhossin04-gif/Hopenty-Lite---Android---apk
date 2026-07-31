package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
      primary = HopenityPink,
      onPrimary = OnPrimaryPink,
      primaryContainer = Color(0xFF5C1D30),
      onPrimaryContainer = Color(0xFFFFD9E2),
      secondary = Color(0xFFCCC2DC),
      onSecondary = Color(0xFF332D41),
      tertiary = Color(0xFFEFB8C8),
      background = DarkBackground,
      onBackground = TextPrimary,
      surface = DarkSurface,
      onSurface = TextPrimary,
      surfaceVariant = DarkSurfaceVariant,
      onSurfaceVariant = TextSecondary,
      error = ErrorRed,
      onError = Color(0xFF601410)
  )

private val LightColorScheme =
  lightColorScheme(
      primary = HopenityPink,
      onPrimary = OnPrimaryPink,
      primaryContainer = Color(0xFF5C1D30),
      onPrimaryContainer = Color(0xFFFFD9E2),
      secondary = Color(0xFFCCC2DC),
      onSecondary = Color(0xFF332D41),
      tertiary = Color(0xFFEFB8C8),
      background = DarkBackground,
      onBackground = TextPrimary,
      surface = DarkSurface,
      onSurface = TextPrimary,
      surfaceVariant = DarkSurfaceVariant,
      onSurfaceVariant = TextSecondary,
      error = ErrorRed,
      onError = Color(0xFF601410)
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Dynamic color is available on Android 12+
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = DarkColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

