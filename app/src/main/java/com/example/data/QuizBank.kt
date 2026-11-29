package com.example.data

import com.example.model.MatrixData
import com.example.model.QuestionType
import com.example.model.QuizQuestion
import com.example.model.TopicCategory

object QuizBank {

  val questions: List<QuizQuestion> =
    listOf(
      QuizQuestion(
        id = 1,
        category = TopicCategory.ORDO_ELEMEN,
        type = QuestionType.MULTIPLE_CHOICE,
        prompt = "Perhatikan matriks P di bawah ini. Berapakah ordo dari matriks P?",
        matrixA =
          MatrixData(
            rows = 3,
            cols = 2,
            values = listOf(listOf(4, -2), listOf(0, 7), listOf(-5, 3)),
          ),
        matrixALabel = "P",
        options = listOf("2 × 3", "3 × 2", "3 × 3", "6 × 1"),
        correctOptionIndex = 1,
        explanation =
          "Ordo matriks dinyatakan sebagai (banyak baris) × (banyak kolom). Matriks P memiliki 3 baris mendatar dan 2 kolom tegak, sehingga ordonya adalah 3 × 2.",
      ),
      QuizQuestion(
        id = 2,
        category = TopicCategory.ORDO_ELEMEN,
        type = QuestionType.SHORT_ANSWER,
        prompt =
          "Diketahui matriks Q di bawah ini. Tentukan nilai elemen q₂₃ (baris ke-2, kolom ke-3)!",
        matrixA =
          MatrixData(
            rows = 2,
            cols = 4,
            values = listOf(listOf(5, -1, 8, 0), listOf(-3, 6, -9, 4)),
          ),
        matrixALabel = "Q",
        correctShortAnswer = "-9",
        explanation =
          "Elemen q₂₃ berada pada baris ke-2 ([-3, 6, -9, 4]) dan kolom ke-3. Jadi, nilai q₂₃ adalah -9.",
      ),
      QuizQuestion(
        id = 3,
        category = TopicCategory.PENJUMLAHAN_PENGURANGAN,
        type = QuestionType.MULTIPLE_CHOICE,
        prompt = "Tentukan hasil penjumlahan matriks A + B berikut:",
        matrixA = MatrixData(2, 2, listOf(listOf(3, -4), listOf(0, 5))),
        matrixALabel = "A",
        matrixB = MatrixData(2, 2, listOf(listOf(-2, 7), listOf(6, -5))),
        matrixBLabel = "B",
        operationSymbol = "+",
        options =
          listOf(
            "[1   3 ; 6   0]",
            "[5   3 ; 6   10]",
            "[1  -11 ; 6   0]",
            "[-6  -28 ; 0  -25]",
          ),
        correctOptionIndex = 0,
        explanation =
          "Jumlahkan setiap elemen seletak:\n• c₁₁ = 3 + (-2) = 1\n• c₁₂ = -4 + 7 = 3\n• c₂₁ = 0 + 6 = 6\n• c₂₂ = 5 + (-5) = 0\nHasilnya adalah matriks baris 1: [1, 3] dan baris 2: [6, 0].",
      ),
      QuizQuestion(
        id = 4,
        category = TopicCategory.PENJUMLAHAN_PENGURANGAN,
        type = QuestionType.SHORT_ANSWER,
        prompt =
          "Jika C = A - B dari kedua matriks berikut, berapakah nilai elemen c₁₂ (baris ke-1, kolom ke-2)?",
        matrixA = MatrixData(2, 2, listOf(listOf(8, -3), listOf(2, 4))),
        matrixALabel = "A",
        matrixB = MatrixData(2, 2, listOf(listOf(5, -7), listOf(-1, 6))),
        matrixBLabel = "B",
        operationSymbol = "-",
        correctShortAnswer = "4",
        explanation =
          "Pada pengurangan C = A - B, elemen c₁₂ = a₁₂ - b₁₂ = (-3) - (-7) = -3 + 7 = 4.",
      ),
      QuizQuestion(
        id = 5,
        category = TopicCategory.PERKALIAN,
        type = QuestionType.MULTIPLE_CHOICE,
        prompt =
          "Diketahui matriks M berordo 2 × 3 dan matriks N berordo 3 × 4. Manakah pernyataan yang benar mengenai perkalian M × N?",
        options =
          listOf(
            "Tidak dapat dikalikan karena baris M ≠ kolom N",
            "Dapat dikalikan, menghasilkan matriks berordo 2 × 4",
            "Dapat dikalikan, menghasilkan matriks berordo 3 × 3",
            "Dapat dikalikan, menghasilkan matriks berordo 4 × 2",
          ),
        correctOptionIndex = 1,
        explanation =
          "Syarat perkalian M(2 × 3) × N(3 × 4): jumlah kolom M (3) sama dengan jumlah baris N (3). Ordo hasilnya mengambil baris M dan kolom N, yaitu 2 × 4.",
      ),
      QuizQuestion(
        id = 6,
        category = TopicCategory.PERKALIAN,
        type = QuestionType.MULTIPLE_CHOICE,
        prompt = "Hitunglah hasil perkalian matriks A × B di bawah ini:",
        matrixA = MatrixData(2, 2, listOf(listOf(2, -1), listOf(3, 0))),
        matrixALabel = "A",
        matrixB = MatrixData(2, 2, listOf(listOf(4, 1), listOf(-2, 5))),
        matrixBLabel = "B",
        operationSymbol = "×",
        options =
          listOf(
            "[8  -1 ; -6   0]",
            "[10  -3 ; 12   3]",
            "[6   3 ; 12   3]",
            "[10   3 ; 12  -3]",
          ),
        correctOptionIndex = 1,
        explanation =
          "Kalikan baris A dengan kolom B:\n• c₁₁ = (2·4) + (-1·-2) = 8 + 2 = 10\n• c₁₂ = (2·1) + (-1·5) = 2 - 5 = -3\n• c₂₁ = (3·4) + (0·-2) = 12 + 0 = 12\n• c₂₂ = (3·1) + (0·5) = 3 + 0 = 3.",
      ),
      QuizQuestion(
        id = 7,
        category = TopicCategory.PERKALIAN,
        type = QuestionType.MULTIPLE_CHOICE,
        prompt = "Tentukan hasil perkalian matriks R (2 × 3) dengan matriks S (3 × 1) berikut:",
        matrixA = MatrixData(2, 3, listOf(listOf(1, 0, -2), listOf(3, 2, 1))),
        matrixALabel = "R",
        matrixB = MatrixData(3, 1, listOf(listOf(4), listOf(-1), listOf(2))),
        matrixBLabel = "S",
        operationSymbol = "×",
        options = listOf("[0 ; 12]", "[8 ; 12]", "[0 ; 16]", "[4 ; 10]"),
        correctOptionIndex = 0,
        explanation =
          "Ordo hasilnya adalah 2 × 1:\n• Baris 1: (1·4) + (0·-1) + (-2·2) = 4 + 0 - 4 = 0\n• Baris 2: (3·4) + (2·-1) + (1·2) = 12 - 2 + 2 = 12\nJadi hasilnya adalah matriks kolom [0 ; 12].",
      ),
      QuizQuestion(
        id = 8,
        category = TopicCategory.PENJUMLAHAN_PENGURANGAN,
        type = QuestionType.SHORT_ANSWER,
        prompt =
          "Diketahui persamaan matriks A + B = C. Berapakah nilai elemen b₂₁ agar persamaan tersebut benar?",
        matrixA = MatrixData(2, 2, listOf(listOf(2, 5), listOf(-4, 1))),
        matrixALabel = "A",
        matrixB = MatrixData(2, 2, listOf(listOf(1, 3), listOf(0, 7))),
        matrixBLabel = "C",
        operationSymbol = "→",
        correctShortAnswer = "4",
        explanation =
          "Perhatikan posisi baris ke-2 kolom ke-1 (indeks 21): a₂₁ + b₂₁ = c₂₁. Diketahui a₂₁ = -4 dan c₂₁ = 0, maka -4 + b₂₁ = 0, sehingga b₂₁ = 4.",
      ),
      QuizQuestion(
        id = 9,
        category = TopicCategory.PENERAPAN_NYATA,
        type = QuestionType.MULTIPLE_CHOICE,
        prompt =
          "Koperasi SMA mencatat stok awal buku tulis dan pulpen di Gudang A & B dalam matriks S. Jika selama seminggu terjual sesuai matriks J, tentukan sisa stok (S - J)!",
        matrixA = MatrixData(2, 2, listOf(listOf(40, 25), listOf(30, 15))),
        matrixALabel = "S",
        matrixB = MatrixData(2, 2, listOf(listOf(18, 10), listOf(12, 15))),
        matrixBLabel = "J",
        operationSymbol = "-",
        options =
          listOf(
            "[22  15 ; 18   0]",
            "[58  35 ; 42  30]",
            "[22  10 ; 18   5]",
            "[12  15 ; 18   0]",
          ),
        correctOptionIndex = 0,
        explanation =
          "Sisa stok dihitung dengan S - J:\n• Baris 1: [40 - 18, 25 - 10] = [22, 15]\n• Baris 2: [30 - 12, 15 - 15] = [18, 0]\nJadi sisa stok buku dan pulpen adalah [22, 15 ; 18, 0].",
      ),
      QuizQuestion(
        id = 10,
        category = TopicCategory.PENERAPAN_NYATA,
        type = QuestionType.MULTIPLE_CHOICE,
        prompt =
          "Sebuah UMKM kue di Makassar memproduksi Paket A (3 kue lapis, 2 jalangkote) dan Paket B (2 kue lapis, 4 jalangkote) yang dinyatakan matriks P. Harga satuan kue lapis Rp5.000 dan jalangkote Rp3.000 (dalam ribuan rupiah) dinyatakan matriks H. Tentukan total biaya Paket A dan Paket B (P × H) dalam ribuan rupiah!",
        matrixA = MatrixData(2, 2, listOf(listOf(3, 2), listOf(2, 4))),
        matrixALabel = "P",
        matrixB = MatrixData(2, 1, listOf(listOf(5), listOf(3))),
        matrixBLabel = "H",
        operationSymbol = "×",
        options = listOf("[21 ; 22]", "[19 ; 24]", "[21 ; 18]", "[15 ; 12]"),
        correctOptionIndex = 0,
        explanation =
          "Hitung perkalian matriks P(2 × 2) × H(2 × 1):\n• Paket A: (3 · 5) + (2 · 3) = 15 + 6 = 21 (Rp21.000)\n• Paket B: (2 · 5) + (4 · 3) = 10 + 12 = 22 (Rp22.000)\nJadi matriks biayanya adalah [21 ; 22].",
      ),
    )
}
