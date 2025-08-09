package com.example.onclicklazycolumn

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onclicklazycolumn.ui.theme.OnClickLazyColumnTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OnClickLazyColumnTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MyScreen()
                }
            }
        }
    }
}

@Composable
fun MyScreen() {
    val context = LocalContext.current
    val productList = listOf(
        Product(1, "Smartphone", 599.99),
        Product(2, "Laptop", 1299.99),
        Product(3, "Headphones", 99.99)
        // Add more items as needed
    )
    LazyColumn {
        items(productList) { product ->
            ProductItem(product = product, onItemClick = { selectedProduct ->
                Toast.makeText(context, "${selectedProduct.name}", Toast.LENGTH_SHORT).show()
                // Handle item click
                // You can navigate to a detail screen, show a dialog, etc.
            })
        }
    }
}
@Composable
fun ProductItem(product: Product, onItemClick: (Product) -> Unit) {
    // Your item UI code here
    // Detect click and invoke the onItemClick lambda
    Box(
        modifier = Modifier
            .clickable { onItemClick(product) }
            .padding(16.dp)
        
    ) {
        Column {
            Text(text = product.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(5.dp))
            Text(text = "$${product.price}", fontSize = 14.sp, color = Color.Gray)
        }
    }
}