package com.example.database.room

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Step 4: Bridge Room with a ViewModel
 * Exposes a StateFlow for Compose to observe and dispatches coroutine operations safely.
 */
class UserViewModel(private val userDao: UserDao) : ViewModel() {

    /**
     * Converts cold Flow from Room into a hot StateFlow for Compose.
     * SharingStarted.WhileSubscribed(5000) keeps the upstream Flow alive for 5 seconds
     * after the last UI subscriber leaves (handles screen rotations smoothly).
     */
    val allUsers: StateFlow<List<User>> = userDao.getAllUsers()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    /**
     * Inserts a user asynchronously using viewModelScope.
     */
    fun addUser(name: String, age: Int) {
        viewModelScope.launch {
            userDao.insertUser(User(name = name, age = age))
        }
    }

    /**
     * Deletes a user asynchronously.
     */
    fun deleteUser(user: User) {
        viewModelScope.launch {
            userDao.deleteUser(user)
        }
    }
}

/**
 * Factory class required to pass UserDao into the UserViewModel constructor.
 */
class UserViewModelFactory(private val userDao: UserDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UserViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return UserViewModel(userDao = userDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}