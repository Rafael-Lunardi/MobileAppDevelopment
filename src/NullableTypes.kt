import kotlin.random.Random

fun getNum(): Int? {
    val random = Random.nextInt(10)
    return if (random < 5) random else null
}

fun randomElement(listOfStrings: List<String>): String? {
    if (listOfStrings.size > 0) {
        return listOfStrings.random()
    } else {
        return null
    }
}

fun main() {
    val words1: List<String> = listOf("mobile", "application", "development")
    val words2: List<String> = listOf()
    var randElemVar: String?
    var firstTwo: String
   if (Math.random() < .5) {
       randElemVar = randomElement(words1)
   } else {
       randElemVar = randomElement(words2)
   }

    println(randElemVar)
    println(randElemVar?.length)

    if (randElemVar != null) {
        firstTwo = randElemVar.substring(0, 2)
    } else {
        firstTwo = "none"
    }
    println(firstTwo)
}