fun mystery(block: (String, Int) -> String) {
    val result = block("KOTLIN", 3)
    println("the result is $result")
    val result2 = block("ANDROID", 5)
    println("the result is $result2")
    val result3 = block("ANDROID", 15)
    println("the result is $result3")
}

fun main() {
    mystery({str: String, len: Int ->
        if (str.length > len) {
            str.substring(0, len)
        } else {
            str
        }
    })
}

