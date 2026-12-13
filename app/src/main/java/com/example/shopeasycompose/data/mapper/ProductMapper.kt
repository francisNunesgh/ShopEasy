package com.example.shopeasycompose.data.mapper

import com.example.shopeasycompose.data.dto.ProductDto
import com.example.shopeasycompose.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        name = title,
        description = description,
        price = price,
        imageUrl = thumbnail
    )
}
