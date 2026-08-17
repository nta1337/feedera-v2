package com.example.data.repository

import com.example.data.dao.QuoteDao
import com.example.data.database.AppDatabase
import com.example.data.model.Quote
import kotlinx.coroutines.flow.Flow

class QuoteRepository(private val quoteDao: QuoteDao) {
    val allQuotes: Flow<List<Quote>> = quoteDao.getAllQuotes()
    val favoriteQuotes: Flow<List<Quote>> = quoteDao.getFavoriteQuotes()
    val customQuotes: Flow<List<Quote>> = quoteDao.getCustomQuotes()

    suspend fun getRandomQuote(): Quote? {
        if (quoteDao.getCount() == 0) {
            AppDatabase.populateInitialQuotes(quoteDao)
        }
        return quoteDao.getRandomQuote()
    }

    suspend fun insertQuote(quote: Quote): Long = quoteDao.insertQuote(quote)

    suspend fun updateQuote(quote: Quote) = quoteDao.updateQuote(quote)

    suspend fun deleteQuote(quote: Quote) = quoteDao.deleteQuote(quote)

    suspend fun toggleFavorite(quote: Quote) {
        quoteDao.setFavorite(quote.id, !quote.isFavorite)
    }
}
