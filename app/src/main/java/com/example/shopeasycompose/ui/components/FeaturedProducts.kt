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
import com.example.shopeasycompose.ui.theme.ShopEasyComposeTheme

data class Product(
    val name: String,
    val price: String
)

@Composable
fun FeaturedProducts(
    modifier: Modifier = Modifier
) {
    val products = listOf(
        Product("Fone Bluetooth", "R$ 149,90"),
        Product("Smartwatch", "R$ 299,90"),
        Product("Tênis Casual", "R$ 189,90"),
        Product("Mochila", "R$ 129,90")
    )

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
                        price = product.price,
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
    ShopEasyComposeTheme {
        FeaturedProducts()
    }
}