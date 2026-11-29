package com.example

import com.example.data.QuizBank
import com.example.domain.MatrixEngine
import com.example.model.CalculationResult
import com.example.model.MatrixData
import com.example.model.MatrixOperation
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun addition_sameDimensions_returnsCorrectMatrixAndSteps() {
    val a = MatrixData(2, 2, listOf(listOf(3, -4), listOf(0, 5)))
    val b = MatrixData(2, 2, listOf(listOf(-2, 7), listOf(6, -5)))
    val res = MatrixEngine.validateAndCompute(a, b, MatrixOperation.ADD)
    assertTrue(res is CalculationResult.Success)
    val success = res as CalculationResult.Success
    assertEquals(listOf(listOf(1, 3), listOf(6, 0)), success.resultMatrix.values)
    assertEquals(4, success.steps.size)
  }

  @Test
  fun subtraction_differentDimensions_returnsEducationalError() {
    val a = MatrixData(2, 3, listOf(listOf(1, 2, 3), listOf(4, 5, 6)))
    val b = MatrixData(2, 2, listOf(listOf(1, 2), listOf(3, 4)))
    val res = MatrixEngine.validateAndCompute(a, b, MatrixOperation.SUBTRACT)
    assertTrue(res is CalculationResult.ValidationError)
  }

  @Test
  fun multiplication_validInnerDimensions_computesDotProducts() {
    val a = MatrixData(2, 3, listOf(listOf(1, 0, -2), listOf(3, 2, 1)))
    val b = MatrixData(3, 1, listOf(listOf(4), listOf(-1), listOf(2)))
    val res = MatrixEngine.validateAndCompute(a, b, MatrixOperation.MULTIPLY)
    assertTrue(res is CalculationResult.Success)
    val success = res as CalculationResult.Success
    assertEquals("2 × 1", success.resultMatrix.orderLabel)
    assertEquals(listOf(listOf(0), listOf(12)), success.resultMatrix.values)
    assertTrue(success.steps[0].expression.contains("(1 · 4)"))
  }

  @Test
  fun multiplication_invalidInnerDimensions_returnsValidationError() {
    val a = MatrixData(2, 3, listOf(listOf(1, 2, 3), listOf(4, 5, 6)))
    val b = MatrixData(2, 3, listOf(listOf(1, 2, 3), listOf(4, 5, 6)))
    val res = MatrixEngine.validateAndCompute(a, b, MatrixOperation.MULTIPLY)
    assertTrue(res is CalculationResult.ValidationError)
  }

  @Test
  fun quizBank_hasTenQuestions() {
    assertEquals(10, QuizBank.questions.size)
  }
}
