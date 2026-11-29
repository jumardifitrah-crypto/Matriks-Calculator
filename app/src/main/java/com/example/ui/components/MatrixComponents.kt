package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MatrixData
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnIndigoContainer

/**
 * Draws crisp mathematical square brackets [ ... ] around any matrix content.
 */
@Composable
fun MatrixBracketsContainer(
  modifier: Modifier = Modifier,
  bracketColor: Color = MaterialTheme.colorScheme.primary,
  strokeWidthDp: Dp = 2.5.dp,
  hookWidthDp: Dp = 9.dp,
  contentPaddingHorizontal: Dp = 10.dp,
  contentPaddingVertical: Dp = 8.dp,
  content: @Composable () -> Unit,
) {
  Row(
    modifier = modifier.height(IntrinsicSize.Min),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Canvas(
      modifier =
        Modifier
          .width(hookWidthDp + strokeWidthDp)
          .fillMaxHeight()
    ) {
      val sw = strokeWidthDp.toPx()
      val hook = hookWidthDp.toPx()
      val pad = sw / 2f
      val path =
        Path().apply {
          moveTo(hook, pad)
          lineTo(pad, pad)
          lineTo(pad, size.height - pad)
          lineTo(hook, size.height - pad)
        }
      drawPath(
        path = path,
        color = bracketColor,
        style = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round),
      )
    }

    Box(
      modifier =
        Modifier.padding(
          horizontal = contentPaddingHorizontal,
          vertical = contentPaddingVertical,
        ),
      contentAlignment = Alignment.Center,
    ) {
      content()
    }

    Canvas(
      modifier =
        Modifier
          .width(hookWidthDp + strokeWidthDp)
          .fillMaxHeight()
    ) {
      val sw = strokeWidthDp.toPx()
      val hook = hookWidthDp.toPx()
      val pad = sw / 2f
      val rightX = size.width - pad
      val leftX = size.width - hook
      val path =
        Path().apply {
          moveTo(leftX, pad)
          lineTo(rightX, pad)
          lineTo(rightX, size.height - pad)
          lineTo(leftX, size.height - pad)
        }
      drawPath(
        path = path,
        color = bracketColor,
        style = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round),
      )
    }
  }
}

/**
 * Displays a read-only mathematical matrix with [ ... ] brackets and optional interactive
 * cell/row/column highlighting for educational clarity.
 */
@Composable
fun MatrixDisplayView(
  matrix: MatrixData,
  modifier: Modifier = Modifier,
  label: String? = null,
  bracketColor: Color = MaterialTheme.colorScheme.primary,
  highlightedRow: Int? = null,
  highlightedCol: Int? = null,
  selectedCell: Pair<Int, Int>? = null,
  onCellClick: ((row: Int, col: Int) -> Unit)? = null,
  compact: Boolean = false,
  testTagPrefix: String = "matrix_display",
) {
  val cellMinWidth = if (compact) 36.dp else 44.dp
  val cellMinHeight = if (compact) 34.dp else 42.dp
  val fontSize = if (compact) 14.sp else 16.sp

  Row(
    modifier = modifier.horizontalScroll(rememberScrollState()),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    if (!label.isNullOrBlank()) {
      Text(
        text = "$label =",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(end = 8.dp),
      )
    }

    MatrixBracketsContainer(
      bracketColor = bracketColor,
      contentPaddingHorizontal = if (compact) 6.dp else 10.dp,
      contentPaddingVertical = if (compact) 6.dp else 8.dp,
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 6.dp)) {
        for (r in 0 until matrix.rows) {
          Row(horizontalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 6.dp)) {
            for (c in 0 until matrix.cols) {
              val isSelected = selectedCell == (r to c)
              val isInHighlightedRow = highlightedRow == r
              val isInHighlightedCol = highlightedCol == c
              val isHighlighted = isSelected || isInHighlightedRow || isInHighlightedCol

              val bgColor by
                animateColorAsState(
                  targetValue =
                    when {
                      isSelected -> AmberAccent
                      isInHighlightedRow && isInHighlightedCol -> AmberContainer
                      isInHighlightedRow || isInHighlightedCol -> IndigoContainer
                      else -> Color.Transparent
                    },
                  label = "cellBg",
                )
              val textColor =
                when {
                  isSelected -> Color(0xFF1E1B18)
                  isInHighlightedRow || isInHighlightedCol -> OnIndigoContainer
                  else -> MaterialTheme.colorScheme.onSurface
                }

              Box(
                modifier =
                  Modifier
                    .widthIn(min = cellMinWidth)
                    .height(cellMinHeight)
                    .clip(RoundedCornerShape(8.dp))
                    .background(bgColor)
                    .then(
                      if (onCellClick != null) {
                        Modifier
                          .clickable { onCellClick(r, c) }
                          .testTag("${testTagPrefix}_${r}_${c}")
                      } else Modifier
                    )
                    .padding(horizontal = 6.dp, vertical = 2.dp),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = matrix.elementAt(r, c).toString(),
                  fontFamily = JetBrainsMonoFontFamily,
                  fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Medium,
                  fontSize = fontSize,
                  color = textColor,
                  textAlign = TextAlign.Center,
                )
              }
            }
          }
        }
      }
    }
  }
}

/**
 * Editable matrix grid with [ ... ] brackets supporting 1x1 to 4x4 integers (-, 0, +).
 */
@Composable
fun InteractiveMatrixInputGrid(
  matrixName: String,
  rows: Int,
  cols: Int,
  grid: List<List<String>>,
  focusedRow: Int?,
  focusedCol: Int?,
  onCellFocus: (row: Int, col: Int) -> Unit,
  onCellChange: (row: Int, col: Int, value: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val cellWidth =
    when {
      cols <= 2 -> 64.dp
      cols == 3 -> 54.dp
      else -> 48.dp
    }

  Box(
    modifier = modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
    contentAlignment = Alignment.Center,
  ) {
    MatrixBracketsContainer(
      bracketColor = MaterialTheme.colorScheme.primary,
      contentPaddingHorizontal = 8.dp,
      contentPaddingVertical = 8.dp,
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for (r in 0 until rows) {
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (c in 0 until cols) {
              val value = grid.getOrNull(r)?.getOrNull(c) ?: "0"
              val isFocused = focusedRow == r && focusedCol == c
              val borderColor =
                if (isFocused) AmberAccent else MaterialTheme.colorScheme.outline
              val bgColor =
                if (isFocused) AmberContainer.copy(alpha = 0.35f)
                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)

              BasicTextField(
                value = value,
                onValueChange = { newText -> onCellChange(r, c, newText) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                textStyle =
                  TextStyle(
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                  ),
                modifier =
                  Modifier
                    .width(cellWidth)
                    .height(48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(bgColor)
                    .border(
                      width = if (isFocused) 2.dp else 1.dp,
                      color = borderColor,
                      shape = RoundedCornerShape(10.dp),
                    )
                    .onFocusChanged { focusState ->
                      if (focusState.isFocused) {
                        onCellFocus(r, c)
                      }
                    }
                    .testTag("input_${matrixName}_${r}_${c}"),
                decorationBox = { innerTextField ->
                  Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 4.dp),
                  ) {
                    if (value.isEmpty()) {
                      Text(
                        text = "0",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                      )
                    }
                    innerTextField()
                  }
                },
              )
            }
          }
        }
      }
    }
  }
}

@Composable
fun OrderChipBadge(
  orderText: String,
  containerColor: Color = IndigoContainer,
  contentColor: Color = OnIndigoContainer,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = containerColor,
    shape = RoundedCornerShape(8.dp),
    modifier = modifier,
  ) {
    Text(
      text = "Ordo $orderText",
      style = MaterialTheme.typography.labelMedium,
      fontFamily = JetBrainsMonoFontFamily,
      fontWeight = FontWeight.Bold,
      color = contentColor,
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
    )
  }
}

@Composable
fun SectionHeaderBadge(
  number: String,
  title: String,
  subtitle: String? = null,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Surface(
      color = AmberContainer,
      shape = RoundedCornerShape(10.dp),
      modifier = Modifier.size(36.dp),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Text(
          text = number,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = OnAmberContainer,
        )
      }
    }
    Spacer(modifier = Modifier.width(12.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
      )
      if (!subtitle.isNullOrBlank()) {
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}
