package com.example.gymtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "member")
data class Member(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val memberName: String,
    val phone: String,
    val feePaid: Double,
    val planType: String,
    val isActive: Boolean = true
)
