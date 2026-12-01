package com.yasserdev.sehti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.yasserdev.sehti.ui.SehtiApp
import com.yasserdev.sehti.ui.SehtiViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: SehtiViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SehtiApp(viewModel = viewModel)
        }
    }
}
