package com.example.militaryincident

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.militaryincident.data.Incident


@Composable
fun AppNavHost(navController: NavHostController, viewModel: IncidentViewModel) {
    NavHost(navController = navController, startDestination = "dashboard") {
//        composable("home") {
//            HomeScreen(navController)
//        }
        composable("logIncident") {
            LogIncidentScreen(navController, viewModel)
        }
        composable("viewIncidents") {
            ViewIncidentsScreen(navController, viewModel)
        }
        composable("editIncident") {
            val incident = navController.previousBackStackEntry?.savedStateHandle?.get<Incident>("editIncident")
            if (incident != null) {
                EditIncidentScreen(navController, viewModel, incident)
            }
        }
        composable("dashboard") {
            DashboardScreen(navController, viewModel)
        }



    }
}
