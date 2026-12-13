package com.example.shopeasycompose.domain.repository

import com.example.shopeasycompose.domain.model.Product

interface ProductRepository {

    suspend fun getProducts(): List<Product>
}
