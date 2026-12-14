package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.HospitalCatalog
import com.example.data.HospitalRepository
import com.example.data.local.BookedTokenEntity
import com.example.data.local.FeedbackEntity
import com.example.data.local.HospitalDatabase
import com.example.data.local.PreferencesManager
import com.example.model.AppLanguage
import com.example.model.BedStatus
import com.example.model.CostCategory
import com.example.model.TimeSlot
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class BottomTab {
  HOME,
  BOOK_TOKEN,
  COST_SCHEMES,
  EMERGENCY,
}

enum class CostSchemesSubTab {
  COSTS,
  PMJAY,
}

data class HospitalUiState(
  val selectedTab: BottomTab = BottomTab.HOME,
  val costSubTab: CostSchemesSubTab = CostSchemesSubTab.COSTS,
  val isFeedbackOpen: Boolean = false,
  val selectedDepartmentId: String? = null,
  val selectedTimeSlot: TimeSlot = TimeSlot.MORNING,
  val patientNameInput: String = "",
  val selectedCostCategory: CostCategory = CostCategory.ALL,
  val selectedBillItemIds: Set<String> = emptySet(),
  val pmjaySearchQuery: String = "",
  val lastBookedTokenNumber: Int? = null,
  val feedbackRating: Int = 0,
  val selectedIssueIds: Set<String> = emptySet(),
  val feedbackComment: String = "",
  val lastFeedbackRefCode: String? = null,
)

class HospitalViewModel(application: Application) : AndroidViewModel(application) {
  private val repository: HospitalRepository = HospitalRepository(
    dao = HospitalDatabase.getInstance(application).hospitalDao(),
    preferencesManager = PreferencesManager(application),
  )

  private val _uiState = MutableStateFlow(HospitalUiState())
  val uiState: StateFlow<HospitalUiState> = _uiState.asStateFlow()

  val language: StateFlow<AppLanguage> = repository.languageFlow
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppLanguage.ENGLISH)

  val bookedTokens: StateFlow<List<BookedTokenEntity>> = repository.bookedTokensFlow
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val submittedFeedback: StateFlow<List<FeedbackEntity>> = repository.feedbackFlow
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val checkedDocumentIds: StateFlow<Set<String>> = repository.checkedDocumentIdsFlow
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

  val bedStatuses: StateFlow<List<BedStatus>> = repository.bedStatuses
  val bedsLastUpdated: StateFlow<String> = repository.bedsLastUpdated

  init {
    // Gently advance live queue tokens every 25 seconds so patients see realistic live progress
    viewModelScope.launch {
      while (true) {
        delay(25_000L)
        val tokens = bookedTokens.value
        val waitingToken = tokens.firstOrNull { it.currentServingToken < it.tokenNumber }
        if (waitingToken != null) {
          repository.advanceTokenQueue(waitingToken)
        }
      }
    }
  }

  fun setLanguage(newLanguage: AppLanguage) {
    viewModelScope.launch {
      repository.setLanguage(newLanguage)
    }
  }

  fun selectTab(tab: BottomTab) {
    _uiState.update { it.copy(selectedTab = tab, isFeedbackOpen = false) }
  }

  fun openCostSubTab(subTab: CostSchemesSubTab) {
    _uiState.update {
      it.copy(
        selectedTab = BottomTab.COST_SCHEMES,
        costSubTab = subTab,
        isFeedbackOpen = false,
      )
    }
  }

  fun openFeedbackScreen() {
    _uiState.update { it.copy(isFeedbackOpen = true, lastFeedbackRefCode = null) }
  }

  fun closeFeedbackScreen() {
    _uiState.update { it.copy(isFeedbackOpen = false) }
  }

  // --- OPD Booking ---
  fun selectDepartment(departmentId: String) {
    _uiState.update { it.copy(selectedDepartmentId = departmentId, lastBookedTokenNumber = null) }
  }

  fun clearSelectedDepartment() {
    _uiState.update { it.copy(selectedDepartmentId = null) }
  }

  fun selectTimeSlot(slot: TimeSlot) {
    _uiState.update { it.copy(selectedTimeSlot = slot) }
  }

  fun updatePatientName(name: String) {
    _uiState.update { it.copy(patientNameInput = name) }
  }

  fun confirmBookToken() {
    val state = _uiState.value
    val deptId = state.selectedDepartmentId ?: return
    viewModelScope.launch {
      val booked = repository.bookToken(
        departmentId = deptId,
        timeSlot = state.selectedTimeSlot,
        patientName = state.patientNameInput,
      )
      _uiState.update {
        it.copy(
          selectedDepartmentId = null,
          patientNameInput = "",
          lastBookedTokenNumber = booked.tokenNumber,
        )
      }
    }
  }

  fun advanceQueueManually(token: BookedTokenEntity) {
    viewModelScope.launch {
      repository.advanceTokenQueue(token)
    }
  }

  fun cancelToken(tokenId: Int) {
    viewModelScope.launch {
      repository.cancelToken(tokenId)
    }
  }

  // --- Cost Estimator ---
  fun selectCostCategory(category: CostCategory) {
    _uiState.update { it.copy(selectedCostCategory = category) }
  }

  fun toggleBillItem(itemId: String) {
    _uiState.update { state ->
      val updated = if (itemId in state.selectedBillItemIds) {
        state.selectedBillItemIds - itemId
      } else {
        state.selectedBillItemIds + itemId
      }
      state.copy(selectedBillItemIds = updated)
    }
  }

  fun clearBillEstimate() {
    _uiState.update { it.copy(selectedBillItemIds = emptySet()) }
  }

  fun calculateTotalEstimate(): Int {
    val selected = _uiState.value.selectedBillItemIds
    return HospitalCatalog.costItems
      .filter { it.id in selected }
      .sumOf { it.priceInr }
  }

  // --- PMJAY Checker ---
  fun updatePmjaySearch(query: String) {
    _uiState.update { it.copy(pmjaySearchQuery = query) }
  }

  fun toggleDocumentChecked(documentId: String) {
    val currentlyChecked = documentId in checkedDocumentIds.value
    viewModelScope.launch {
      repository.toggleDocumentChecked(documentId, !currentlyChecked)
    }
  }

  // --- Emergency Beds ---
  fun refreshBeds() {
    repository.refreshBedAvailability()
  }

  // --- Feedback / Complaint ---
  fun setFeedbackRating(stars: Int) {
    _uiState.update { it.copy(feedbackRating = stars, lastFeedbackRefCode = null) }
  }

  fun toggleIssueOption(issueId: String) {
    _uiState.update { state ->
      val updated = if (issueId in state.selectedIssueIds) {
        state.selectedIssueIds - issueId
      } else {
        state.selectedIssueIds + issueId
      }
      state.copy(selectedIssueIds = updated)
    }
  }

  fun updateFeedbackComment(comment: String) {
    _uiState.update { it.copy(feedbackComment = comment) }
  }

  fun appendVoiceText(spokenText: String) {
    val cleaned = spokenText.trim()
    if (cleaned.isEmpty()) return
    _uiState.update { state ->
      val combined = if (state.feedbackComment.isBlank()) {
        cleaned
      } else {
        "${state.feedbackComment.trim()} $cleaned"
      }
      state.copy(feedbackComment = combined)
    }
  }

  fun submitFeedback(): Boolean {
    val state = _uiState.value
    if (state.feedbackRating <= 0) return false
    viewModelScope.launch {
      val saved = repository.submitFeedback(
        rating = state.feedbackRating,
        issueIds = state.selectedIssueIds,
        comment = state.feedbackComment,
      )
      _uiState.update {
        it.copy(
          feedbackRating = 0,
          selectedIssueIds = emptySet(),
          feedbackComment = "",
          lastFeedbackRefCode = saved.referenceCode,
        )
      }
    }
    return true
  }
}
