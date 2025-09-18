package com.example.expensetrackerapp.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetrackerapp.presentation.viewmodel.TransactionViewModel
import com.example.expensetrackerapp.presentation.viewmodel.CategoryViewModel
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionInputScreen(
    transactionViewModel: TransactionViewModel,
    categoryViewModel: CategoryViewModel,
    modifier: Modifier = Modifier
) {
    val transactionUiState = transactionViewModel.transactionUiState
    val categories by categoryViewModel.getAllCategories().collectAsState()

    var expanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {


        OutlinedTextField(
            value = transactionUiState.amount,
            onValueChange = { transactionViewModel.onTransactionAmountChange(it) },
            label = { Text("Amount") },
            trailingIcon = { Icon(Icons.Default.CurrencyRupee, contentDescription = null) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = transactionUiState.description,
            onValueChange = { transactionViewModel.onDescriptionChange(it) },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))


        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = transactionUiState.transactionType == "Income",
                onClick = { transactionViewModel.onTransactionTypeChange("Income") }
            )
            Text("Income")

            Spacer(Modifier.width(16.dp))

            RadioButton(
                selected = transactionUiState.transactionType == "Expense",
                onClick = { transactionViewModel.onTransactionTypeChange("Expense") }
            )
            Text("Expense")
        }

        Spacer(Modifier.height(12.dp))



        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = transactionUiState.timestamp,
            onValueChange = {},
            readOnly = true,
            label = { Text("Date") },
            trailingIcon = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(Icons.Default.CalendarToday, contentDescription = "Pick Date")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = { showDatePicker = false }) { Text("OK") }
                }
            ) {
                val state = rememberDatePickerState()
                DatePicker(state = state)
                LaunchedEffect(state.selectedDateMillis) {
                    state.selectedDateMillis?.let {
                        val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
                        val date = Instant.ofEpochMilli(it)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                        scope.launch {
                            transactionViewModel.onTimestampChange(date.format(formatter))
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))


        Button(
            onClick = { transactionViewModel.insertTransaction() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Transaction", fontSize = 16.sp)
        }
    }
}
