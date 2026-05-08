package com.fury.stealthcalc.presentation.calculator

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CropSquare
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LooksOne
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Paid
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ConverterScreen() {
    val items = listOf(
        Pair("Currency", Icons.Default.Paid),
        Pair("Length", Icons.Default.Straighten),
        Pair("Mass", Icons.Default.MonitorWeight),
        Pair("Area", Icons.Default.CropSquare),
        Pair("Time", Icons.Default.AccessTime),
        Pair("Finance", Icons.Default.Savings),
        Pair("Data", Icons.Default.Storage),
        Pair("Date", Icons.Default.DateRange),
        Pair("Discount", Icons.Default.LocalOffer),
        Pair("Volume", Icons.Default.ViewInAr),
        Pair("Numeral system", Icons.Default.LooksOne),
        Pair("Speed", Icons.Default.Speed),
        Pair("Temperature", Icons.Default.Thermostat),
        Pair("BMI", Icons.Default.AccessibilityNew)
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 32.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalArrangement = Arrangement.spacedBy(48.dp)
    ) {
        items(items) { item ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { /* Handle click later */ }
            ) {
                Icon(
                    imageVector = item.second,
                    contentDescription = item.first,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = item.first,
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Light
                )
            }
        }
    }
}
