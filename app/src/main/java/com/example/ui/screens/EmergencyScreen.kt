package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Bloodtype
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Emergency
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.HospitalStrings
import com.example.model.AppLanguage
import com.example.model.BedCategory
import com.example.model.BedStatus
import com.example.ui.components.dialPhoneNumber
import com.example.ui.theme.CareGreen
import com.example.ui.theme.CareGreenBorder
import com.example.ui.theme.CareGreenSurface
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.CautionAmberBorder
import com.example.ui.theme.CautionAmberSurface
import com.example.ui.theme.EmergencyRed
import com.example.ui.theme.EmergencyRedDark
import com.example.ui.theme.EmergencyRedSurface
import com.example.ui.theme.MedicalBlueContainer
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.PureWhiteSurface

@Composable
fun EmergencyScreen(
  language: AppLanguage,
  bedStatuses: List<BedStatus>,
  lastUpdated: String,
  onRefreshBeds: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Giant 1-Tap Ambulance Call Card (108)
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = EmergencyRedSurface),
        border = BorderStroke(2.dp, EmergencyRed),
      ) {
        Column(
          modifier = Modifier.padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Button(
            onClick = { dialPhoneNumber(context, "108") },
            colors = ButtonDefaults.buttonColors(
              containerColor = EmergencyRed,
              contentColor = PureWhiteSurface,
            ),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 72.dp)
              .testTag("emergency_call_108_big_btn"),
          ) {
            Icon(
              imageVector = Icons.Filled.Call,
              contentDescription = stringResource(R.string.cd_emergency_call),
              modifier = Modifier.size(30.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = HospitalStrings.callAmbulanceBig.resolve(language),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
              )
              Text(
                text = HospitalStrings.callAmbulanceSub.resolve(language),
                style = MaterialTheme.typography.labelMedium,
                color = PureWhiteSurface.copy(alpha = 0.92f),
              )
            }
          }

          // Secondary Emergency Helplines
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
              onClick = { dialPhoneNumber(context, "102") },
              border = BorderStroke(1.5.dp, EmergencyRedDark),
              colors = ButtonDefaults.outlinedButtonColors(
                containerColor = PureWhiteSurface,
                contentColor = EmergencyRedDark,
              ),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .testTag("emergency_call_102_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.Emergency,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = HospitalStrings.callHospitalDesk.resolve(language),
                style = MaterialTheme.typography.labelLarge,
              )
            }

            OutlinedButton(
              onClick = { dialPhoneNumber(context, "104") },
              border = BorderStroke(1.5.dp, MedicalBluePrimary),
              colors = ButtonDefaults.outlinedButtonColors(
                containerColor = PureWhiteSurface,
                contentColor = MedicalBlueDark,
              ),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .testTag("emergency_call_104_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.Bloodtype,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = HospitalStrings.callBloodBank.resolve(language),
                style = MaterialTheme.typography.labelLarge,
              )
            }
          }
        }
      }
    }

    // 2. Live Bed Availability Header + Refresh
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = HospitalStrings.liveBedsTitle.resolve(language),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(CareGreen),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "${HospitalStrings.lastUpdatedLabel.resolve(language)}: $lastUpdated",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        TextButton(
          onClick = onRefreshBeds,
          modifier = Modifier
            .heightIn(min = 48.dp)
            .testTag("refresh_beds_btn"),
        ) {
          Icon(
            imageVector = Icons.Filled.Refresh,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = HospitalStrings.refreshBeds.resolve(language),
            style = MaterialTheme.typography.labelLarge,
          )
        }
      }
    }

    // 3. Bed Category Cards (General, ICU, Oxygen)
    items(bedStatuses, key = { it.category.name }) { bed ->
      BedAvailabilityCard(bed = bed, language = language)
    }

    item {
      Spacer(modifier = Modifier.height(12.dp))
    }
  }
}

@Composable
private fun BedAvailabilityCard(
  bed: BedStatus,
  language: AppLanguage,
) {
  val ratio = if (bed.totalBeds > 0) bed.availableBeds.toFloat() / bed.totalBeds.toFloat() else 0f
  val isLimited = bed.availableBeds <= 5
  val statusBg = if (isLimited) CautionAmberSurface else CareGreenSurface
  val statusFg = if (isLimited) CautionAmber else CareGreen
  val borderColor = if (isLimited) CautionAmberBorder else CareGreenBorder

  val icon = when (bed.category) {
    BedCategory.GENERAL -> Icons.Filled.Hotel
    BedCategory.ICU -> Icons.Filled.MonitorHeart
    BedCategory.OXYGEN -> Icons.Filled.Air
  }

  Card(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("bed_card_${bed.category.name.lowercase()}"),
    shape = RoundedCornerShape(22.dp),
    colors = CardDefaults.cardColors(containerColor = PureWhiteSurface),
    border = BorderStroke(1.5.dp, borderColor),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
  ) {
    Column(modifier = Modifier.padding(18.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f),
        ) {
          Box(
            modifier = Modifier
              .size(50.dp)
              .clip(RoundedCornerShape(14.dp))
              .background(if (isLimited) CautionAmberSurface else MedicalBlueContainer),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = icon,
              contentDescription = null,
              tint = if (isLimited) CautionAmber else MedicalBluePrimary,
              modifier = Modifier.size(28.dp),
            )
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column {
            Text(
              text = bed.title.resolve(language),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = bed.wardLocation.resolve(language),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Surface(
          shape = RoundedCornerShape(10.dp),
          color = statusBg,
        ) {
          Text(
            text = if (isLimited) {
              HospitalStrings.statusLimited.resolve(language)
            } else {
              HospitalStrings.statusGood.resolve(language)
            },
            style = MaterialTheme.typography.labelMedium,
            color = statusFg,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(verticalAlignment = Alignment.Bottom) {
          Text(
            text = "${bed.availableBeds}",
            style = MaterialTheme.typography.displaySmall,
            color = statusFg,
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "${HospitalStrings.bedsAvailableWord.resolve(language)} (${HospitalStrings.ofTotalWord.resolve(language)} ${bed.totalBeds})",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 6.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      LinearProgressIndicator(
        progress = { ratio.coerceIn(0f, 1f) },
        modifier = Modifier
          .fillMaxWidth()
          .height(10.dp)
          .clip(RoundedCornerShape(8.dp)),
        color = statusFg,
        trackColor = statusBg,
      )

      Spacer(modifier = Modifier.height(8.dp))

      Text(
        text = bed.subtitle.resolve(language),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
