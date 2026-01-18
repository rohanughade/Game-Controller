package com.rohan.controller.ui.screen.controllerScreen.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun JoyStick(
    modifier: Modifier= Modifier,
    radius: Dp = 80.dp,
    knobRadius:Dp= 35.dp,
    onMoved:(x:Float,y: Float)-> Unit
) {
    val density = LocalDensity.current
    val radiusPx = with(density){radius.toPx()}
    val knobRadiusPx = with(density){knobRadius.toPx()}
    val maxDistance = radiusPx-knobRadiusPx
    var knobPosition by remember { mutableStateOf(Offset.Zero) }
    val strokeWidth=with(density){4.dp.toPx()}
    var center by remember { mutableStateOf(Offset.Zero) }
    LaunchedEffect(radiusPx){
         center = Offset(radiusPx, radiusPx)
    }
    Box(modifier= modifier
        .size(radius * 2)
        .pointerInput(Unit) {
            detectDragGestures(
                onDragStart = {
                    if (center == Offset.Zero) {
                        center = Offset(radiusPx, radiusPx)
                    }
                },
                onDragEnd = {
                    knobPosition = Offset.Zero
                    onMoved(0f, 0f)
                }
            ) { change, dragAmount ->
                change.consume()
                val newPos = knobPosition + dragAmount
                val distance = newPos.getDistance()
                knobPosition = if (distance > maxDistance) {
                    val angle = atan2(newPos.y, newPos.x)
                    Offset(
                        x = cos(angle) * maxDistance,
                        y = sin(angle) * maxDistance
                    )
                } else {
                    newPos

                }

                onMoved(knobPosition.x / maxDistance, knobPosition.y / maxDistance)

            }
        }){
        Canvas(
            modifier = Modifier.matchParentSize()
        ) {
            drawCircle(color = Color.DarkGray.copy(alpha = 0.2f),radius = radiusPx,center = center, style = Stroke(width = strokeWidth))
            drawCircle(
                color = Color.Gray.copy(alpha = 0.5f),
                radius =knobRadius.toPx(),
                center = center+knobPosition
            )

        }

    }

}

