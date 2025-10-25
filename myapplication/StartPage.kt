package com.example.myapplication

import android.media.MediaPlayer
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch

@Composable
fun StartPage(navController: NavHostController, bgmPlayer: MediaPlayer) {
    val flashScale = remember { Animatable(0f) }
    var isFlashing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    var showSettings by remember { mutableStateOf(false) }
    var bgmOn by remember { mutableStateOf(BGMState.isOn) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(enabled = !isFlashing && !showSettings) {
                isFlashing = true
                scope.launch {
                    flashScale.animateTo(targetValue = 50f, animationSpec = tween(700))
                    navController.navigate("main") {
                        popUpTo("start") { inclusive = true }
                    }
                }
            }
    ) {
        // Background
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

        // Click instruction
        Text(
            text = "CLICK ANYWHERE TO START",
            fontSize = 18.sp,
            color = Color.Black,
            fontWeight = FontWeight.Medium,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
        )

        // Settings button
        IconButton(
            onClick = { showSettings = true },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.settings),
                contentDescription = "Settings",
                tint = Color.Unspecified,
                modifier = Modifier.size(32.dp)
            )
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

        // Flash overlay
        if (isFlashing) {
            Surface(
                modifier = Modifier
                    .size(100.dp)
                    .scale(flashScale.value)
                    .align(Alignment.Center),
                color = Color.White,
                shape = CircleShape
            ) {}
        }
    }
}
