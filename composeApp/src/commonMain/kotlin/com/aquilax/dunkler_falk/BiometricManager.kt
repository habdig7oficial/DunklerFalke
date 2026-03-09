package com.aquilax.dunkler_falk

expect open class BiometricManager{
    fun showBiometricPrompt(title: String, description: String): Unit;

}