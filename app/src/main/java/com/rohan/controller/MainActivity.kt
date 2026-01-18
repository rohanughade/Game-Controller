package com.rohan.controller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.rohan.controller.ui.screen.MainScreen
import com.rohan.controller.ui.screen.controllerScreen.Screen
import com.rohan.controller.ui.theme.ControllerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ControllerTheme {
                MainScreen()
            }
        }
    }
}


