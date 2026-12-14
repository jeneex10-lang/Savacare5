package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AppLanguage

val PlusJakartaSansFamily = FontFamily(
  Font(R.font.plus_jakarta_sans, FontWeight.Normal),
  Font(R.font.plus_jakarta_sans, FontWeight.Medium),
  Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
  Font(R.font.plus_jakarta_sans, FontWeight.Bold),
)

val NotoSansGujaratiFamily = FontFamily(
  Font(R.font.noto_sans_gujarati, FontWeight.Normal),
  Font(R.font.noto_sans_gujarati, FontWeight.Medium),
  Font(R.font.noto_sans_gujarati, FontWeight.SemiBold),
  Font(R.font.noto_sans_gujarati, FontWeight.Bold),
)

fun buildSevaCareTypography(language: AppLanguage): Typography {
  val activeFamily = if (language == AppLanguage.GUJARATI) {
    NotoSansGujaratiFamily
  } else {
    PlusJakartaSansFamily
  }

  // Generous, high-readability sizing for everyday & elderly patients
  return Typography(
    displaySmall = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.Bold,
      fontSize = 36.sp,
      lineHeight = 44.sp,
    ),
    headlineMedium = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.Bold,
      fontSize = 26.sp,
      lineHeight = 34.sp,
    ),
    headlineSmall = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.Bold,
      fontSize = 22.sp,
      lineHeight = 30.sp,
    ),
    titleLarge = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.Bold,
      fontSize = 20.sp,
      lineHeight = 28.sp,
    ),
    titleMedium = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.SemiBold,
      fontSize = 18.sp,
      lineHeight = 25.sp,
    ),
    titleSmall = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.SemiBold,
      fontSize = 16.sp,
      lineHeight = 22.sp,
    ),
    bodyLarge = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.Normal,
      fontSize = 17.sp,
      lineHeight = 25.sp,
    ),
    bodyMedium = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.Normal,
      fontSize = 15.sp,
      lineHeight = 22.sp,
    ),
    labelLarge = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.Bold,
      fontSize = 16.sp,
      lineHeight = 22.sp,
    ),
    labelMedium = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.SemiBold,
      fontSize = 14.sp,
      lineHeight = 19.sp,
    ),
    labelSmall = TextStyle(
      fontFamily = activeFamily,
      fontWeight = FontWeight.SemiBold,
      fontSize = 12.sp,
      lineHeight = 16.sp,
    ),
  )
}
