package com.example.hostemanager.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.hostemanager.data.HostelDatabase
import com.example.hostemanager.data.HostelRoom
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HostelViewModel(application: Application) : AndroidViewModel(application) {
    private val roomDao = HostelDatabase.getDatabase(application).roomDao()

    val allRooms: StateFlow<List<HostelRoom>> = roomDao.getAllRooms()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addRoom(roomNumber: String, residentName: String, monthlyRent: Double, roomType: String) {
        viewModelScope.launch {
            val room = HostelRoom(
                roomNumber = roomNumber,
                residentName = residentName,
                monthlyRent = monthlyRent,
                roomType = roomType,
                isOccupied = true
            )
            roomDao.insertRoom(room)
        }
    }

    fun toggleOccupancy(room: HostelRoom) {
        viewModelScope.launch {
            val updatedRoom = room.copy(isOccupied = !room.isOccupied)
            roomDao.updateRoom(updatedRoom)
        }
    }

    fun deleteRoom(room: HostelRoom) {
        viewModelScope.launch {
            roomDao.deleteRoom(room)
        }
    }
}
