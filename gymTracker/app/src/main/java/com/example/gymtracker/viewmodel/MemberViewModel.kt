package com.example.gymtracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gymtracker.data.Member
import com.example.gymtracker.data.MemberDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MemberViewModel(private val memberDao: MemberDao) : ViewModel() {

    val allMembers: StateFlow<List<Member>> = memberDao.getAllMembers()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addMember(memberName: String, phone: String, feePaid: Double, planType: String) {
        viewModelScope.launch {
            val member = Member(
                memberName = memberName,
                phone = phone,
                feePaid = feePaid,
                planType = planType,
                isActive = true
            )
            memberDao.insertMember(member)
        }
    }

    fun toggleMembershipStatus(member: Member) {
        viewModelScope.launch {
            val updatedMember = member.copy(isActive = !member.isActive)
            memberDao.updateMember(updatedMember)
        }
    }

    fun deleteMember(member: Member) {
        viewModelScope.launch {
            memberDao.deleteMember(member)
        }
    }

    class Factory(private val memberDao: MemberDao) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MemberViewModel::class.java)) {
                return MemberViewModel(memberDao) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
