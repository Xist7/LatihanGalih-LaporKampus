package com.example.galih_laporkampus

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource

import galihlaporkampus.shared.generated.resources.Res
import galihlaporkampus.shared.generated.resources.compose_multiplatform
import androidx.compose.runtime.Composable
import com.example.galih_laporkampus.data.buatDaftarUji200
import com.example.galih_laporkampus.ui.LayarDaftar
import com.example.galih_laporkampus.data.PenyimpananLaporan
import com.example.galih_laporkampus.model.Laporan
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.galih_laporkampus.navigation.*
import com.example.galih_laporkampus.ui.LayarDaftar
import com.example.galih_laporkampus.ui.FormLaporanScreen
import androidx.compose.material3.Text

@Composable
fun App() {
    MaterialTheme {
        val nav = rememberNavController()
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = false,
                        onClick = { nav.navigate(RuteBeranda) },
                        icon = { Text("⌂") },
                        label = { Text("Beranda") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { nav.navigate(RuteAsisten) },
                        icon = { Text("A") },
                        label = { Text("Asisten") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { nav.navigate(RuteProfil) },
                        icon = { Text("P") },
                        label = { Text("Profil") }
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda
            ) {
                composable<RuteBeranda> {
                    val semua by PenyimpananLaporan.semua.collectAsState()
                    LayarDaftar(
                        semua = semua,
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        bukaForm = { nav.navigate(RuteForm) }
                    )
                }
                composable<RuteForm> {
                    FormLaporanScreen(
                        selesai = { nav.popBackStack() }
                    )
                }
                composable<RuteDetail> { entry ->
                    val route = entry.toRoute<RuteDetail>()
                    Text("Detail laporan id ${route.id}")
                }
                composable<RuteAsisten> {
                    Text("Halaman Asisten")
                }
                composable<RuteProfil> {
                    Text("Halaman Profil")
                }
            }
        }

    }
}
