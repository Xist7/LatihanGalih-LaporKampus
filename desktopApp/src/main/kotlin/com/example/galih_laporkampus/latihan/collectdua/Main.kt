package com.example.galih_laporkampus.latihan.collectdua

import com.example.galih_laporkampus.data.pantauStatus
import com.example.galih_laporkampus.model.label
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val aliran = pantauStatus(7)

    val total = measureTimeMillis {
        println("Collect pertama:")
        aliran.collect { status ->
            println(status.label())
        }

        println("Collect kedua:")
        aliran.collect { status ->
            println(status.label())
        }
    }
    println("Total: $total ms")
}