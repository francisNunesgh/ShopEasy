package com.example.shopeasycompose.domain.usecase

import com.example.shopeasycompose.domain.model.Product
import com.example.shopeasycompose.domain.repository.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository
) {

    suspend operator fun invoke(): List<Product> {
        return repository.getProducts()
    }
}
