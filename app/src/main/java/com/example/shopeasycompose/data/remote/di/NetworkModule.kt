package com.example.shopeasycompose.data.remote.di

import com.example.shopeasycompose.data.remote.api.ProductApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {

    private const val BASE_URL = "https://dummyjson.com/"

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val productApiService: ProductApiService =
        retrofit.create(ProductApiService::class.java)
}
