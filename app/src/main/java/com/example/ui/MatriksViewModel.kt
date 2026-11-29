package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.QuizBank
import com.example.domain.MatrixEngine
import com.example.model.AppTab
import com.example.model.CalculationResult
import com.example.model.MatrixOperation
import com.example.model.QuestionType
import com.example.model.QuizPhase
import com.example.model.QuizSummary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MatriksUiState(
  val currentTab: AppTab = AppTab.BERANDA,
  // Tab 1: Beranda interactive concept state
  val selectedConceptRow: Int = 1,
  val selectedConceptCol: Int = 2,
  val conceptMulDemoValid: Boolean = true,
  // Tab 2: Calculator state
  val rowsA: Int = 2,
  val colsA: Int = 2,
  val gridA: List<List<String>> = listOf(listOf("2", "-1"), listOf("3", "4")),
  val rowsB: Int = 2,
  val colsB: Int = 2,
  val gridB: List<List<String>> = listOf(listOf("1", "5"), listOf("-2", "0")),
  val selectedOperation: MatrixOperation = MatrixOperation.ADD,
  val calculationResult: CalculationResult = CalculationResult.Idle,
  val highlightedResultCell: Pair<Int, Int>? = null,
  val focusedMatrixTarget: String = "A",
  val focusedRow: Int = 0,
  val focusedCol: Int = 0,
  // Tab 3: Quiz state
  val quizPhase: QuizPhase = QuizPhase.INTRO,
  val currentQuestionIndex: Int = 0,
  val selectedMcAnswers: Map<Int, Int> = emptyMap(),
  val shortAnswers: Map<Int, String> = emptyMap(),
  val quizSummary: QuizSummary? = null,
  val bestScore: Int? = null,
  val quizAttempts: Int = 0,
)

class MatriksViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(MatriksUiState())
  val uiState: StateFlow<MatriksUiState> = _uiState.asStateFlow()

  val quizQuestions = QuizBank.questions

  init {
    computeCurrentOperation()
  }

  fun selectTab(tab: AppTab) {
    _uiState.update { it.copy(currentTab = tab) }
  }

  // --- Tab 1: Beranda Concept Explorer ---
  fun selectConceptCell(row: Int, col: Int) {
    _uiState.update { it.copy(selectedConceptRow = row, selectedConceptCol = col) }
  }

  fun setConceptMulDemoValid(valid: Boolean) {
    _uiState.update { it.copy(conceptMulDemoValid = valid) }
  }

  // --- Tab 2: Calculator Actions ---
  fun updateDimensionsA(newRows: Int, newCols: Int) {
    val clampedR = newRows.coerceIn(1, 4)
    val clampedC = newCols.coerceIn(1, 4)
    _uiState.update { state ->
      val resized = MatrixEngine.resizeTextGrid(state.gridA, clampedR, clampedC)
      state.copy(
        rowsA = clampedR,
        colsA = clampedC,
        gridA = resized,
        focusedRow = state.focusedRow.coerceIn(0, clampedR - 1),
        focusedCol = state.focusedCol.coerceIn(0, clampedC - 1),
      )
    }
    computeCurrentOperation()
  }

  fun updateDimensionsB(newRows: Int, newCols: Int) {
    val clampedR = newRows.coerceIn(1, 4)
    val clampedC = newCols.coerceIn(1, 4)
    _uiState.update { state ->
      val resized = MatrixEngine.resizeTextGrid(state.gridB, clampedR, clampedC)
      state.copy(
        rowsB = clampedR,
        colsB = clampedC,
        gridB = resized,
        focusedRow = state.focusedRow.coerceIn(0, clampedR - 1),
        focusedCol = state.focusedCol.coerceIn(0, clampedC - 1),
      )
    }
    computeCurrentOperation()
  }

  fun setFocusedCell(matrixId: String, row: Int, col: Int) {
    _uiState.update {
      it.copy(focusedMatrixTarget = matrixId, focusedRow = row, focusedCol = col)
    }
  }

  fun updateCellA(row: Int, col: Int, rawInput: String) {
    val sanitized = MatrixEngine.sanitizeSignedIntInput(rawInput)
    _uiState.update { state ->
      val updated =
        state.gridA.mapIndexed { r, rowList ->
          if (r == row) rowList.mapIndexed { c, old -> if (c == col) sanitized else old }
          else rowList
        }
      state.copy(
        gridA = updated,
        focusedMatrixTarget = "A",
        focusedRow = row,
        focusedCol = col,
      )
    }
    computeCurrentOperation()
  }

  fun updateCellB(row: Int, col: Int, rawInput: String) {
    val sanitized = MatrixEngine.sanitizeSignedIntInput(rawInput)
    _uiState.update { state ->
      val updated =
        state.gridB.mapIndexed { r, rowList ->
          if (r == row) rowList.mapIndexed { c, old -> if (c == col) sanitized else old }
          else rowList
        }
      state.copy(
        gridB = updated,
        focusedMatrixTarget = "B",
        focusedRow = row,
        focusedCol = col,
      )
    }
    computeCurrentOperation()
  }

  fun toggleFocusedCellSign() {
    _uiState.update { state ->
      if (state.focusedMatrixTarget == "A") {
        val r = state.focusedRow.coerceIn(0, state.rowsA - 1)
        val c = state.focusedCol.coerceIn(0, state.colsA - 1)
        val toggled = MatrixEngine.toggleSign(state.gridA[r][c])
        val updated =
          state.gridA.mapIndexed { ri, rowList ->
            if (ri == r) rowList.mapIndexed { ci, old -> if (ci == c) toggled else old }
            else rowList
          }
        state.copy(gridA = updated)
      } else {
        val r = state.focusedRow.coerceIn(0, state.rowsB - 1)
        val c = state.focusedCol.coerceIn(0, state.colsB - 1)
        val toggled = MatrixEngine.toggleSign(state.gridB[r][c])
        val updated =
          state.gridB.mapIndexed { ri, rowList ->
            if (ri == r) rowList.mapIndexed { ci, old -> if (ci == c) toggled else old }
            else rowList
          }
        state.copy(gridB = updated)
      }
    }
    computeCurrentOperation()
  }

  fun randomizeMatrices() {
    _uiState.update { state ->
      val randA = MatrixEngine.createRandomMatrix(state.rowsA, state.colsA)
      val randB = MatrixEngine.createRandomMatrix(state.rowsB, state.colsB)
      state.copy(
        gridA = randA.values.map { row -> row.map { it.toString() } },
        gridB = randB.values.map { row -> row.map { it.toString() } },
      )
    }
    computeCurrentOperation()
  }

  fun resetMatrices() {
    _uiState.update { state ->
      state.copy(
        gridA = List(state.rowsA) { List(state.colsA) { "0" } },
        gridB = List(state.rowsB) { List(state.colsB) { "0" } },
      )
    }
    computeCurrentOperation()
  }

  fun selectOperationAndCompute(operation: MatrixOperation) {
    _uiState.update { it.copy(selectedOperation = operation, highlightedResultCell = null) }
    computeCurrentOperation()
  }

  fun matchDimensionsForCurrentOperation() {
    _uiState.update { state ->
      when (state.selectedOperation) {
        MatrixOperation.ADD,
        MatrixOperation.SUBTRACT -> {
          val resizedB = MatrixEngine.resizeTextGrid(state.gridB, state.rowsA, state.colsA)
          state.copy(rowsB = state.rowsA, colsB = state.colsA, gridB = resizedB)
        }
        MatrixOperation.MULTIPLY -> {
          val newRowsB = state.colsA
          val resizedB = MatrixEngine.resizeTextGrid(state.gridB, newRowsB, state.colsB)
          state.copy(rowsB = newRowsB, gridB = resizedB)
        }
      }
    }
    computeCurrentOperation()
  }

  fun highlightResultCell(row: Int, col: Int) {
    _uiState.update { state ->
      val current = state.highlightedResultCell
      val next = if (current == row to col) null else row to col
      state.copy(highlightedResultCell = next)
    }
  }

  fun computeCurrentOperation() {
    val state = _uiState.value
    val matA = MatrixEngine.parseTextGrid(state.gridA, state.rowsA, state.colsA)
    val matB = MatrixEngine.parseTextGrid(state.gridB, state.rowsB, state.colsB)
    val result = MatrixEngine.validateAndCompute(matA, matB, state.selectedOperation)
    _uiState.update {
      it.copy(
        calculationResult = result,
        highlightedResultCell =
          if (result is CalculationResult.Success) {
            it.highlightedResultCell?.takeIf { (r, c) ->
              r < result.resultMatrix.rows && c < result.resultMatrix.cols
            } ?: (0 to 0)
          } else null,
      )
    }
  }

  // --- Tab 3: Quiz Actions ---
  fun startQuiz() {
    _uiState.update {
      it.copy(
        quizPhase = QuizPhase.ACTIVE,
        currentQuestionIndex = 0,
        selectedMcAnswers = emptyMap(),
        shortAnswers = emptyMap(),
        quizSummary = null,
      )
    }
  }

  fun returnToQuizIntro() {
    _uiState.update { it.copy(quizPhase = QuizPhase.INTRO) }
  }

  fun goToQuestion(index: Int) {
    _uiState.update {
      it.copy(currentQuestionIndex = index.coerceIn(0, quizQuestions.lastIndex))
    }
  }

  fun selectMultipleChoiceAnswer(questionId: Int, optionIndex: Int) {
    _uiState.update { state ->
      state.copy(selectedMcAnswers = state.selectedMcAnswers + (questionId to optionIndex))
    }
  }

  fun updateShortAnswer(questionId: Int, input: String) {
    val sanitized = MatrixEngine.sanitizeSignedIntInput(input)
    _uiState.update { state ->
      state.copy(shortAnswers = state.shortAnswers + (questionId to sanitized))
    }
  }

  fun toggleShortAnswerSign(questionId: Int) {
    _uiState.update { state ->
      val current = state.shortAnswers[questionId].orEmpty()
      val toggled = MatrixEngine.toggleSign(current)
      state.copy(shortAnswers = state.shortAnswers + (questionId to toggled))
    }
  }

  fun submitQuiz() {
    val state = _uiState.value
    val resultMap = mutableMapOf<Int, Boolean>()
    var correctCount = 0

    quizQuestions.forEach { q ->
      val isCorrect =
        when (q.type) {
          QuestionType.MULTIPLE_CHOICE -> {
            state.selectedMcAnswers[q.id] == q.correctOptionIndex
          }
          QuestionType.SHORT_ANSWER -> {
            val raw = state.shortAnswers[q.id]?.trim().orEmpty()
            val expected = q.correctShortAnswer?.trim().orEmpty()
            val userNum = raw.toIntOrNull()
            val expectedNum = expected.toIntOrNull()
            if (userNum != null && expectedNum != null) userNum == expectedNum
            else raw.equals(expected, ignoreCase = true)
          }
        }
      resultMap[q.id] = isCorrect
      if (isCorrect) correctCount++
    }

    val score = (correctCount * 100) / quizQuestions.size
    val weakTopics =
      quizQuestions
        .filter { resultMap[it.id] == false }
        .map { it.category }
        .distinct()

    val summary =
      QuizSummary(
        score = score,
        correctCount = correctCount,
        totalQuestions = quizQuestions.size,
        isCompetent = score >= 75,
        weakTopics = weakTopics,
        questionCorrectMap = resultMap,
      )

    _uiState.update {
      it.copy(
        quizPhase = QuizPhase.RESULT,
        quizSummary = summary,
        bestScore = maxOf(it.bestScore ?: 0, score),
        quizAttempts = it.quizAttempts + 1,
      )
    }
  }
}
