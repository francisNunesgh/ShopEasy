package com.example.shopeasycompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shopeasycompose.ui.components.CategorySection
import com.example.shopeasycompose.ui.components.FeaturedProducts
import com.example.shopeasycompose.ui.components.SearchBar
import com.example.shopeasycompose.ui.components.ShopHeader
import com.example.shopeasycompose.ui.theme.ShopEasyComposeTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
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
        ShopHeader ()

        SearchBar(
            value = searchText,
            onValueChange = { newText ->
                searchText = newText
            }
        )

        CategorySection()

        FeaturedProducts()
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "ShopEasy - Home"
)
@Composable
fun HomeScreenPreview(){
    ShopEasyComposeTheme {
        HomeScreen()
    }
}