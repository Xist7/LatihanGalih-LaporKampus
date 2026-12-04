package com.example.galih_laporkampus.latihan.ukurwaktu

import com.example.galih_laporkampus.data.ambilLaporan
import com.example.galih_laporkampus.data.ambilRiwayat
import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val bersamaan = measureTimeMillis {
        val a = async { ambilLaporan(7) }
        val b = async { ambilRiwayat(7) }
        a.await(); b.await()
    }
    val berurutan = measureTimeMillis {
        ambilLaporan(7)
        ambilRiwayat(7)
    }
    println("Bersamaan: $bersamaan ms")
    println("Berurutan: $berurutan ms")
}