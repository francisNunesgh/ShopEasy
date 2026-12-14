package com.example.shopeasycompose.data.repository

import com.example.shopeasycompose.data.mapper.toDomain
import com.example.shopeasycompose.data.remote.api.ProductApiService
import com.example.shopeasycompose.domain.model.Product
import com.example.shopeasycompose.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApiService
) : ProductRepository {

    override suspend fun getProducts(): List<Product> {
        return api.getProducts().products.map { productDto ->
            productDto.toDomain()
        }
    }
}
