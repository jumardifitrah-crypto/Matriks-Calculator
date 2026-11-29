package com.example.model

enum class AppTab(val label: String) {
  BERANDA("Beranda"),
  KALKULATOR("Kalkulator"),
  KUIS("Kuis"),
  INFO("Info Karya"),
}

enum class MatrixOperation(val symbol: String, val label: String) {
  ADD("+", "Penjumlahan (A + B)"),
  SUBTRACT("-", "Pengurangan (A - B)"),
  MULTIPLY("×", "Perkalian (A × B)"),
}

data class MatrixData(
  val rows: Int,
  val cols: Int,
  val values: List<List<Int>>,
) {
  val orderLabel: String
    get() = "$rows × $cols"

  fun elementAt(row: Int, col: Int): Int = values.getOrNull(row)?.getOrNull(col) ?: 0
}

data class CalculationStep(
  val row: Int,
  val col: Int,
  val elementLabel: String,
  val expression: String,
  val intermediate: String,
  val finalValue: Int,
)

sealed interface CalculationResult {
  data object Idle : CalculationResult

  data class Success(
    val operation: MatrixOperation,
    val matrixA: MatrixData,
    val matrixB: MatrixData,
    val resultMatrix: MatrixData,
    val steps: List<CalculationStep>,
    val ruleSummary: String,
  ) : CalculationResult

  data class ValidationError(
    val operation: MatrixOperation,
    val title: String,
    val explanation: String,
    val formulaHint: String,
    val orderA: String,
    val orderB: String,
  ) : CalculationResult
}

enum class QuestionType {
  MULTIPLE_CHOICE,
  SHORT_ANSWER,
}

enum class TopicCategory(val title: String, val moduleIndex: Int) {
  ORDO_ELEMEN("Pengertian, Ordo & Elemen Matriks", 0),
  PENJUMLAHAN_PENGURANGAN("Penjumlahan & Pengurangan Matriks", 1),
  PERKALIAN("Perkalian Matriks", 2),
  PENERAPAN_NYATA("Soal Cerita & Penerapan Matriks", 3),
}

data class QuizQuestion(
  val id: Int,
  val category: TopicCategory,
  val type: QuestionType,
  val prompt: String,
  val matrixA: MatrixData? = null,
  val matrixALabel: String = "A",
  val matrixB: MatrixData? = null,
  val matrixBLabel: String = "B",
  val operationSymbol: String? = null,
  val options: List<String> = emptyList(),
  val correctOptionIndex: Int? = null,
  val correctShortAnswer: String? = null,
  val explanation: String,
)

enum class QuizPhase {
  INTRO,
  ACTIVE,
  RESULT,
}

data class QuizSummary(
  val score: Int,
  val correctCount: Int,
  val totalQuestions: Int,
  val isCompetent: Boolean,
  val weakTopics: List<TopicCategory>,
  val questionCorrectMap: Map<Int, Boolean>,
)
