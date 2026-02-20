package com.carlos.hilt.features.home.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.carlos.hilt.features.home.domain.entities.Country
import com.carlos.hilt.features.home.domain.usescases.GetCountryByNameUseCase
import com.carlos.hilt.features.home.presentation.screens.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCountryByNameUseCase: GetCountryByNameUseCase

):ViewModel(){
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun searchByName() {
        load { getCountryByNameUseCase(_searchQuery.value) }
    }

    private fun load(
        call: suspend () -> Result<List<Country>>
    ) {
        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = call()
            _uiState.update { state ->
                result.fold(
                    onSuccess = {
                        state.copy(isLoading = false, countries = it)
                    },
                    onFailure = {
                        state.copy(isLoading = false, error = it.message)
                    }
                )
            }
        }
    }
}