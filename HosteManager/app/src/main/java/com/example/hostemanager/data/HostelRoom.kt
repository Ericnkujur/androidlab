package com.example.hostemanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hostel_room_table")
data class HostelRoom(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val roomNumber: String,
    val residentName: String,
    val monthlyRent: Double,
    val roomType: String,
    val isOccupied: Boolean = true
)
