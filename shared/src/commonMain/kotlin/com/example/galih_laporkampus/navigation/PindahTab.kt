package com.example.galih_laporkampus.navigation

import androidx.navigation.NavHostController
import androidx.navigation.NavGraph.Companion.findStartDestination

fun pindahTab(
    nav: NavHostController,
    rute: Any
) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true

        restoreState = true
    }
}