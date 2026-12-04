package com.example.galih_laporkampus.latihan.muatdetail

import com.example.galih_laporkampus.data.muatDetail
import com.example.galih_laporkampus.model.ringkas
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println(muatDetail(7).ringkas())
}