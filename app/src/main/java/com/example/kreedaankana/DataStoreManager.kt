package com.example.kreedaankana

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

//////////////////////////////////////////////////////
// EXTENSION
//////////////////////////////////////////////////////
val Context.dataStore by preferencesDataStore(name = "user_prefs")

//////////////////////////////////////////////////////
// DATASTORE MANAGER
//////////////////////////////////////////////////////
class DataStoreManager(private val context: Context) {

    companion object {

        //////////////////////////////////////////
        // LOGIN
        //////////////////////////////////////////
        val LOGIN_KEY = booleanPreferencesKey("login_key")

        //////////////////////////////////////////
        // USER INFO (🔥 NEW)
        //////////////////////////////////////////
        val USER_EMAIL = stringPreferencesKey("user_email")
        val USER_NAME = stringPreferencesKey("user_name")

        //////////////////////////////////////////
        // TEAM INFO
        //////////////////////////////////////////
        val NAME_KEY = stringPreferencesKey("name")
        val TEAM_KEY = stringPreferencesKey("team")
        val SPORT_KEY = stringPreferencesKey("sport")
        val PLAYERS_KEY = stringPreferencesKey("players")
    }

    //////////////////////////////////////////////////////
    // ✅ SAVE LOGIN STATE
    //////////////////////////////////////////////////////
    suspend fun saveLoginState(isLoggedIn: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[LOGIN_KEY] = isLoggedIn
        }
    }

    //////////////////////////////////////////////////////
    // ✅ GET LOGIN STATE
    //////////////////////////////////////////////////////
    val isLoggedIn: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[LOGIN_KEY] ?: false
    }

    //////////////////////////////////////////////////////
    // 🔥 SAVE USER INFO (NEW)
    //////////////////////////////////////////////////////
    suspend fun saveUser(email: String, name: String) {
        context.dataStore.edit { prefs ->
            prefs[USER_EMAIL] = email
            prefs[USER_NAME] = name
        }
    }

    //////////////////////////////////////////////////////
    // 🔥 GET USER INFO (NEW)
    //////////////////////////////////////////////////////
    val userData: Flow<Map<String, String>> = context.dataStore.data.map { prefs ->
        mapOf(
            "email" to (prefs[USER_EMAIL] ?: ""),
            "name" to (prefs[USER_NAME] ?: "")
        )
    }

    //////////////////////////////////////////////////////
    // ✅ SAVE TEAM DATA
    //////////////////////////////////////////////////////
    suspend fun saveTeamData(
        name: String,
        team: String,
        sport: String,
        players: String
    ) {
        context.dataStore.edit { prefs ->
            prefs[NAME_KEY] = name
            prefs[TEAM_KEY] = team
            prefs[SPORT_KEY] = sport
            prefs[PLAYERS_KEY] = players
        }
    }

    //////////////////////////////////////////////////////
    // ✅ GET TEAM DATA
    //////////////////////////////////////////////////////
    val teamData: Flow<Map<String, String>> = context.dataStore.data.map { prefs ->
        mapOf(
            "name" to (prefs[NAME_KEY] ?: ""),
            "team" to (prefs[TEAM_KEY] ?: ""),
            "sport" to (prefs[SPORT_KEY] ?: ""),
            "players" to (prefs[PLAYERS_KEY] ?: "")
        )
    }

    //////////////////////////////////////////////////////
    // 🔥 LOGOUT (CLEAR ALL)
    //////////////////////////////////////////////////////
    suspend fun logout() {
        context.dataStore.edit { prefs ->
            prefs.clear()
        }
    }
}