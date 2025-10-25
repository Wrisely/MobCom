package com.example.myapplication

import android.app.Activity
import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.shadow
import androidx.navigation.NavHostController

@Composable
fun MainPage(navController: NavHostController, bgmPlayer: MediaPlayer) {
    val activity = (LocalContext.current as? Activity)
    var showSettings by remember { mutableStateOf(false) }
    var bgmOn by remember { mutableStateOf(BGMState.isOn) }

    Box(modifier = Modifier.fillMaxSize()) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.phaidei),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Title
        Column(
            modifier = Modifier
                .padding(top = 80.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("SPACESHIP", fontSize = 34.sp, color = Color.Black, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text("MNEMOSYNE", fontSize = 34.sp, color = Color.Black, fontWeight = FontWeight.Bold)
        }

        // Buttons
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            StartButton("START") {
                if (CutsceneState.hasSeenCutscene) {
                    navController.navigate("sector")
                } else {
                    navController.navigate("cutscene")
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            StartButton("SETTINGS") { showSettings = true }
            Spacer(modifier = Modifier.height(8.dp))
            StartButton("STORIES") { /* TODO */ }
            Spacer(modifier = Modifier.height(8.dp))
            StartButton("HELP") { /* TODO */ }
            Spacer(modifier = Modifier.height(8.dp))
            StartButton("CIPHERS") { /* TODO */ }
            Spacer(modifier = Modifier.height(8.dp))
            StartButton("QUIT") { activity?.finish() }
        }

        // Progress bar at bottom
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("PROGRESS", color = Color.White, fontSize = 14.sp)
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(20.dp)
                    .background(Color.Gray, shape = RoundedCornerShape(6.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.4f) // example progress
                        .fillMaxHeight()
                        .background(Color.Green, shape = RoundedCornerShape(6.dp))
                )
            }
        }

        // Settings popup
        if (showSettings) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier.size(300.dp, 400.dp),
                    color = Color.Gray,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        // X button at top-right of the Surface
                        IconButton(
                            onClick = { showSettings = false },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(8.dp) // instead of offset
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.x),
                                contentDescription = "Close",
                                tint = Color.White
                            )
                        }

                        // BGM toggle
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("BGM", fontSize = 20.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(12.dp))

                            Image(
                                painter = painterResource(id = if (bgmOn) R.drawable.check else R.drawable.x),
                                contentDescription = "BGM Toggle",
                                modifier = Modifier
                                    .size(50.dp)
                                    .clickable {
                                        BGMState.isOn = !BGMState.isOn
                                        bgmOn = BGMState.isOn
                                        if (bgmOn) {
                                            if (!bgmPlayer.isPlaying) bgmPlayer.start()
                                        } else {
                                            if (bgmPlayer.isPlaying) bgmPlayer.pause()
                                        }
                                    }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StartButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .width(220.dp)
            .height(48.dp)
            .shadow(6.dp, shape = RoundedCornerShape(10.dp)),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
    ) {
        Text(text, fontSize = 18.sp, color = Color.White)
    }
}
