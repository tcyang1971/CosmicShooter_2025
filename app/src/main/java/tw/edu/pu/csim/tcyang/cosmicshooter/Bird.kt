package tw.edu.pu.csim.tcyang.cosmicshooter

class Bird(val screenWidth:Int, val screenHeight:Int,
           val birdWidth:Int, val birdHeight:Int) {
    var no = 0  //第幾張圖
    //預設從螢幕右方中間出現
    var x = screenWidth - birdWidth
    var y = (screenHeight - birdHeight)/2

    //重新設定螢幕右邊，y軸隨機之位置
    fun Reset(){
        x = screenWidth
        y = (0..screenHeight - birdHeight).random()
    }

    fun Fly(){
        //往左，隨機上下飛
        x -= 20
        y += (-30..30).random()

        //飛出螢幕之外，重新出現
        if (x <= 0 || y<=-birdHeight || y>=screenHeight){
            Reset()
        }

        //變換圖片
        no++
        if (no > 3) {no = 0}
    }

    // 判斷觸控點，是否落在憤怒鳥圖片內
    fun handleTouch(touchX: Int, touchY: Int) : Boolean{
        val isHit = touchX >= x && touchX <= x + birdWidth
                && touchY >= y && touchY <= y + birdHeight
        return (isHit)
    }

}
