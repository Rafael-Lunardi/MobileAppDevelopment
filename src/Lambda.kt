class Rectangle(val len: Int, val wid: Int) {
    fun area(): Int {
        return len * wid
    }
}


fun isNonZero(num: Int, extra: Boolean): Int {
    return if (extra) num + 20 else num + 10
}

fun main() {
    val rect1 = Rectangle(10, 20)
    val rect2 = Rectangle(30, 40)
    var biggerArea: (Rectangle, Rectangle) -> Int = {area1, area2 ->
        if (area1.area() > area2.area()) { area1.area() } else area2.area()
    }

    val invoke = biggerArea(rect1, rect2)
    println(invoke)
}
