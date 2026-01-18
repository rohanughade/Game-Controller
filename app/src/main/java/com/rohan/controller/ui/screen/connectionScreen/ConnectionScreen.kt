package com.rohan.controller.ui.screen.connectionScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun ConnectionScreen(toNext:()-> Unit) {
    val viewModel: ConnectionViewModel = hiltViewModel()
    val isHandShakeDone by viewModel.isHandShakeDone.collectAsState()

    LaunchedEffect(isHandShakeDone) {
        if (isHandShakeDone){
            toNext()
        }
    }
    Scaffold() {pading->
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = {viewModel.connect("192.168.0.123")}) {
                Text(text = "Connect")

            }
        }
    }


}