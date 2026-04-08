package com.aojedacs.airportapp.data.remote

import com.aojedacs.airportapp.data.model.User
import retrofit2.http.GET

interface ApiService{

    @GET("/people")
    suspend fun getUser(): User
}