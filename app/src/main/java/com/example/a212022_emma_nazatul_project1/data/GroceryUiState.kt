package com.example.a212022_emma_nazatul_project1.data

data class GroceryUiState(
    val currentItemName: String = "",
    val currentItemPrice: String = "",
    val totalSpent: Double = 0.00,
    val savedItemName: String = "",
    val savedItems: List<String> = emptyList(),
    val showToast: Boolean = false,
    val toastMessage: String = ""
)