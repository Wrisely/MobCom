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
fun Sector8Level1(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.backbutton),
            contentDescription = "Back",
            modifier = Modifier
                .padding(16.dp)
                .size(50.dp)
                .clickable { navController.navigate("sector3") }
                .align(Alignment.TopStart)
        )
        Text(
            text = "Sector 8 Level 1 - Coming Soon",
            fontSize = 24.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
