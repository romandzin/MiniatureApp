package com.example.miniatureapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform