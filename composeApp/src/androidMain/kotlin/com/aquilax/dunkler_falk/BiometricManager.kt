package com.aquilax.dunkler_falk

import android.app.Activity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
import androidx.biometric.BiometricPrompt
import androidx.fragment.app.FragmentActivity
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

actual open class BiometricManager(
    private val activity: FragmentActivity
){
    private val resChannel = Channel<BiometricResult>()
    public val promptResult = resChannel.receiveAsFlow()

    actual fun showBiometricPrompt(title: String, description: String) {
        val manager = BiometricManager.from(activity)
        val authenticators = BIOMETRIC_STRONG // Only Biometric Auth

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle(title)
            .setDescription(description)
            .setAllowedAuthenticators(authenticators)
            .setConfirmationRequired(true)
            .setNegativeButtonText("Cancel")

        when(manager.canAuthenticate(authenticators)){
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> {
                 resChannel.trySend(BiometricResult.HardwareUnavaliable)
            }
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> {
                resChannel.trySend(BiometricResult.Unsuported)
            }
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED-> {
                resChannel.trySend(BiometricResult.AuthNotSet)
            }
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> {
                resChannel.trySend(BiometricResult.HardwareUnavaliable)
            }
            else -> Unit
        }
        val prompt = BiometricPrompt(
            activity,
            object : BiometricPrompt.AuthenticationCallback(){
                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    resChannel.trySend(BiometricResult.AuthFailed)
                }

                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    resChannel.trySend(BiometricResult.AuthSuccess)
                }

                override fun onAuthenticationError(
                    errorCode: Int,
                    errString: CharSequence
                ) {
                    super.onAuthenticationError(errorCode, errString)
                    resChannel.trySend(BiometricResult.AuthError(errorCode.toString()))
                }
            }
        )
        prompt.authenticate(promptInfo.build())
    }
    sealed interface BiometricResult {
        data object HardwareUnavaliable: BiometricResult
        data object Unsuported: BiometricResult
        data class AuthError(val error: String): BiometricResult
        data object AuthFailed: BiometricResult
        data object AuthSuccess: BiometricResult
        data object AuthNotSet: BiometricResult

    }
}