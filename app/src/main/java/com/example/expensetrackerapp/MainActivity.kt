package com.example.expensetrackerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensetrackerapp.data.repository.UserRepository
import com.example.expensetrackerapp.presentation.ui.CategoryScreen
import com.example.expensetrackerapp.presentation.ui.TransactionCard
import com.example.expensetrackerapp.presentation.ui.TransactionInputScreen
import com.example.expensetrackerapp.presentation.ui.TransactionScreen
import com.example.expensetrackerapp.presentation.viewmodel.CategoryViewModel
import com.example.expensetrackerapp.presentation.viewmodel.CategoryViewModelFactory
import com.example.expensetrackerapp.presentation.viewmodel.TransactionViewModel
import com.example.expensetrackerapp.presentation.viewmodel.TransactionViewModelFactory
import com.example.expensetrackerapp.presentation.viewmodel.UserViewModel
import com.example.expensetrackerapp.presentation.viewmodel.UserViewModelFactory
import com.example.expensetrackerapp.ui.theme.ExpenseTrackerAppTheme

class MainActivity : ComponentActivity() {


    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val transactionRepository = (application as ExpenseTrackerApplication).container.transactionRepository
            val categoryRepository= (application as ExpenseTrackerApplication).container.categoryRepository
            val userRepository = (application as ExpenseTrackerApplication).container.userRepository

            val transactionViewModel: TransactionViewModel = viewModel(factory = TransactionViewModelFactory(transactionRepository))
            val categoryViewModel: CategoryViewModel = viewModel(factory = CategoryViewModelFactory(categoryRepository))
            val userViewModel: UserViewModel = viewModel(factory = UserViewModelFactory(userRepository))

            ExpenseTrackerAppTheme {
                Scaffold(
                    topBar = { TopAppBar(
                        title = { Text("Expense Tracker") },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF967cf7)
                        )
                    ) }
                ) { innerPadding ->
//                    TransactionScreen(
//                         transactionViewModel = transactionViewModel,
//                        modifier = Modifier.padding(innerPadding)
//                     )
//                    TransactionInputScreen(
//                        transactionViewModel,
//                        categoryViewModel,
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    CategoryScreen(
                        categoryViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// income - src salary, loan, gift, returns, others
// date, month filter
// income, expense, balance, carry forward balance(optional)
// top 3 expense, categories (over selected period optional)
// category wise monthly expense