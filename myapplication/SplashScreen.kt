package com.example.myapplication

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.layout.ContentScale

@Composable
fun StartPageWithFlash(navController: NavHostController) {
    val context = LocalContext.current
    val flashScale = remember { Animatable(0f) }
    var isFlashing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(enabled = !isFlashing) {
                // Trigger flash animation on click
                isFlashing = true
                scope.launch {
                    flashScale.animateTo(
                        targetValue = 50f,
                        animationSpec = tween(700)
                    )
                    // Navigate to MainPage after flash
                    navController.navigate("main") {
                        popUpTo("start") { inclusive = true }
                    }
                }
            }
    ) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.phaidei),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize()
        )

        // Title at top
        Column(
            modifier = Modifier
                .padding(top = 80.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SPACESHIP",
                fontSize = 34.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "MNEMOSYNE",
                fontSize = 34.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }

        // Click instruction at bottom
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

        // Flash overlay effect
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
