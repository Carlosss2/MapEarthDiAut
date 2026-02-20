package com.carlos.hilt.features.home.data.di

import com.carlos.hilt.features.home.data.repositories.CountryRepositoryImpl
import com.carlos.hilt.features.home.domain.repositories.CountryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindCountryRepository(
        countryRepositoryImpl: CountryRepositoryImpl
    ): CountryRepository
}