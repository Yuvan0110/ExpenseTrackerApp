package com.example.expensetrackerapp.presentation.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.expensetrackerapp.data.dao.CategorySummary
import com.example.expensetrackerapp.data.dao.MonthlySummary
import com.example.expensetrackerapp.data.dao.MonthlyTopCategoryExpense
import com.example.expensetrackerapp.data.dao.TopCategoryExpense
import com.example.expensetrackerapp.data.entities.Transaction
import com.example.expensetrackerapp.data.repository.TransactionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class TransactionUiState(
    val amount: String = "0.0",
    val description: String = "",
    val transactionType: String = "Income",
    val categoryId: String = "1",
    val timestamp: String = ""
)

val formatter = DateTimeFormatter.ofPattern("dd MMM HH:mm")

class TransactionViewModel(
    private val transactionRepository: TransactionRepository
): ViewModel() {

    private val _transactionUiState = mutableStateOf(TransactionUiState())
    val transactionUiState get() = _transactionUiState.value

    fun onTransactionAmountChange(amount: String) {
        _transactionUiState.value = _transactionUiState.value.copy(amount = amount)
    }

    fun onDescriptionChange(description: String) {
        _transactionUiState.value = _transactionUiState.value.copy(description = description)
    }

    fun onCategoryIdChange(categoryId: String) {
        _transactionUiState.value = _transactionUiState.value.copy(categoryId = categoryId)
    }

    fun onTransactionTypeChange(transactionType: String) {
        _transactionUiState.value = _transactionUiState.value.copy(transactionType = transactionType)
    }

    fun onTimestampChange(timestamp: String) {
        _transactionUiState.value = _transactionUiState.value.copy(timestamp = timestamp)
    }

    fun insertTransaction() {
        viewModelScope.launch {
            transactionRepository.insertTransaction(
                Transaction(
                    _transactionUiState.value.amount.toDouble(),
                    "",
                    LocalDateTime.now().format(formatter),
                    transactionUiState.transactionType,
                    transactionUiState.categoryId.toInt()
                )
            )
        }
    }

    fun updateTransaction(transactionId: Int) {
        viewModelScope.launch {
            transactionRepository.updateTransaction(
                Transaction(
                    amount = _transactionUiState.value.amount.toDouble(),
                    "",
                    timestamp = LocalDateTime.now().format(formatter),
                     transactionUiState.transactionType,
                    categoryId = transactionUiState.categoryId.toInt(),
                    transactionId = transactionId,
                )
            )
        }
    }


    fun deleteTransaction(transactionId: Int) {
        viewModelScope.launch {
            transactionRepository.deleteTransaction(transactionId)
        }
    }

    fun getAllTransactions(): StateFlow<List<Transaction>>
        = transactionRepository.getAllTransactions().stateIn(
            viewModelScope, SharingStarted.Lazily, emptyList()
        )

    fun getTotalIncome(): StateFlow<Double>
        = transactionRepository.getTotalIncome().stateIn(
            viewModelScope, SharingStarted.Lazily, 0.0
        )

    fun getTotalExpense(): StateFlow<Double>
            = transactionRepository.getTotalExpense().stateIn(
        viewModelScope, SharingStarted.Lazily, 0.0
    )

    fun getTop3ExpenseCategories(): StateFlow<List<TopCategoryExpense>>
        = transactionRepository.getTop3ExpenseCategories().stateIn(
            viewModelScope, SharingStarted.Lazily, emptyList()
        )

    fun getMonthlyExpenses(): StateFlow<List<MonthlySummary>>
        = transactionRepository.getMonthlyExpenses().stateIn(
            viewModelScope, SharingStarted.Lazily, emptyList()
        )

    fun getMonthlyIncome(): StateFlow<List<MonthlySummary>>
        = transactionRepository.getMonthlyIncome().stateIn(
            viewModelScope, SharingStarted.Lazily, emptyList()
        )

    fun getExpensesByCategory(): StateFlow<List<CategorySummary>>
        = transactionRepository.getExpensesByCategory().stateIn(
            viewModelScope, SharingStarted.Lazily, emptyList()
        )

    fun getTop3ExpenseCategoriesByMonth(): StateFlow<List<MonthlyTopCategoryExpense>>
        = transactionRepository.getTop3ExpenseCategoriesByMonth().stateIn(
            viewModelScope, SharingStarted.Lazily, emptyList()
        )

}

class TransactionViewModelFactory(
    private val transactionRepository: TransactionRepository,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TransactionViewModel::class.java)) {
            return TransactionViewModel(transactionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

