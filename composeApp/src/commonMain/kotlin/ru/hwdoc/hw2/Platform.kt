package ru.hwdoc.hw2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform