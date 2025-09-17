import kotlin.random.Random

fun randomString(): String? {
    val rand = Random.nextInt(10)
    return if (rand < 5) {
        "not a null string!"
    } else {
        null
    }
}

fun doubler(num: Int?): Int? {
    val doubled = 0
    if (num != null) {
        val doubled = num*2
        return doubled
    } else  return null
}

fun firstTwoLetters(word: String?): String {

    if ((word?.length ?: 1) > 2){
        return word?.take(2) ?: ""
    } else {
        return word ?: ""
    }
}

fun stringLengths(strList: List<String?>): MutableList<Int>? {
    var sizeOfLists = mutableListOf<Int>()

    if (strList.isEmpty()) {
        return null
    } else {
        for (item in strList) {
            sizeOfLists.add(item?.length ?: -1)
        }
    }
    return sizeOfLists
}

fun main() {
    val strings1: List<String?> = listOf("what", null, "is", "going", null, "on?")
    val strings2: List<String?> = listOf("what", "is", "going", "on?", "", "!")
    val strings3: List<String?> = listOf(null, null, null)
    val strings4: List<String?> = listOf()
    val result1: MutableList<Int>? = stringLengths(strings1)
    val result2: MutableList<Int>? = stringLengths(strings2)
    val result3: MutableList<Int>? = stringLengths(strings3)
    val result4: MutableList<Int>? = stringLengths(strings4)
    println(result1)
    println(result2)
    println(result3)
    println(result4)
}
