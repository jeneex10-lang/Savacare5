package com.example.model

enum class DepartmentIconKey {
  GENERAL,
  ORTHO,
  DENTAL,
  EYE,
  PEDIATRIC,
  GYNECOLOGY,
}

data class Department(
  val id: String,
  val name: BilingualText,
  val subtitle: BilingualText,
  val roomNumber: String,
  val doctorName: BilingualText,
  val baseCurrentToken: Int,
  val avgMinutesPerPatient: Int,
  val iconKey: DepartmentIconKey,
)

enum class TimeSlot(
  val key: String,
  val label: BilingualText,
  val timeRange: BilingualText,
) {
  MORNING(
    key = "morning",
    label = BilingualText("Morning", "સવાર"),
    timeRange = BilingualText("9:00 AM – 12:00 PM", "સવારે 9:00 – 12:00"),
  ),
  AFTERNOON(
    key = "afternoon",
    label = BilingualText("Afternoon", "બપોર"),
    timeRange = BilingualText("12:30 PM – 3:30 PM", "બપોરે 12:30 – 3:30"),
  ),
  EVENING(
    key = "evening",
    label = BilingualText("Evening", "સાંજ"),
    timeRange = BilingualText("4:30 PM – 7:30 PM", "સાંજે 4:30 – 7:30"),
  );

  companion object {
    fun fromKey(key: String): TimeSlot = entries.firstOrNull { it.key == key } ?: MORNING
  }
}

enum class CostCategory(val label: BilingualText) {
  ALL(BilingualText("All", "બધું")),
  DOCTOR(BilingualText("Doctor Visit", "ડોક્ટર ફી")),
  LAB(BilingualText("Lab & Tests", "લેબ અને ટેસ્ટ")),
  ROOM(BilingualText("Room Charges", "રૂમ ભાડું")),
}

data class CostItem(
  val id: String,
  val name: BilingualText,
  val category: CostCategory,
  val priceInr: Int,
  val unitNote: BilingualText,
)

enum class CoverageStatus {
  COVERED,
  PARTIAL,
}

data class PmjayTreatment(
  val id: String,
  val name: BilingualText,
  val searchKeywords: String,
  val status: CoverageStatus,
  val schemeBadge: BilingualText,
  val coverageNote: BilingualText,
  val typicalCostWithoutCard: Int,
)

data class DocumentRequirement(
  val id: String,
  val title: BilingualText,
  val subtitle: BilingualText,
)

enum class BedCategory {
  GENERAL,
  ICU,
  OXYGEN,
}

data class BedStatus(
  val category: BedCategory,
  val title: BilingualText,
  val subtitle: BilingualText,
  val availableBeds: Int,
  val totalBeds: Int,
  val wardLocation: BilingualText,
)

data class ComplaintOption(
  val id: String,
  val label: BilingualText,
)
