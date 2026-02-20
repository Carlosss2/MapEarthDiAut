package com.carlos.hilt.features.home.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SearchBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.carlos.hilt.features.home.presentation.components.CountryItem
import com.carlos.hilt.features.home.presentation.viewmodels.HomeViewModel
import com.carlos.hilt.features.home.presentation.components.SearchBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        SearchBar(
            searchQuery = searchQuery,
            onSearchQueryChange = { viewModel.onSearchQueryChange(it) },
            onSearch = { viewModel.searchByName() }
        )

        Spacer(modifier = Modifier.height(24.dp))


        if (uiState.isLoading) {
            androidx.compose.material3.CircularProgressIndicator()
        }


        uiState.error?.let { error ->
            Spacer(modifier = Modifier.height(12.dp))
            androidx.compose.material3.Text(
                text = error,
                color = Color.Red
            )
        }


        uiState.countries.forEach { country ->
            Spacer(modifier = Modifier.height(16.dp))
            CountryItem(country)
        }
    }
}

