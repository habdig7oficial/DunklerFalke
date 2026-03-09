package com.aquilax.dunkler_falk


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter

import dunklerfalke.composeapp.generated.resources.Res
import dunklerfalke.composeapp.generated.resources.compose_multiplatform


@Composable
//@PreviewParameter(BiometricManager::class)
fun App(biometricPrompt: BiometricManager) {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        //val authResult by biometricPrompt.promptResult.collectAsState(initial = null)


        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            //Text("Hello " + Home().platform.name)
            Button(onClick = {
                biometricPrompt.showBiometricPrompt("Hello", "World")
            }){
                Text("Biometric Prompt")
            }
        }
    }
}