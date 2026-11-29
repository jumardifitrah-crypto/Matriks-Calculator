package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.MatrixEngine
import com.example.model.MatrixData
import com.example.ui.MatriksUiState
import com.example.ui.components.MatrixDisplayView
import com.example.ui.components.OrderChipBadge
import com.example.ui.components.SectionHeaderBadge
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.CoralError
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.IndigoDeep
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnCoralContainer
import com.example.ui.theme.OnEmeraldContainer
import com.example.ui.theme.OnIndigoContainer

private val conceptSampleMatrix =
  MatrixData(
    rows = 3,
    cols = 3,
    values = listOf(listOf(2, -5, 7), listOf(0, 8, -4), listOf(6, 1, -3)),
  )

@Composable
fun BerandaScreen(
  uiState: MatriksUiState,
  onSelectConceptCell: (Int, Int) -> Unit,
  onSetMulDemoValid: (Boolean) -> Unit,
  onNavigateToCalculator: () -> Unit,
  onNavigateToQuiz: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 700.dp).fillMaxSize(),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // 1. Hero Banner Card
      item {
        HeroBannerCard(
          onNavigateToCalculator = onNavigateToCalculator,
          onNavigateToQuiz = onNavigateToQuiz,
        )
      }

      // 2. Module 1: Pengertian & Ordo Matriks (Interactive Tap)
      item {
        ModuleOrdoInteraktifCard(
          selectedRow = uiState.selectedConceptRow,
          selectedCol = uiState.selectedConceptCol,
          onSelectCell = onSelectConceptCell,
        )
      }

      // 3. Module 2: Syarat Penjumlahan & Pengurangan
      item { ModuleAddSubtractRuleCard() }

      // 4. Module 3: Syarat Perkalian Matriks (Interactive Toggle)
      item {
        ModuleMultiplyRuleCard(
          showValidDemo = uiState.conceptMulDemoValid,
          onToggleDemo = onSetMulDemoValid,
        )
      }

      // 5. Module 4: Penerapan Nyata dalam Kehidupan Sehari-hari
      item { ModuleRealWorldApplicationsCard() }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun HeroBannerCard(
  onNavigateToCalculator: () -> Unit,
  onNavigateToQuiz: () -> Unit,
) {
  Card(
    shape = MaterialTheme.shapes.large,
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    colors = CardDefaults.cardColors(containerColor = IndigoPrimary),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(144.dp)) {
        Image(
          painter = painterResource(id = R.drawable.img_matrix_hero),
          contentDescription = "Ilustrasi Matriks Matematika Tingkat Lanjut",
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Box(
          modifier =
            Modifier
              .fillMaxSize()
              .background(
                Brush.verticalGradient(
                  colors =
                    listOf(
                      IndigoDeep.copy(alpha = 0.25f),
                      IndigoPrimary.copy(alpha = 0.92f),
                    )
                )
              )
        )
        Column(
          modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Surface(
            color = AmberAccent,
            shape = RoundedCornerShape(6.dp),
          ) {
            Text(
              text = "SMA KELAS XI • FASE F • 100% OFFLINE",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1E1B18),
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            )
          }
          Text(
            text = "Kuasai Konsep & Operasi Matriks",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold,
          )
        }
      }

      Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Text(
          text =
            "Pelajari ordo, syarat operasi, langkah penyelesaian, hingga uji pemahaman dengan kuis interaktif tanpa koneksi internet.",
          style = MaterialTheme.typography.bodyMedium,
          color = Color.White.copy(alpha = 0.9f),
        )
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Button(
            onClick = onNavigateToCalculator,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = AmberAccent,
                contentColor = Color(0xFF1E1B18),
              ),
            shape = RoundedCornerShape(12.dp),
            modifier =
              Modifier.weight(1f).height(48.dp).testTag("hero_open_calculator_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.Calculate,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Kalkulator", fontWeight = FontWeight.Bold)
          }
          FilledTonalButton(
            onClick = onNavigateToQuiz,
            colors =
              ButtonDefaults.filledTonalButtonColors(
                containerColor = Color.White.copy(alpha = 0.16f),
                contentColor = Color.White,
              ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.weight(1f).height(48.dp).testTag("hero_open_quiz_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.Quiz,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Mulai Kuis", fontWeight = FontWeight.SemiBold)
          }
        }
      }
    }
  }
}

@Composable
private fun ModuleOrdoInteraktifCard(
  selectedRow: Int,
  selectedCol: Int,
  onSelectCell: (Int, Int) -> Unit,
) {
  val selectedVal = conceptSampleMatrix.elementAt(selectedRow, selectedCol)
  val elemSymbol = MatrixEngine.elementSubscript("a", selectedRow + 1, selectedCol + 1)

  Card(
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      SectionHeaderBadge(
        number = "1",
        title = "Pengertian & Ordo Matriks",
        subtitle = "Susunan bilangan berbentuk persegi panjang dalam baris & kolom",
      )

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        OrderChipBadge(orderText = "3 × 3")
        Text(
          text = "3 Baris (mendatar) × 3 Kolom (tegak)",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.TouchApp,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = "Ketuk salah satu angka pada matriks A:",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.SemiBold,
            )
          }

          MatrixDisplayView(
            matrix = conceptSampleMatrix,
            label = "A",
            highlightedRow = selectedRow,
            highlightedCol = selectedCol,
            selectedCell = selectedRow to selectedCol,
            onCellClick = onSelectCell,
            testTagPrefix = "concept_matrix_cell",
          )

          Surface(
            color = AmberContainer,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.GridOn,
                contentDescription = null,
                tint = OnAmberContainer,
                modifier = Modifier.size(20.dp),
              )
              Column {
                Text(
                  text = "Elemen $elemSymbol = $selectedVal",
                  style = MaterialTheme.typography.titleSmall,
                  fontFamily = JetBrainsMonoFontFamily,
                  fontWeight = FontWeight.Bold,
                  color = OnAmberContainer,
                )
                Text(
                  text = "Posisi: Baris ke-${selectedRow + 1}, Kolom ke-${selectedCol + 1}",
                  style = MaterialTheme.typography.bodySmall,
                  color = OnAmberContainer,
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ModuleAddSubtractRuleCard() {
  Card(
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      SectionHeaderBadge(
        number = "2",
        title = "Syarat Penjumlahan & Pengurangan",
        subtitle = "Ordo kedua matriks WAJIB sama persis (m × n)",
      )

      Text(
        text = "Operasi A + B atau A - B dilakukan dengan menjumlahkan atau mengurangkan elemen yang posisinya seletak (aᵢⱼ ± bᵢⱼ).",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        // Valid Box
        Surface(
          color = EmeraldContainer.copy(alpha = 0.65f),
          shape = RoundedCornerShape(14.dp),
          modifier =
            Modifier.weight(1f)
              .border(1.dp, EmeraldSuccess.copy(alpha = 0.4f), RoundedCornerShape(14.dp)),
        ) {
          Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = "Valid",
                tint = EmeraldSuccess,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "BISA DIHITUNG",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = OnEmeraldContainer,
              )
            }
            Text(
              text = "(2 × 2) ± (2 × 2)",
              fontFamily = JetBrainsMonoFontFamily,
              fontWeight = FontWeight.Bold,
              style = MaterialTheme.typography.bodyMedium,
              color = OnEmeraldContainer,
            )
            Text(
              text = "Ordo sama",
              style = MaterialTheme.typography.bodySmall,
              color = OnEmeraldContainer,
            )
          }
        }

        // Invalid Box
        Surface(
          color = CoralContainer.copy(alpha = 0.65f),
          shape = RoundedCornerShape(14.dp),
          modifier =
            Modifier.weight(1f)
              .border(1.dp, CoralError.copy(alpha = 0.4f), RoundedCornerShape(14.dp)),
        ) {
          Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Rounded.Close,
                contentDescription = "Tidak Valid",
                tint = CoralError,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "TIDAK BISA",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = OnCoralContainer,
              )
            }
            Text(
              text = "(2 × 3) ± (2 × 2)",
              fontFamily = JetBrainsMonoFontFamily,
              fontWeight = FontWeight.Bold,
              style = MaterialTheme.typography.bodyMedium,
              color = OnCoralContainer,
            )
            Text(
              text = "Kolom berbeda",
              style = MaterialTheme.typography.bodySmall,
              color = OnCoralContainer,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ModuleMultiplyRuleCard(
  showValidDemo: Boolean,
  onToggleDemo: (Boolean) -> Unit,
) {
  Card(
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      SectionHeaderBadge(
        number = "3",
        title = "Syarat Perkalian Matriks (A × B)",
        subtitle = "Jumlah Kolom Matriks A harus sama dengan Jumlah Baris Matriks B",
      )

      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
          selected = showValidDemo,
          onClick = { onToggleDemo(true) },
          label = { Text("Contoh Valid") },
          leadingIcon = {
            Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
          },
          colors =
            FilterChipDefaults.filterChipColors(
              selectedContainerColor = EmeraldContainer,
              selectedLabelColor = OnEmeraldContainer,
              selectedLeadingIconColor = EmeraldSuccess,
            ),
          modifier = Modifier.testTag("concept_mul_valid_chip"),
        )
        FilterChip(
          selected = !showValidDemo,
          onClick = { onToggleDemo(false) },
          label = { Text("Contoh Gagal") },
          leadingIcon = {
            Icon(Icons.Rounded.Close, contentDescription = null, modifier = Modifier.size(16.dp))
          },
          colors =
            FilterChipDefaults.filterChipColors(
              selectedContainerColor = CoralContainer,
              selectedLabelColor = OnCoralContainer,
              selectedLeadingIconColor = CoralError,
            ),
          modifier = Modifier.testTag("concept_mul_invalid_chip"),
        )
      }

      val bgColor =
        if (showValidDemo) IndigoContainer.copy(alpha = 0.6f) else CoralContainer.copy(alpha = 0.55f)
      val innerMatchColor = if (showValidDemo) EmeraldSuccess else CoralError

      Surface(
        color = bgColor,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          // Visual Domino Diagram: A(2 x 3) x B(3 x 2) -> C(2 x 2)
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth(),
          ) {
            OrderDominoBox(
              matrixTitle = "A",
              firstDim = "2",
              secondDim = "3",
              highlightSecond = true,
              highlightColor = innerMatchColor,
            )
            Text(
              text = " × ",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            OrderDominoBox(
              matrixTitle = "B",
              firstDim = if (showValidDemo) "3" else "2",
              secondDim = "2",
              highlightFirst = true,
              highlightColor = innerMatchColor,
            )
            Text(
              text = " = ",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            if (showValidDemo) {
              OrderDominoBox(
                matrixTitle = "Hasil",
                firstDim = "2",
                secondDim = "2",
                highlightColor = IndigoPrimary,
              )
            } else {
              Surface(
                color = CoralError,
                shape = RoundedCornerShape(10.dp),
              ) {
                Text(
                  text = "✗",
                  style = MaterialTheme.typography.titleMedium,
                  color = Color.White,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                )
              }
            }
          }

          Text(
            text =
              if (showValidDemo)
                "Kolom A (3) = Baris B (3) ✔ Cocok! Hasil perkaliannya berordo 2 × 2 (Baris A × Kolom B)."
              else
                "Kolom A (3) ≠ Baris B (2) ✖ Tidak cocok! Perkalian baris A dan kolom B kekurangan pasangan elemen.",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            color = if (showValidDemo) OnIndigoContainer else OnCoralContainer,
          )
        }
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.Lightbulb,
          contentDescription = null,
          tint = AmberAccent,
          modifier = Modifier.size(18.dp),
        )
        Text(
          text = "Cara hitung: Kalikan elemen Baris ke-i pada A dengan Kolom ke-j pada B, lalu jumlahkan!",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

@Composable
private fun OrderDominoBox(
  matrixTitle: String,
  firstDim: String,
  secondDim: String,
  highlightFirst: Boolean = false,
  highlightSecond: Boolean = false,
  highlightColor: Color,
) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Text(
      text = matrixTitle,
      style = MaterialTheme.typography.labelSmall,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Spacer(modifier = Modifier.height(2.dp))
    Surface(
      color = MaterialTheme.colorScheme.surface,
      shape = RoundedCornerShape(10.dp),
      border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = firstDim,
          fontFamily = JetBrainsMonoFontFamily,
          fontWeight = FontWeight.Bold,
          color = if (highlightFirst) highlightColor else MaterialTheme.colorScheme.onSurface,
          modifier =
            if (highlightFirst) {
              Modifier
                .clip(RoundedCornerShape(4.dp))
                .background(highlightColor.copy(alpha = 0.16f))
                .padding(horizontal = 4.dp)
            } else Modifier.padding(horizontal = 2.dp),
        )
        Text(
          text = "×",
          fontFamily = JetBrainsMonoFontFamily,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
          text = secondDim,
          fontFamily = JetBrainsMonoFontFamily,
          fontWeight = FontWeight.Bold,
          color = if (highlightSecond) highlightColor else MaterialTheme.colorScheme.onSurface,
          modifier =
            if (highlightSecond) {
              Modifier
                .clip(RoundedCornerShape(4.dp))
                .background(highlightColor.copy(alpha = 0.16f))
                .padding(horizontal = 4.dp)
            } else Modifier.padding(horizontal = 2.dp),
        )
      }
    }
  }
}

@Composable
private fun ModuleRealWorldApplicationsCard() {
  Card(
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      SectionHeaderBadge(
        number = "4",
        title = "Penerapan Matriks di Dunia Nyata",
        subtitle = "Mengubah tabel data bisnis & produksi menjadi model matematika",
      )

      // Example 1: Toko Alat Tulis
      Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Rounded.Storefront,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Stok Barang Koperasi Sekolah",
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "• Baris 1: Cabang A (40 Buku, 25 Pulpen)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = "• Baris 2: Cabang B (30 Buku, 15 Pulpen)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = "Pengurangan stok terjual tinggal hitung S - J!",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold,
              )
            }
            Spacer(modifier = Modifier.width(8.dp))
            MatrixDisplayView(
              matrix = MatrixData(2, 2, listOf(listOf(40, 25), listOf(30, 15))),
              compact = true,
            )
          }
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      // Example 2: Jadwal Produksi & Biaya
      Surface(
        color = AmberContainer.copy(alpha = 0.4f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Rounded.AutoAwesome,
              contentDescription = null,
              tint = OnAmberContainer,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Jadwal Produksi & Total Biaya (Perkalian)",
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = OnAmberContainer,
            )
          }
          Text(
            text =
              "Matriks jumlah paket kue (P) dikalikan matriks harga satuan bahan (H) langsung menghitung total modal masing-masing paket secara serentak: Modal = P × H.",
            style = MaterialTheme.typography.bodySmall,
            color = OnAmberContainer,
          )
        }
      }
    }
  }
}
