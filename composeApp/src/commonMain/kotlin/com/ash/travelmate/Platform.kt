package com.ash.travelmate

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform