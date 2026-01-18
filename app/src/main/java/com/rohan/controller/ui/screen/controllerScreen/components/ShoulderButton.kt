import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rohan.controller.data.GamePadClient

@Composable
fun ShoulderButton(tilt: Float,buttonId: Int,sendShoulderButton:(id:Int,buttonId: Int,isDown: Boolean)-> Unit) {
       Column(modifier = Modifier.graphicsLayer { rotationZ = tilt }) {

            HalfPillButton(
                text = "A",
                isTop = true,
                color = Color.Red
            ) {
               sendShoulderButton(buttonId,1,it)
            }

            Spacer(Modifier.height(5.dp))

            HalfPillButton(
                text = "B",
                isTop = false,
                color = Color.Blue
            ) {
                sendShoulderButton(buttonId,0,it)
            }
        }
    }


@Composable
fun HalfPillButton(
    text: String,
    isTop: Boolean,
    color: Color,
    width: Dp = 60.dp,
    height: Dp = 55.dp,
    onClick: (Boolean) -> Unit
) {
    val shape = if (isTop) RoundedCornerShape(topStart = (width/2), topEnd = (width/2))
    else RoundedCornerShape(bottomStart = (width/2), bottomEnd = (width/2))

    Box(
        modifier = Modifier
            .size(width, height)
            .clip(shape)
            .background(color)
            .customClick(isTop, onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.White, modifier = Modifier.graphicsLayer { rotationZ = -45f })
    }
}

fun Modifier.customClick(
    isTop: Boolean,
    onPressable:(Boolean)-> Unit
)=this.pointerInput(Unit){
    detectTapGestures (
        onPress={offset->
            val w = size.width
            val h = size.height
            val radius= w/2

            val circleCenter = if (isTop) radius else h-radius
            val dx = offset.x - radius
            val dy = offset.y - circleCenter

            val inCircle = ((dx*dx)+(dy*dy))<=(radius*radius)

            val inSquare = if (isTop) offset.y>radius else offset.y<=h-radius

            if (inSquare || inCircle){
                onPressable(true)
                try {
                    tryAwaitRelease()
                }finally {
                    onPressable(false)
                }

            }


        }
    )



    }
