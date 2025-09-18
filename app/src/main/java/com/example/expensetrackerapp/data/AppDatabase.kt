package com.example.expensetrackerapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.expensetrackerapp.data.dao.CategoryDao
import com.example.expensetrackerapp.data.dao.SourceDao
import com.example.expensetrackerapp.data.dao.TransactionDao
import com.example.expensetrackerapp.data.dao.UserDao
import com.example.expensetrackerapp.data.entities.Category
import com.example.expensetrackerapp.data.entities.Source
import com.example.expensetrackerapp.data.entities.Transaction
import com.example.expensetrackerapp.data.entities.User

@Database(
    entities = [User::class, Transaction::class, Category::class, Source::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao

    abstract fun sourceDao(): SourceDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "expense_tracker_db"
                )
                    .build()
                    .also {
                        INSTANCE = it
                    }
            }
        }
    }
}

