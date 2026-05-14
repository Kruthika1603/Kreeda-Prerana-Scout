package com.example.talenttrail.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.talenttrail.ui.DashboardScreen
import com.example.talenttrail.ui.screens.SimpleScreen
import com.example.talenttrail.ui.screens.AddAthleteScreen
import com.example.talenttrail.ui.screens.AthleteListScreen
import com.example.talenttrail.ui.screens.PerformanceTrackerScreen
import com.example.talenttrail.ui.screens.LeaderboardScreen   // ✅ IMPORTANT
import com.example.talenttrail.ui.screens.BatchEntryScreen
import com.example.talenttrail.ui.screens.LoginScreen
import com.example.talenttrail.ui.screens.RegisterScreen
import com.google.firebase.auth.FirebaseAuth


@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = if (
            FirebaseAuth.getInstance().currentUser != null
        ) {
            "dashboard"
        } else {
            "login"
        }
    ) {

        composable("dashboard") {
            DashboardScreen(navController)
        }

        composable("add") {
            AddAthleteScreen()
        }

        composable("athletes") {
            AthleteListScreen()
        }

        composable("tracker") {
            PerformanceTrackerScreen()
        }

        // ✅ FIXED: REAL LEADERBOARD SCREEN
        composable("leaderboard") {
            LeaderboardScreen()
        }

        composable("batch") {
            BatchEntryScreen()
        }

        composable("badges") {
            SimpleScreen("Badges Coming Soon")
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }
    }
}