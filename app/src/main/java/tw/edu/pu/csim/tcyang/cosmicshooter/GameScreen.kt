package tw.edu.pu.csim.tcyang.cosmicshooter

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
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

    LaunchedEffect(Unit) {
        //第一次載入時，進行物件初始化
        gameViewModel.initObject(screenWidthPx)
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

    Box( modifier = Modifier.fillMaxSize() ){
        Image(
            painter = painterResource(R.drawable.bird0),
            contentDescription = "憤怒鳥",
            modifier = Modifier.offset { IntOffset(1000, 400) }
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