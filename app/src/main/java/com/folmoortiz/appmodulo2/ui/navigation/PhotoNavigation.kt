package com.folmoortiz.appmodulo2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.folmoortiz.appmodulo2.data.model.Destination
import com.folmoortiz.appmodulo2.ui.screens.detail.DetailPage
import com.folmoortiz.appmodulo2.ui.screens.list.ListPage
import com.folmoortiz.appmodulo2.ui.screens.list.ListPageVM

@Composable
fun PhotoNavigation() {
    val navController = rememberNavController()
    val listPageVM: ListPageVM = viewModel()

    NavHost(navController, startDestination = Destination.List.name) {

        composable(Destination.List.name) {
            ListPage(listPageVM) {
                navController.navigate(Destination.Detail.name)
            }
        }

        composable(Destination.Detail.name) {
            DetailPage(listPageVM) {
                navController.navigate(Destination.List.name)
            }
        }
    }
}