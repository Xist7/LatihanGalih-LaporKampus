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
@Composable
@Preview
fun App() {
    val semua by PenyimpananLaporan.semua.collectAsState()

    MaterialTheme {
        LayarDaftar(
            semua = semua,
            bukaDetail = { id -> println("Buka detail $id") },
            bukaForm = { println("Buka form") }
        )
    }
}
