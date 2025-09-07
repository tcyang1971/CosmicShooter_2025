package tw.edu.pu.csim.tcyang.cosmicshooter

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun GameScreen() {

    //var msg by remember { mutableStateOf("宇宙射手2D遊戲") }
    val gameViewModel:GameViewModel =  viewModel()
    val msg = "宇宙射手2D遊戲，您的成績為 ${gameViewModel.score} 分"

    //取得螢幕寬度與高度px
    val configuration = LocalConfiguration.current
    val density = LocalDensity.current
    val screenWidthPx = with(density) { configuration.screenWidthDp.dp.toPx().toInt() }
    val screenHeightPx = with(density) { configuration.screenHeightDp.dp.toPx().toInt() }

    val backgroundX1 = gameViewModel.backgroundX1
    val backgroundX2 = gameViewModel.backgroundX2

    // 取得憤怒鳥圖片實際大小birdBitmap.width 及 birdBitmap.height
    val context = LocalContext.current
    val birdBitmap =
        ImageBitmap.imageResource(context.resources, R.drawable.bird0)

    val birdX = gameViewModel.birdX
    val birdY = gameViewModel.birdY
    val birdNo = gameViewModel.birdNo
    val birdPictures = listOf(R.drawable.bird0,
        R.drawable.bird1, R.drawable.bird2, R.drawable.bird3)

    // 觸控初始值設為負數，表示未觸控
    var touchX by remember { mutableStateOf(-1) }
    var touchY by remember { mutableStateOf(-1) }
    // 將 100.dp 轉換為像素(設定射擊圖示寬度與高度均為100.dp)
    val shootImageSizePx = with(density) { 100.dp.toPx().toInt() }

    LaunchedEffect(Unit) {
        //第一次載入時，進行物件初始化
        gameViewModel.initObject(screenWidthPx, screenHeightPx,
            birdBitmap.width, birdBitmap.height)

    }

    Image(
        painter = painterResource(id = R.drawable.background),
        contentDescription = "背景圖",
        contentScale = ContentScale.FillBounds, //縮放符合螢幕寬度
        modifier = Modifier.fillMaxSize()
            .offset { IntOffset(backgroundX1, 0) }
    )

    Image(
        painter = painterResource(id = R.drawable.background),
        contentDescription = "背景圖2",
        contentScale = ContentScale.FillBounds, //縮放符合螢幕寬度
        modifier = Modifier.fillMaxSize()
            .offset { IntOffset(backgroundX2, 0) }
    )

    Box( modifier = Modifier.fillMaxSize()
        .pointerInput(Unit) {
            // 偵測點擊手勢
            detectTapGestures { offset ->
                // 將 dp 座標轉換為 int，以便與憤怒鳥的座標進行比較
                touchX = offset.x.toInt()
                touchY = offset.y.toInt()

                //檢查是否命中
                gameViewModel.onTouch(touchX, touchY)
            }
        }

    ){
        Image(
            painter = painterResource(birdPictures[birdNo]),
            contentDescription = "憤怒鳥",
            modifier = Modifier.offset { IntOffset(birdX, birdY) }
        )

        //射擊圖片，設定寬度與高度均為100.dp
        Image(
            painter = painterResource(R.drawable.shoot),
            contentDescription = "射擊",
            modifier = Modifier
                .offset {
                    IntOffset(touchX - shootImageSizePx / 2, touchY - shootImageSizePx / 2)
                }
                .size(100.dp, 100.dp) // 設定大小100.dp
        )


        Row(
            modifier = Modifier.fillMaxWidth()
                .background(Color(0x80FFFFFF)),  // 80%透明白色背景
            horizontalArrangement = Arrangement.Center
        ) {
            Text(text = msg, fontSize = 20.sp)
        }
    }
}