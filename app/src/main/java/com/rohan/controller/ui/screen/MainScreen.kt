package com.rohan.controller.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rohan.controller.ui.screen.connectionScreen.ConnectionScreen
import com.rohan.controller.ui.screen.controllerScreen.Screen

@Composable
fun MainScreen() {
    Surface(modifier = Modifier.fillMaxSize()) {
        val navController = rememberNavController()
        NavHost(navController, startDestination = "home"){
           composable("home"){
               ConnectionScreen(){
                   navController.navigate("controller"){
                       popUpTo("home"){inclusive = true}
                   }
               }
           }
            composable("controller"){
                Screen()
            }
        }
    }
}