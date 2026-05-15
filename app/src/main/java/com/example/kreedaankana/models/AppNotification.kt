package com.example.kreedaankana.models

data class AppNotification(
    // --- Metadata ---
    var id: String = "",
    var timestamp: Long = 0L,

    // --- Content ---
    var type: String = "",       // "BOOKING", "CHALLENGE", "ARRIVING"
    var username: String = "",   // Stores the name of the person who accepted (e.g., "Rahul")
    var message: String = "",    // Stores the full alert text

    // --- Context Details ---
    var date: String = "",
    var slotTime: String = "",
    var arrivalTime: String = "" // Specifically for arrival time notifications
)