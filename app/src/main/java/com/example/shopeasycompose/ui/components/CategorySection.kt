package com.example.shopeasycompose.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Checkroom
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shopeasycompose.ui.theme.ShopEasyComposeTheme

@Composable
fun CategorySection(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Categorias",
            style = MaterialTheme.typography.titleLarge
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            CategoryItem(
                name = "Eletrônicos",
                icon = Icons.Outlined.Devices
            )

            CategoryItem(
                name = "Moda",
                icon = Icons.Outlined.Checkroom
            )

            CategoryItem(
                name = "Casa",
                icon = Icons.Outlined.Home
            )

            CategoryItem(
                name = "Beleza",
                icon = Icons.Outlined.Spa
            )
        }
    }
}


@Preview(
    showBackground = true,
    name = "CategorySection"
)
@Composable
fun CategorySectionPreview() {
    ShopEasyComposeTheme {
        CategorySection(
            modifier = Modifier.padding(16.dp)
        )
    }
}