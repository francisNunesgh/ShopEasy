
package com.example.shopeasycompose.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shopeasycompose.domain.model.Product
import com.example.shopeasycompose.ui.theme.ShopEasyComposeTheme
import java.text.NumberFormat
import java.util.Locale

@Composable
fun FeaturedProducts(
    products: List<Product>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Produtos em destaque",
            style = MaterialTheme.typography.titleLarge
        )

        products.chunked(2).forEach { rowProducts ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                rowProducts.forEach { product ->

                    ProductItem(
                        name = product.name,
                        price = NumberFormat.getCurrencyInstance(
                            Locale("pt", "BR")
                        ).format(product.price),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FeaturedProductsPreview() {
    val sampleProducts = listOf(
        Product(
            id = 1,
            name = "Fone Bluetooth",
            description = "Fone sem fio",
            price = 149.90,
            imageUrl = ""
        ),
        Product(
            id = 2,
            name = "Smartwatch",
            description = "Relógio inteligente",
            price = 299.90,
            imageUrl = ""
        )
    )

    ShopEasyComposeTheme {
        FeaturedProducts(products = sampleProducts)
    }
}