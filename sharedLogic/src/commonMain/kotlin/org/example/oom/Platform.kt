package org.example.oom

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform