package com.example.database.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Step 2: Create the DAO (Data Access Object)
 * Defines methods for inserting, deleting, and querying users.
 */
@Dao
interface UserDao {

    /**
     * Query returning a Kotlin Coroutines Flow.
     * Whenever the "users" table is modified (insert, update, delete),
     * Room automatically re-executes this query and emits the updated list to the UI!
     */
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    /**
     * Inserts a user. If a record with the same primary key exists, it is replaced.
     * Marked with 'suspend' so it runs on a background thread.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    /**
     * Deletes a specific user record from the SQLite table.
     */
    @Delete
    suspend fun deleteUser(user: User)
}