package com.example.kreedaankana.ai

import com.example.kreedaankana.data.DummyData

/**
 * Dummy AI that returns pre-built responses instead of calling an external API.
 */
object KreedaAI {

    fun askAI(userQuestion: String, onResult: (String) -> Unit) {
        // Simulate a brief delay on a background thread
        Thread {
            Thread.sleep(500)
            val response = DummyData.getAIResponse(userQuestion)
            onResult(response)
        }.start()
    }
}