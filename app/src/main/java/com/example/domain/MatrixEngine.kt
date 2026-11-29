package com.example.domain

import com.example.model.CalculationResult
import com.example.model.CalculationStep
import com.example.model.MatrixData
import com.example.model.MatrixOperation
import kotlin.random.Random

object MatrixEngine {

  fun createZeroMatrix(rows: Int, cols: Int): MatrixData =
    MatrixData(rows = rows, cols = cols, values = List(rows) { List(cols) { 0 } })

  fun createRandomMatrix(rows: Int, cols: Int, minVal: Int = -9, maxVal: Int = 9): MatrixData =
    MatrixData(
      rows = rows,
      cols = cols,
      values = List(rows) { List(cols) { Random.nextInt(minVal, maxVal + 1) } },
    )

  fun resizeTextGrid(
    current: List<List<String>>,
    newRows: Int,
    newCols: Int,
  ): List<List<String>> =
    List(newRows) { r ->
      List(newCols) { c ->
        current.getOrNull(r)?.getOrNull(c) ?: "0"
      }
    }

  fun parseTextGrid(grid: List<List<String>>, rows: Int, cols: Int): MatrixData {
    val parsed =
      List(rows) { r ->
        List(cols) { c ->
          val raw = grid.getOrNull(r)?.getOrNull(c)?.trim().orEmpty()
          if (raw.isEmpty() || raw == "-") 0 else raw.toIntOrNull() ?: 0
        }
      }
    return MatrixData(rows = rows, cols = cols, values = parsed)
  }

  fun sanitizeSignedIntInput(input: String): String {
    if (input.isEmpty()) return ""
    val builder = StringBuilder()
    input.forEachIndexed { index, ch ->
      when {
        ch == '-' && index == 0 -> builder.append(ch)
        ch.isDigit() -> builder.append(ch)
      }
    }
    val cleaned = builder.toString()
    return if (cleaned.length > 5) cleaned.take(5) else cleaned
  }

  fun toggleSign(current: String): String {
    val trimmed = current.trim()
    return when {
      trimmed.isEmpty() -> "-"
      trimmed == "-" -> ""
      trimmed == "0" -> "-"
      trimmed.startsWith("-") -> trimmed.removePrefix("-")
      else -> "-$trimmed"
    }
  }

  fun formatSigned(value: Int): String = if (value < 0) "($value)" else value.toString()

  fun subscriptIndex(rowOneBased: Int, colOneBased: Int): String {
    val map = mapOf('0' to '₀', '1' to '₁', '2' to '₂', '3' to '₃', '4' to '₄')
    val rStr = rowOneBased.toString().map { map[it] ?: it }.joinToString("")
    val cStr = colOneBased.toString().map { map[it] ?: it }.joinToString("")
    return "c$rStr$cStr"
  }

  fun elementSubscript(letter: String, rowOneBased: Int, colOneBased: Int): String {
    val map = mapOf('0' to '₀', '1' to '₁', '2' to '₂', '3' to '₃', '4' to '₄')
    val rStr = rowOneBased.toString().map { map[it] ?: it }.joinToString("")
    val cStr = colOneBased.toString().map { map[it] ?: it }.joinToString("")
    return "$letter$rStr$cStr"
  }

  fun validateAndCompute(
    matrixA: MatrixData,
    matrixB: MatrixData,
    operation: MatrixOperation,
  ): CalculationResult {
    return when (operation) {
      MatrixOperation.ADD,
      MatrixOperation.SUBTRACT -> computeElementWise(matrixA, matrixB, operation)
      MatrixOperation.MULTIPLY -> computeMultiplication(matrixA, matrixB)
    }
  }

  private fun computeElementWise(
    a: MatrixData,
    b: MatrixData,
    operation: MatrixOperation,
  ): CalculationResult {
    if (a.rows != b.rows || a.cols != b.cols) {
      val opWord = if (operation == MatrixOperation.ADD) "penjumlahan" else "pengurangan"
      val opSign = operation.symbol
      return CalculationResult.ValidationError(
        operation = operation,
        title = "Ordo Matriks Belum Sama!",
        explanation =
          "Operasi $opWord ($opSign) hanya dapat dilakukan jika Matriks A (${a.orderLabel}) " +
            "dan Matriks B (${b.orderLabel}) memiliki jumlah baris dan jumlah kolom yang sama persis, " +
            "karena setiap elemen seletak (aᵢⱼ dan bᵢⱼ) harus berpasangan satu sama lain.",
        formulaHint = "Syarat: Ordo A (m × n) = Ordo B (m × n)",
        orderA = a.orderLabel,
        orderB = b.orderLabel,
      )
    }

    val steps = mutableListOf<CalculationStep>()
    val resultValues =
      List(a.rows) { r ->
        List(a.cols) { c ->
          val valA = a.elementAt(r, c)
          val valB = b.elementAt(r, c)
          val res =
            if (operation == MatrixOperation.ADD) valA + valB else valA - valB
          val aLabel = elementSubscript("a", r + 1, c + 1)
          val bLabel = elementSubscript("b", r + 1, c + 1)
          val cLabel = subscriptIndex(r + 1, c + 1)
          val opChar = operation.symbol
          steps +=
            CalculationStep(
              row = r,
              col = c,
              elementLabel = cLabel,
              expression = "$aLabel $opChar $bLabel = ${formatSigned(valA)} $opChar ${formatSigned(valB)}",
              intermediate = "${formatSigned(valA)} $opChar ${formatSigned(valB)}",
              finalValue = res,
            )
          res
        }
      }

    val resultMatrix = MatrixData(rows = a.rows, cols = a.cols, values = resultValues)
    val opWord = if (operation == MatrixOperation.ADD) "Penjumlahan" else "Pengurangan"
    return CalculationResult.Success(
      operation = operation,
      matrixA = a,
      matrixB = b,
      resultMatrix = resultMatrix,
      steps = steps,
      ruleSummary = "$opWord matriks berordo ${a.orderLabel} menghasilkan matriks berordo ${resultMatrix.orderLabel}.",
    )
  }

  private fun computeMultiplication(a: MatrixData, b: MatrixData): CalculationResult {
    if (a.cols != b.rows) {
      return CalculationResult.ValidationError(
        operation = MatrixOperation.MULTIPLY,
        title = "Kolom A ≠ Baris B!",
        explanation =
          "Perkalian A × B tidak dapat dihitung karena jumlah kolom Matriks A (${a.cols}) " +
            "tidak sama dengan jumlah baris Matriks B (${b.rows}). " +
            "Pada perkalian matriks, setiap elemen di baris Matriks A harus memiliki pasangan tepat dengan elemen di kolom Matriks B.",
        formulaHint = "Syarat: A(m × n) × B(n × p) = C(m × p)",
        orderA = a.orderLabel,
        orderB = b.orderLabel,
      )
    }

    val steps = mutableListOf<CalculationStep>()
    val resultValues =
      List(a.rows) { r ->
        List(b.cols) { c ->
          val termsSymbolic = mutableListOf<String>()
          val termsProducts = mutableListOf<Int>()
          var sum = 0
          for (k in 0 until a.cols) {
            val av = a.elementAt(r, k)
            val bv = b.elementAt(k, c)
            val prod = av * bv
            sum += prod
            termsSymbolic += "(${formatSigned(av)} · ${formatSigned(bv)})"
            termsProducts += prod
          }
          val expression = termsSymbolic.joinToString(" + ")
          val intermediate = termsProducts.joinToString(" + ") { formatSigned(it) }
          steps +=
            CalculationStep(
              row = r,
              col = c,
              elementLabel = subscriptIndex(r + 1, c + 1),
              expression = expression,
              intermediate = intermediate,
              finalValue = sum,
            )
          sum
        }
      }

    val resultMatrix = MatrixData(rows = a.rows, cols = b.cols, values = resultValues)
    return CalculationResult.Success(
      operation = MatrixOperation.MULTIPLY,
      matrixA = a,
      matrixB = b,
      resultMatrix = resultMatrix,
      steps = steps,
      ruleSummary =
        "Perkalian (${a.orderLabel}) × (${b.orderLabel}) valid karena ${a.cols} = ${b.rows}, menghasilkan matriks berordo ${resultMatrix.orderLabel}.",
    )
  }
}
