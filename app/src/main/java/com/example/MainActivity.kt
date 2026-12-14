package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.outlined.ConfirmationNumber
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.HospitalStrings
import com.example.model.AppLanguage
import com.example.ui.components.SevaCareTopBar
import com.example.ui.screens.BookTokenScreen
import com.example.ui.screens.CostAndSchemesScreen
import com.example.ui.screens.EmergencyScreen
import com.example.ui.screens.FeedbackScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.EmergencyRed
import com.example.ui.theme.EmergencyRedSurface
import com.example.ui.theme.MedicalBlueContainer
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.PureWhiteSurface
import com.example.ui.theme.SevaCareTheme
import com.example.viewmodel.BottomTab
import com.example.viewmodel.CostSchemesSubTab
import com.example.viewmodel.HospitalViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val viewModel: HospitalViewModel = viewModel()
      val language by viewModel.language.collectAsStateWithLifecycle()

      SevaCareTheme(language = language) {
        SevaCareAppShell(
          viewModel = viewModel,
          language = language,
        )
      }
    }
  }
}

private data class NavTabSpec(
  val tab: BottomTab,
  val labelEn: String,
  val labelGu: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

@Composable
private fun SevaCareAppShell(
  viewModel: HospitalViewModel,
  language: AppLanguage,
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val bookedTokens by viewModel.bookedTokens.collectAsStateWithLifecycle()
  val submittedFeedback by viewModel.submittedFeedback.collectAsStateWithLifecycle()
  val checkedDocIds by viewModel.checkedDocumentIds.collectAsStateWithLifecycle()
  val bedStatuses by viewModel.bedStatuses.collectAsStateWithLifecycle()
  val bedsLastUpdated by viewModel.bedsLastUpdated.collectAsStateWithLifecycle()

  // Navigate back to Home when pressing system back on secondary tabs
  BackHandler(enabled = !uiState.isFeedbackOpen && uiState.selectedTab != BottomTab.HOME) {
    viewModel.selectTab(BottomTab.HOME)
  }

  val navTabs = listOf(
    NavTabSpec(
      tab = BottomTab.HOME,
      labelEn = HospitalStrings.navHome.en,
      labelGu = HospitalStrings.navHome.gu,
      selectedIcon = Icons.Filled.Home,
      unselectedIcon = Icons.Outlined.Home,
      testTag = "nav_tab_home",
    ),
    NavTabSpec(
      tab = BottomTab.BOOK_TOKEN,
      labelEn = HospitalStrings.navBookToken.en,
      labelGu = HospitalStrings.navBookToken.gu,
      selectedIcon = Icons.Filled.ConfirmationNumber,
      unselectedIcon = Icons.Outlined.ConfirmationNumber,
      testTag = "nav_tab_book_token",
    ),
    NavTabSpec(
      tab = BottomTab.COST_SCHEMES,
      labelEn = HospitalStrings.navCostSchemes.en,
      labelGu = HospitalStrings.navCostSchemes.gu,
      selectedIcon = Icons.Filled.ReceiptLong,
      unselectedIcon = Icons.Outlined.ReceiptLong,
      testTag = "nav_tab_cost_schemes",
    ),
    NavTabSpec(
      tab = BottomTab.EMERGENCY,
      labelEn = HospitalStrings.navEmergency.en,
      labelGu = HospitalStrings.navEmergency.gu,
      selectedIcon = Icons.Filled.LocalHospital,
      unselectedIcon = Icons.Outlined.LocalHospital,
      testTag = "nav_tab_emergency",
    ),
  )

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 700.dp

    Scaffold(
      containerColor = MaterialTheme.colorScheme.background,
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      topBar = {
        SevaCareTopBar(
          language = language,
          onLanguageChange = viewModel::setLanguage,
          showBackButton = uiState.isFeedbackOpen,
          titleOverride = if (uiState.isFeedbackOpen) {
            HospitalStrings.feedbackTitle.resolve(language)
          } else {
            null
          },
          onBackClick = viewModel::closeFeedbackScreen,
        )
      },
      bottomBar = {
        if (!useNavRail && !uiState.isFeedbackOpen) {
          NavigationBar(
            containerColor = PureWhiteSurface,
            tonalElevation = 4.dp,
            windowInsets = WindowInsets.navigationBars,
          ) {
            navTabs.forEach { item ->
              val selected = uiState.selectedTab == item.tab
              val isEmergencyTab = item.tab == BottomTab.EMERGENCY
              NavigationBarItem(
                selected = selected,
                onClick = { viewModel.selectTab(item.tab) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = if (language == AppLanguage.GUJARATI) item.labelGu else item.labelEn,
                    modifier = Modifier.size(26.dp),
                  )
                },
                label = {
                  Text(
                    text = if (language == AppLanguage.GUJARATI) item.labelGu else item.labelEn,
                    style = MaterialTheme.typography.labelMedium.copy(
                      fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                },
                colors = NavigationBarItemDefaults.colors(
                  selectedIconColor = if (isEmergencyTab) EmergencyRed else MedicalBluePrimary,
                  selectedTextColor = if (isEmergencyTab) EmergencyRed else MedicalBlueDark,
                  indicatorColor = if (isEmergencyTab) EmergencyRedSurface else MedicalBlueContainer,
                  unselectedIconColor = if (isEmergencyTab) EmergencyRed.copy(alpha = 0.72f) else MaterialTheme.colorScheme.onSurfaceVariant,
                  unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
                modifier = Modifier.testTag(item.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
      ) {
        if (useNavRail && !uiState.isFeedbackOpen) {
          NavigationRail(
            containerColor = PureWhiteSurface,
            modifier = Modifier.fillMaxHeight(),
          ) {
            navTabs.forEach { item ->
              val selected = uiState.selectedTab == item.tab
              val isEmergencyTab = item.tab == BottomTab.EMERGENCY
              NavigationRailItem(
                selected = selected,
                onClick = { viewModel.selectTab(item.tab) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = if (language == AppLanguage.GUJARATI) item.labelGu else item.labelEn,
                    modifier = Modifier.size(26.dp),
                  )
                },
                label = {
                  Text(
                    text = if (language == AppLanguage.GUJARATI) item.labelGu else item.labelEn,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                  )
                },
                colors = NavigationRailItemDefaults.colors(
                  selectedIconColor = if (isEmergencyTab) EmergencyRed else MedicalBluePrimary,
                  selectedTextColor = if (isEmergencyTab) EmergencyRed else MedicalBlueDark,
                  indicatorColor = if (isEmergencyTab) EmergencyRedSurface else MedicalBlueContainer,
                ),
                modifier = Modifier.testTag(item.testTag),
              )
            }
          }
        }

        Box(
          modifier = Modifier
            .weight(1f)
            .fillMaxHeight(),
          contentAlignment = Alignment.TopCenter,
        ) {
          val contentModifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp)

          val screenKey = if (uiState.isFeedbackOpen) "feedback" else uiState.selectedTab.name
          Crossfade(
            targetState = screenKey,
            label = "screen_crossfade",
          ) { key ->
            when (key) {
              "feedback" -> FeedbackScreen(
                language = language,
                rating = uiState.feedbackRating,
                selectedIssueIds = uiState.selectedIssueIds,
                comment = uiState.feedbackComment,
                lastReferenceCode = uiState.lastFeedbackRefCode,
                submittedFeedback = submittedFeedback,
                onRatingChange = viewModel::setFeedbackRating,
                onToggleIssue = viewModel::toggleIssueOption,
                onCommentChange = viewModel::updateFeedbackComment,
                onAppendVoiceText = viewModel::appendVoiceText,
                onSubmit = viewModel::submitFeedback,
                onBack = viewModel::closeFeedbackScreen,
                modifier = contentModifier,
              )

              BottomTab.HOME.name -> HomeScreen(
                language = language,
                activeToken = bookedTokens.firstOrNull(),
                bedStatuses = bedStatuses,
                onOpenBookToken = { viewModel.selectTab(BottomTab.BOOK_TOKEN) },
                onOpenCosts = { viewModel.openCostSubTab(CostSchemesSubTab.COSTS) },
                onOpenPmjay = { viewModel.openCostSubTab(CostSchemesSubTab.PMJAY) },
                onOpenEmergency = { viewModel.selectTab(BottomTab.EMERGENCY) },
                onOpenFeedback = viewModel::openFeedbackScreen,
                onRefreshToken = viewModel::advanceQueueManually,
                modifier = contentModifier,
              )

              BottomTab.BOOK_TOKEN.name -> BookTokenScreen(
                language = language,
                bookedTokens = bookedTokens,
                selectedDepartmentId = uiState.selectedDepartmentId,
                selectedTimeSlot = uiState.selectedTimeSlot,
                patientName = uiState.patientNameInput,
                lastBookedTokenNumber = uiState.lastBookedTokenNumber,
                onSelectDepartment = viewModel::selectDepartment,
                onSelectTimeSlot = viewModel::selectTimeSlot,
                onPatientNameChange = viewModel::updatePatientName,
                onConfirmBooking = viewModel::confirmBookToken,
                onRefreshToken = viewModel::advanceQueueManually,
                onCancelToken = viewModel::cancelToken,
                modifier = contentModifier,
              )

              BottomTab.COST_SCHEMES.name -> CostAndSchemesScreen(
                language = language,
                activeSubTab = uiState.costSubTab,
                selectedCategory = uiState.selectedCostCategory,
                selectedBillItemIds = uiState.selectedBillItemIds,
                pmjaySearchQuery = uiState.pmjaySearchQuery,
                checkedDocumentIds = checkedDocIds,
                onSubTabChange = viewModel::openCostSubTab,
                onCategoryChange = viewModel::selectCostCategory,
                onToggleBillItem = viewModel::toggleBillItem,
                onClearBill = viewModel::clearBillEstimate,
                onPmjaySearchChange = viewModel::updatePmjaySearch,
                onToggleDocument = viewModel::toggleDocumentChecked,
                modifier = contentModifier,
              )

              BottomTab.EMERGENCY.name -> EmergencyScreen(
                language = language,
                bedStatuses = bedStatuses,
                lastUpdated = bedsLastUpdated,
                onRefreshBeds = viewModel::refreshBeds,
                modifier = contentModifier,
              )
            }
          }
        }
      }
    }
  }
}
