package com.example.galih_laporkampus.latihan.urutanoperator

import com.example.galih_laporkampus.data.pantauStatus
import com.example.galih_laporkampus.model.StatusLaporan
import com.example.galih_laporkampus.model.label
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    pantauStatus(7)

        .map { it.label() }
        .filter { it != "Menunggu petugas" }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }
}
