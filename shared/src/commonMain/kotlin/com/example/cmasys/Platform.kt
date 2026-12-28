package com.example.cmasys

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform