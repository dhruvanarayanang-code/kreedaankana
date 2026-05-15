package com.example.kreedaankana.models

/**
 * MAIN MODEL: Match result data.
 */
data class MatchResult(
    val id: String = "",
    val sport: String = "",
    val teamA: String = "",
    val teamB: String = "",
    val score: String = "",
    val winner: String = "",
    val timestamp: Long = 0,
    val details: MatchDetails = MatchDetails()
)

/**
 * WRAPPER: Handles sport-specific nesting.
 */
data class MatchDetails(
    val cricket: CricketDetails? = null,
    val football: FootballDetails? = null
)

// --- CRICKET STRUCTURE ---
data class CricketDetails(
    val teamARuns: Int = 0,
    val teamAWickets: Int = 0,
    val teamAOvers: Double = 0.0,
    val teamBRuns: Int = 0,
    val teamBWickets: Int = 0,
    val teamBOvers: Double = 0.0,
    val playersA: List<Batsman> = emptyList(),
    val playersB: List<Batsman> = emptyList()
)

data class Batsman(
    val name: String = "",
    val runs: Int = 0
)

// --- FOOTBALL STRUCTURE ---
data class FootballDetails(
    val goalsA: Int = 0,
    val goalsB: Int = 0,
    val scorers: List<String> = emptyList()
)