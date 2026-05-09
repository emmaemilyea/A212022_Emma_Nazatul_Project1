package com.example.a212022_emma_nazatul_project1

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a212022_emma_nazatul_project1.ui.StartScreen
import com.example.a212022_emma_nazatul_project1.ui.EcoTipsScreen
import com.example.a212022_emma_nazatul_project1.ui.AddItemScreen
import com.example.a212022_emma_nazatul_project1.ui.AnalyticsScreen
import com.example.a212022_emma_nazatul_project1.ui.SummaryScreen
import com.example.a212022_emma_nazatul_project1.ui.GrocerlystViewModel

//Define the Route Names
enum class GrocerlystScreen {
    Start,
    AddItem,
    Summary,
    EcoTips,
    Analytics
}

@Composable
fun GrocerlystApp(
    viewModel: GrocerlystViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    // collect the state from ViewModel so the UI stays in sync
    val uiState by viewModel.uiState.collectAsState()

    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = GrocerlystScreen.Start.name,
            modifier = Modifier.padding(innerPadding)
        ) {

            // -- SCREEN 1: DASHBOARD --
            composable(route = GrocerlystScreen.Start.name) {
                StartScreen(
                    uiState = uiState,
                    onNextButtonClicked = {
                        navController.navigate(GrocerlystScreen.AddItem.name)
                    },
                    onEcoTipsClicked = {
                        navController.navigate(GrocerlystScreen.EcoTips.name)
                    },
                    // THIS WAS THE MISSING PIECE:
                    onAnalyticsClicked = {
                        navController.navigate(GrocerlystScreen.Analytics.name)
                    }
                )
            }

            // -- SCREEN 2: ADD ITEM FORM --
            composable(route = GrocerlystScreen.AddItem.name) {
                AddItemScreen(
                    uiState = uiState,
                    onNameChange = { viewModel.updateItemName(it) },
                    onPriceChange = { viewModel.updateItemPrice(it) },
                    onNextButtonClicked = {
                        viewModel.saveItem()
                        navController.navigate(GrocerlystScreen.Summary.name)
                    },
                    onCancelButtonClicked = {
                        navController.navigateUp()
                    }
                )
            }

            // -- SCREEN 3: SUMMARY --
            composable(route = GrocerlystScreen.Summary.name) {
                SummaryScreen(
                    uiState = uiState,
                    onStartOverButtonClicked = {
                        viewModel.resetForNextItem()
                        navController.popBackStack(GrocerlystScreen.Start.name, inclusive = false)
                    },
                    onDismissMessage = { viewModel.dismissToast() }
                )
            }

            // -- SCREEN 4: ECO TIPS --
            composable(route = GrocerlystScreen.EcoTips.name) {
                EcoTipsScreen(
                    onListsClicked = { navController.navigate(GrocerlystScreen.Start.name) },
                    // Updated this to match your Analytics screen name
                    onAnalyticsClicked = { navController.navigate(GrocerlystScreen.Analytics.name) }
                )
            }

            // -- SCREEN 5: ANALYTICS (CHARTS) --
            composable(route = GrocerlystScreen.Analytics.name) {
                AnalyticsScreen(
                    uiState = uiState,
                    onListsClicked = { navController.navigate(GrocerlystScreen.Start.name) },
                    onEcoTipsClicked = { navController.navigate(GrocerlystScreen.EcoTips.name) }
                )
            }
        }
    }
}