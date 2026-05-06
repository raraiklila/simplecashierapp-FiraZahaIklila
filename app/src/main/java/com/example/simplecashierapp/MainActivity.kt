package com.example.simplecashierapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simplecashierapp.ui.screen.CashierScreen
import com.example.simplecashierapp.ui.theme.SimpleCashierAppTheme
import com.example.simplecashierapp.viewmodel.CashierViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SimpleCashierAppTheme {
                val viewModel: CashierViewModel = viewModel()
                val uiState = viewModel.uiState

                CashierScreen(
                    uiState = uiState,
                    onAddProduct = viewModel::addToCart,
                    onDecreaseItem = viewModel::decreaseItem,
                    onCheckout = viewModel::checkout,
                    onResetTransaction = viewModel::resetTransaction
                )
            }
        }
    }
}