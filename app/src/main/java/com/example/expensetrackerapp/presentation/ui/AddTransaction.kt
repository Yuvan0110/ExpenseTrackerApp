package com.example.expensetrackerapp.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetrackerapp.data.entities.Transaction
import com.example.expensetrackerapp.presentation.viewmodel.TransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionScreen(
    transactionViewModel: TransactionViewModel,
    modifier: Modifier = Modifier
) {
    val uiState = transactionViewModel.transactionUiState
    val transactions by transactionViewModel.getAllTransactions().collectAsState()

    var isEditTransaction by remember { mutableStateOf<Int?>(null) }

    val menuItems: List<String> = listOf("Food", "Entertainment", "Education", "Medical", "Grocery")
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = modifier.padding(16.dp)) {

        OutlinedTextField(
            value = uiState.amount,
            onValueChange = { transactionViewModel.onTransactionAmountChange(it) },
            label = { Text("Amount") },
            trailingIcon = {
                Icon(Icons.Default.CurrencyRupee, null)
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = menuItems[uiState.categoryId.toInt() - 1],
                onValueChange = { transactionViewModel.onCategoryIdChange(it) },
                label = { Text("Category ID") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier.menuAnchor()
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                Modifier.fillMaxWidth()
            ) {
                menuItems.forEachIndexed { index, category ->
                    DropdownMenuItem(
                        text = { Text(category) },
                        onClick = {
                            transactionViewModel.onCategoryIdChange((index + 1).toString())
                            expanded = !expanded
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = uiState.transactionType == "Income",
                onClick = {
                    transactionViewModel.onTransactionTypeChange("Income")
                }
            )
            Text("Income")

            Spacer(modifier = Modifier.width(16.dp))

            RadioButton(
                selected = uiState.transactionType == "Expense",
                onClick = {
                    transactionViewModel.onTransactionTypeChange("Expense")
                }
            )
            Text("Expense")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (isEditTransaction == null) {
                    transactionViewModel.insertTransaction()
                } else {
                    transactionViewModel.updateTransaction(
                        isEditTransaction!!
                    )
                    isEditTransaction = null
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isEditTransaction == null) "Add" else "Update")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(transactions) { transaction ->
                TransactionCard(
                    transaction = transaction,
                    onDeleteTransaction = { id ->
                        transactionViewModel.deleteTransaction(id)
                    },
                    onUpdateTransaction = { transaction->
                        transactionViewModel.onTransactionAmountChange(transaction.amount.toString())
                        transactionViewModel.onTransactionTypeChange(transaction.type)
                        transactionViewModel.onCategoryIdChange(transaction.categoryId.toString())
                        isEditTransaction = transaction.transactionId
                    }
                )
            }
        }
    }
}

@Composable
fun TransactionCard(
    transaction: Transaction,
    onDeleteTransaction: (Int) -> Unit,
    onUpdateTransaction: (Transaction) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = if (transaction.type == "Income") {
            CardDefaults.cardColors(containerColor = Color(0xFFb8f589))
        } else {
            CardDefaults.cardColors(containerColor = Color(0xFFfabab6))
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("₹${transaction.amount}")
                Text(transaction.timestamp, fontSize = 12.sp)
            }
            Column(
                horizontalAlignment = Alignment.End)
            {
                Text("Category: ${transaction.categoryId}", fontSize = 14.sp)
                Row {
                    IconButton(onClick = {
                        onUpdateTransaction(transaction)
                    }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit")
                    }
                    IconButton(onClick = {
                        onDeleteTransaction(transaction.transactionId)
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            }
        }
    }
}
