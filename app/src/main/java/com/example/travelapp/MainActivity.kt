package com.example.travelapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.travelapp.ui.screens.DetailScreen
import com.example.travelapp.ui.screens.HomeScreen
import com.example.travelapp.ui.screens.IntroductionScreen
import com.example.travelapp.ui.theme.TravelAppTheme
import com.example.travelapp.viewmodel.TravelViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TravelAppTheme {
                TravelApp()
            }
        }
    }
}

sealed class Screen {
    object Intro : Screen()
    object Home : Screen()
    object Detail : Screen()
}

@Composable
fun TravelApp(viewModel: TravelViewModel = viewModel()) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Intro) }
    val destinations by viewModel.destinations.collectAsState()
    val selectedDestination by viewModel.selectedDestination.collectAsState()

    when (currentScreen) {
        is Screen.Intro -> {
            IntroductionScreen {
                currentScreen = Screen.Home
            }
        }
        is Screen.Home -> {
            HomeScreen(
                destinations = destinations,
                onDestinationClick = { destination ->
                    viewModel.selectDestination(destination)
                    currentScreen = Screen.Detail
                }
            )
        }
        is Screen.Detail -> {
            selectedDestination?.let { destination ->
                DetailScreen(
                    destination = destination,
                    onBackClick = {
                        currentScreen = Screen.Home
                    }
                )
            }
        }
    }
}
