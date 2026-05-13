package com.example.a212022_emma_nazatul_project1.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a212022_emma_nazatul_project1.data.GroceryUiState
import com.example.a212022_emma_nazatul_project1.ui.theme.A212022_Emma_Nazatul_Project1Theme

@Composable
fun SummaryScreen(
    uiState: GroceryUiState,
    onStartOverButtonClicked: () -> Unit,
    onDismissMessage: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (uiState.showToast) { //popup alert
        AlertDialog(
            onDismissRequest = { onDismissMessage() },
            confirmButton = {
                Button(
                    onClick = { onDismissMessage() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text("OK")
                }
            },
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
            textContentColor = MaterialTheme.colorScheme.onSecondaryContainer,

            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            title = {
                Text(
                    text = "Item Added",
                    fontWeight = FontWeight.ExtraBold
                )
            },
            text = {
                Text(
                    text = uiState.toastMessage,
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            shape = RoundedCornerShape(28.dp)
        )
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
        .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = Color(0xFF4CAF50) // Green for success
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Successfully Added!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Receipt Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(text = "ITEM: ${uiState.currentItemName}", fontSize = 18.sp)
                val formattedPrice = uiState.currentItemPrice.toDoubleOrNull() ?: 0.0
                Text(
                    text = "PRICE: RM ${String.format("%.2f", formattedPrice)}",
                    fontSize = 18.sp
                )
                Divider(modifier = Modifier.padding(vertical = 8.dp))
                Text(
                    text = "TOTAL BUDGET SPENT: RM ${String.format("%.2f", uiState.totalSpent)}",
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onStartOverButtonClicked,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("DONE & RETURN HOME")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SummaryScreenPreview() {
    A212022_Emma_Nazatul_Project1Theme {
        SummaryScreen(
            uiState = GroceryUiState(
                currentItemName = "Chicken",
                currentItemPrice = "15.00",
                totalSpent = 15.00,
                showToast = true, // Added to preview the popup
                toastMessage = "Chicken added to Week 4 list!"
            ),
            onStartOverButtonClicked = {},
            onDismissMessage = {}
        )
    }
}