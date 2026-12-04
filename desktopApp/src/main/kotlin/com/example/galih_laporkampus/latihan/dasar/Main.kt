package com.example.galih_laporkampus.latihan.dasar

import com.example.galih_laporkampus.model.*

fun main() {
    val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val b = a.copy(judul = "Proyektor mati total")
    println(a.judul)
    println(b.judul)
    println(a == Laporan(7, "Proyektor mati", "GKU 1 R201", null))
    println(a.ringkas())
    println(a.status.label())

    println(a.adaFoto())
    println(a.copy(fotoUrl = "foto.jpg").adaFoto())
}