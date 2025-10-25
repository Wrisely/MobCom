package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun Sector7(navController: NavHostController) {
    val screenHeight = androidx.compose.ui.platform.LocalConfiguration.current.screenHeightDp.dp
    val buttonHeight = (screenHeight - 150.dp) / 4  // same as SectorPage buttons
    val levels = List(5) { "Level ${it + 1}" }

    Box(modifier = Modifier.fillMaxSize()) {

        // Back button → goes back to SectorPage
        Image(
            painter = painterResource(id = R.drawable.backbutton),
            contentDescription = "Back",
            modifier = Modifier
                .padding(16.dp)
                .size(50.dp)
                .clickable { navController.navigate("sector") }
                .align(Alignment.TopStart)
        )

        // Level buttons
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val sectorNumber = 7
            items(levels) { level ->
                val levelNumber = level.split(" ")[1]
                Button(
                    onClick = { navController.navigate("sector${sectorNumber}level$levelNumber") },
                    modifier = Modifier
                        .width(280.dp)
                        .height(buttonHeight),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                ) {
                    Text(level, fontSize = 24.sp, color = Color.White)
                }
            }
        }

    }
}