package com.fury.stealthcalc.presentation.calculator

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessibilityNew
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.CropSquare
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.LooksOne
import androidx.compose.material.icons.rounded.MonitorWeight
import androidx.compose.material.icons.rounded.Paid
import androidx.compose.material.icons.rounded.Savings
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.ViewInAr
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
        Pair("Currency", Icons.Rounded.Paid),
        Pair("Length", Icons.Rounded.Straighten),
        Pair("Mass", Icons.Rounded.MonitorWeight),
        Pair("Area", Icons.Rounded.CropSquare),
        Pair("Time", Icons.Rounded.AccessTime),
        Pair("Finance", Icons.Rounded.Savings),
        Pair("Data", Icons.Rounded.Storage),
        Pair("Date", Icons.Rounded.DateRange),
        Pair("Discount", Icons.Rounded.LocalOffer),
        Pair("Volume", Icons.Rounded.ViewInAr),
        Pair("Numeral system", Icons.Rounded.LooksOne),
        Pair("Speed", Icons.Rounded.Speed),
        Pair("Temperature", Icons.Rounded.Thermostat),
        Pair("BMI", Icons.Rounded.AccessibilityNew)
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
