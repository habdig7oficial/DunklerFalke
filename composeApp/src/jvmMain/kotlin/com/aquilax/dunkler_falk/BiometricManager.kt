package com.aquilax.dunkler_falk

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow

actual open class BiometricManager(
    private val activity: Int?
){
    actual fun showBiometricPrompt(title: String, description: String) {

    }

    private val resChannel = Channel<BiometricResult>()
    actual val result = resChannel.receiveAsFlow()
    
    actual sealed interface BiometricResult {
        data object HardwareUnavaliable: BiometricResult
        data object Unsuported: BiometricResult
        data class AuthError(val error: String): BiometricResult
        data object AuthFailed: BiometricResult
        data object AuthSuccess: BiometricResult
        data object AuthNotSet: BiometricResult

    }
}

