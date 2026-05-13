package com.example.a212022_emma_nazatul_project1.ui

import androidx.lifecycle.ViewModel
import com.example.a212022_emma_nazatul_project1.data.GroceryUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
class GrocerlystViewModel : ViewModel() {

     //Internal state of the grocery app
    private val _uiState = MutableStateFlow(GroceryUiState())

     //Exposed state for the UI screens to observe
    val uiState: StateFlow<GroceryUiState> = _uiState.asStateFlow()

     //Updates the item name in the state
    fun updateItemName(itemName: String) {
        _uiState.update { currentState ->
            currentState.copy(currentItemName = itemName) //AddItemScreen, SummaryScreen
        }
    }

     //Updates the item price in the state
    fun updateItemPrice(itemPrice: String) {
        _uiState.update { currentState ->
            currentState.copy(currentItemPrice = itemPrice) //AddItemScreen, SummaryScreen
        }
    }

     //Logic to save the item:
     //It adds the price to the totalSpent budget
    fun saveItem() {
        val priceInput = _uiState.value.currentItemPrice.toDoubleOrNull() ?: 0.0
         val nameInput = _uiState.value.currentItemName

        _uiState.update { currentState ->
            currentState.copy(
                totalSpent = currentState.totalSpent + priceInput, //StartScreen, SummaryScreen
                savedItems = currentState.savedItems + nameInput, //StartScreen
                showToast = true,
                toastMessage = "$nameInput added to Week 4!"
            )
        }
    }

    fun dismissToast() { //SummaryScreen
        _uiState.update { it.copy(showToast = false) } //for popup message
    }

     //Clears all data to start fresh
    fun resetForNextItem() { //GrocerlystScreen
        _uiState.update { it.copy(currentItemName = "", currentItemPrice = "") }
    }
}