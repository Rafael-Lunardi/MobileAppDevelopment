fun main() {
    testAverage(80, 90, 70) { t1, t2, t3 ->
        listOf(t1, t2, t3).min()
    }
}

fun testAverage(test1: Int, test2: Int, test3: Int, drop: (Int, Int, Int) -> Int) {
    var sum = test1 + test2 + test3
    println("Your test average without drop is ${sum/3}")
    sum -= drop(test1, test2, 50)
    println("Your new test average is ${sum/2}")
}