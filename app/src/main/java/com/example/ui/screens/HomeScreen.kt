package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.HospitalStrings
import com.example.data.local.BookedTokenEntity
import com.example.model.AppLanguage
import com.example.model.BedStatus
import com.example.ui.components.LiveTokenCard
import com.example.ui.components.dialPhoneNumber
import com.example.ui.theme.CareGreen
import com.example.ui.theme.CareGreenSurface
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.CautionAmberSurface
import com.example.ui.theme.ClinicalTealContainer
import com.example.ui.theme.ClinicalTealSecondary
import com.example.ui.theme.EmergencyRed
import com.example.ui.theme.EmergencyRedDark
import com.example.ui.theme.MedicalBlueContainer
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.PureWhiteSurface

@Composable
fun HomeScreen(
  language: AppLanguage,
  activeToken: BookedTokenEntity?,
  bedStatuses: List<BedStatus>,
  onOpenBookToken: () -> Unit,
  onOpenCosts: () -> Unit,
  onOpenPmjay: () -> Unit,
  onOpenEmergency: () -> Unit,
  onOpenFeedback: () -> Unit,
  onRefreshToken: (BookedTokenEntity) -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  val totalAvailableBeds = bedStatuses.sumOf { it.availableBeds }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Clean Welcoming Hospital Hero Card
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhiteSurface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
      ) {
        Column {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(140.dp),
          ) {
            Image(
              painter = painterResource(id = R.drawable.img_hospital_banner_1797266084149),
              contentDescription = stringResource(R.string.cd_hospital_banner),
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize(),
            )
            Box(
              modifier = Modifier
                .fillMaxSize()
                .background(
                  Brush.verticalGradient(
                    colors = listOf(
                      Color.Transparent,
                      MedicalBlueDark.copy(alpha = 0.78f),
                    ),
                    startY = 80f,
                  )
                ),
            )
            Column(
              modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp),
            ) {
              Text(
                text = HospitalStrings.welcomeHeading.resolve(language),
                style = MaterialTheme.typography.headlineSmall,
                color = PureWhiteSurface,
              )
              Text(
                text = HospitalStrings.welcomeSub.resolve(language),
                style = MaterialTheme.typography.bodyMedium,
                color = PureWhiteSurface.copy(alpha = 0.92f),
              )
            }
          }
        }
      }
    }

    // 2. Prominent Red Emergency Button & Live Beds Banner
    item {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(22.dp))
          .clickable(role = Role.Button, onClick = onOpenEmergency)
          .testTag("home_emergency_banner"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = EmergencyRed),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.weight(1f),
            ) {
              Box(
                modifier = Modifier
                  .size(48.dp)
                  .clip(CircleShape)
                  .background(PureWhiteSurface.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.LocalHospital,
                  contentDescription = null,
                  tint = PureWhiteSurface,
                  modifier = Modifier.size(28.dp),
                )
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(
                  text = HospitalStrings.emergencyBannerTitle.resolve(language),
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                  color = PureWhiteSurface,
                )
                Text(
                  text = HospitalStrings.emergencyBannerSub.resolve(language),
                  style = MaterialTheme.typography.bodyMedium,
                  color = PureWhiteSurface.copy(alpha = 0.92f),
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Button(
              onClick = { dialPhoneNumber(context, "108") },
              colors = ButtonDefaults.buttonColors(
                containerColor = PureWhiteSurface,
                contentColor = EmergencyRedDark,
              ),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 52.dp)
                .testTag("home_call_108_button"),
            ) {
              Icon(
                imageVector = Icons.Filled.Call,
                contentDescription = stringResource(R.string.cd_emergency_call),
                modifier = Modifier.size(20.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = HospitalStrings.call108Short.resolve(language),
                style = MaterialTheme.typography.labelLarge,
              )
            }

            OutlinedButton(
              onClick = onOpenEmergency,
              border = BorderStroke(1.5.dp, PureWhiteSurface),
              colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhiteSurface),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 52.dp)
                .testTag("home_view_beds_button"),
            ) {
              Text(
                text = "${HospitalStrings.openEmergency.resolve(language)} ($totalAvailableBeds)",
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    }

    // 3. Active Live OPD Token OR 1-Tap Book CTA
    item {
      if (activeToken != null) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = HospitalStrings.yourLiveToken.resolve(language),
            style = MaterialTheme.typography.labelLarge,
            color = MedicalBlueDark,
          )
          LiveTokenCard(
            token = activeToken,
            language = language,
            onRefreshClick = { onRefreshToken(activeToken) },
            onOpenTrackerClick = onOpenBookToken,
          )
        }
      } else {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(22.dp),
          colors = CardDefaults.cardColors(containerColor = MedicalBlueContainer),
          border = BorderStroke(1.5.dp, MedicalBluePrimary.copy(alpha = 0.35f)),
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = HospitalStrings.noTokenYetTitle.resolve(language),
                style = MaterialTheme.typography.titleLarge,
                color = MedicalBlueDark,
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = HospitalStrings.noTokenYetSub.resolve(language),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
              )
              Spacer(modifier = Modifier.height(14.dp))
              Button(
                onClick = onOpenBookToken,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                  .heightIn(min = 52.dp)
                  .testTag("home_book_token_cta"),
              ) {
                Icon(
                  imageVector = Icons.Filled.ConfirmationNumber,
                  contentDescription = null,
                  modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = HospitalStrings.bookNowCta.resolve(language),
                  style = MaterialTheme.typography.labelLarge,
                )
              }
            }
          }
        }
      }
    }

    // 4. Quick Services 2x2 Big Action Tiles
    item {
      Text(
        text = HospitalStrings.quickServicesTitle.resolve(language),
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    item {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          QuickActionTile(
            title = HospitalStrings.tileBookToken.resolve(language),
            subtitle = HospitalStrings.tileBookTokenSub.resolve(language),
            icon = Icons.Filled.ConfirmationNumber,
            iconTint = MedicalBluePrimary,
            iconBg = MedicalBlueContainer,
            onClick = onOpenBookToken,
            testTag = "tile_book_token",
            modifier = Modifier.weight(1f),
          )
          QuickActionTile(
            title = HospitalStrings.tileCostList.resolve(language),
            subtitle = HospitalStrings.tileCostListSub.resolve(language),
            icon = Icons.Filled.ReceiptLong,
            iconTint = ClinicalTealSecondary,
            iconBg = ClinicalTealContainer,
            onClick = onOpenCosts,
            testTag = "tile_cost_estimator",
            modifier = Modifier.weight(1f),
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          QuickActionTile(
            title = HospitalStrings.tilePmjay.resolve(language),
            subtitle = HospitalStrings.tilePmjaySub.resolve(language),
            icon = Icons.Filled.VerifiedUser,
            iconTint = CareGreen,
            iconBg = CareGreenSurface,
            onClick = onOpenPmjay,
            testTag = "tile_pmjay_checker",
            modifier = Modifier.weight(1f),
          )
          QuickActionTile(
            title = HospitalStrings.tileFeedback.resolve(language),
            subtitle = HospitalStrings.tileFeedbackSub.resolve(language),
            icon = Icons.Filled.Feedback,
            iconTint = CautionAmber,
            iconBg = CautionAmberSurface,
            onClick = onOpenFeedback,
            testTag = "tile_feedback_box",
            modifier = Modifier.weight(1f),
          )
        }
      }
    }

    item {
      Spacer(modifier = Modifier.height(8.dp))
    }
  }
}

@Composable
private fun QuickActionTile(
  title: String,
  subtitle: String,
  icon: ImageVector,
  iconTint: Color,
  iconBg: Color,
  onClick: () -> Unit,
  testTag: String,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier
      .heightIn(min = 148.dp)
      .clip(RoundedCornerShape(22.dp))
      .clickable(role = Role.Button, onClick = onClick)
      .testTag(testTag),
    shape = RoundedCornerShape(22.dp),
    colors = CardDefaults.cardColors(containerColor = PureWhiteSurface),
    border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.outline),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      Surface(
        shape = RoundedCornerShape(16.dp),
        color = iconBg,
        modifier = Modifier.size(52.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(28.dp),
          )
        }
      }
      Spacer(modifier = Modifier.height(14.dp))
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}
