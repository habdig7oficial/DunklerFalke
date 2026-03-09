package com.aquilax.dunkler_falk

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform