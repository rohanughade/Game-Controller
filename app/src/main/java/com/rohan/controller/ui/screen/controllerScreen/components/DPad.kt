package com.rohan.controller.ui.screen.controllerScreen.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.rohan.controller.data.GamePadClient
import com.rohan.controller.R

@Composable
fun DPad(sendDpad:(id:Int,isDown: Boolean)->Unit) {
    Box(modifier = Modifier.size(180.dp)){
        Image(painter = painterResource(id = R.drawable.touch_top), contentDescription = "top",
            modifier = Modifier.clipToBounds().customButtonClick{
               sendDpad(3,it)

            }.size(100.dp).align(
                Alignment.TopCenter))
        Image(painterResource(id = R.drawable.touch_left), contentDescription ="left" ,
            modifier = Modifier.clipToBounds().customButtonClick{
                sendDpad(1,it)
            }.size(100.dp).align(Alignment.CenterStart))
        Image(painter = painterResource(id = R.drawable.touch_right), contentDescription = "right",
            modifier = Modifier.clipToBounds().customButtonClick{
                sendDpad(2,it)
            }.size(100.dp).align(Alignment.CenterEnd))
        Image(painter = painterResource(id = R.drawable.touch_bottom), contentDescription = "bottom",
            modifier = Modifier.clipToBounds().customButtonClick{
               sendDpad(4,it)
            }.size(100.dp).align(Alignment.BottomCenter))
        Box(
            modifier = Modifier
                .size(75.dp)
                .align(Alignment.Center)
                .pointerInput(Unit) {
                    detectTapGestures {
                    }
                }
        )


    }

}

fun Modifier.customButtonClick(onPressStatus:(Boolean)-> Unit)=this.pointerInput(Unit){
    detectTapGestures(
        onPress = {offset ->
            onPressStatus(true)
            try {
                tryAwaitRelease()
            }finally {
                onPressStatus(false)
            }
        }
    )
}