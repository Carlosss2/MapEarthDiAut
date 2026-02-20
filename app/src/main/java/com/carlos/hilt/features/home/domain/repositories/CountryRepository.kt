package com.carlos.hilt.features.home.domain.repositories

import com.carlos.hilt.features.home.domain.entities.Country

interface CountryRepository {
    suspend fun getCountryByName(name: String): List<Country>
}