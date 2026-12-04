package com.example.pinjemin

import androidx.compose.ui.window.ComposeUIViewController
import com.example.pinjemin.data.DriverFactory

fun MainViewController() = ComposeUIViewController { App(DriverFactory()) }
