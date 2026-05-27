package br.com.github.augustotomaselli.GS.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.github.augustotomaselli.GS.ui.screens.*

@Composable
fun GlobalSolutionApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("intro") { IntroScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("details") { DetailsScreen(navController) }
        composable("profile") { ProfileScreen(navController) }
        composable("mission") { MissionScreen(navController) } // 4ª Tela para o requisito
    }
}