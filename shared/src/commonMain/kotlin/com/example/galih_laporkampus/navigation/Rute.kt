package com.example.galih_laporkampus.navigation
import kotlinx.serialization.Serializable

@Serializable
data object RuteBeranda

@Serializable
data object RuteAsisten

@Serializable
data object RuteProfil

@Serializable
data object RuteForm

@Serializable
data class RuteDetail(val id: Int)