package com.carlos.hilt.features.home.data.repositories

import android.util.Log
import com.carlos.hilt.features.home.data.datasources.remote.api.RestCountriesApi
import com.carlos.hilt.features.home.data.datasources.remote.mapper.toDomain
import com.carlos.hilt.features.home.domain.repositories.CountryRepository
import javax.inject.Inject
import com.carlos.hilt.features.home.domain.entities.Country
import kotlin.toString

class CountryRepositoryImpl @Inject constructor(
    private val api: RestCountriesApi
): CountryRepository {
    override suspend fun getCountryByName(name: String): List<Country> {
        val response = api.getCountryByName(name)
        Log.d("RestCountryApi",response.toString())
        return response.map { it.toDomain() }
    }
}