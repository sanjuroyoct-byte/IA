package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.Batch
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "medprep_user_prefs"
)

data class UserPreferences(
    val studentName: String = "",
    val collegeName: String = "",
    val mbbsYear: String = "3rd Year MBBS (Phase III Part 1)",
    val rollNumber: String = "",
    val selectedBatch: Batch = Batch.A,
    val dailyStudyHours: Int = 6,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val lastPlanNotice: String = "",
    val profileSaved: Boolean = false
)

class UserPrefsStore(private val context: Context) {

    private object Keys {
        val STUDENT_NAME = stringPreferencesKey("student_name")
        val COLLEGE_NAME = stringPreferencesKey("college_name")
        val MBBS_YEAR = stringPreferencesKey("mbbs_year")
        val ROLL_NUMBER = stringPreferencesKey("roll_number")
        val BATCH = stringPreferencesKey("selected_batch")
        val DAILY_HOURS = intPreferencesKey("daily_study_hours")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val LAST_PLAN_NOTICE = stringPreferencesKey("last_plan_notice")
        val PROFILE_SAVED = booleanPreferencesKey("profile_saved")
    }

    val preferences: Flow<UserPreferences> = context.userPrefsDataStore.data.map { prefs ->
        val batchName = prefs[Keys.BATCH] ?: Batch.A.name
        val batch = Batch.entries.firstOrNull { it.name == batchName } ?: Batch.A
        val hours = (prefs[Keys.DAILY_HOURS] ?: 6).coerceIn(2, 12)
        val themeName = prefs[Keys.THEME_MODE] ?: ThemeMode.SYSTEM.name
        val theme = ThemeMode.entries.firstOrNull { it.name == themeName } ?: ThemeMode.SYSTEM

        UserPreferences(
            studentName = prefs[Keys.STUDENT_NAME] ?: "",
            collegeName = prefs[Keys.COLLEGE_NAME] ?: "",
            mbbsYear = prefs[Keys.MBBS_YEAR] ?: "3rd Year MBBS (Phase III Part 1)",
            rollNumber = prefs[Keys.ROLL_NUMBER] ?: "",
            selectedBatch = batch,
            dailyStudyHours = hours,
            themeMode = theme,
            lastPlanNotice = prefs[Keys.LAST_PLAN_NOTICE] ?: "",
            profileSaved = prefs[Keys.PROFILE_SAVED] ?: false
        )
    }

    suspend fun saveStudentProfile(
        name: String,
        college: String,
        year: String,
        rollNumber: String,
        batch: Batch,
        dailyHours: Int
    ) {
        context.userPrefsDataStore.edit { prefs ->
            prefs[Keys.STUDENT_NAME] = name.trim()
            prefs[Keys.COLLEGE_NAME] = college.trim()
            prefs[Keys.MBBS_YEAR] = year.trim().ifEmpty { "3rd Year MBBS (Phase III Part 1)" }
            prefs[Keys.ROLL_NUMBER] = rollNumber.trim()
            prefs[Keys.BATCH] = batch.name
            prefs[Keys.DAILY_HOURS] = dailyHours.coerceIn(2, 12)
            prefs[Keys.PROFILE_SAVED] = true
        }
    }

    suspend fun setBatch(batch: Batch) {
        context.userPrefsDataStore.edit { it[Keys.BATCH] = batch.name }
    }

    suspend fun setDailyHours(hours: Int) {
        context.userPrefsDataStore.edit { it[Keys.DAILY_HOURS] = hours.coerceIn(2, 12) }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.userPrefsDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setLastPlanNotice(message: String) {
        context.userPrefsDataStore.edit { it[Keys.LAST_PLAN_NOTICE] = message }
    }
}
