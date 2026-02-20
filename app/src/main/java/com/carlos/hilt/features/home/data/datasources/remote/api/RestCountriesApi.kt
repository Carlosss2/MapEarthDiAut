package com.carlos.hilt.features.home.data.datasources.remote.api

import com.carlos.hilt.features.home.data.datasources.remote.models.CountryDto
import retrofit2.http.GET
import retrofit2.http.Path

interface RestCountriesApi {
    @GET("name/{name}")
    suspend fun getCountryByName(
        @Path("name") name: String
    ): List<CountryDto>

}