package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.HospitalCatalog
import com.example.data.HospitalStrings
import com.example.data.local.BookedTokenEntity
import com.example.model.AppLanguage
import com.example.model.Department
import com.example.model.TimeSlot
import com.example.ui.components.LiveTokenCard
import com.example.ui.components.departmentIcon
import com.example.ui.theme.CareGreen
import com.example.ui.theme.CareGreenBorder
import com.example.ui.theme.CareGreenSurface
import com.example.ui.theme.MedicalBlueContainer
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.PureWhiteSurface

@Composable
fun BookTokenScreen(
  language: AppLanguage,
  bookedTokens: List<BookedTokenEntity>,
  selectedDepartmentId: String?,
  selectedTimeSlot: TimeSlot,
  patientName: String,
  lastBookedTokenNumber: Int?,
  onSelectDepartment: (String) -> Unit,
  onSelectTimeSlot: (TimeSlot) -> Unit,
  onPatientNameChange: (String) -> Unit,
  onConfirmBooking: () -> Unit,
  onRefreshToken: (BookedTokenEntity) -> Unit,
  onCancelToken: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val selectedDepartment = selectedDepartmentId?.let { HospitalCatalog.findDepartment(it) }
  val departmentRows = HospitalCatalog.departments.chunked(2)

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Success confirmation banner immediately after 2-click booking
    if (lastBookedTokenNumber != null) {
      item {
        Surface(
          color = CareGreenSurface,
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(1.5.dp, CareGreenBorder),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("token_booked_banner"),
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.CheckCircle,
              contentDescription = null,
              tint = CareGreen,
              modifier = Modifier.size(28.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
              text = "${HospitalStrings.tokenBookedToast.resolve(language)} (#${lastBookedTokenNumber.toString().padStart(2, '0')})",
              style = MaterialTheme.typography.titleSmall,
              color = CareGreen,
            )
          }
        }
      }
    }

    // Active Live Tokens Tracker
    if (bookedTokens.isNotEmpty()) {
      item {
        Text(
          text = HospitalStrings.activeTokensTitle.resolve(language),
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onBackground,
        )
      }
      items(bookedTokens, key = { it.id }) { token ->
        LiveTokenCard(
          token = token,
          language = language,
          onRefreshClick = { onRefreshToken(token) },
          onCancelClick = { onCancelToken(token.id) },
        )
      }
    }

    // Step 1: Select Department (Click 1)
    item {
      Text(
        text = if (bookedTokens.isEmpty()) {
          HospitalStrings.step1ChooseDept.resolve(language)
        } else {
          HospitalStrings.bookAnotherDept.resolve(language)
        },
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    items(departmentRows) { pair ->
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        pair.forEach { dept ->
          DepartmentChoiceCard(
            department = dept,
            language = language,
            isSelected = dept.id == selectedDepartmentId,
            onClick = { onSelectDepartment(dept.id) },
            modifier = Modifier.weight(1f),
          )
        }
        if (pair.size == 1) {
          Spacer(modifier = Modifier.weight(1f))
        }
      }
    }

    // Step 2: Confirm Slot & Get Token (Click 2!)
    item {
      AnimatedVisibility(
        visible = selectedDepartment != null,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically(),
      ) {
        if (selectedDepartment != null) {
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .testTag("step2_confirm_card"),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhiteSurface),
            border = BorderStroke(2.dp, MedicalBluePrimary),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
          ) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              Text(
                text = HospitalStrings.step2ChooseSlot.resolve(language),
                style = MaterialTheme.typography.titleLarge,
                color = MedicalBlueDark,
              )

              // Selected department summary pill
              Surface(
                color = MedicalBlueContainer,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(14.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Icon(
                    imageVector = departmentIcon(selectedDepartment.iconKey),
                    contentDescription = null,
                    tint = MedicalBluePrimary,
                    modifier = Modifier.size(28.dp),
                  )
                  Spacer(modifier = Modifier.width(12.dp))
                  Column {
                    Text(
                      text = selectedDepartment.name.resolve(language),
                      style = MaterialTheme.typography.titleMedium,
                      color = MedicalBlueDark,
                    )
                    Text(
                      text = "${selectedDepartment.doctorName.resolve(language)} • ${HospitalStrings.roomPrefix.resolve(language)} ${selectedDepartment.roomNumber}",
                      style = MaterialTheme.typography.bodyMedium,
                      color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                  }
                }
              }

              // Simple Time Slot Selector
              Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                TimeSlot.entries.forEach { slot ->
                  val active = slot == selectedTimeSlot
                  Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (active) MedicalBluePrimary else PureWhiteSurface,
                    border = BorderStroke(
                      width = if (active) 2.dp else 1.2.dp,
                      color = if (active) MedicalBluePrimary else MaterialTheme.colorScheme.outline,
                    ),
                    modifier = Modifier
                      .fillMaxWidth()
                      .heightIn(min = 54.dp)
                      .clip(RoundedCornerShape(14.dp))
                      .clickable(role = Role.RadioButton) { onSelectTimeSlot(slot) }
                      .testTag("slot_${slot.key}"),
                  ) {
                    Row(
                      modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                      Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                          imageVector = Icons.Filled.Schedule,
                          contentDescription = null,
                          tint = if (active) PureWhiteSurface else MedicalBluePrimary,
                          modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                          text = slot.label.resolve(language),
                          style = MaterialTheme.typography.titleSmall,
                          color = if (active) PureWhiteSurface else MaterialTheme.colorScheme.onSurface,
                        )
                      }
                      Text(
                        text = slot.timeRange.resolve(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (active) PureWhiteSurface.copy(alpha = 0.92f) else MaterialTheme.colorScheme.onSurfaceVariant,
                      )
                    }
                  }
                }
              }

              // Optional Patient Name
              OutlinedTextField(
                value = patientName,
                onValueChange = onPatientNameChange,
                label = { Text(HospitalStrings.patientNameOptional.resolve(language)) },
                placeholder = { Text(HospitalStrings.patientNamePlaceholder.resolve(language)) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("patient_name_input"),
              )

              // Big Confirm Button (Click 2!)
              Button(
                onClick = onConfirmBooking,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .heightIn(min = 58.dp)
                  .testTag("confirm_book_token_btn"),
              ) {
                Icon(
                  imageVector = Icons.Filled.ConfirmationNumber,
                  contentDescription = null,
                  modifier = Modifier.size(24.dp),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                  text = HospitalStrings.confirmGetToken.resolve(language),
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                )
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
private fun DepartmentChoiceCard(
  department: Department,
  language: AppLanguage,
  isSelected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier
      .heightIn(min = 148.dp)
      .clip(RoundedCornerShape(20.dp))
      .clickable(role = Role.Button, onClick = onClick)
      .testTag("dept_card_${department.id}"),
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isSelected) MedicalBlueContainer else PureWhiteSurface,
    ),
    border = BorderStroke(
      width = if (isSelected) 2.5.dp else 1.2.dp,
      color = if (isSelected) MedicalBluePrimary else MaterialTheme.colorScheme.outline,
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Box(
          modifier = Modifier
            .size(46.dp)
            .clip(CircleShape)
            .background(if (isSelected) MedicalBluePrimary else MedicalBlueContainer),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = departmentIcon(department.iconKey),
            contentDescription = null,
            tint = if (isSelected) PureWhiteSurface else MedicalBluePrimary,
            modifier = Modifier.size(24.dp),
          )
        }

        Surface(
          shape = RoundedCornerShape(10.dp),
          color = if (isSelected) MedicalBluePrimary else MaterialTheme.colorScheme.surfaceVariant,
        ) {
          Text(
            text = "#${department.baseCurrentToken.toString().padStart(2, '0')}",
            style = MaterialTheme.typography.labelMedium,
            color = if (isSelected) PureWhiteSurface else MedicalBlueDark,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = department.name.resolve(language),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
      Spacer(modifier = Modifier.height(3.dp))
      Text(
        text = department.subtitle.resolve(language),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}
