package com.example.expensetrackerapp.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.expensetrackerapp.data.entities.Category
import com.example.expensetrackerapp.presentation.viewmodel.CategoryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(
    categoryViewModel: CategoryViewModel,
    modifier: Modifier = Modifier
) {
    val categories by categoryViewModel.getAllCategories().collectAsState()

    var categoryName by remember { mutableStateOf("") }

    var isEdit: Category? by remember { mutableStateOf(null) }

    Column(modifier = modifier.padding(16.dp)) {
        OutlinedTextField(
            value = categoryName,
            onValueChange = { categoryName = it },
            label = { Text("Category") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if(isEdit != null) {
                    val editedCategory = isEdit!!.copy(name = categoryName)
                    categoryViewModel.updateCategory(editedCategory)
                    isEdit = null
                    categoryName = ""
                }else {
                    categoryViewModel.insertCategory(Category(categoryName))
                    categoryName = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if(isEdit == null) "Add Category" else "Update Category")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(categories) { category ->
                ItemCard(
                    name = category.name,
                    onEdit = {
                        isEdit = category
                        categoryName = category.name
                    },
                    onDelete = {
                        categoryViewModel.deleteCategory(category)
                    }
                )
            }
        }
    }
}
