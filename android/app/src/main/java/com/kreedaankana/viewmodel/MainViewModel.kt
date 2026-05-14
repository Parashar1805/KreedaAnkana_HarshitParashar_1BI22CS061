package com.kreedaankana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreedaankana.data.ApiService
import com.kreedaankana.data.Booking
import com.kreedaankana.data.Challenge
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(private val apiService: ApiService) : ViewModel() {
    private val _bookings = MutableStateFlow<List<Booking>>(emptyList())
    val bookings = _bookings.asStateFlow()

    private val _challenges = MutableStateFlow<List<Challenge>>(
        listOf(
            Challenge(
                id = "1",
                creatorTeamId = "team1",
                creatorTeamName = "csk",
                creatorUserId = "user1",
                sport = "CRICKET",
                date = "Fri, May 15",
                timeSlot = "16:00 - 18:00",
                message = "",
                status = "open"
            )
        )
    )
    val challenges = _challenges.asStateFlow()

    // Persistent Local State for UI consistency
    private val _bookedSlotsLocal = MutableStateFlow<Set<String>>(setOf("08:00 - 10:00"))
    val bookedSlotsLocal = _bookedSlotsLocal.asStateFlow()

    private val _selectedDate = MutableStateFlow("2026-05-13")
    val selectedDate = _selectedDate.asStateFlow()

    private val _isTeamVisible = MutableStateFlow(true)
    val isTeamVisible = _isTeamVisible.asStateFlow()

    private val _teamName = MutableStateFlow("RFCB")
    val teamName = _teamName.asStateFlow()

    private val _teamSport = MutableStateFlow("Cricket")
    val teamSport = _teamSport.asStateFlow()

    private val _userName = MutableStateFlow("Harshit parashar")
    val userName = _userName.asStateFlow()

    private val _userEmail = MutableStateFlow("harshitparashar474@gmail.com")
    val userEmail = _userEmail.asStateFlow()

    fun toggleSlot(slot: String) {
        val current = _bookedSlotsLocal.value
        _bookedSlotsLocal.value = if (current.contains(slot)) {
            current - slot
        } else {
            current + slot
        }
    }

    fun setSelectedDate(date: String) {
        _selectedDate.value = date
    }

    fun setTeamVisibility(visible: Boolean) {
        _isTeamVisible.value = visible
    }

    fun updateTeam(name: String, sport: String) {
        _teamName.value = name
        _teamSport.value = sport
        _isTeamVisible.value = true
    }

    fun updateProfile(name: String, email: String) {
        _userName.value = name
        _userEmail.value = email
    }

    fun fetchBookings(date: String) {
        viewModelScope.launch {
            try {
                val response = apiService.getBookings(date)
                if (response.isSuccessful) {
                    _bookings.value = response.body() ?: emptyList()
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun fetchChallenges() {
        viewModelScope.launch {
            try {
                val response = apiService.getChallenges()
                if (response.isSuccessful) {
                    _challenges.value = response.body() ?: emptyList()
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun postChallenge(sport: String, date: String, slot: String, msg: String, teamId: String, teamName: String) {
        val newChallenge = Challenge(
            id = System.currentTimeMillis().toString(),
            creatorTeamId = teamId,
            creatorTeamName = teamName,
            creatorUserId = "current-user",
            sport = sport,
            date = date,
            timeSlot = slot,
            message = msg,
            status = "open"
        )
        _challenges.value = listOf(newChallenge) + _challenges.value
        
        viewModelScope.launch {
            try {
                apiService.postChallenge(
                    com.kreedaankana.data.ChallengeRequest(sport, date, slot, msg, teamId, teamName)
                )
                // fetchChallenges() // We update locally for better UX
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun deleteChallenge(id: String) {
        _challenges.value = _challenges.value.filter { it.id != id }
    }

    fun acceptChallenge(id: String, teamName: String) {
        viewModelScope.launch {
            try {
                // In a real app, you'd pass a real teamId and userId
                apiService.acceptChallenge(id, com.kreedaankana.data.AcceptRequest("other-${System.currentTimeMillis()}", teamName))
                fetchChallenges()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
