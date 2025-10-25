package com.example.myapplication

import android.media.MediaPlayer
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.compose.ui.unit.Dp

@Composable
fun SectorPage(navController: NavHostController, bgmPlayer: MediaPlayer) {
    // Your original SectorPage code here
    // Use bgmPlayer if needed {
    val screenHeight = androidx.compose.ui.platform.LocalConfiguration.current.screenHeightDp.dp
    val buttonHeight = (screenHeight - 150.dp) / 4  // 4 buttons fit fully, leave top padding

    Box(modifier = Modifier.fillMaxSize()) {

        // Back button (top-left)
        Image(
            painter = painterResource(id = R.drawable.backbutton),
            contentDescription = "Back",
            modifier = Modifier
                .padding(16.dp)
                .size(50.dp)
                .clickable { navController.navigate("main") }
                .align(Alignment.TopStart)
        )

        // ✅ Play button (top-right) to replay cutscene
        Image(
            painter = painterResource(id = R.drawable.playbutton), // <-- your play icon
            contentDescription = "Play Cutscene",
            modifier = Modifier
                .padding(16.dp)
                .size(50.dp)
                .clickable {
                    // Reset state so cutscene plays again
                    CutsceneState.hasSeenCutscene = false
                    navController.navigate("cutscene") {
                        popUpTo("sector") { inclusive = true }
                    }
                }
                .align(Alignment.TopEnd)
        )

        val sectors = List(8) { "SECTOR ${it + 1}" }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(sectors) { sector ->
                SectorButton(sector, buttonHeight) {
                    // ✅ Make buttons functional
                    val route = sector.lowercase().replace(" ", "") // "SECTOR 1" -> "sector1"
                    navController.navigate(route)
                }
            }
        }
    }
}

@Composable
fun SectorButton(text: String, height: Dp, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .width(280.dp)
            .height(height),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
    ) {
        Text(text, fontSize = 24.sp, color = Color.White)
    }
}
