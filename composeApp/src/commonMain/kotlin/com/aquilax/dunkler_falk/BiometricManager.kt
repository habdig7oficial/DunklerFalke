package com.aquilax.dunkler_falk

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow

expect open class BiometricManager{
    val result: Flow<BiometricResult>
    fun showBiometricPrompt(title: String, description: String): Unit;
    sealed interface BiometricResult;
}