package com.aojedacs.airportapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aojedacs.airportapp.data.model.User
import com.aojedacs.airportapp.data.repository.UserRepository
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.launch

class UserViewModel : ViewModel(){

    var user by mutableStateOf<User?>(null)
    private set

    private val repository = UserRepository()

    init {
        loadUser()
    }

    private fun loadUser(){
        viewModelScope.launch {
            try {
                user = repository.getUser()
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}