package com.aojedacs.airportapp.data.repository

import com.aojedacs.airportapp.data.model.Ditto
import com.aojedacs.airportapp.data.remote.RetrofitInstance


class DittoRepository{
    suspend fun getDitto(): Ditto{
        return RetrofitInstance.api.getDitto()
    }
}