package com.example.model

enum class AppLanguage(val code: String) {
  ENGLISH("en"),
  GUJARATI("gu");

  companion object {
    fun fromCode(code: String?): AppLanguage =
      entries.firstOrNull { it.code == code } ?: ENGLISH
  }
}

data class BilingualText(
  val en: String,
  val gu: String,
) {
  fun resolve(language: AppLanguage): String =
    if (language == AppLanguage.GUJARATI) gu else en
}
