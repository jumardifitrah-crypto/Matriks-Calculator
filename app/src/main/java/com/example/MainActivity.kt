package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.OfflineBolt
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.model.QuizPhase
import com.example.ui.MatriksUiState
import com.example.ui.MatriksViewModel
import com.example.ui.screens.BerandaScreen
import com.example.ui.screens.InfoKaryaScreen
import com.example.ui.screens.KalkulatorScreen
import com.example.ui.screens.KuisScreen
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.MatriksCalculatorTheme
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnEmeraldContainer
import com.example.ui.theme.OnIndigoContainer

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MatriksCalculatorTheme {
        MatriksCalculatorApp()
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatriksCalculatorApp(
  viewModel: MatriksViewModel = viewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()

  // Navigate back to Beranda when pressing Back on secondary tabs (unless Quiz is active/result)
  val handleTabBack =
    uiState.currentTab != AppTab.BERANDA &&
      !(uiState.currentTab == AppTab.KUIS && uiState.quizPhase != QuizPhase.INTRO)
  BackHandler(enabled = handleTabBack) {
    viewModel.selectTab(AppTab.BERANDA)
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 600.dp

    if (useNavRail) {
      Row(modifier = Modifier.fillMaxSize()) {
        NavigationRail(
          containerColor = MaterialTheme.colorScheme.surface,
          windowInsets = WindowInsets.safeDrawing,
        ) {
          Spacer(modifier = Modifier.weight(0.15f))
          AppTab.entries.forEach { tab ->
            val selected = uiState.currentTab == tab
            NavigationRailItem(
              selected = selected,
              onClick = { viewModel.selectTab(tab) },
              icon = {
                Icon(
                  imageVector = tabIcon(tab, selected),
                  contentDescription = tab.label,
                )
              },
              label = { Text(tab.label, maxLines = 1) },
              colors =
                NavigationRailItemDefaults.colors(
                  selectedIconColor = OnIndigoContainer,
                  selectedTextColor = MaterialTheme.colorScheme.primary,
                  indicatorColor = IndigoContainer,
                ),
              modifier = Modifier.testTag("nav_rail_${tab.name}"),
            )
          }
          Spacer(modifier = Modifier.weight(1f))
        }

        Scaffold(
          containerColor = MaterialTheme.colorScheme.background,
          contentWindowInsets = WindowInsets.safeDrawing,
          topBar = { MatriksTopBar(currentTab = uiState.currentTab) },
          modifier = Modifier.weight(1f),
        ) { innerPadding ->
          MatriksTabContent(
            uiState = uiState,
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding),
          )
        }
      }
    } else {
      Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = { MatriksTopBar(currentTab = uiState.currentTab) },
        bottomBar = {
          NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
          ) {
            AppTab.entries.forEach { tab ->
              val selected = uiState.currentTab == tab
              NavigationBarItem(
                selected = selected,
                onClick = { viewModel.selectTab(tab) },
                icon = {
                  Icon(
                    imageVector = tabIcon(tab, selected),
                    contentDescription = tab.label,
                  )
                },
                label = {
                  Text(
                    text = tab.label,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    maxLines = 1,
                  )
                },
                colors =
                  NavigationBarItemDefaults.colors(
                    selectedIconColor = OnIndigoContainer,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = AmberContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  ),
                modifier = Modifier.testTag("nav_tab_${tab.name}"),
              )
            }
          }
        },
      ) { innerPadding ->
        MatriksTabContent(
          uiState = uiState,
          viewModel = viewModel,
          modifier = Modifier.padding(innerPadding),
        )
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MatriksTopBar(currentTab: AppTab) {
  val subtitle =
    when (currentTab) {
      AppTab.BERANDA -> "Konsep Dasar & Materi Interaktif"
      AppTab.KALKULATOR -> "Kalkulator Pintar & Langkah Kerja"
      AppTab.KUIS -> "Latihan Mandiri & Evaluasi"
      AppTab.INFO -> "Profil Pengembang & Panduan"
    }

  CenterAlignedTopAppBar(
    title = {
      Box(contentAlignment = Alignment.Center) {
        androidx.compose.foundation.layout.Column(
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Text(
            text = "Matriks Calculator",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    },
    actions = {
      Surface(
        color = EmeraldContainer,
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.padding(end = 12.dp),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Rounded.OfflineBolt,
            contentDescription = "Mode Offline Aktif",
            tint = EmeraldSuccess,
            modifier = Modifier.size(14.dp),
          )
          Spacer(modifier = Modifier.width(3.dp))
          Text(
            text = "Offline",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = OnEmeraldContainer,
          )
        }
      }
    },
    colors =
      TopAppBarDefaults.centerAlignedTopAppBarColors(
        containerColor = MaterialTheme.colorScheme.surface,
      ),
  )
}

@Composable
private fun MatriksTabContent(
  uiState: MatriksUiState,
  viewModel: MatriksViewModel,
  modifier: Modifier = Modifier,
) {
  Crossfade(
    targetState = uiState.currentTab,
    label = "tabCrossfade",
    modifier = modifier.fillMaxSize(),
  ) { tab ->
    when (tab) {
      AppTab.BERANDA -> {
        BerandaScreen(
          uiState = uiState,
          onSelectConceptCell = viewModel::selectConceptCell,
          onSetMulDemoValid = viewModel::setConceptMulDemoValid,
          onNavigateToCalculator = { viewModel.selectTab(AppTab.KALKULATOR) },
          onNavigateToQuiz = { viewModel.selectTab(AppTab.KUIS) },
        )
      }
      AppTab.KALKULATOR -> {
        KalkulatorScreen(
          uiState = uiState,
          onDimensionsAChange = viewModel::updateDimensionsA,
          onDimensionsBChange = viewModel::updateDimensionsB,
          onFocusCell = viewModel::setFocusedCell,
          onCellAChange = viewModel::updateCellA,
          onCellBChange = viewModel::updateCellB,
          onToggleFocusedSign = viewModel::toggleFocusedCellSign,
          onRandomize = viewModel::randomizeMatrices,
          onReset = viewModel::resetMatrices,
          onSelectOperation = viewModel::selectOperationAndCompute,
          onMatchDimensions = viewModel::matchDimensionsForCurrentOperation,
          onHighlightResultCell = viewModel::highlightResultCell,
        )
      }
      AppTab.KUIS -> {
        KuisScreen(
          uiState = uiState,
          questions = viewModel.quizQuestions,
          onStartQuiz = viewModel::startQuiz,
          onReturnToIntro = viewModel::returnToQuizIntro,
          onGoToQuestion = viewModel::goToQuestion,
          onSelectMcOption = viewModel::selectMultipleChoiceAnswer,
          onShortAnswerChange = viewModel::updateShortAnswer,
          onToggleShortAnswerSign = viewModel::toggleShortAnswerSign,
          onSubmitQuiz = viewModel::submitQuiz,
          onNavigateToBeranda = { viewModel.selectTab(AppTab.BERANDA) },
        )
      }
      AppTab.INFO -> {
        InfoKaryaScreen()
      }
    }
  }
}

private fun tabIcon(tab: AppTab, selected: Boolean): ImageVector =
  when (tab) {
    AppTab.BERANDA -> if (selected) Icons.Rounded.MenuBook else Icons.Outlined.MenuBook
    AppTab.KALKULATOR -> if (selected) Icons.Rounded.Calculate else Icons.Outlined.Calculate
    AppTab.KUIS -> if (selected) Icons.Rounded.Quiz else Icons.Outlined.Quiz
    AppTab.INFO -> if (selected) Icons.Rounded.Person else Icons.Outlined.Person
  }
