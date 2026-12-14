
package com.example.shopeasycompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shopeasycompose.domain.model.Product
import com.example.shopeasycompose.ui.components.CategorySection
import com.example.shopeasycompose.ui.components.FeaturedProducts
import com.example.shopeasycompose.ui.components.SearchBar
import com.example.shopeasycompose.ui.components.ShopHeader
import com.example.shopeasycompose.ui.screens.home.ProductUiState
import com.example.shopeasycompose.ui.theme.ShopEasyComposeTheme
import com.example.shopeasycompose.ui.viewmodel.ProductViewModel

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {

    val viewModel: ProductViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when (uiState) {

        is ProductUiState.Loading -> {
            CircularProgressIndicator()
        }

        is ProductUiState.Success -> {
            HomeScreenContent(
                products = (uiState as ProductUiState.Success).products,
                modifier = modifier
            )
        }

        is ProductUiState.Error -> {
            Text(
                text = (uiState as ProductUiState.Error).message
            )
        }
    }
}

@Composable
private fun HomeScreenContent(
    products: List<Product>,
    modifier: Modifier = Modifier
) {

    var searchText by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ShopHeader()

        SearchBar(
            value = searchText,
            onValueChange = { newText ->
                searchText = newText
            }
        )

        CategorySection()

        FeaturedProducts(products = products)
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "ShopEasy - Home"
)
@Composable
fun HomeScreenPreview() {
    val sampleProducts = listOf(
        Product(1, "Fone Bluetooth", "Fone sem fio", 149.90, ""),
        Product(2, "Smartwatch", "Relógio inteligente", 299.90, "")
    )

    ShopEasyComposeTheme {
        HomeScreenContent(products = sampleProducts)
    }
}
