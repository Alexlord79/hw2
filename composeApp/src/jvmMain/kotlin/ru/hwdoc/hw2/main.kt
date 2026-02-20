package ru.hwdoc.hw2

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "hw2",
    ) {
        App()
    }
}