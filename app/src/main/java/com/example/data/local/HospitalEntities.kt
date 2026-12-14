package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "booked_tokens")
data class BookedTokenEntity(
  @PrimaryKey(autoGenerate = true) val id: Int = 0,
  val departmentId: String,
  val tokenNumber: Int,
  val currentServingToken: Int,
  val timeSlotKey: String,
  val patientName: String,
  val bookedAtMillis: Long = System.currentTimeMillis(),
)

@Entity(tableName = "patient_feedback")
data class FeedbackEntity(
  @PrimaryKey(autoGenerate = true) val id: Int = 0,
  val referenceCode: String,
  val rating: Int,
  val issueIdsCsv: String,
  val comment: String,
  val submittedAtMillis: Long = System.currentTimeMillis(),
)

@Entity(tableName = "document_checklist")
data class DocumentChecklistEntity(
  @PrimaryKey val documentId: String,
  val isChecked: Boolean,
)
