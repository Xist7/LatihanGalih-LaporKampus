package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun UjiRotasi() {
    var teksRemember by remember { mutableStateOf("") }
    var teksSaveable by rememberSaveable { mutableStateOf("") }
    val judulState = remember { mutableStateOf("") }
    var judulSaveable by rememberSaveable { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = teksRemember,
            onValueChange = { teksRemember = it },
            label = { Text("remember") }
        )
        OutlinedTextField(
            value = teksSaveable,
            onValueChange = { teksSaveable = it },
            label = { Text("rememberSaveable") }
        )
    }
}