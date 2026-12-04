package com.example.galih_laporkampus.latihan.sumberpalsu

import com.example.galih_laporkampus.data.SumberLaporanPalsu
import com.example.galih_laporkampus.model.label
import com.example.galih_laporkampus.model.ringkas
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    SumberLaporanPalsu().pantau(7).collect {
        println("${it.ringkas()} -> ${it.status.label()}")
    }
}