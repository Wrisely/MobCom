package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun Sector1Level2(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {

        // Back button → goes back to Sector1 page
        Image(
            painter = painterResource(id = R.drawable.backbutton),
            contentDescription = "Back",
            modifier = Modifier
                .padding(16.dp)
                .size(50.dp)
                .clickable { navController.navigate("sector1") }
                .align(Alignment.TopStart)
        )

        // Placeholder content
        Text(
            text = "Sector 1 Level 2 - Coming Soon",
            fontSize = 24.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
