fun cutStrings(strList: List<String>, len: Int): MutableList<String> {
    var outPutString = mutableListOf<String>()
    for (item in strList){
       if (len > item.length){
           outPutString.add(item)
       } else {
           outPutString.add(item.substring(0, len))
       }
    }
return outPutString
}

fun ticketPrice(age: Int, isMonday: Boolean = false): Int {
    when {
        age in 1..12 -> return 15
        age in 13..60 && isMonday -> return 25
        age in 13..60 -> return 30
        age > 60 -> return 20
        else -> return -1
    }
}

fun textbox(
    text: String = "", // empty string
    font: String = "Arial",
    color: String = "Black",
    fontSize: Double = 14.0,
    maxLines: Int = 1
): Unit {
    println("-----------------------------")
    println("| $text")
    println("-----------------------------")
    println("| $font in size $fontSize")
    println("| color: $color, max lines: $maxLines")
    println("-----------------------------")
    println() // blank line
}


fun main() {
    textbox("Here is some text", "courier", "red", 12.5, 2)
    textbox("", "courier", "red", 12.5, 2)
    textbox("Here is some text", "courier", "red", 12.5, 2)
    textbox("Here is some text", "courier", "red", 12.5, 2)
}