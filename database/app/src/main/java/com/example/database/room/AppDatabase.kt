package com.example.database.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Step 3: Set up the Room Database
 * Abstract class linking entities and DAOs using a thread-safe Singleton pattern.
 */
@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Returns the Singleton database instance.
         * Uses synchronized(this) to prevent multiple threads from initializing the DB at the same time.
         */
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "user_database" // The SQLite file name on disk
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}