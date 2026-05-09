package com.example.a212022_emma_nazatul_project1.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a212022_emma_nazatul_project1.R
import com.example.a212022_emma_nazatul_project1.data.GroceryUiState

@Composable
fun StartScreen(
    uiState: GroceryUiState,
    onNextButtonClicked: () -> Unit,
    onEcoTipsClicked: () -> Unit,
    onAnalyticsClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.grocerlystbg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Column( //arrange header and list cards vertically
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.70f))
                .padding(16.dp)
                .padding(top = 40.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Box( //header box for app name
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text(
                    //app name at top center
                    text = "Grocerlyst",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }

            Spacer(modifier = Modifier.height(12.dp)) //space vertically

            Text(
                text = "Welcome, A212022",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(12.dp)) //space vertically

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "March 2026 Budget",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            } //end header box

            Spacer(modifier = Modifier.height(20.dp)) //space vertically

            ExpandableWeekCard(
                title = "Week 1 (Mar 1-7)",
                amountSpent = 95.0,
                isPastWeek = true,
                uiState = uiState
            )

            ExpandableWeekCard(
                title = "Week 2 (Mar 8-14)",
                amountSpent = 40.0,
                isPastWeek = true,
                uiState = uiState
            )

            ExpandableWeekCard(
                title = "Week 3 (Mar 15-21)",
                amountSpent = 60.0,
                isPastWeek = true,
                uiState = uiState
            )

            ExpandableWeekCard(
                title = "Week 4 (Mar 22-28)",
                amountSpent = uiState.totalSpent, //pulls from the ViewModel
                isPastWeek = false,
                addedItem = uiState.savedItemName,
                uiState = uiState
            )

            Spacer(modifier = Modifier.height(120.dp))
        }

        //--FLOATING ACTION BUTTON--
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 100.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.primary)
                .clickable { onNextButtonClicked() }
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "+ ",
                    fontSize = 20.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "ADD ITEM",
                    fontSize = 16.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        //--BOTTOM NAVIGATION--
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BottomNavItem(title = "Lists", icon = Icons.Default.List, isSelected = true, onClick = {})

            // Navigate to Eco Tips Screen
            BottomNavItem(
                title = "Eco Tips",
                icon = Icons.Default.Info,
                isSelected = false,
                onClick = onEcoTipsClicked
            )

            // Navigate to Analytics/Charts Screen
            BottomNavItem(
                title = "Analytics",
                icon = Icons.Default.BarChart,
                isSelected = false,
                onClick = onAnalyticsClicked
            )
        }
    }
}

@Composable
fun ExpandableWeekCard(
    title: String,
    amountSpent: Double,
    isPastWeek: Boolean,
    addedItem: String = "",
    uiState: GroceryUiState
) {
    var isExpanded by remember { mutableStateOf(false) }
    val budgetLimit = 100.0
    val isOverBudget = amountSpent > budgetLimit && !isPastWeek
    val progressFraction = (amountSpent / budgetLimit).toFloat().coerceIn(0f, 1f)
    val formattedAmount = String.format("%.2f", amountSpent) // Forces 2 decimals

    val cardBackgroundColor by animateColorAsState(
        targetValue = if (isOverBudget) {
            Color(0xFFFFEBEE) // Turns light red if user input more than budget
        } else if (isExpanded) {
            MaterialTheme.colorScheme.primaryContainer //highlights when open
        } else if (isPastWeek) {
            MaterialTheme.colorScheme.surfaceVariant //grayed out for past weeks
        } else {
            MaterialTheme.colorScheme.secondaryContainer //background
        }
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isExpanded) 6.dp else 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
            .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.displayMedium,
                    color = if (isPastWeek) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.weight(1f))

                ExpandWeekButton(
                    expanded = isExpanded,
                    isPastWeek = isPastWeek,
                    onClick = { isExpanded = !isExpanded } //click
                )
            }

            if (isExpanded) {
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(4.dp)).background(Color.LightGray)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFraction)
                                .height(8.dp)
                                .background(if (isOverBudget) Color.Red else MaterialTheme.colorScheme.primary)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "RM $formattedAmount / 100",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isOverBudget) Color.Red else if (isPastWeek) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.primary
                    )
                }

                // Show warning message if over budget
                if (isOverBudget) {
                    Text(
                        text = "⚠️ Warning: You are over budget!",
                        color = Color.Red,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Grocery List:",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (isPastWeek) {
                    // --- FOR WEEKS 1, 2, and 3 ---
                    // Since these are finished, just show a static placeholder
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Check, null, tint = MaterialTheme.colorScheme.outline, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Weekly Essentials", color = MaterialTheme.colorScheme.outline)
                    }
                } else if (uiState.savedItems.isEmpty()) {
                    // --- FOR WEEK 4 (EMPTY) ---
                    Text(
                        text = "No items yet",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                } else {
                    // --- FOR WEEK 4 (WITH ITEMS) ---
                    // Only Week 4 will loop through added items
                    uiState.savedItems.forEach { item ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Check, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = item, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavItem(title: String, icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {
    val color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
    Column(
        modifier = Modifier.clickable { onClick() }.padding(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = color,
            modifier = Modifier.size(28.dp)
        )
        Text(
            text = title,
            fontSize = 12.sp,
            color = color,
            fontWeight = if(isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun ExpandWeekButton(
    expanded: Boolean,
    isPastWeek: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = if (expanded) "Collapse" else "Expand",
            tint = if (isPastWeek) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.primary
        )
    }
}