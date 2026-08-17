package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.AppDatabase
import com.example.data.model.Quote
import com.example.data.repository.FocusStats
import com.example.data.repository.FocusStatsRepository
import com.example.data.repository.QuoteRepository
import com.example.eradicator.SocialPlatform
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class MainTab {
    BROWSER,
    QUOTES,
    SHORTCUTS,
    STATS,
    SETTINGS
}

class EradicatorViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application, viewModelScope)
    private val quoteRepository = QuoteRepository(database.quoteDao())
    private val statsRepository = FocusStatsRepository(application)

    val allQuotes: StateFlow<List<Quote>> = quoteRepository.allQuotes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val focusStats: StateFlow<FocusStats> = statsRepository.stats

    private val _currentPlatform = MutableStateFlow(SocialPlatform.TIKTOK)
    val currentPlatform: StateFlow<SocialPlatform> = _currentPlatform.asStateFlow()

    private val _isEradicatorActive = MutableStateFlow(true)
    val isEradicatorActive: StateFlow<Boolean> = _isEradicatorActive.asStateFlow()

    private val _currentQuote = MutableStateFlow<Quote?>(null)
    val currentQuote: StateFlow<Quote?> = _currentQuote.asStateFlow()

    private val _currentUrl = MutableStateFlow(SocialPlatform.TIKTOK.homeUrl)
    val currentUrl: StateFlow<String> = _currentUrl.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _activeTab = MutableStateFlow(MainTab.BROWSER)
    val activeTab: StateFlow<MainTab> = _activeTab.asStateFlow()

    private val _isSearchDialogOpen = MutableStateFlow(false)
    val isSearchDialogOpen: StateFlow<Boolean> = _isSearchDialogOpen.asStateFlow()

    init {
        loadRandomQuote()
    }

    fun setActiveTab(tab: MainTab) {
        _activeTab.value = tab
    }

    fun setSearchDialogOpen(isOpen: Boolean) {
        _isSearchDialogOpen.value = isOpen
    }

    fun setPlatform(platform: SocialPlatform) {
        _currentPlatform.value = platform
        _currentUrl.value = platform.homeUrl
        _searchQuery.value = ""
        refreshQuote()
        statsRepository.recordFeedBlocked()
    }

    fun toggleEradicator(active: Boolean? = null) {
        val newState = active ?: !_isEradicatorActive.value
        _isEradicatorActive.value = newState
        if (newState) {
            statsRepository.recordFeedBlocked()
        }
    }

    fun refreshQuote() {
        viewModelScope.launch {
            val quote = quoteRepository.getRandomQuote()
            _currentQuote.value = quote
        }
    }

    private fun loadRandomQuote() {
        viewModelScope.launch {
            val quote = quoteRepository.getRandomQuote()
            _currentQuote.value = quote
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun performSearch(query: String) {
        if (query.isBlank()) return
        val targetUrl = _currentPlatform.value.getSearchUrl(query)
        _currentUrl.value = targetUrl
        _searchQuery.value = query
        _isSearchDialogOpen.value = false
        _activeTab.value = MainTab.BROWSER
        statsRepository.recordSearchPerformed()
    }

    fun navigateToHome() {
        _currentUrl.value = _currentPlatform.value.homeUrl
        _searchQuery.value = ""
        statsRepository.recordFeedBlocked()
    }

    fun navigateToInbox() {
        _currentUrl.value = _currentPlatform.value.inboxUrl
        _searchQuery.value = ""
    }

    fun navigateToProfile() {
        _currentUrl.value = _currentPlatform.value.profileUrl
        _searchQuery.value = ""
    }

    fun onUrlLoaded(url: String) {
        _currentUrl.value = url
        _isLoading.value = false
    }

    fun setLoading(loading: Boolean) {
        _isLoading.value = loading
    }

    fun addCustomQuote(text: String, author: String, category: String = "Custom") {
        if (text.isBlank()) return
        viewModelScope.launch {
            val newQuote = Quote(
                text = text.trim(),
                author = if (author.isBlank()) "Tôi" else author.trim(),
                category = category,
                isCustom = true
            )
            quoteRepository.insertQuote(newQuote)
            _currentQuote.value = newQuote
        }
    }

    fun toggleFavoriteQuote(quote: Quote) {
        viewModelScope.launch {
            quoteRepository.toggleFavorite(quote)
        }
    }

    fun deleteQuote(quote: Quote) {
        viewModelScope.launch {
            quoteRepository.deleteQuote(quote)
            if (_currentQuote.value?.id == quote.id) {
                refreshQuote()
            }
        }
    }

    fun launchNativeAppDirectSearch(context: Context, platform: SocialPlatform, query: String) {
        val targetUrl = if (query.isNotBlank()) {
            platform.getSearchUrl(query)
        } else {
            platform.homeUrl
        }

        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(targetUrl))
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            statsRepository.recordSearchPerformed()
        } catch (e: Exception) {
            Toast.makeText(context, "Không thể mở ứng dụng: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    fun launchNativeAppPackage(context: Context, packageName: String) {
        val pm = context.packageManager
        val intent = pm.getLaunchIntentForPackage(packageName)
        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } else {
            // Open store
            try {
                val storeIntent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$packageName"))
                storeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(storeIntent)
            } catch (e: Exception) {
                Toast.makeText(context, "Ứng dụng chưa được cài đặt", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
