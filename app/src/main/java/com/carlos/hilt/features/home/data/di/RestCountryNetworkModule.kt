package com.carlos.hilt.features.home.data.di

import com.carlos.hilt.features.home.data.datasources.remote.api.RestCountriesApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RestCountryNetworkModule {
    @Provides
    @Singleton
    fun provideRestCountriesApi(retrofit: Retrofit): RestCountriesApi {
        return retrofit.create(RestCountriesApi::class.java)
    }
}