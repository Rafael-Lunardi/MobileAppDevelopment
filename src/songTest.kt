fun main() {
    val game1 = Game("Valorant", "Team Shooter", "Riot Games")
    val game2 = Game("Peak", "Friends Slop", "Landfall Studios")

    println(game1.advertise())
    println(game2.advertise())
    game1.playGame(54)
    println(game1.playedYet())
    println(game2.playedYet())
}

