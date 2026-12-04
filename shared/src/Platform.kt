package com.example.capiroise

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
