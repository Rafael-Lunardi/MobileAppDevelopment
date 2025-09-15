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

fun main() {
    val list1 = listOf("happy", "day", "mobile", "app", "development")
    println(cutStrings(list1, 4))
    val list2 = listOf("apples", "bananas", "carrots", "daffodils")
    println(cutStrings(list2, 2))
    val list3 = listOf("a", "b", "c", "d")
    println(cutStrings(list3, 3))
}