package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.PregnantWoman
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.HospitalCatalog
import com.example.data.HospitalStrings
import com.example.data.local.BookedTokenEntity
import com.example.model.AppLanguage
import com.example.model.DepartmentIconKey
import com.example.model.TimeSlot
import com.example.ui.theme.CareGreen
import com.example.ui.theme.CareGreenBorder
import com.example.ui.theme.CareGreenSurface
import com.example.ui.theme.MedicalBlueContainer
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.PureWhiteSurface

fun dialPhoneNumber(context: Context, phoneNumber: String) {
  try {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
    context.startActivity(intent)
  } catch (_: Exception) {
    Toast.makeText(context, "Dial: $phoneNumber", Toast.LENGTH_SHORT).show()
  }
}

fun departmentIcon(key: DepartmentIconKey): ImageVector = when (key) {
  DepartmentIconKey.GENERAL -> Icons.Filled.MedicalServices
  DepartmentIconKey.ORTHO -> Icons.Filled.AccessibilityNew
  DepartmentIconKey.DENTAL -> Icons.Filled.HealthAndSafety
  DepartmentIconKey.EYE -> Icons.Filled.Visibility
  DepartmentIconKey.PEDIATRIC -> Icons.Filled.ChildCare
  DepartmentIconKey.GYNECOLOGY -> Icons.Filled.PregnantWoman
}

@Composable
fun SevaCareTopBar(
  language: AppLanguage,
  onLanguageChange: (AppLanguage) -> Unit,
  showBackButton: Boolean = false,
  titleOverride: String? = null,
  onBackClick: () -> Unit = {},
) {
  Surface(
    color = PureWhiteSurface,
    shadowElevation = 2.dp,
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .padding(horizontal = 16.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.weight(1f),
      ) {
        if (showBackButton) {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier
              .size(48.dp)
              .testTag("top_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = stringResource(R.string.cd_back_button),
              tint = MedicalBluePrimary,
            )
          }
          Spacer(modifier = Modifier.width(4.dp))
        } else {
          Box(
            modifier = Modifier
              .size(42.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(
                Brush.linearGradient(listOf(MedicalBluePrimary, MedicalBlueDark))
              ),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.LocalHospital,
              contentDescription = null,
              tint = PureWhiteSurface,
              modifier = Modifier.size(24.dp),
            )
          }
          Spacer(modifier = Modifier.width(10.dp))
        }

        Column {
          Text(
            text = titleOverride ?: HospitalStrings.appName.resolve(language),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          if (titleOverride == null) {
            Text(
              text = HospitalStrings.hospitalSubtitle.resolve(language),
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
            )
          }
        }
      }

      Spacer(modifier = Modifier.width(8.dp))

      LanguageTogglePill(
        language = language,
        onLanguageChange = onLanguageChange,
      )
    }
  }
}

@Composable
fun LanguageTogglePill(
  language: AppLanguage,
  onLanguageChange: (AppLanguage) -> Unit,
) {
  Surface(
    shape = RoundedCornerShape(24.dp),
    color = MedicalBlueContainer,
    border = BorderStroke(1.5.dp, MedicalBluePrimary.copy(alpha = 0.35f)),
    modifier = Modifier
      .heightIn(min = 48.dp)
      .testTag("language_toggle_pill"),
  ) {
    Row(
      modifier = Modifier.padding(4.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      LanguageOptionChip(
        label = "ENG",
        selected = language == AppLanguage.ENGLISH,
        onClick = { onLanguageChange(AppLanguage.ENGLISH) },
        testTag = "lang_english_btn",
      )
      Spacer(modifier = Modifier.width(4.dp))
      LanguageOptionChip(
        label = "ગુજરાતી",
        selected = language == AppLanguage.GUJARATI,
        onClick = { onLanguageChange(AppLanguage.GUJARATI) },
        testTag = "lang_gujarati_btn",
      )
    }
  }
}

@Composable
private fun LanguageOptionChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  testTag: String,
) {
  Box(
    modifier = Modifier
      .heightIn(min = 40.dp)
      .clip(RoundedCornerShape(20.dp))
      .background(if (selected) MedicalBluePrimary else Color.Transparent)
      .clickable(role = Role.RadioButton, onClick = onClick)
      .padding(horizontal = 14.dp, vertical = 8.dp)
      .testTag(testTag),
    contentAlignment = Alignment.Center,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelMedium.copy(
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
      ),
      color = if (selected) PureWhiteSurface else MedicalBlueDark,
    )
  }
}

@Composable
fun LiveTokenCard(
  token: BookedTokenEntity,
  language: AppLanguage,
  onRefreshClick: () -> Unit,
  onCancelClick: (() -> Unit)? = null,
  onOpenTrackerClick: (() -> Unit)? = null,
  modifier: Modifier = Modifier,
) {
  val dept = HospitalCatalog.findDepartment(token.departmentId)
  val slot = TimeSlot.fromKey(token.timeSlotKey)
  val ahead = (token.tokenNumber - token.currentServingToken).coerceAtLeast(0)
  val isYourTurn = ahead == 0
  val estMinutes = ahead * dept.avgMinutesPerPatient
  val progress = if (token.tokenNumber > 0) {
    (token.currentServingToken.toFloat() / token.tokenNumber.toFloat()).coerceIn(0f, 1f)
  } else {
    1f
  }

  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(22.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isYourTurn) CareGreenSurface else PureWhiteSurface,
    ),
    border = BorderStroke(
      width = 2.dp,
      color = if (isYourTurn) CareGreen else MedicalBluePrimary,
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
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
              .size(44.dp)
              .clip(CircleShape)
              .background(if (isYourTurn) CareGreen else MedicalBlueContainer),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = departmentIcon(dept.iconKey),
              contentDescription = null,
              tint = if (isYourTurn) PureWhiteSurface else MedicalBluePrimary,
              modifier = Modifier.size(24.dp),
            )
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column {
            Text(
              text = dept.name.resolve(language),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "${HospitalStrings.roomPrefix.resolve(language)} ${dept.roomNumber} • ${slot.label.resolve(language)}",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Surface(
          shape = RoundedCornerShape(12.dp),
          color = if (isYourTurn) CareGreen else MedicalBlueContainer,
        ) {
          Text(
            text = if (isYourTurn) "LIVE" else "OPD",
            style = MaterialTheme.typography.labelMedium,
            color = if (isYourTurn) PureWhiteSurface else MedicalBlueDark,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
          )
        }
      }

      if (token.patientName.isNotBlank()) {
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = token.patientName,
          style = MaterialTheme.typography.labelLarge,
          color = MedicalBlueDark,
        )
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Prominent side-by-side Token Display ("Your Token: #12 | Current Token: #08")
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(16.dp))
          .background(if (isYourTurn) PureWhiteSurface else MedicalBlueContainer.copy(alpha = 0.55f))
          .padding(vertical = 14.dp, horizontal = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(
            text = HospitalStrings.yourTokenLabel.resolve(language),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = "#${token.tokenNumber.toString().padStart(2, '0')}",
            style = MaterialTheme.typography.displaySmall,
            color = if (isYourTurn) CareGreen else MedicalBluePrimary,
          )
        }

        Box(
          modifier = Modifier
            .width(1.5.dp)
            .height(52.dp)
            .background(MaterialTheme.colorScheme.outline),
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(
            text = HospitalStrings.currentTokenLabel.resolve(language),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = "#${token.currentServingToken.toString().padStart(2, '0')}",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      LinearProgressIndicator(
        progress = { progress },
        modifier = Modifier
          .fillMaxWidth()
          .height(10.dp)
          .clip(RoundedCornerShape(8.dp)),
        color = if (isYourTurn) CareGreen else MedicalBluePrimary,
        trackColor = MedicalBlueContainer,
      )

      Spacer(modifier = Modifier.height(10.dp))

      if (isYourTurn) {
        Surface(
          color = CareGreen,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Text(
            text = "${HospitalStrings.yourTurnNow.resolve(language)} ${HospitalStrings.roomPrefix.resolve(language)} ${dept.roomNumber}",
            style = MaterialTheme.typography.titleSmall,
            color = PureWhiteSurface,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
          )
        }
      } else {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "$ahead ${HospitalStrings.patientsAhead.resolve(language)}",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = CareGreenSurface,
            border = BorderStroke(1.dp, CareGreenBorder),
          ) {
            Text(
              text = "${HospitalStrings.estWaitPrefix.resolve(language)} ~$estMinutes ${HospitalStrings.minsSuffix.resolve(language)}",
              style = MaterialTheme.typography.labelMedium,
              color = CareGreen,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (!isYourTurn) {
          TextButton(
            onClick = onRefreshClick,
            modifier = Modifier
              .heightIn(min = 48.dp)
              .testTag("refresh_token_${token.id}"),
          ) {
            Icon(
              imageVector = Icons.Filled.Refresh,
              contentDescription = null,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = HospitalStrings.refreshQueue.resolve(language),
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }

        if (onOpenTrackerClick != null) {
          TextButton(
            onClick = onOpenTrackerClick,
            modifier = Modifier
              .heightIn(min = 48.dp)
              .testTag("open_token_tracker_btn"),
          ) {
            Text(
              text = HospitalStrings.trackQueueCta.resolve(language),
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }

        if (onCancelClick != null) {
          TextButton(
            onClick = onCancelClick,
            modifier = Modifier
              .heightIn(min = 48.dp)
              .testTag("cancel_token_${token.id}"),
          ) {
            Text(
              text = HospitalStrings.cancelToken.resolve(language),
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.error,
            )
          }
        }
      }
    }
  }
}
