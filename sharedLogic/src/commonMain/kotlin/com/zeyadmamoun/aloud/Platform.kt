package com.zeyadmamoun.aloud

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
