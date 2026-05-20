package com.example.dailyainews.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.dailyainews.data.local.dto.StoredUserDto
import com.example.dailyainews.data.local.dto.StoredUsersEnvelopeDto
import com.squareup.moshi.Moshi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthLocalDataSource @Inject constructor(
    private val dataStore: DataStore<Preferences>,
    private val moshi: Moshi,
) {

    private val envelopeAdapter = moshi.adapter(StoredUsersEnvelopeDto::class.java)

    val sessionUsername: Flow<String?> = dataStore.data.map { prefs ->
        prefs[CURRENT_USERNAME_KEY]
    }

    fun observeUsers(): Flow<List<StoredUserDto>> = dataStore.data.map { prefs ->
        parseUsers(prefs[USERS_JSON_KEY])
    }

    suspend fun saveUsers(users: List<StoredUserDto>) {
        val json = envelopeAdapter.toJson(StoredUsersEnvelopeDto(users = users))
        dataStore.edit { prefs ->
            prefs[USERS_JSON_KEY] = json
        }
    }

    suspend fun setCurrentUsername(username: String?) {
        dataStore.edit { prefs ->
            if (username == null) {
                prefs.remove(CURRENT_USERNAME_KEY)
            } else {
                prefs[CURRENT_USERNAME_KEY] = username
            }
        }
    }

    suspend fun findUser(username: String): StoredUserDto? {
        val prefs = dataStore.data.first()
        return parseUsers(prefs[USERS_JSON_KEY])
            .find { it.username.equals(username, ignoreCase = true) }
    }

    suspend fun getUsersSnapshot(): List<StoredUserDto> {
        val prefs = dataStore.data.first()
        return parseUsers(prefs[USERS_JSON_KEY])
    }

    private fun parseUsers(json: String?): List<StoredUserDto> {
        if (json.isNullOrBlank()) return emptyList()
        return try {
            envelopeAdapter.fromJson(json)?.users.orEmpty()
        } catch (_: Exception) {
            emptyList()
        }
    }

    companion object {
        private val USERS_JSON_KEY = stringPreferencesKey("registered_users_json")
        private val CURRENT_USERNAME_KEY = stringPreferencesKey("current_username")
    }
}
