package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.HospitalCatalog
import com.example.data.HospitalStrings
import com.example.model.AppLanguage
import com.example.model.CostCategory
import com.example.model.CostItem
import com.example.model.CoverageStatus
import com.example.model.PmjayTreatment
import com.example.ui.components.dialPhoneNumber
import com.example.ui.theme.CareGreen
import com.example.ui.theme.CareGreenBorder
import com.example.ui.theme.CareGreenSurface
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.CautionAmberBorder
import com.example.ui.theme.CautionAmberSurface
import com.example.ui.theme.MedicalBlueContainer
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.PureWhiteSurface
import com.example.viewmodel.CostSchemesSubTab

@Composable
fun CostAndSchemesScreen(
  language: AppLanguage,
  activeSubTab: CostSchemesSubTab,
  selectedCategory: CostCategory,
  selectedBillItemIds: Set<String>,
  pmjaySearchQuery: String,
  checkedDocumentIds: Set<String>,
  onSubTabChange: (CostSchemesSubTab) -> Unit,
  onCategoryChange: (CostCategory) -> Unit,
  onToggleBillItem: (String) -> Unit,
  onClearBill: () -> Unit,
  onPmjaySearchChange: (String) -> Unit,
  onToggleDocument: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxSize()) {
    // Prominent 2-Tab Segmented Switcher
    Surface(
      color = PureWhiteSurface,
      shadowElevation = 1.dp,
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        SubTabButton(
          label = HospitalStrings.costTabTitle.resolve(language),
          icon = Icons.Filled.ReceiptLong,
          selected = activeSubTab == CostSchemesSubTab.COSTS,
          onClick = { onSubTabChange(CostSchemesSubTab.COSTS) },
          testTag = "subtab_costs",
          modifier = Modifier.weight(1f),
        )
        SubTabButton(
          label = HospitalStrings.pmjayTabTitle.resolve(language),
          icon = Icons.Filled.VerifiedUser,
          selected = activeSubTab == CostSchemesSubTab.PMJAY,
          onClick = { onSubTabChange(CostSchemesSubTab.PMJAY) },
          testTag = "subtab_pmjay",
          modifier = Modifier.weight(1f),
        )
      }
    }

    if (activeSubTab == CostSchemesSubTab.COSTS) {
      CostEstimatorContent(
        language = language,
        selectedCategory = selectedCategory,
        selectedBillItemIds = selectedBillItemIds,
        onCategoryChange = onCategoryChange,
        onToggleBillItem = onToggleBillItem,
        onClearBill = onClearBill,
        modifier = Modifier.weight(1f),
      )
    } else {
      PmjayCheckerContent(
        language = language,
        searchQuery = pmjaySearchQuery,
        checkedDocumentIds = checkedDocumentIds,
        onSearchChange = onPmjaySearchChange,
        onToggleDocument = onToggleDocument,
        modifier = Modifier.weight(1f),
      )
    }
  }
}

@Composable
private fun SubTabButton(
  label: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  testTag: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = if (selected) MedicalBluePrimary else MedicalBlueContainer.copy(alpha = 0.6f),
    border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    modifier = modifier
      .heightIn(min = 52.dp)
      .clip(RoundedCornerShape(16.dp))
      .clickable(role = Role.Tab, onClick = onClick)
      .testTag(testTag),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (selected) PureWhiteSurface else MedicalBlueDark,
        modifier = Modifier.size(20.dp),
      )
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        color = if (selected) PureWhiteSurface else MedicalBlueDark,
        maxLines = 1,
      )
    }
  }
}

@Composable
private fun CostEstimatorContent(
  language: AppLanguage,
  selectedCategory: CostCategory,
  selectedBillItemIds: Set<String>,
  onCategoryChange: (CostCategory) -> Unit,
  onToggleBillItem: (String) -> Unit,
  onClearBill: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val filteredItems = remember(selectedCategory) {
    if (selectedCategory == CostCategory.ALL) {
      HospitalCatalog.costItems
    } else {
      HospitalCatalog.costItems.filter { it.category == selectedCategory }
    }
  }

  val totalEstimate = remember(selectedBillItemIds) {
    HospitalCatalog.costItems
      .filter { it.id in selectedBillItemIds }
      .sumOf { it.priceInr }
  }

  Column(modifier = modifier.fillMaxSize()) {
    LazyColumn(
      modifier = Modifier.weight(1f),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        Surface(
          color = CareGreenSurface,
          shape = RoundedCornerShape(14.dp),
          border = BorderStroke(1.dp, CareGreenBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Text(
              text = HospitalStrings.costTransparentBanner.resolve(language),
              style = MaterialTheme.typography.titleSmall,
              color = CareGreen,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = HospitalStrings.tapToAddBill.resolve(language),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }

      // Category Filter Row
      item {
        LazyRow(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          items(CostCategory.entries) { category ->
            val selected = category == selectedCategory
            FilterChip(
              selected = selected,
              onClick = { onCategoryChange(category) },
              label = {
                Text(
                  text = category.label.resolve(language),
                  style = MaterialTheme.typography.labelLarge,
                )
              },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = MedicalBluePrimary,
                selectedLabelColor = PureWhiteSurface,
                containerColor = PureWhiteSurface,
                labelColor = MedicalBlueDark,
              ),
              modifier = Modifier
                .heightIn(min = 48.dp)
                .testTag("cost_cat_${category.name.lowercase()}"),
            )
          }
        }
      }

      items(filteredItems, key = { it.id }) { item ->
        val isAdded = item.id in selectedBillItemIds
        CostItemCard(
          item = item,
          language = language,
          isAdded = isAdded,
          onToggle = { onToggleBillItem(item.id) },
        )
      }

      item {
        Spacer(modifier = Modifier.height(8.dp))
      }
    }

    // Sticky Estimated Total Bar
    AnimatedVisibility(visible = selectedBillItemIds.isNotEmpty()) {
      Surface(
        color = MedicalBlueDark,
        shadowElevation = 8.dp,
        modifier = Modifier
          .fillMaxWidth()
          .testTag("estimated_bill_bar"),
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Column {
            Text(
              text = "${HospitalStrings.estimatedTotal.resolve(language)} (${selectedBillItemIds.size} ${HospitalStrings.itemsSelected.resolve(language)})",
              style = MaterialTheme.typography.labelMedium,
              color = PureWhiteSurface.copy(alpha = 0.88f),
            )
            Text(
              text = "₹$totalEstimate",
              style = MaterialTheme.typography.headlineMedium,
              color = PureWhiteSurface,
            )
          }

          OutlinedButton(
            onClick = onClearBill,
            border = BorderStroke(1.5.dp, PureWhiteSurface),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhiteSurface),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
              .heightIn(min = 48.dp)
              .testTag("clear_bill_btn"),
          ) {
            Text(
              text = HospitalStrings.clearAll.resolve(language),
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CostItemCard(
  item: CostItem,
  language: AppLanguage,
  isAdded: Boolean,
  onToggle: () -> Unit,
) {
  Card(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(18.dp))
      .clickable(role = Role.Checkbox, onClick = onToggle)
      .testTag("cost_item_${item.id}"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isAdded) MedicalBlueContainer.copy(alpha = 0.65f) else PureWhiteSurface,
    ),
    border = BorderStroke(
      width = if (isAdded) 2.dp else 1.dp,
      color = if (isAdded) MedicalBluePrimary else MaterialTheme.colorScheme.outline,
    ),
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = item.name.resolve(language),
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
          text = item.unitNote.resolve(language),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(horizontalAlignment = Alignment.End) {
        Text(
          text = "₹${item.priceInr}",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
          color = MedicalBlueDark,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = if (isAdded) CareGreen else MedicalBluePrimary,
          modifier = Modifier.heightIn(min = 38.dp),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = if (isAdded) Icons.Filled.Check else Icons.Filled.Add,
              contentDescription = null,
              tint = PureWhiteSurface,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isAdded) {
                HospitalStrings.addedBtn.resolve(language)
              } else {
                HospitalStrings.addBtn.resolve(language)
              },
              style = MaterialTheme.typography.labelMedium,
              color = PureWhiteSurface,
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PmjayCheckerContent(
  language: AppLanguage,
  searchQuery: String,
  checkedDocumentIds: Set<String>,
  onSearchChange: (String) -> Unit,
  onToggleDocument: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  val filteredTreatments = remember(searchQuery) {
    val q = searchQuery.trim().lowercase()
    if (q.isEmpty()) {
      HospitalCatalog.pmjayTreatments
    } else {
      HospitalCatalog.pmjayTreatments.filter { treatment ->
        treatment.name.en.lowercase().contains(q) ||
          treatment.name.gu.lowercase().contains(q) ||
          treatment.searchKeywords.lowercase().contains(q)
      }
    }
  }

  val totalDocs = HospitalCatalog.requiredDocuments.size
  val checkedCount = checkedDocumentIds.count { id ->
    HospitalCatalog.requiredDocuments.any { it.id == id }
  }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // PMJAY Coverage Banner
    item {
      Surface(
        color = CareGreenSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, CareGreenBorder),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.VerifiedUser,
            contentDescription = null,
            tint = CareGreen,
            modifier = Modifier.size(30.dp),
          )
          Spacer(modifier = Modifier.width(12.dp))
          Text(
            text = HospitalStrings.pmjayHelplineBanner.resolve(language),
            style = MaterialTheme.typography.titleSmall,
            color = CareGreen,
          )
        }
      }
    }

    // Big Search Bar
    item {
      OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchChange,
        placeholder = {
          Text(
            text = HospitalStrings.pmjaySearchHint.resolve(language),
            style = MaterialTheme.typography.bodyLarge,
          )
        },
        leadingIcon = {
          Icon(
            imageVector = Icons.Filled.Search,
            contentDescription = null,
            tint = MedicalBluePrimary,
          )
        },
        trailingIcon = {
          if (searchQuery.isNotEmpty()) {
            IconButton(
              onClick = { onSearchChange("") },
              modifier = Modifier.testTag("pmjay_clear_search"),
            ) {
              Icon(
                imageVector = Icons.Filled.Clear,
                contentDescription = HospitalStrings.clearAll.resolve(language),
              )
            }
          }
        },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("pmjay_search_input"),
      )
    }

    // Quick Tap Suggestion Chips
    item {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        HospitalCatalog.quickPmjayChips.forEach { (queryKey, label) ->
          val active = searchQuery.equals(queryKey, ignoreCase = true)
          FilterChip(
            selected = active,
            onClick = {
              onSearchChange(if (active) "" else queryKey)
            },
            label = {
              Text(
                text = label.resolve(language),
                style = MaterialTheme.typography.labelLarge,
              )
            },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = MedicalBluePrimary,
              selectedLabelColor = PureWhiteSurface,
              containerColor = PureWhiteSurface,
              labelColor = MedicalBlueDark,
            ),
            modifier = Modifier
              .heightIn(min = 44.dp)
              .testTag("pmjay_chip_$queryKey"),
          )
        }
      }
    }

    // Matching Treatments List
    if (filteredTreatments.isEmpty()) {
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.cardColors(containerColor = CautionAmberSurface),
          border = BorderStroke(1.5.dp, CautionAmberBorder),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = HospitalStrings.noMatchingTreatment.resolve(language),
              style = MaterialTheme.typography.bodyLarge,
              color = CautionAmber,
            )
            Button(
              onClick = { dialPhoneNumber(context, "14555") },
              shape = RoundedCornerShape(12.dp),
              modifier = Modifier
                .heightIn(min = 48.dp)
                .testTag("call_14555_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.Call,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = HospitalStrings.callPmjayHelpline.resolve(language),
                style = MaterialTheme.typography.labelLarge,
              )
            }
          }
        }
      }
    } else {
      items(filteredTreatments, key = { it.id }) { treatment ->
        PmjayTreatmentCard(treatment = treatment, language = language)
      }
    }

    // Interactive Required Documents Checklist
    item {
      Spacer(modifier = Modifier.height(6.dp))
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("pmjay_documents_checklist_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhiteSurface),
        border = BorderStroke(1.5.dp, MedicalBluePrimary.copy(alpha = 0.4f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = HospitalStrings.requiredDocsTitle.resolve(language),
              style = MaterialTheme.typography.titleLarge,
              color = MedicalBlueDark,
              modifier = Modifier.weight(1f),
            )
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = if (checkedCount == totalDocs) CareGreenSurface else MedicalBlueContainer,
            ) {
              Text(
                text = "$checkedCount / $totalDocs",
                style = MaterialTheme.typography.labelLarge,
                color = if (checkedCount == totalDocs) CareGreen else MedicalBlueDark,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              )
            }
          }

          Text(
            text = "$checkedCount / $totalDocs ${HospitalStrings.docsReadyLabel.resolve(language)}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          Spacer(modifier = Modifier.height(10.dp))

          HospitalCatalog.requiredDocuments.forEach { doc ->
            val checked = doc.id in checkedDocumentIds
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = if (checked) CareGreenSurface.copy(alpha = 0.7f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .clip(RoundedCornerShape(14.dp))
                .clickable(role = Role.Checkbox) { onToggleDocument(doc.id) }
                .testTag("doc_check_${doc.id}"),
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 10.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Checkbox(
                  checked = checked,
                  onCheckedChange = { onToggleDocument(doc.id) },
                  colors = CheckboxDefaults.colors(
                    checkedColor = CareGreen,
                    uncheckedColor = MedicalBluePrimary,
                  ),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                  Text(
                    text = doc.title.resolve(language),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = doc.subtitle.resolve(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      }
    }

    item {
      Spacer(modifier = Modifier.height(12.dp))
    }
  }
}

@Composable
private fun PmjayTreatmentCard(
  treatment: PmjayTreatment,
  language: AppLanguage,
) {
  val isCovered = treatment.status == CoverageStatus.COVERED
  val badgeBg = if (isCovered) CareGreenSurface else CautionAmberSurface
  val badgeFg = if (isCovered) CareGreen else CautionAmber
  val borderColor = if (isCovered) CareGreenBorder else CautionAmberBorder

  Card(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("pmjay_treatment_${treatment.id}"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = PureWhiteSurface),
    border = BorderStroke(1.5.dp, borderColor),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = badgeBg,
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = if (isCovered) Icons.Filled.CheckCircle else Icons.Filled.Info,
            contentDescription = null,
            tint = badgeFg,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = treatment.schemeBadge.resolve(language),
            style = MaterialTheme.typography.labelLarge,
            color = badgeFg,
          )
        }
      }

      Text(
        text = treatment.name.resolve(language),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )

      Text(
        text = treatment.coverageNote.resolve(language),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Text(
        text = "${HospitalStrings.usualPrivateCost.resolve(language)} ₹${treatment.typicalCostWithoutCard}",
        style = MaterialTheme.typography.labelMedium,
        color = MedicalBlueDark,
      )
    }
  }
}
