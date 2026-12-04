package com.example.galih_laporkampus.latihan.awaisatubaris

import com.example.galih_laporkampus.data.ambilLaporan
import com.example.galih_laporkampus.data.ambilRiwayat
import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val waktu = measureTimeMillis {
        val a = async { ambilLaporan(7) }.await()
        val b = async { ambilRiwayat(7) }.await()
        println(a.judul)
        println(b)
    }
    println("Satu baris: $waktu ms")
}