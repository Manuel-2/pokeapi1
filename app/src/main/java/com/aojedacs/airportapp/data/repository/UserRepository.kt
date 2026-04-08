package com.aojedacs.airportapp.data.repository

import com.aojedacs.airportapp.data.model.User
import com.aojedacs.airportapp.data.remote.RetrofitInstance


class UserRepository{
    suspend fun getUser(): User{
        return RetrofitInstance.api.getUser()
    }
}