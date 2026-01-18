package com.rohan.controller.ui.screen.controllerScreen

import ShoulderButton
import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

import androidx.core.view.WindowInsetsControllerCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.rohan.controller.data.GamePadClient
import com.rohan.controller.ui.screen.controllerScreen.components.Cluster
import com.rohan.controller.ui.screen.controllerScreen.components.DPad
import com.rohan.controller.ui.screen.controllerScreen.components.JoyStick
import com.rohan.controller.util.UtilFun.disemberse
import com.rohan.controller.util.UtilFun.enableImmerse
import com.rohan.controller.util.UtilFun.landscapeOrientation
import com.rohan.controller.util.UtilFun.releaseOrientation

@SuppressLint("ContextCastToActivity")
@Composable
fun Screen() {
    val viewModel = hiltViewModel<ControllerViewModel>()
    val activity = LocalContext.current as Activity
    DisposableEffect(Unit) {
        landscapeOrientation(activity)
        enableImmerse(activity)
        onDispose {
            releaseOrientation(activity)
            disemberse(activity)
        }
    }
    Row(modifier = Modifier
        .fillMaxSize()
        .background(Color.Black)
        .padding(vertical = 10.dp, horizontal = 20.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Column(modifier = Modifier.fillMaxHeight(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
            ShoulderButton(tilt = -37f,buttonId = 1){id,btnId,isDown->
                viewModel.sendShoulderButton(id,btnId,isDown)
            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween) {
                DPad(){id,isDown ->
                    viewModel.sendDPad(id,isDown)

                }
                JoyStick(modifier = Modifier.offset(y =70.dp),72.dp,32.dp) { x,y->
                    GamePadClient.sendAxis(1,x,y)
                }
            }

        }
        Column(modifier = Modifier.fillMaxHeight(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
            ShoulderButton(tilt = 37f,buttonId = 0){id,btnId,isDown->
                viewModel.sendShoulderButton(id,btnId,isDown)
            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween) {

                JoyStick(modifier = Modifier.offset(y = 70.dp), 72.dp, 32.dp) { x, y ->
                    viewModel.sendAxis(0, x, y)
                }
                Cluster(){ id,isDown->
                    viewModel.sendButton(id,isDown)
                }
            }


        }
    }


}


