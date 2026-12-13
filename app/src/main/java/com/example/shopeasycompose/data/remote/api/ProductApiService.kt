package com.example.shopeasycompose.data.remote.api

import com.example.shopeasycompose.data.dto.ProductResponse
import retrofit2.http.GET

interface ProductApiService {

    @GET("products")
    suspend fun getProducts(): ProductResponse
}
