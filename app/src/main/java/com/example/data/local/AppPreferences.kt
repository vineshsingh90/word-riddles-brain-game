package com.example.data.local

import android.content.Context
import android.content.SharedPreferences

enum class ThemeMode(val label: String, val description: String) {
    SYSTEM("Auto", "Match device setting"),
    LIGHT("Light", "Warm eye-safe paper"),
    DARK("Dark", "Calm night slate")
}

class AppPreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getThemeMode(): ThemeMode {
        val raw = prefs.getString(KEY_THEME_MODE, ThemeMode.SYSTEM.name)
        return ThemeMode.entries.firstOrNull { it.name == raw } ?: ThemeMode.SYSTEM
    }

    fun setThemeMode(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME_MODE, mode.name).apply()
    }

    fun isLargeRiddleText(): Boolean {
        return prefs.getBoolean(KEY_LARGE_RIDDLE_TEXT, false)
    }

    fun setLargeRiddleText(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_LARGE_RIDDLE_TEXT, enabled).apply()
    }

    fun getLastReviewPromptTimeMillis(): Long {
        return prefs.getLong(KEY_LAST_REVIEW_PROMPT_TIME, 0L)
    }

    fun setLastReviewPromptTimeMillis(timeMillis: Long) {
        prefs.edit().putLong(KEY_LAST_REVIEW_PROMPT_TIME, timeMillis).apply()
    }

    fun getLastReviewMilestoneSolvedCount(): Long {
        return prefs.getLong(KEY_LAST_REVIEW_MILESTONE_SOLVED, 0L)
    }

    fun setLastReviewMilestoneSolvedCount(solvedCount: Long) {
        prefs.edit().putLong(KEY_LAST_REVIEW_MILESTONE_SOLVED, solvedCount).apply()
    }

    fun getLastDailyCheckInDate(): String {
        return prefs.getString(KEY_LAST_DAILY_CHECK_IN_DATE, "") ?: ""
    }

    fun setLastDailyCheckInDate(dateStr: String) {
        prefs.edit().putString(KEY_LAST_DAILY_CHECK_IN_DATE, dateStr).apply()
    }

    fun getDailyCheckInStreak(): Int {
        return prefs.getInt(KEY_DAILY_CHECK_IN_STREAK, 0)
    }

    fun setDailyCheckInStreak(streak: Int) {
        prefs.edit().putInt(KEY_DAILY_CHECK_IN_STREAK, streak.coerceAtLeast(0)).apply()
    }

    fun getLastFlexibleUpdateDeclinedTimeMillis(): Long {
        return prefs.getLong(KEY_LAST_FLEXIBLE_UPDATE_DECLINED_TIME, 0L)
    }

    fun setLastFlexibleUpdateDeclinedTimeMillis(timeMillis: Long) {
        prefs.edit().putLong(KEY_LAST_FLEXIBLE_UPDATE_DECLINED_TIME, timeMillis).apply()
    }

    companion object {
        private const val PREFS_NAME = "word_riddles_prefs"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_LARGE_RIDDLE_TEXT = "large_riddle_text"
        private const val KEY_LAST_REVIEW_PROMPT_TIME = "last_review_prompt_time_millis"
        private const val KEY_LAST_REVIEW_MILESTONE_SOLVED = "last_review_milestone_solved_count"
        private const val KEY_LAST_DAILY_CHECK_IN_DATE = "last_daily_check_in_date"
        private const val KEY_DAILY_CHECK_IN_STREAK = "daily_check_in_streak"
        private const val KEY_LAST_FLEXIBLE_UPDATE_DECLINED_TIME = "last_flexible_update_declined_time_millis"
    }
}
