package com.example.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.dao.QuoteDao
import com.example.data.model.Quote
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Quote::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "feed_eradicator.db"
                ).addCallback(DatabaseCallback(scope)).build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(
            private val scope: CoroutineScope
        ) : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        populateInitialQuotes(database.quoteDao())
                    }
                }
            }
        }

        suspend fun populateInitialQuotes(quoteDao: QuoteDao) {
            val initialQuotes = listOf(
                Quote(
                    text = "Great achievement is usually born of great sacrifice, and is never the result of selfishness.",
                    author = "Napoleon Hill",
                    category = "Success"
                ),
                Quote(
                    text = "Bạn có quyền năng đối với tâm trí của mình - không phải các sự kiện bên ngoài. Nhận ra điều này, bạn sẽ tìm thấy sức mạnh.",
                    author = "Marcus Aurelius",
                    category = "Stoicism"
                ),
                Quote(
                    text = "Thời gian của bạn là có hạn, vì vậy đừng lãng phí nó để sống cuộc đời của người khác.",
                    author = "Steve Jobs",
                    category = "Productivity"
                ),
                Quote(
                    text = "We suffer more often in imagination than in reality.",
                    author = "Seneca",
                    category = "Stoicism"
                ),
                Quote(
                    text = "Hành trình vạn dặm bắt đầu từ một bước chân. Đừng để những video ngắn đánh cắp tương lai của bạn.",
                    author = "Lão Tử",
                    category = "Mindfulness"
                ),
                Quote(
                    text = "The secret of getting ahead is getting started. The secret of getting started is breaking your complex overwhelming tasks into small manageable tasks.",
                    author = "Mark Twain",
                    category = "Productivity"
                ),
                Quote(
                    text = "Kỷ luật là cầu nối giữa mục tiêu và thành tựu.",
                    author = "Jim Rohn",
                    category = "Productivity"
                ),
                Quote(
                    text = "No person has the power to have everything they want, but it is in their power not to want what they don't have, and to cheerfully put to good use what they do have.",
                    author = "Seneca",
                    category = "Stoicism"
                ),
                Quote(
                    text = "Người làm chủ được sự chú ý của bản thân là người làm chủ được vận mệnh.",
                    author = "William James",
                    category = "Mindfulness"
                ),
                Quote(
                    text = "Focus is a muscle. The more you protect it from infinite scrolling, the stronger your mind becomes.",
                    author = "Cal Newport",
                    category = "Productivity"
                ),
                Quote(
                    text = "Nếu bạn muốn có được những thứ chưa từng có, hãy bắt đầu làm những việc bạn chưa từng làm.",
                    author = "Ẩn danh",
                    category = "Success"
                ),
                Quote(
                    text = "It is not that we have a short time to live, but that we waste a lot of it.",
                    author = "Seneca",
                    category = "Stoicism"
                ),
                Quote(
                    text = "Biết đủ là giàu, kiên trì theo đuổi mục tiêu là có chí.",
                    author = "Lão Tử",
                    category = "Mindfulness"
                ),
                Quote(
                    text = "Your future is created by what you do today, not tomorrow.",
                    author = "Robert Kiyosaki",
                    category = "Success"
                ),
                Quote(
                    text = "Mỗi phút bạn lướt bảng tin vô định là một phút đánh đổi với giấc mơ của bạn.",
                    author = "Feed Eradicator",
                    category = "Mindfulness"
                )
            )
            quoteDao.insertAll(initialQuotes)
        }
    }
}
