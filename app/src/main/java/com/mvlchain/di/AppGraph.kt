package com.mvlchain.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mvlchain.di.repository.NavGraphs
import com.mvlchain.presentation.booking.BookingScreen
import com.mvlchain.presentation.booking.viewmodel.BookingViewModel
import com.mvlchain.presentation.location.LocationsScreen
import com.mvlchain.presentation.map.MapScreen
import com.mvlchain.presentation.sharedViewmodel.MapViewModel
import com.mvlchain.presentation.updateName.UpdateNameScreen
import com.mvlchain.utils.NavRoutes.BOOKING
import com.mvlchain.utils.NavRoutes.LOCATION
import com.mvlchain.utils.NavRoutes.MAP
import com.mvlchain.utils.NavRoutes.UPDATE_NAME

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController, startDestination = MAP, route = NavGraphs.MAP_GRAPH
    ) {

        composable(MAP) { entry ->

            val parentEntry = remember(entry) {
                navController.getBackStackEntry(NavGraphs.MAP_GRAPH)
            }

            val viewModel: MapViewModel = hiltViewModel(parentEntry)

            MapScreen(
                viewModel = viewModel, navController = navController
            )
        }

        composable("$UPDATE_NAME/{type}") { entry ->

            val parentEntry = remember(entry) {
                navController.getBackStackEntry(NavGraphs.MAP_GRAPH)
            }

            val viewModel: MapViewModel = hiltViewModel(parentEntry)

            val type = entry.arguments?.getString("type") ?: "A"

            UpdateNameScreen(
                viewModel = viewModel, navController = navController, type = type
            )
        }

        composable(BOOKING) { entry ->

            val parentEntry = remember(entry) {
                navController.getBackStackEntry(NavGraphs.MAP_GRAPH)
            }

            val viewModel: MapViewModel = hiltViewModel(parentEntry)
            val bookingViewModel: BookingViewModel = hiltViewModel(parentEntry)
            BookingScreen(
                viewModel = viewModel,
                navController = navController,
                bookingViewModel = bookingViewModel
            )
        }

        composable(LOCATION) { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry(NavGraphs.MAP_GRAPH)
            }
            val mapViewModel: MapViewModel = hiltViewModel(parentEntry)
            val viewModel: BookingViewModel = hiltViewModel(parentEntry)
            LocationsScreen(
                navController = navController,
                bookingViewModel = viewModel,
                mapViewModel = mapViewModel
            )
        }
    }
}