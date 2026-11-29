package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Exposure
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.CalculationResult
import com.example.model.CalculationStep
import com.example.model.MatrixOperation
import com.example.ui.MatriksUiState
import com.example.ui.components.InteractiveMatrixInputGrid
import com.example.ui.components.MatrixDisplayView
import com.example.ui.components.OrderChipBadge
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.CoralError
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnCoralContainer
import com.example.ui.theme.OnEmeraldContainer
import com.example.ui.theme.OnIndigoContainer

@Composable
fun KalkulatorScreen(
  uiState: MatriksUiState,
  onDimensionsAChange: (Int, Int) -> Unit,
  onDimensionsBChange: (Int, Int) -> Unit,
  onFocusCell: (String, Int, Int) -> Unit,
  onCellAChange: (Int, Int, String) -> Unit,
  onCellBChange: (Int, Int, String) -> Unit,
  onToggleFocusedSign: () -> Unit,
  onRandomize: () -> Unit,
  onReset: () -> Unit,
  onSelectOperation: (MatrixOperation) -> Unit,
  onMatchDimensions: () -> Unit,
  onHighlightResultCell: (Int, Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxSize(),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      // Quick Utility Bar (Isi Acak, Reset, +/-)
      item {
        UtilityToolbarCard(
          focusedTarget = uiState.focusedMatrixTarget,
          focusedRow = uiState.focusedRow,
          focusedCol = uiState.focusedCol,
          onRandomize = onRandomize,
          onReset = onReset,
          onToggleSign = onToggleFocusedSign,
        )
      }

      // Matrix A Input Card
      item {
        MatrixInputSectionCard(
          title = "Matriks A",
          matrixId = "A",
          rows = uiState.rowsA,
          cols = uiState.colsA,
          grid = uiState.gridA,
          focusedRow = if (uiState.focusedMatrixTarget == "A") uiState.focusedRow else null,
          focusedCol = if (uiState.focusedMatrixTarget == "A") uiState.focusedCol else null,
          onRowsChange = { newR -> onDimensionsAChange(newR, uiState.colsA) },
          onColsChange = { newC -> onDimensionsAChange(uiState.rowsA, newC) },
          onCellFocus = { r, c -> onFocusCell("A", r, c) },
          onCellChange = onCellAChange,
        )
      }

      // Operation Picker Buttons
      item {
        OperationSelectorRow(
          selectedOperation = uiState.selectedOperation,
          onSelectOperation = onSelectOperation,
        )
      }

      // Matrix B Input Card
      item {
        MatrixInputSectionCard(
          title = "Matriks B",
          matrixId = "B",
          rows = uiState.rowsB,
          cols = uiState.colsB,
          grid = uiState.gridB,
          focusedRow = if (uiState.focusedMatrixTarget == "B") uiState.focusedRow else null,
          focusedCol = if (uiState.focusedMatrixTarget == "B") uiState.focusedCol else null,
          onRowsChange = { newR -> onDimensionsBChange(newR, uiState.colsB) },
          onColsChange = { newC -> onDimensionsBChange(uiState.rowsB, newC) },
          onCellFocus = { r, c -> onFocusCell("B", r, c) },
          onCellChange = onCellBChange,
        )
      }

      // Output / Validation / Step-by-Step Card
      item {
        when (val result = uiState.calculationResult) {
          is CalculationResult.Idle -> Unit
          is CalculationResult.ValidationError -> {
            ValidationWarningCard(
              error = result,
              onAutoMatchDimensions = onMatchDimensions,
            )
          }
          is CalculationResult.Success -> {
            CalculationResultSection(
              result = result,
              highlightedCell = uiState.highlightedResultCell,
              onHighlightCell = onHighlightResultCell,
            )
          }
        }
      }

      item { Spacer(modifier = Modifier.height(14.dp)) }
    }
  }
}

@Composable
private fun UtilityToolbarCard(
  focusedTarget: String,
  focusedRow: Int,
  focusedCol: Int,
  onRandomize: () -> Unit,
  onReset: () -> Unit,
  onToggleSign: () -> Unit,
) {
  Card(
    shape = MaterialTheme.shapes.medium,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(12.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Button(
          onClick = onRandomize,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = AmberAccent,
              contentColor = Color(0xFF1E1B18),
            ),
          shape = RoundedCornerShape(10.dp),
          contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
          modifier = Modifier.weight(1f).height(48.dp).testTag("calc_random_button"),
        ) {
          Icon(Icons.Rounded.Casino, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text("Isi Acak", fontWeight = FontWeight.Bold, maxLines = 1)
        }

        OutlinedButton(
          onClick = onToggleSign,
          shape = RoundedCornerShape(10.dp),
          contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
          modifier = Modifier.height(48.dp).testTag("calc_toggle_sign_button"),
        ) {
          Icon(Icons.Rounded.Exposure, contentDescription = "Ubah Tanda Negatif/Positif", modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text("± Tanda", fontWeight = FontWeight.SemiBold, maxLines = 1)
        }

        OutlinedButton(
          onClick = onReset,
          shape = RoundedCornerShape(10.dp),
          contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
          modifier = Modifier.height(48.dp).testTag("calc_reset_button"),
        ) {
          Icon(Icons.Rounded.Refresh, contentDescription = "Reset semua sel ke 0", modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text("Reset", fontWeight = FontWeight.SemiBold, maxLines = 1)
        }
      }
      Text(
        text =
          "Mendukung bilangan bulat positif, negatif, dan nol. Sel aktif: $focusedTarget[${focusedRow + 1},${focusedCol + 1}]",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
private fun MatrixInputSectionCard(
  title: String,
  matrixId: String,
  rows: Int,
  cols: Int,
  grid: List<List<String>>,
  focusedRow: Int?,
  focusedCol: Int?,
  onRowsChange: (Int) -> Unit,
  onColsChange: (Int) -> Unit,
  onCellFocus: (Int, Int) -> Unit,
  onCellChange: (Int, Int, String) -> Unit,
) {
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
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.primary,
        )
        OrderChipBadge(orderText = "$rows × $cols")
      }

      // Dimension Pickers (1..4)
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        DimensionSelectorGroup(
          label = "Baris",
          selectedValue = rows,
          onSelect = onRowsChange,
          testTagPrefix = "dim_${matrixId}_rows",
          modifier = Modifier.weight(1f),
        )
        DimensionSelectorGroup(
          label = "Kolom",
          selectedValue = cols,
          onSelect = onColsChange,
          testTagPrefix = "dim_${matrixId}_cols",
          modifier = Modifier.weight(1f),
        )
      }

      InteractiveMatrixInputGrid(
        matrixName = matrixId,
        rows = rows,
        cols = cols,
        grid = grid,
        focusedRow = focusedRow,
        focusedCol = focusedCol,
        onCellFocus = onCellFocus,
        onCellChange = onCellChange,
      )
    }
  }
}

@Composable
private fun DimensionSelectorGroup(
  label: String,
  selectedValue: Int,
  onSelect: (Int) -> Unit,
  testTagPrefix: String,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
      for (n in 1..4) {
        val selected = selectedValue == n
        val bgColor by
          animateColorAsState(
            targetValue =
              if (selected) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.surfaceVariant,
            label = "dimBg",
          )
        val fgColor =
          if (selected) MaterialTheme.colorScheme.onPrimary
          else MaterialTheme.colorScheme.onSurfaceVariant

        Box(
          modifier =
            Modifier
              .weight(1f)
              .height(40.dp)
              .clip(RoundedCornerShape(8.dp))
              .background(bgColor)
              .clickable { onSelect(n) }
              .testTag("${testTagPrefix}_$n"),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = n.toString(),
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = FontWeight.Bold,
            color = fgColor,
          )
        }
      }
    }
  }
}

@Composable
private fun OperationSelectorRow(
  selectedOperation: MatrixOperation,
  onSelectOperation: (MatrixOperation) -> Unit,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    MatrixOperation.entries.forEach { op ->
      val isSelected = op == selectedOperation
      val bg = if (isSelected) AmberAccent else MaterialTheme.colorScheme.surface
      val contentColor =
        if (isSelected) Color(0xFF1E1B18) else MaterialTheme.colorScheme.primary
      val border =
        if (isSelected) BorderStroke(1.5.dp, AmberAccent)
        else BorderStroke(1.dp, MaterialTheme.colorScheme.outline)

      Surface(
        color = bg,
        contentColor = contentColor,
        shape = RoundedCornerShape(12.dp),
        border = border,
        shadowElevation = if (isSelected) 2.dp else 0.dp,
        modifier =
          Modifier
            .weight(1f)
            .height(52.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable { onSelectOperation(op) }
            .testTag("calc_op_${op.name}"),
      ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 6.dp)) {
          Text(
            text = "A ${op.symbol} B",
            style = MaterialTheme.typography.titleMedium,
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
          )
        }
      }
    }
  }
}

@Composable
private fun ValidationWarningCard(
  error: CalculationResult.ValidationError,
  onAutoMatchDimensions: () -> Unit,
) {
  Card(
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = CoralContainer.copy(alpha = 0.65f)),
    border = BorderStroke(1.5.dp, CoralError.copy(alpha = 0.6f)),
    modifier = Modifier.fillMaxWidth().testTag("calc_validation_error_card"),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Rounded.WarningAmber,
          contentDescription = "Peringatan Ordo",
          tint = CoralError,
          modifier = Modifier.size(26.dp),
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column {
          Text(
            text = error.title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = OnCoralContainer,
          )
          Text(
            text = "Ordo A: ${error.orderA}   •   Ordo B: ${error.orderB}",
            style = MaterialTheme.typography.labelMedium,
            fontFamily = JetBrainsMonoFontFamily,
            color = OnCoralContainer,
          )
        }
      }

      Text(
        text = error.explanation,
        style = MaterialTheme.typography.bodyMedium,
        color = OnCoralContainer,
      )

      Surface(
        color = Color.White.copy(alpha = 0.75f),
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Text(
          text = error.formulaHint,
          style = MaterialTheme.typography.labelLarge,
          fontFamily = JetBrainsMonoFontFamily,
          color = OnCoralContainer,
          textAlign = TextAlign.Center,
          modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
        )
      }

      Button(
        onClick = onAutoMatchDimensions,
        colors =
          ButtonDefaults.buttonColors(
            containerColor = AmberAccent,
            contentColor = Color(0xFF1E1B18),
          ),
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("calc_automatch_button"),
      ) {
        Icon(
          imageVector = Icons.Rounded.AutoFixHigh,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Sesuaikan Ordo Matriks B Secara Otomatis",
          fontWeight = FontWeight.Bold,
        )
      }
    }
  }
}

@Composable
private fun CalculationResultSection(
  result: CalculationResult.Success,
  highlightedCell: Pair<Int, Int>?,
  onHighlightCell: (Int, Int) -> Unit,
) {
  val spotlightRow = highlightedCell?.first
  val spotlightCol = highlightedCell?.second

  Card(
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
    modifier = Modifier.fillMaxWidth().testTag("calc_result_card"),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = EmeraldSuccess,
            modifier = Modifier.size(22.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Hasil ${result.operation.label}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
          )
        }
        OrderChipBadge(
          orderText = result.resultMatrix.orderLabel,
          containerColor = EmeraldContainer,
          contentColor = OnEmeraldContainer,
        )
      }

      Text(
        text = result.ruleSummary,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      // Result Matrix with Interactive Tap Spotlight
      Surface(
        color = IndigoContainer.copy(alpha = 0.4f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          MatrixDisplayView(
            matrix = result.resultMatrix,
            label = "C",
            selectedCell = highlightedCell,
            onCellClick = onHighlightCell,
            testTagPrefix = "calc_result_cell",
          )

          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Rounded.TouchApp,
              contentDescription = null,
              tint = OnIndigoContainer,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Ketuk elemen pada Matriks C untuk menyorot langkahnya",
              style = MaterialTheme.typography.labelSmall,
              color = OnIndigoContainer,
            )
          }
        }
      }

      // Visual Highlight of Source Matrices when a result cell is tapped
      AnimatedVisibility(visible = spotlightRow != null && spotlightCol != null) {
        if (spotlightRow != null && spotlightCol != null) {
          val isMultiply = result.operation == MatrixOperation.MULTIPLY
          Surface(
            color = AmberContainer.copy(alpha = 0.45f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(12.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Text(
                text =
                  if (isMultiply)
                    "Sorotan Elemen Baris ke-${spotlightRow + 1} (A) × Kolom ke-${spotlightCol + 1} (B)"
                  else
                    "Sorotan Elemen Seletak Baris ke-${spotlightRow + 1}, Kolom ke-${spotlightCol + 1}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = OnAmberContainer,
                textAlign = TextAlign.Center,
              )

              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                MatrixDisplayView(
                  matrix = result.matrixA,
                  highlightedRow = spotlightRow,
                  selectedCell = if (!isMultiply) spotlightRow to spotlightCol else null,
                  compact = true,
                )
                Text(
                  text = result.operation.symbol,
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = OnAmberContainer,
                )
                MatrixDisplayView(
                  matrix = result.matrixB,
                  highlightedCol = if (isMultiply) spotlightCol else null,
                  selectedCell = if (!isMultiply) spotlightRow to spotlightCol else null,
                  compact = true,
                )
              }
            }
          }
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      // Full Step-by-Step Breakdown
      Text(
        text = "Langkah Penyelesaian (Step-by-Step)",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
      )

      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        result.steps.forEach { step ->
          val isStepHighlighted = highlightedCell == (step.row to step.col)
          StepRowCard(
            step = step,
            isHighlighted = isStepHighlighted,
            onClick = { onHighlightCell(step.row, step.col) },
          )
        }
      }
    }
  }
}

@Composable
private fun StepRowCard(
  step: CalculationStep,
  isHighlighted: Boolean,
  onClick: () -> Unit,
) {
  val bg =
    if (isHighlighted) AmberContainer.copy(alpha = 0.65f)
    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
  val border =
    if (isHighlighted) BorderStroke(1.5.dp, AmberAccent)
    else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)

  Surface(
    color = bg,
    shape = RoundedCornerShape(10.dp),
    border = border,
    modifier =
      Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(10.dp))
        .clickable { onClick() }
        .testTag("calc_step_${step.row}_${step.col}"),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
      verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      Text(
        text = "${step.elementLabel} = ${step.expression}",
        fontFamily = JetBrainsMonoFontFamily,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      if (step.intermediate != step.expression) {
        Text(
          text = "    = ${step.intermediate} = ${step.finalValue}",
          fontFamily = JetBrainsMonoFontFamily,
          fontWeight = FontWeight.Bold,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.primary,
        )
      } else {
        Text(
          text = "    = ${step.finalValue}",
          fontFamily = JetBrainsMonoFontFamily,
          fontWeight = FontWeight.Bold,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.primary,
        )
      }
    }
  }
}
