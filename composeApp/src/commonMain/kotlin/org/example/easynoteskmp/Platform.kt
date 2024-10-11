package org.example.easynoteskmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform