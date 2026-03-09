package com.aquilax.dunkler_falk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.fragment.app.FragmentActivity
import java.net.Authenticator


class MainActivity : FragmentActivity() {
    private val prompt by lazy { BiometricManager(this) }
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(prompt)
        }
    }
}


@Preview
@Composable
fun AppAndroidPreview() {
    App(BiometricManager(FragmentActivity()))
}