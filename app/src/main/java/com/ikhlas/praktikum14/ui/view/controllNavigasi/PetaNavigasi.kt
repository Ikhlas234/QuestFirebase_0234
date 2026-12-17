package com.ikhlas.praktikum14.ui.view.controllNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ikhlas.praktikum14.ui.view.route.DestinasiDetail
import com.ikhlas.praktikum14.ui.view.route.DestinasiEdit
import com.ikhlas.praktikum14.ui.view.route.DestinasiEntry
import com.ikhlas.praktikum14.ui.view.route.DestinasiHome
import com.ikhlas.praktikum14.ui.view.route.HalamanHome
import com.ikhlas.praktikum14.ui.view.route.EntrySiswaScreen as HalamanEntry
import com.ikhlas.praktikum14.ui.view.route.HalamanDetail
import com.ikhlas.praktikum14.ui.view.route.HalamanEdit

@Composable
fun DataSiswaApp(navController: NavHostController = rememberNavController(), modifier: Modifier = Modifier) {
    HostNavigasi(navController = navController)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(navController = navController, startDestination = DestinasiHome.route, modifier = modifier) {
        composable(DestinasiHome.route) {
            HalamanHome(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = { 
                    navController.navigate("${DestinasiDetail.route}/$it") 
                }
            )
        }
        composable(DestinasiEntry.route) {
            HalamanEntry(
                navigateBack = { navController.navigate(DestinasiHome.route) }
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) { type = NavType.IntType })
        ) {
            HalamanDetail(
                navigateBack = { navController.navigateUp() },
                navigateToEditItem = { navController.navigate("${DestinasiEdit.route}/$it") }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) { type = NavType.IntType })
        ) {
            HalamanEdit(
                navigateBack = { navController.navigateUp() }
            )
        }
    }
}
