package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage

private val SevaCareLightColorScheme = lightColorScheme(
  primary = MedicalBluePrimary,
  onPrimary = PureWhiteSurface,
  primaryContainer = MedicalBlueContainer,
  onPrimaryContainer = MedicalBlueOnContainer,
  secondary = ClinicalTealSecondary,
  onSecondary = PureWhiteSurface,
  secondaryContainer = ClinicalTealContainer,
  onSecondaryContainer = ClinicalTealOnContainer,
  tertiary = CareGreen,
  onTertiary = PureWhiteSurface,
  tertiaryContainer = CareGreenSurface,
  onTertiaryContainer = CareGreen,
  error = EmergencyRed,
  onError = PureWhiteSurface,
  errorContainer = EmergencyRedSurface,
  onErrorContainer = EmergencyRedDark,
  background = MistBackground,
  onBackground = InkNavyText,
  surface = PureWhiteSurface,
  onSurface = InkNavyText,
  surfaceVariant = SoftTintSurface,
  onSurfaceVariant = MutedSlateText,
  outline = SubtleBlueOutline,
  outlineVariant = SubtleBlueOutline,
)

private val SevaCareShapes = Shapes(
  small = RoundedCornerShape(12.dp),
  medium = RoundedCornerShape(18.dp),
  large = RoundedCornerShape(24.dp),
  extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun SevaCareTheme(
  language: AppLanguage = AppLanguage.ENGLISH,
  content: @Composable () -> Unit,
) {
  val typography = remember(language) { buildSevaCareTypography(language) }
  MaterialTheme(
    colorScheme = SevaCareLightColorScheme,
    typography = typography,
    shapes = SevaCareShapes,
    content = content,
  )
}
