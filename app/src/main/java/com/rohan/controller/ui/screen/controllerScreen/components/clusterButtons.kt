package com.rohan.controller.ui.screen.controllerScreen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.rohan.controller.data.GamePadClient


@Composable
fun Cluster(sendButton: (Int, Boolean) -> Unit) {
    Box(modifier = Modifier.size(160.dp)) {

        Box(modifier = Modifier.align(Alignment.TopCenter)) {
            RoundButton("Y", Color(0xFFFFEB3B), 4){id,isDown->
                sendButton(id,isDown)
            }
        }

        Box(modifier = Modifier.align(Alignment.CenterStart)) {
            RoundButton("X", Color(0xFF03A9F4), 3){id,isDown->
                sendButton(id,isDown)
            }
        }

        Box(modifier = Modifier.align(Alignment.CenterEnd)) {
            RoundButton("B", Color(0xFFF44336), 2){id,isDown->
                sendButton(id,isDown)
            }
        }

        Box(modifier = Modifier.align(Alignment.BottomCenter)) {
            RoundButton(
                "A", Color(0xFF4CAF50), 1){id,isDown->
                sendButton(id,isDown)
            }
        }
    }

}

@Composable
fun RoundButton(label: String,color: Color,id: Int,sendButton:(Int, Boolean)-> Unit) {
    Box(modifier = Modifier.size(60.dp)
        .clip(CircleShape)
        .customButtonClick{
            sendButton(id,it)
        }
        .background(Color.White.copy(alpha = 0.18f)),
        contentAlignment = Alignment.Center){
        Text(label,color = color)
    }
}

