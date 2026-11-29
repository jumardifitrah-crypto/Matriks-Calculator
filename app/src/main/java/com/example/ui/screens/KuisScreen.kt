package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Exposure
import androidx.compose.material.icons.rounded.HighlightOff
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.MatrixData
import com.example.model.QuestionType
import com.example.model.QuizPhase
import com.example.model.QuizQuestion
import com.example.model.QuizSummary
import com.example.ui.MatriksUiState
import com.example.ui.components.MatrixDisplayView
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.CoralError
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnCoralContainer
import com.example.ui.theme.OnEmeraldContainer
import com.example.ui.theme.OnIndigoContainer

@Composable
fun KuisScreen(
  uiState: MatriksUiState,
  questions: List<QuizQuestion>,
  onStartQuiz: () -> Unit,
  onReturnToIntro: () -> Unit,
  onGoToQuestion: (Int) -> Unit,
  onSelectMcOption: (Int, Int) -> Unit,
  onShortAnswerChange: (Int, String) -> Unit,
  onToggleShortAnswerSign: (Int) -> Unit,
  onSubmitQuiz: () -> Unit,
  onNavigateToBeranda: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(enabled = uiState.quizPhase != QuizPhase.INTRO) {
    onReturnToIntro()
  }

  AnimatedContent(
    targetState = uiState.quizPhase,
    label = "quizPhaseTransition",
    modifier = modifier.fillMaxSize(),
  ) { phase ->
    when (phase) {
      QuizPhase.INTRO -> {
        QuizIntroView(
          totalQuestions = questions.size,
          bestScore = uiState.bestScore,
          attempts = uiState.quizAttempts,
          onStartQuiz = onStartQuiz,
        )
      }
      QuizPhase.ACTIVE -> {
        val currentQ = questions.getOrNull(uiState.currentQuestionIndex) ?: questions.first()
        QuizActiveView(
          question = currentQ,
          questionIndex = uiState.currentQuestionIndex,
          totalQuestions = questions.size,
          selectedOption = uiState.selectedMcAnswers[currentQ.id],
          shortAnswer = uiState.shortAnswers[currentQ.id].orEmpty(),
          answeredCount =
            questions.count { q ->
              when (q.type) {
                QuestionType.MULTIPLE_CHOICE -> uiState.selectedMcAnswers.containsKey(q.id)
                QuestionType.SHORT_ANSWER ->
                  !uiState.shortAnswers[q.id].isNullOrBlank() &&
                    uiState.shortAnswers[q.id] != "-"
              }
            },
          onSelectOption = { optIdx -> onSelectMcOption(currentQ.id, optIdx) },
          onShortAnswerChange = { text -> onShortAnswerChange(currentQ.id, text) },
          onToggleShortSign = { onToggleShortAnswerSign(currentQ.id) },
          onPrev = { onGoToQuestion(uiState.currentQuestionIndex - 1) },
          onNext = { onGoToQuestion(uiState.currentQuestionIndex + 1) },
          onSubmit = onSubmitQuiz,
        )
      }
      QuizPhase.RESULT -> {
        val summary = uiState.quizSummary
        if (summary != null) {
          QuizResultView(
            summary = summary,
            questions = questions,
            selectedMcAnswers = uiState.selectedMcAnswers,
            shortAnswers = uiState.shortAnswers,
            onRetry = onStartQuiz,
            onReviewMaterials = onNavigateToBeranda,
          )
        }
      }
    }
  }
}

@Composable
private fun QuizIntroView(
  totalQuestions: Int,
  bestScore: Int?,
  attempts: Int,
  onStartQuiz: () -> Unit,
) {
  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 680.dp).fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      item {
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = IndigoPrimary),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Surface(
                color = AmberAccent,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.size(44.dp),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Rounded.Quiz,
                    contentDescription = null,
                    tint = Color(0xFF1E1B18),
                    modifier = Modifier.size(24.dp),
                  )
                }
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(
                  text = "Kuis Evaluasi Matriks",
                  style = MaterialTheme.typography.headlineSmall,
                  color = Color.White,
                  fontWeight = FontWeight.Bold,
                )
                Text(
                  text = "Latihan Mandiri • 100% Offline",
                  style = MaterialTheme.typography.labelMedium,
                  color = Color.White.copy(alpha = 0.85f),
                )
              }
            }

            Text(
              text =
                "Uji pemahamanmu tentang ordo, elemen matriks, penjumlahan, pengurangan, perkalian, dan soal cerita numerasi kontekstual.",
              style = MaterialTheme.typography.bodyMedium,
              color = Color.White.copy(alpha = 0.9f),
            )
          }
        }
      }

      item {
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = "Informasi Evaluasi",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              InfoMetricTile(
                title = "Jumlah Soal",
                value = "$totalQuestions Soal",
                modifier = Modifier.weight(1f),
              )
              InfoMetricTile(
                title = "Batas KKM",
                value = "Skor ≥ 75",
                modifier = Modifier.weight(1f),
              )
              InfoMetricTile(
                title = "Skor Terbaik",
                value = if (bestScore != null) "$bestScore" else "-",
                modifier = Modifier.weight(1f),
              )
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Text(
                text = "Cakupan Materi:",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
              )
              Text(
                text =
                  "• Identifikasi ordo dan elemen matriks (aᵢⱼ)\n" +
                    "• Operasi penjumlahan dan pengurangan\n" +
                    "• Operasi dan syarat perkalian matriks\n" +
                    "• Soal cerita numerasi kehidupan sehari-hari",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }

            if (attempts > 0) {
              Surface(
                color = IndigoContainer,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Text(
                  text = "Riwayat sesi ini: $attempts kali percobaan • Skor tertinggi $bestScore",
                  style = MaterialTheme.typography.labelMedium,
                  color = OnIndigoContainer,
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                )
              }
            }

            Button(
              onClick = onStartQuiz,
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = AmberAccent,
                  contentColor = Color(0xFF1E1B18),
                ),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier.fillMaxWidth().height(54.dp).testTag("quiz_start_button"),
            ) {
              Icon(Icons.Rounded.PlayArrow, contentDescription = null)
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = if (attempts > 0) "Kerjakan Kuis Lagi" else "Mulai Kuis Sekarang",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun InfoMetricTile(
  title: String,
  value: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
    shape = RoundedCornerShape(12.dp),
    modifier = modifier,
  ) {
    Column(
      modifier = Modifier.padding(12.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Text(
        text = title,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = value,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        textAlign = TextAlign.Center,
      )
    }
  }
}

@Composable
private fun QuizActiveView(
  question: QuizQuestion,
  questionIndex: Int,
  totalQuestions: Int,
  selectedOption: Int?,
  shortAnswer: String,
  answeredCount: Int,
  onSelectOption: (Int) -> Unit,
  onShortAnswerChange: (String) -> Unit,
  onToggleShortSign: () -> Unit,
  onPrev: () -> Unit,
  onNext: () -> Unit,
  onSubmit: () -> Unit,
) {
  val isLast = questionIndex == totalQuestions - 1

  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 680.dp).fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      // Progress Header
      item {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Soal ${questionIndex + 1} dari $totalQuestions",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )
            Surface(
              color = IndigoContainer,
              shape = RoundedCornerShape(8.dp),
            ) {
              Text(
                text = "Terjawab: $answeredCount/$totalQuestions",
                style = MaterialTheme.typography.labelMedium,
                color = OnIndigoContainer,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
          }

          LinearProgressIndicator(
            progress = { (questionIndex + 1).toFloat() / totalQuestions.toFloat() },
            color = AmberAccent,
            trackColor = IndigoContainer,
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
          )
        }
      }

      // Question Card
      item {
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Surface(
              color = AmberContainer,
              shape = RoundedCornerShape(8.dp),
            ) {
              Text(
                text = question.category.title,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = OnAmberContainer,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }

            Text(
              text = question.prompt,
              style = MaterialTheme.typography.bodyLarge,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onSurface,
            )

            // Visual Matrix Stimulus
            if (question.matrixA != null) {
              Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column(
                  modifier = Modifier.padding(12.dp),
                  horizontalAlignment = Alignment.CenterHorizontally,
                  verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  if (question.operationSymbol == "→") {
                    Text(
                      text = "Persamaan: A + B = C",
                      style = MaterialTheme.typography.labelMedium,
                      fontFamily = JetBrainsMonoFontFamily,
                      fontWeight = FontWeight.Bold,
                      color = MaterialTheme.colorScheme.primary,
                    )
                  }

                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    MatrixDisplayView(
                      matrix = question.matrixA,
                      label = question.matrixALabel,
                      compact = true,
                    )
                    if (question.matrixB != null) {
                      if (question.operationSymbol != null && question.operationSymbol != "→") {
                        Text(
                          text = question.operationSymbol,
                          style = MaterialTheme.typography.titleLarge,
                          fontWeight = FontWeight.Bold,
                          color = AmberAccent,
                        )
                      }
                      MatrixDisplayView(
                        matrix = question.matrixB,
                        label = question.matrixBLabel,
                        compact = true,
                      )
                    }
                  }
                }
              }
            }
          }
        }
      }

      // Answer Area
      item {
        when (question.type) {
          QuestionType.MULTIPLE_CHOICE -> {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              val letters = listOf("A", "B", "C", "D")
              question.options.forEachIndexed { idx, optionText ->
                val isSelected = selectedOption == idx
                val parsedMatrix = parseOptionMatrixOrNull(optionText)
                val bgColor =
                  if (isSelected) AmberContainer.copy(alpha = 0.7f)
                  else MaterialTheme.colorScheme.surface
                val border =
                  if (isSelected) BorderStroke(2.dp, AmberAccent)
                  else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)

                Surface(
                  color = bgColor,
                  shape = RoundedCornerShape(14.dp),
                  border = border,
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .clip(RoundedCornerShape(14.dp))
                      .clickable { onSelectOption(idx) }
                      .testTag("quiz_option_${question.id}_$idx"),
                ) {
                  Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Surface(
                      color =
                        if (isSelected) AmberAccent else MaterialTheme.colorScheme.surfaceVariant,
                      shape = CircleShape,
                      modifier = Modifier.size(34.dp),
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Text(
                          text = letters.getOrElse(idx) { "${idx + 1}" },
                          fontWeight = FontWeight.Bold,
                          color =
                            if (isSelected) Color(0xFF1E1B18)
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                      }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    if (parsedMatrix != null) {
                      MatrixDisplayView(matrix = parsedMatrix, compact = true)
                    } else {
                      Text(
                        text = optionText,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface,
                      )
                    }
                  }
                }
              }
            }
          }

          QuestionType.SHORT_ANSWER -> {
            Card(
              shape = MaterialTheme.shapes.large,
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Text(
                  text = "Jawaban Isian Singkat (Bilangan Bulat)",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.primary,
                )
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  OutlinedTextField(
                    value = shortAnswer,
                    onValueChange = onShortAnswerChange,
                    singleLine = true,
                    placeholder = { Text("Contoh: -9 atau 4") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    textStyle =
                      MaterialTheme.typography.titleMedium.copy(
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                      ),
                    modifier =
                      Modifier.weight(1f).testTag("quiz_short_input_${question.id}"),
                  )
                  OutlinedButton(
                    onClick = onToggleShortSign,
                    shape = RoundedCornerShape(12.dp),
                    modifier =
                      Modifier.height(56.dp).testTag("quiz_short_toggle_sign_${question.id}"),
                  ) {
                    Icon(Icons.Rounded.Exposure, contentDescription = "Ubah Tanda Negatif")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("±", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                  }
                }
              }
            }
          }
        }
      }

      // Navigation Buttons
      item {
        Row(
          modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedButton(
            onClick = onPrev,
            enabled = questionIndex > 0,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.weight(1f).height(50.dp).testTag("quiz_prev_button"),
          ) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Sebelumnya")
          }

          if (!isLast) {
            Button(
              onClick = onNext,
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = MaterialTheme.colorScheme.primary,
                ),
              shape = RoundedCornerShape(12.dp),
              modifier = Modifier.weight(1f).height(50.dp).testTag("quiz_next_button"),
            ) {
              Text("Berikutnya", fontWeight = FontWeight.Bold)
              Spacer(modifier = Modifier.width(6.dp))
              Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
          } else {
            Button(
              onClick = onSubmit,
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = AmberAccent,
                  contentColor = Color(0xFF1E1B18),
                ),
              shape = RoundedCornerShape(12.dp),
              modifier = Modifier.weight(1f).height(50.dp).testTag("quiz_submit_button"),
            ) {
              Icon(Icons.Rounded.CheckCircle, contentDescription = null)
              Spacer(modifier = Modifier.width(6.dp))
              Text("Selesai & Nilai", fontWeight = FontWeight.Bold)
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(14.dp)) }
    }
  }
}

@Composable
private fun QuizResultView(
  summary: QuizSummary,
  questions: List<QuizQuestion>,
  selectedMcAnswers: Map<Int, Int>,
  shortAnswers: Map<Int, String>,
  onRetry: () -> Unit,
  onReviewMaterials: () -> Unit,
) {
  Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 680.dp).fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      // Score & Competency Status Card
      item {
        val containerColor =
          if (summary.isCompetent) EmeraldContainer.copy(alpha = 0.65f)
          else AmberContainer.copy(alpha = 0.65f)
        val accentColor = if (summary.isCompetent) EmeraldSuccess else AmberAccent
        val textColor = if (summary.isCompetent) OnEmeraldContainer else OnAmberContainer

        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = containerColor),
          border = BorderStroke(1.5.dp, accentColor),
          modifier = Modifier.fillMaxWidth().testTag("quiz_result_summary_card"),
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            if (summary.isCompetent) {
              Image(
                painter = painterResource(id = R.drawable.img_kompeten_badge),
                contentDescription = "Lencana Kompeten",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(96.dp).clip(CircleShape),
              )
              Surface(
                color = EmeraldSuccess,
                shape = RoundedCornerShape(20.dp),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Icon(
                    imageVector = Icons.Rounded.Verified,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = "LENCANA: KOMPETEN",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                  )
                }
              }
            } else {
              Surface(
                color = AmberAccent,
                shape = CircleShape,
                modifier = Modifier.size(72.dp),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Rounded.School,
                    contentDescription = null,
                    tint = Color(0xFF1E1B18),
                    modifier = Modifier.size(38.dp),
                  )
                }
              }
            }

            Text(
              text = "${summary.score}",
              style = MaterialTheme.typography.displaySmall,
              fontFamily = JetBrainsMonoFontFamily,
              fontWeight = FontWeight.Bold,
              color = textColor,
            )
            Text(
              text = "Benar ${summary.correctCount} dari ${summary.totalQuestions} soal (KKM: 75)",
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.SemiBold,
              color = textColor,
            )

            Text(
              text =
                if (summary.isCompetent)
                  "Selamat! Kamu telah menguasai konsep dan operasi matriks dengan sangat baik. Pertahankan prestasimu!"
                else
                  "Tetap semangat! Nilaimu belum mencapai KKM 75. Pelajari kembali materi yang masih perlu diperkuat di bawah ini, lalu coba lagi.",
              style = MaterialTheme.typography.bodyMedium,
              color = textColor,
              textAlign = TextAlign.Center,
            )

            if (!summary.isCompetent && summary.weakTopics.isNotEmpty()) {
              Surface(
                color = Color.White.copy(alpha = 0.85f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column(
                  modifier = Modifier.padding(12.dp),
                  verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Text(
                    text = "Materi yang Perlu Dipelajari Ulang:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = OnAmberContainer,
                  )
                  summary.weakTopics.forEach { topic ->
                    Text(
                      text = "• ${topic.title}",
                      style = MaterialTheme.typography.bodySmall,
                      color = OnAmberContainer,
                    )
                  }
                }
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              if (!summary.isCompetent) {
                OutlinedButton(
                  onClick = onReviewMaterials,
                  shape = RoundedCornerShape(12.dp),
                  modifier = Modifier.weight(1f).height(48.dp).testTag("quiz_review_material_button"),
                ) {
                  Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text("Materi", fontWeight = FontWeight.Bold)
                }
              }
              Button(
                onClick = onRetry,
                colors =
                  ButtonDefaults.buttonColors(
                    containerColor = AmberAccent,
                    contentColor = Color(0xFF1E1B18),
                  ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.weight(1f).height(48.dp).testTag("quiz_retry_button"),
              ) {
                Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Ulangi Kuis", fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      }

      // Detailed Answer Explanations Header
      item {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Rounded.EmojiEvents,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Pembahasan & Kunci Jawaban",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
      }

      itemsIndexed(questions) { index, question ->
        val isCorrect = summary.questionCorrectMap[question.id] == true
        val userAnswerText =
          when (question.type) {
            QuestionType.MULTIPLE_CHOICE -> {
              val sel = selectedMcAnswers[question.id]
              if (sel != null) question.options.getOrElse(sel) { "-" } else "Tidak dijawab"
            }
            QuestionType.SHORT_ANSWER -> {
              shortAnswers[question.id]?.takeIf { it.isNotBlank() } ?: "Tidak dijawab"
            }
          }
        val correctText =
          when (question.type) {
            QuestionType.MULTIPLE_CHOICE ->
              question.options.getOrElse(question.correctOptionIndex ?: 0) { "-" }
            QuestionType.SHORT_ANSWER -> question.correctShortAnswer ?: "-"
          }

        Card(
          shape = MaterialTheme.shapes.medium,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border =
            BorderStroke(
              1.dp,
              if (isCorrect) EmeraldSuccess.copy(alpha = 0.45f)
              else CoralError.copy(alpha = 0.45f),
            ),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "Soal ${index + 1} • ${question.category.title}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f),
              )
              Icon(
                imageVector =
                  if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.HighlightOff,
                contentDescription = if (isCorrect) "Benar" else "Salah",
                tint = if (isCorrect) EmeraldSuccess else CoralError,
                modifier = Modifier.size(22.dp),
              )
            }

            Text(
              text = question.prompt,
              style = MaterialTheme.typography.bodyMedium,
              fontWeight = FontWeight.Medium,
            )

            Surface(
              color =
                if (isCorrect) EmeraldContainer.copy(alpha = 0.45f)
                else CoralContainer.copy(alpha = 0.45f),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
              ) {
                Text(
                  text = "Jawabanmu: $userAnswerText",
                  style = MaterialTheme.typography.bodySmall,
                  fontWeight = FontWeight.SemiBold,
                  color = if (isCorrect) OnEmeraldContainer else OnCoralContainer,
                )
                if (!isCorrect) {
                  Text(
                    text = "Kunci Jawaban: $correctText",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = OnEmeraldContainer,
                  )
                }
              }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Text(
              text = "Pembahasan:",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = question.explanation,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }

      item { Spacer(modifier = Modifier.height(14.dp)) }
    }
  }
}

/**
 * Parses compact matrix option strings such as "[1   3 ; 6   0]" or "[21 ; 22]" into MatrixData
 * so quiz options display with real mathematical [ ... ] brackets.
 */
private fun parseOptionMatrixOrNull(raw: String): MatrixData? {
  val trimmed = raw.trim()
  if (!trimmed.startsWith("[") || !trimmed.endsWith("]")) return null
  val inner = trimmed.removePrefix("[").removeSuffix("]").trim()
  val rowStrings = inner.split(";").map { it.trim() }.filter { it.isNotEmpty() }
  if (rowStrings.isEmpty()) return null
  val rows =
    rowStrings.map { rowStr ->
      val nums = rowStr.split(Regex("\\s+")).mapNotNull { it.toIntOrNull() }
      if (nums.isEmpty()) return null
      nums
    }
  val colCount = rows.first().size
  if (rows.any { it.size != colCount }) return null
  return MatrixData(rows = rows.size, cols = colCount, values = rows)
}
