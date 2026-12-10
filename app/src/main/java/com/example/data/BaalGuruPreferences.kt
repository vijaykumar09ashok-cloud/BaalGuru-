package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.StudentClass
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "baalguru_prefs")

data class StoredProgress(
    val selectedClass: StudentClass = StudentClass.NURSERY,
    val isNightMode: Boolean = false,
    val isCartoonVoice: Boolean = false,
    val stars: Int = 5,
    val unlockedStickerIds: Set<String> = setOf("sticker_lion"),
    val lessonsCompleted: Int = 0
)

class BaalGuruPreferences(private val context: Context) {

    private object Keys {
        val SELECTED_CLASS = stringPreferencesKey("selected_class")
        val IS_NIGHT_MODE = booleanPreferencesKey("is_night_mode")
        val IS_CARTOON_VOICE = booleanPreferencesKey("is_cartoon_voice")
        val STARS = intPreferencesKey("stars")
        val UNLOCKED_STICKERS = stringSetPreferencesKey("unlocked_stickers")
        val LESSONS_COMPLETED = intPreferencesKey("lessons_completed")
    }

    val progressFlow: Flow<StoredProgress> = context.dataStore.data.map { prefs ->
        val className = prefs[Keys.SELECTED_CLASS] ?: StudentClass.NURSERY.name
        val studentClass = runCatching { StudentClass.valueOf(className) }
            .getOrDefault(StudentClass.NURSERY)
        StoredProgress(
            selectedClass = studentClass,
            isNightMode = prefs[Keys.IS_NIGHT_MODE] ?: false,
            isCartoonVoice = prefs[Keys.IS_CARTOON_VOICE] ?: false,
            stars = prefs[Keys.STARS] ?: 5,
            unlockedStickerIds = prefs[Keys.UNLOCKED_STICKERS] ?: setOf("sticker_lion"),
            lessonsCompleted = prefs[Keys.LESSONS_COMPLETED] ?: 0
        )
    }

    suspend fun setSelectedClass(studentClass: StudentClass) {
        context.dataStore.edit { it[Keys.SELECTED_CLASS] = studentClass.name }
    }

    suspend fun setNightMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.IS_NIGHT_MODE] = enabled }
    }

    suspend fun setCartoonVoice(enabled: Boolean) {
        context.dataStore.edit { it[Keys.IS_CARTOON_VOICE] = enabled }
    }

    suspend fun addStars(delta: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.STARS] ?: 5
            prefs[Keys.STARS] = (current + delta).coerceAtLeast(0)
            prefs[Keys.LESSONS_COMPLETED] = (prefs[Keys.LESSONS_COMPLETED] ?: 0) + 1
        }
    }

    suspend fun unlockSticker(stickerId: String, starCost: Int): Boolean {
        var success = false
        context.dataStore.edit { prefs ->
            val currentStars = prefs[Keys.STARS] ?: 5
            val currentSet = prefs[Keys.UNLOCKED_STICKERS] ?: setOf("sticker_lion")
            if (stickerId !in currentSet && currentStars >= starCost) {
                prefs[Keys.STARS] = currentStars - starCost
                prefs[Keys.UNLOCKED_STICKERS] = currentSet + stickerId
                success = true
            }
        }
        return success
    }
}
