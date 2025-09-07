package tw.edu.pu.csim.tcyang.cosmicshooter

import kotlin.math.abs

class Background(val screenWidth:Int) {
    var x1 = 0  //背景圖1_x軸
    var x2 = screenWidth  //背景圖2_x軸

    //捲動背景(2個背景圖縫合，往左移動)
    fun Roll(){
        x1 -= 3
        if (abs(x1) >= screenWidth){ //已經移動整張
            x1 = 0
        }
        x2 = x1 + screenWidth
    }
}