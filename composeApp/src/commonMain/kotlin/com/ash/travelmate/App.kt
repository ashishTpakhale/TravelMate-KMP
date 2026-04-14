package com.ash.travelmate

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.ash.travelmate.listings.TravelListingScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        TravelListingScreen()
    }
}