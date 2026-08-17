package com.example.data.repository

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class FocusStats(
    val totalMinutesSaved: Long = 0,
    val searchesPerformed: Int = 0,
    val feedsBlockedCount: Int = 0,
    val dayStreak: Int = 1,
    val todayMinutesSaved: Long = 0
)

class FocusStatsRepository(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("feed_eradicator_stats", Context.MODE_PRIVATE)

    private val _stats = MutableStateFlow(loadStats())
    val stats: StateFlow<FocusStats> = _stats.asStateFlow()

    private fun loadStats(): FocusStats {
        val totalMinutes = prefs.getLong("total_minutes_saved", 45) // starter estimation
        val searches = prefs.getInt("searches_performed", 12)
        val blocked = prefs.getInt("feeds_blocked_count", 38)
        val streak = prefs.getInt("day_streak", 3)
        val todayDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val savedDate = prefs.getString("last_date", "")
        val todayMinutes = if (savedDate == todayDate) {
            prefs.getLong("today_minutes_saved", 15)
        } else {
            0L
        }

        return FocusStats(
            totalMinutesSaved = totalMinutes,
            searchesPerformed = searches,
            feedsBlockedCount = blocked,
            dayStreak = streak,
            todayMinutesSaved = todayMinutes
        )
    }

    fun recordFeedBlocked() {
        val current = _stats.value
        val todayDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val newBlocked = current.feedsBlockedCount + 1
        val newMinutes = current.totalMinutesSaved + 2 // approx 2 minutes saved per blocked doomscroll urge
        val newTodayMinutes = current.todayMinutesSaved + 2

        prefs.edit()
            .putLong("total_minutes_saved", newMinutes)
            .putInt("feeds_blocked_count", newBlocked)
            .putLong("today_minutes_saved", newTodayMinutes)
            .putString("last_date", todayDate)
            .apply()

        _stats.value = current.copy(
            totalMinutesSaved = newMinutes,
            feedsBlockedCount = newBlocked,
            todayMinutesSaved = newTodayMinutes
        )
    }

    fun recordSearchPerformed() {
        val current = _stats.value
        val newSearches = current.searchesPerformed + 1
        prefs.edit().putInt("searches_performed", newSearches).apply()
        _stats.value = current.copy(searchesPerformed = newSearches)
    }
}
