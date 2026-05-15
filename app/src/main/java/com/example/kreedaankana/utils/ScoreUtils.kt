package com.example.kreedaankana.utils

fun getWinner(teamA: String, teamB: String, score: String): String {
    return try {
        val parts = score.split("-")
        val a = parts[0].toInt()
        val b = parts[1].toInt()

        when {
            a > b -> teamA
            b > a -> teamB
            else -> "Draw"
        }

    } catch (e: Exception) {
        "Draw"
    }
}