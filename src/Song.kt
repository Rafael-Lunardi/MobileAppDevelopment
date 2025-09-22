import javax.lang.model.type.NoType

class Song(
    val title: String,
    val artist: String,
    val yearPublished: Int,
    val userRating: Double
) {
    var playCount: Int = 0

    fun isPopular(): Boolean {
        return (playCount > 100 && userRating > 8.5)
    }

    fun play(count: Int = 1) {
        playCount += count
    }

    fun songInfo(): String {
        return "$title by $artist from $yearPublished rated $userRating played $playCount"
    }

}

class Game(
    val name: String,
    val type: String,
    val publisher: String
){
    var playTime: Int = 0

    fun playGame(hours: Int) {
        playTime += hours
    }

    fun playedYet(): Boolean {
        return (playTime > 0)
    }

    fun advertise(): String {
        return "Play $name its a $type made by $publisher"
    }
}

