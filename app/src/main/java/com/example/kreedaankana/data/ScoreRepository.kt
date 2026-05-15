package com.example.kreedaankana.data

import android.util.Log
import com.example.kreedaankana.models.MatchResult

/**
 * In-memory score repository backed by DummyData.
 * Replaces the previous Firebase-based implementation.
 */
class ScoreRepository {

    companion object {
        private const val TAG = "SCORE_REPO"
    }

    private var listener: ((List<MatchResult>) -> Unit)? = null

    //////////////////////////////////////////
    // READ DATA
    //////////////////////////////////////////
    fun observeScores(onUpdate: (List<MatchResult>) -> Unit) {
        listener = onUpdate
        Log.d(TAG, "Fetched ${DummyData.matchResults.size} dummy matches")
        onUpdate(DummyData.matchResults.toList())
    }

    //////////////////////////////////////////
    // WRITE DATA
    //////////////////////////////////////////
    fun addScore(match: MatchResult) {
        val id = if (match.id.isNotEmpty()) match.id else "m${System.currentTimeMillis()}"
        DummyData.matchResults.add(match.copy(id = id))
        Log.d(TAG, "✅ Score added: $id")
        // Notify listener
        listener?.invoke(DummyData.matchResults.toList())
    }

    //////////////////////////////////////////
    // UPDATE DATA
    //////////////////////////////////////////
    fun updateScore(match: MatchResult) {
        if (match.id.isEmpty()) {
            Log.e(TAG, "❌ Update failed: Match ID is empty")
            return
        }
        val index = DummyData.matchResults.indexOfFirst { it.id == match.id }
        if (index >= 0) {
            DummyData.matchResults[index] = match
            Log.d(TAG, "✅ Score updated: ${match.id}")
            listener?.invoke(DummyData.matchResults.toList())
        }
    }
}