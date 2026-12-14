package com.example.ui.screens

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.HospitalCatalog
import com.example.data.HospitalStrings
import com.example.data.local.FeedbackEntity
import com.example.model.AppLanguage
import com.example.ui.theme.CareGreen
import com.example.ui.theme.CareGreenBorder
import com.example.ui.theme.CareGreenSurface
import com.example.ui.theme.MedicalBlueContainer
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.PureWhiteSurface
import com.example.ui.theme.StarGold

@Composable
fun FeedbackScreen(
  language: AppLanguage,
  rating: Int,
  selectedIssueIds: Set<String>,
  comment: String,
  lastReferenceCode: String?,
  submittedFeedback: List<FeedbackEntity>,
  onRatingChange: (Int) -> Unit,
  onToggleIssue: (String) -> Unit,
  onCommentChange: (String) -> Unit,
  onAppendVoiceText: (String) -> Unit,
  onSubmit: () -> Boolean,
  onBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val context = LocalContext.current

  val speechLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.StartActivityForResult()
  ) { result ->
    if (result.resultCode == Activity.RESULT_OK) {
      val spoken = result.data
        ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
        ?.firstOrNull()
      if (!spoken.isNullOrBlank()) {
        onAppendVoiceText(spoken)
      }
    }
  }

  fun launchVoiceInput() {
    val speechLocale = if (language == AppLanguage.GUJARATI) "gu-IN" else "en-IN"
    val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
      putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
      putExtra(RecognizerIntent.EXTRA_LANGUAGE, speechLocale)
      putExtra(RecognizerIntent.EXTRA_PROMPT, HospitalStrings.speakVoiceBtn.resolve(language))
    }
    try {
      speechLauncher.launch(intent)
    } catch (_: ActivityNotFoundException) {
      Toast.makeText(
        context,
        HospitalStrings.voiceUnavailableMsg.resolve(language),
        Toast.LENGTH_LONG,
      ).show()
    }
  }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .navigationBarsPadding(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Confirmation banner after submission
    if (lastReferenceCode != null) {
      item {
        Surface(
          color = CareGreenSurface,
          shape = RoundedCornerShape(18.dp),
          border = BorderStroke(1.5.dp, CareGreenBorder),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("feedback_saved_banner"),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.CheckCircle,
              contentDescription = null,
              tint = CareGreen,
              modifier = Modifier.size(32.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = HospitalStrings.feedbackSavedTitle.resolve(language),
                style = MaterialTheme.typography.titleMedium,
                color = CareGreen,
              )
              Text(
                text = "${HospitalStrings.referenceIdLabel.resolve(language)} $lastReferenceCode",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
        }
      }
    }

    // Main Short Form Card
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhiteSurface),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.outline),
      ) {
        Column(
          modifier = Modifier.padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          Text(
            text = HospitalStrings.feedbackSub.resolve(language),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          // 1. Star Rating
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = HospitalStrings.rateExperience.resolve(language),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceEvenly,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              for (star in 1..5) {
                val filled = star <= rating
                IconButton(
                  onClick = { onRatingChange(star) },
                  modifier = Modifier
                    .size(54.dp)
                    .testTag("rating_star_$star"),
                ) {
                  Icon(
                    imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.StarOutline,
                    contentDescription = "$star stars",
                    tint = if (filled) StarGold else MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(44.dp),
                  )
                }
              }
            }

            Surface(
              shape = RoundedCornerShape(12.dp),
              color = MedicalBlueContainer.copy(alpha = 0.6f),
              modifier = Modifier.align(Alignment.CenterHorizontally),
            ) {
              Text(
                text = HospitalStrings.ratingLabel(rating, language),
                style = MaterialTheme.typography.titleSmall,
                color = MedicalBlueDark,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
              )
            }
          }

          // 2. Simple Issue Checkboxes
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = HospitalStrings.selectIssues.resolve(language),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )

            HospitalCatalog.complaintOptions.forEach { option ->
              val checked = option.id in selectedIssueIds
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (checked) MedicalBlueContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                border = if (checked) BorderStroke(1.5.dp, MedicalBluePrimary) else null,
                modifier = Modifier
                  .fillMaxWidth()
                  .heightIn(min = 52.dp)
                  .clip(RoundedCornerShape(14.dp))
                  .clickable(role = Role.Checkbox) { onToggleIssue(option.id) }
                  .testTag("issue_check_${option.id}"),
              ) {
                Row(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Checkbox(
                    checked = checked,
                    onCheckedChange = { onToggleIssue(option.id) },
                    colors = CheckboxDefaults.colors(checkedColor = MedicalBluePrimary),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = option.label.resolve(language),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                }
              }
            }
          }

          // 3. Voice-to-Text + Optional Note
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
              text = HospitalStrings.addNoteOrVoice.resolve(language),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )

            OutlinedButton(
              onClick = { launchVoiceInput() },
              border = BorderStroke(1.5.dp, MedicalBluePrimary),
              colors = ButtonDefaults.outlinedButtonColors(
                containerColor = MedicalBlueContainer.copy(alpha = 0.45f),
                contentColor = MedicalBlueDark,
              ),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 54.dp)
                .testTag("voice_input_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.Mic,
                contentDescription = stringResource(R.string.cd_voice_input),
                tint = MedicalBluePrimary,
                modifier = Modifier.size(24.dp),
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = HospitalStrings.speakVoiceBtn.resolve(language),
                style = MaterialTheme.typography.titleSmall,
              )
            }

            OutlinedTextField(
              value = comment,
              onValueChange = onCommentChange,
              placeholder = { Text(HospitalStrings.notePlaceholder.resolve(language)) },
              minLines = 3,
              maxLines = 5,
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier
                .fillMaxWidth()
                .testTag("feedback_comment_input"),
            )
          }

          // Big Submit Button
          Button(
            onClick = {
              val success = onSubmit()
              if (!success) {
                Toast.makeText(
                  context,
                  HospitalStrings.pickRatingWarning.resolve(language),
                  Toast.LENGTH_SHORT,
                ).show()
              }
            },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 58.dp)
              .testTag("submit_feedback_btn"),
          ) {
            Icon(
              imageVector = Icons.Filled.Send,
              contentDescription = null,
              modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = HospitalStrings.submitFeedbackBtn.resolve(language),
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            )
          }
        }
      }
    }

    // Recent Submitted Reports
    if (submittedFeedback.isNotEmpty()) {
      item {
        Text(
          text = HospitalStrings.recentReportsTitle.resolve(language),
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onBackground,
        )
      }

      items(submittedFeedback, key = { it.id }) { report ->
        val issueLabels = report.issueIdsCsv
          .split(",")
          .filter { it.isNotBlank() }
          .mapNotNull { id ->
            HospitalCatalog.complaintOptions.firstOrNull { it.id == id }?.label?.resolve(language)
          }

        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = PureWhiteSurface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "${HospitalStrings.referenceIdLabel.resolve(language)} ${report.referenceCode}",
                style = MaterialTheme.typography.labelLarge,
                color = MedicalBlueDark,
              )
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Filled.Star,
                  contentDescription = null,
                  tint = StarGold,
                  modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "${report.rating} / 5",
                  style = MaterialTheme.typography.labelLarge,
                )
              }
            }
            if (issueLabels.isNotEmpty()) {
              Text(
                text = issueLabels.joinToString(" • "),
                style = MaterialTheme.typography.bodyMedium,
                color = MedicalBluePrimary,
              )
            }
            if (report.comment.isNotBlank()) {
              Text(
                text = report.comment,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
              )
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
