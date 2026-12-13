package com.example.shopeasycompose.ui.screens.home

import com.example.shopeasycompose.domain.model.Product

sealed interface ProductUiState {

    data object Loading : ProductUiState

    data class Success(
        val products: List<Product>
    ) : ProductUiState

    data class Error(
        val message: String
    ) : ProductUiState
}
