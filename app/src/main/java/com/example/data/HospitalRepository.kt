package com.example.data

import com.example.data.local.BookedTokenEntity
import com.example.data.local.DocumentChecklistEntity
import com.example.data.local.FeedbackEntity
import com.example.data.local.HospitalDao
import com.example.data.local.PreferencesManager
import com.example.model.AppLanguage
import com.example.model.BedCategory
import com.example.model.BedStatus
import com.example.model.TimeSlot
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

class HospitalRepository(
  private val dao: HospitalDao,
  private val preferencesManager: PreferencesManager,
) {
  val languageFlow: Flow<AppLanguage> = preferencesManager.languageFlow

  val bookedTokensFlow: Flow<List<BookedTokenEntity>> = dao.observeBookedTokens()

  val feedbackFlow: Flow<List<FeedbackEntity>> = dao.observeFeedback()

  val checkedDocumentIdsFlow: Flow<Set<String>> = dao.observeChecklist().map { list ->
    list.filter { it.isChecked }.map { it.documentId }.toSet()
  }

  private val _bedStatuses = MutableStateFlow(HospitalCatalog.initialBeds)
  val bedStatuses: StateFlow<List<BedStatus>> = _bedStatuses.asStateFlow()

  private val _bedsLastUpdated = MutableStateFlow(currentTimeFormatted())
  val bedsLastUpdated: StateFlow<String> = _bedsLastUpdated.asStateFlow()

  private val departmentNextCounter = mutableMapOf<String, Int>()

  suspend fun setLanguage(language: AppLanguage) {
    preferencesManager.setLanguage(language)
  }

  suspend fun bookToken(
    departmentId: String,
    timeSlot: TimeSlot,
    patientName: String,
  ): BookedTokenEntity {
    val dept = HospitalCatalog.findDepartment(departmentId)
    val currentServing = dept.baseCurrentToken
    val nextIssued = departmentNextCounter.getOrPut(departmentId) {
      currentServing + 4
    }
    departmentNextCounter[departmentId] = nextIssued + 1

    val entity = BookedTokenEntity(
      departmentId = departmentId,
      tokenNumber = nextIssued,
      currentServingToken = currentServing,
      timeSlotKey = timeSlot.key,
      patientName = patientName.trim(),
    )
    val insertedId = dao.insertToken(entity).toInt()
    return entity.copy(id = insertedId)
  }

  suspend fun advanceTokenQueue(token: BookedTokenEntity) {
    if (token.currentServingToken < token.tokenNumber) {
      dao.updateCurrentServingToken(token.id, token.currentServingToken + 1)
    }
  }

  suspend fun cancelToken(tokenId: Int) {
    dao.deleteToken(tokenId)
  }

  suspend fun toggleDocumentChecked(documentId: String, isChecked: Boolean) {
    dao.upsertChecklistState(DocumentChecklistEntity(documentId = documentId, isChecked = isChecked))
  }

  suspend fun submitFeedback(
    rating: Int,
    issueIds: Set<String>,
    comment: String,
  ): FeedbackEntity {
    val code = "SC-${Random.nextInt(100, 999)}"
    val entity = FeedbackEntity(
      referenceCode = code,
      rating = rating,
      issueIdsCsv = issueIds.joinToString(","),
      comment = comment.trim(),
    )
    val insertedId = dao.insertFeedback(entity).toInt()
    return entity.copy(id = insertedId)
  }

  fun refreshBedAvailability() {
    _bedStatuses.update { currentList ->
      currentList.map { bed ->
        val delta = Random.nextInt(-1, 2)
        val minAllowed = when (bed.category) {
          BedCategory.GENERAL -> 12
          BedCategory.ICU -> 2
          BedCategory.OXYGEN -> 6
        }
        val updated = (bed.availableBeds + delta).coerceIn(minAllowed, bed.totalBeds - 2)
        bed.copy(availableBeds = updated)
      }
    }
    _bedsLastUpdated.value = currentTimeFormatted()
  }

  private fun currentTimeFormatted(): String =
    SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
}
