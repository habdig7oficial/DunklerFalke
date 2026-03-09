package com.aquilax.dunkler_falk

class Home {
    public val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}