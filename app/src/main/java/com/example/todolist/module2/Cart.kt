package com.example.todolist.module2

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlin.random.Random

data class Product(val id: Int, val name: String, val price: Int)

const val FREE_DELIVERY_LIMIT = 500

class CartViewModel : ViewModel() {
    var products by mutableStateOf(
        listOf(Product(0, "Товар #1", 100), Product(1, "Товар #2", 150), Product(2, "Товар #3", 56))
    )
        private set

    val total: Int get() = products.sumOf { it.price }

    // Возвращаем true только при переходе через порог снизу вверх.
    fun add(price: Int = Random.nextInt(1, 100)): Boolean {
        val oldTotal = total
        val id = products.size
        products = products + Product(id, "Товар #${id + 1}", price)
        return oldTotal <= FREE_DELIVERY_LIMIT && total > FREE_DELIVERY_LIMIT
    }

    fun removeLast() {
        products = products.dropLast(1)
    }
}

@Composable
fun ShoppingCartScreen(cart: CartViewModel = viewModel()) {
    val context = LocalContext.current
    LazyColumn(
        Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("Товаров на сумму: ${cart.total} рублей", style = MaterialTheme.typography.titleLarge)
        }
        item {
            Button(onClick = {
                if (cart.add()) {
                    Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
                }
            }) { Text("Добавить товар") }
        }
        if (cart.products.isNotEmpty()) {
            item {
                OutlinedButton(onClick = cart::removeLast) { Text("Удалить товар") }
            }
        }
        items(cart.products, key = { it.id }) { product ->
            ListItem(
                headlineContent = { Text(product.name) },
                trailingContent = { Text("${product.price} ₽") }
            )
        }
    }
}
