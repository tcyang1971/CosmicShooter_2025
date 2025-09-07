package tw.edu.pu.csim.tcyang.cosmicshooter

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {
    var score by mutableStateOf(0)
        private set

    //背景物件，lateinit表示待會再初始化
    lateinit var background: Background
    //背景圖1及背景圖2的x軸座標
    var backgroundX1 by mutableStateOf(0)
        private set
    var backgroundX2 by mutableStateOf(0)
        private set

    //憤怒鳥
    lateinit var bird: Bird
    var birdX by mutableStateOf(0)
        private set
    var birdY by mutableStateOf(0)
        private set
    var birdNo by mutableStateOf(0)
        private set


    // 初始化物件的方法
    fun initObject(screenWidth: Int, screenHeight: Int,
                   birdWidth:Int, birdHeight:Int) {
        background = Background(screenWidth)
        bird = Bird(screenWidth, screenHeight, birdWidth, birdHeight)
    }



    init {
        viewModelScope.launch {
            while (true) {
                delay(40L)  //每0.04秒
                //score++  // 分數加 1

                //背景向左捲動，2張背景圖取得新的x軸座標
                background.Roll()
                backgroundX1 = background.x1
                backgroundX2 = background.x2

                //憤怒鳥飛行
                bird.Fly()
                birdX = bird.x
                birdY = bird.y
                birdNo = bird.no
            }
        }
    }

    //處理觸控射擊
    fun onTouch(x: Int, y: Int) {
        //如果命中，加1分，憤怒鳥重新出現
        if (bird.handleTouch(x, y)) {
            score++
            bird.Reset()
        }
    }

}
