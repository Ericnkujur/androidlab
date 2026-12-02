package com.example.hostemanager.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface RoomDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoom(room: HostelRoom)

    @Update
    suspend fun updateRoom(room: HostelRoom)

    @Delete
    suspend fun deleteRoom(room: HostelRoom)

    @Query("SELECT * FROM hostel_room_table ORDER BY id DESC")
    fun getAllRooms(): Flow<List<HostelRoom>>
}
