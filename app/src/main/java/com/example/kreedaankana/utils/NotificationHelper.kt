package com.example.kreedaankana.utils

import android.util.Log
import com.example.kreedaankana.data.DummyData
import com.example.kreedaankana.models.AppNotification

/**
 * Local-only notification helper.
 * Stores notifications in DummyData's in-memory list instead of Firebase.
 */
object NotificationHelper {

    fun sendNotification(
        userId: String,
        message: String,
        type: String,
        slotTime: String = "",
        date: String = "",
        username: String = ""
    ) {
        val notif = AppNotification(
            id = "n${System.currentTimeMillis()}",
            message = message,
            type = type,
            timestamp = System.currentTimeMillis(),
            slotTime = slotTime,
            date = date,
            username = username
        )
        DummyData.notifications.add(0, notif)
        Log.d("NOTIF_HELPER", "Local notification added: $type - $message")
    }
}