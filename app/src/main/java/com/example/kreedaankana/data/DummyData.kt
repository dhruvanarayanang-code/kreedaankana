package com.example.kreedaankana.data

import com.example.kreedaankana.models.AppNotification
import com.example.kreedaankana.models.MatchResult
import com.example.kreedaankana.models.MatchDetails
import com.example.kreedaankana.models.CricketDetails
import com.example.kreedaankana.models.Batsman

/**
 * Centralized dummy data provider.
 * All screens read/write to these in-memory lists instead of Firebase.
 */
object DummyData {

    // ─── Current User (set on dummy login) ───
    var currentUserName: String = "Demo Player"
    var currentUserEmail: String = "demo@kreeda.app"
    var currentUserId: String = "dummy_user_001"
    var isLoggedIn: Boolean = false

    // ─── Challenges ───
    data class DummyChallenge(
        val id: String = "",
        val teamName: String = "",
        val sport: String = "",
        val message: String = "",
        var status: String = "OPEN",
        val creatorId: String = "",
        val creatorName: String = "",
        var acceptedBy: String = "",
        val arena: String = "Hampi Arena",
        val date: String = "",
        val time: String = ""
    )

    val challenges = mutableListOf(
        DummyChallenge(
            id = "c1", teamName = "Thunder XI", sport = "Cricket",
            message = "Hey! up for quick match today? let's see who got the skills.",
            status = "OPEN", creatorId = "user_002", creatorName = "Rahul",
            arena = "Hampi Arena", date = "15/05/2026", time = "04:00 PM - 05:00 PM"
        ),
        DummyChallenge(
            id = "c2", teamName = "Blaze FC", sport = "Football",
            message = "Think you can beat me? Let's find out on the field.",
            status = "ACCEPTED", creatorId = "user_003", creatorName = "Arun",
            acceptedBy = "dummy_user_001",
            arena = "Vijayanagar Turf", date = "14/05/2026", time = "06:00 PM - 07:00 PM"
        ),
        DummyChallenge(
            id = "c3", teamName = "Spike Kings", sport = "Volleyball",
            message = "Nan level ge baroke swalpa practice madko maga 😏🏆",
            status = "OPEN", creatorId = "user_004", creatorName = "Kiran",
            arena = "River Side Ground", date = "16/05/2026", time = "07:00 AM - 08:00 AM"
        ),
        DummyChallenge(
            id = "c4", teamName = "Royal Strikers", sport = "Cricket",
            message = "Come Play! I need an easy win today.",
            status = "ACCEPTED", creatorId = "dummy_user_001", creatorName = "Demo Player",
            acceptedBy = "user_005",
            arena = "Empire Football Turf", date = "13/05/2026", time = "09:00 AM - 11:00 AM"
        )
    )

    // ─── Chat Messages ───
    data class DummyChatMessage(
        val senderId: String = "",
        val text: String = "",
        val timestamp: Long = System.currentTimeMillis(),
        val isRead: Boolean = false
    )

    val chatMessages = mutableMapOf(
        "c2" to mutableListOf(
            DummyChatMessage("user_003", "Ready to play? See you at 6!", System.currentTimeMillis() - 3600000, true),
            DummyChatMessage("dummy_user_001", "Let's go! I'm bringing my A-game 🔥", System.currentTimeMillis() - 3000000, true),
            DummyChatMessage("user_003", "Perfect 😏 Don't cry when you lose", System.currentTimeMillis() - 2400000, false)
        ),
        "c4" to mutableListOf(
            DummyChatMessage("dummy_user_001", "Challenge accepted! See you on the field.", System.currentTimeMillis() - 7200000, true),
            DummyChatMessage("user_005", "I'm in! Hope your skills match your talk 😁", System.currentTimeMillis() - 6000000, true)
        )
    )

    // ─── Booked Slots ───
    // Map<dateKey, Map<slotKey, bookerName>>
    val bookedSlots = mutableMapOf(
        "15-05-2026" to mutableMapOf(
            "0400PM" to "Rahul",
            "0500PM" to "Rahul"
        ),
        "16-05-2026" to mutableMapOf(
            "0700AM" to "Kiran",
            "0800AM" to "Kiran"
        )
    )

    // ─── User Bookings (for profile) ───
    data class DummyBooking(
        val dateKey: String = "",
        val slotKey: String = "",
        val time: String = ""
    )

    val userBookings = mutableListOf(
        DummyBooking("15-05-2026", "0900AM", "09:00 AM"),
        DummyBooking("15-05-2026", "1000AM", "10:00 AM")
    )

    // ─── Notifications ───
    val notifications = mutableListOf(
        AppNotification(
            id = "n1", timestamp = System.currentTimeMillis() - 1800000,
            type = "BOOKING", username = "Demo Player",
            message = "Your slot at Hampi Arena has been confirmed.",
            date = "15/05/2026", slotTime = "09:00 AM - 10:00 AM"
        ),
        AppNotification(
            id = "n2", timestamp = System.currentTimeMillis() - 3600000,
            type = "CHALLENGE", username = "Arun",
            message = "Your challenge was accepted by Arun!",
            date = "14/05/2026", slotTime = ""
        ),
        AppNotification(
            id = "n3", timestamp = System.currentTimeMillis() - 7200000,
            type = "BOOKING", username = "Demo Player",
            message = "Reminder: You have a booking tomorrow at 7 AM.",
            date = "16/05/2026", slotTime = "07:00 AM - 08:00 AM"
        )
    )

    // ─── Match Results ───
    val matchResults = mutableListOf(
        MatchResult(
            id = "m1", sport = "Cricket", teamA = "Thunder XI", teamB = "Royal Strikers",
            score = "145/6 vs 132/10", winner = "Thunder XI", timestamp = System.currentTimeMillis() - 86400000,
            details = MatchDetails(
                cricket = CricketDetails(
                    teamARuns = 145, teamAWickets = 6, teamAOvers = 20.0,
                    teamBRuns = 132, teamBWickets = 10, teamBOvers = 18.4,
                    playersA = listOf(Batsman("Rahul", 56), Batsman("Vikram", 38)),
                    playersB = listOf(Batsman("Demo Player", 45), Batsman("Kiran", 30))
                )
            )
        ),
        MatchResult(
            id = "m2", sport = "Football", teamA = "Blaze FC", teamB = "Storm United",
            score = "3 - 1", winner = "Blaze FC", timestamp = System.currentTimeMillis() - 172800000
        ),
        MatchResult(
            id = "m3", sport = "Cricket", teamA = "Royal Strikers", teamB = "Blaze FC",
            score = "180/4 vs 165/8", winner = "Royal Strikers", timestamp = System.currentTimeMillis() - 259200000,
            details = MatchDetails(
                cricket = CricketDetails(
                    teamARuns = 180, teamAWickets = 4, teamAOvers = 20.0,
                    teamBRuns = 165, teamBWickets = 8, teamBOvers = 20.0,
                    playersA = listOf(Batsman("Demo Player", 72), Batsman("Arun", 55)),
                    playersB = listOf(Batsman("Rahul", 48), Batsman("Vikram", 40))
                )
            )
        ),
        MatchResult(
            id = "m4", sport = "Volleyball", teamA = "Spike Kings", teamB = "Net Warriors",
            score = "25 - 21", winner = "Spike Kings", timestamp = System.currentTimeMillis() - 345600000
        )
    )

    // ─── AI Responses ───
    val aiResponses = mapOf(
        "how to book slot" to "To book a slot:\n1. Go to the Home screen\n2. Select a ground\n3. Tap 'BOOK NOW'\n4. Choose your date, duration, and time slot\n5. Tap 'PROCEED TO BOOKING'\n\nThat's it! You'll be redirected to post a challenge.",
        "what is challenge" to "A Challenge is how you find opponents!\n\nAfter booking a slot, you can post a challenge with:\n• Your team name\n• The sport you want to play\n• A trash-talk message 😎\n\nOther players can accept your challenge and you can chat to finalize details.",
        "default" to "I'm Kreeda AI, your sports assistant! I can help you with booking slots, understanding challenges, checking scores, and navigating the app. Ask me anything about Kreeda-Ankana!"
    )

    fun getAIResponse(question: String): String {
        val lowerQ = question.lowercase()
        return aiResponses.entries.firstOrNull { lowerQ.contains(it.key) }?.value
            ?: aiResponses["default"]!!
    }
}
