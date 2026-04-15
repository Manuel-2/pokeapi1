package com.aojedacs.airportapp.data.remote

import com.aojedacs.airportapp.data.model.Ditto
import retrofit2.http.GET

interface ApiService{

    @GET("/ditto")
    suspend fun getDitto(): Ditto
}