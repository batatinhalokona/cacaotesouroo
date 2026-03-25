package com.example.cacaotesouro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cacaotesouro.ui.theme.CacaotesouroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CacaotesouroTheme {
                CacaotesouroApp()
            }
        }
    }
}

@Composable
fun CacaotesouroApp() {
    val navController = rememberNavController()
    var startTime by remember { mutableStateOf(0L) }
    var elapsedSeconds by remember { mutableStateOf(0L) }

    NavHost(
        navController = navController,
        startDestination = NavRoutes.HOME
    ) {
        composable(NavRoutes.HOME) {
            HomeScreen(onStart = {
                startTime = System.currentTimeMillis()
                navController.navigate(NavRoutes.CLUE_1)
            })
        }
        composable(NavRoutes.CLUE_1) {
            ClueScreen(
                clueNumber = 1,
                clueText = "O que fica mais molhado quanto mais seca?",
                answer = "toalha",
                onNext = { navController.navigate(NavRoutes.CLUE_2) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(NavRoutes.CLUE_2) {
            ClueScreen(
                clueNumber = 2,
                clueText = "O que você coloca num barril para ele ficar mais leve?",
                answer = "buraco",
                onNext = { navController.navigate(NavRoutes.CLUE_3) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(NavRoutes.CLUE_3) {
            ClueScreen(
                clueNumber = 3,
                clueText = "Um homem olha para um retrato e diz:" +
                        "Irmãos e irmãs eu não tenho,Mas o pai desse homem é filho do meu pai,Quem está no retrato? ",
                answer = "o filho",
                onNext = {
                    elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000
                    navController.navigate(NavRoutes.TREASURE) {
                        popUpTo(NavRoutes.HOME) { inclusive = false }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(NavRoutes.TREASURE) {
            TreasureScreen(
                elapsedSeconds = elapsedSeconds,
                onRestart = {
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(NavRoutes.HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}