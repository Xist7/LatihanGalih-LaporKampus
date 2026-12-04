package com.example.galih_laporkampus

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
