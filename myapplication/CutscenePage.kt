package com.example.myapplication

import android.media.MediaPlayer
import android.net.Uri
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import androidx.media3.common.AudioAttributes
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import kotlinx.coroutines.launch

@Composable
fun CutscenePage(navController: NavHostController, bgmPlayer: MediaPlayer) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val flashScale = remember { Animatable(0f) }
    var isFlashing by remember { mutableStateOf(false) }
    var videoFinished by remember { mutableStateOf(false) }

    // Pause BGM while video plays
    LaunchedEffect(Unit) {
        if (BGMState.isOn && bgmPlayer.isPlaying) {
            bgmPlayer.pause()
        }
    }

    // Setup ExoPlayer
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val uri = Uri.parse("android.resource://${context.packageName}/raw/phainonvid")
            val mediaItem = MediaItem.fromUri(uri)
            setMediaItem(mediaItem)
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(androidx.media3.common.C.USAGE_MEDIA)
                    .setContentType(androidx.media3.common.C.CONTENT_TYPE_MOVIE)
                    .build(),
                true
            )
            volume = 1f
            playWhenReady = true
            prepare()
        }
    }

    // Listen for video end to resume BGM only if BGM is on
    DisposableEffect(exoPlayer) {
        val listener = object : Player.Listener {
            override fun onPlaybackStateChanged(state: Int) {
                if (state == Player.STATE_ENDED) {
                    videoFinished = true
                    CutsceneState.hasSeenCutscene = true
                    if (BGMState.isOn && !bgmPlayer.isPlaying) {
                        bgmPlayer.start()
                    }
                }
            }
        }
        exoPlayer.addListener(listener)

        onDispose {
            exoPlayer.removeListener(listener)
            exoPlayer.release()
            if (BGMState.isOn && !bgmPlayer.isPlaying) {
                bgmPlayer.start()
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (!videoFinished) {
            // Video player
            AndroidView(
                factory = { ctx ->
                    PlayerView(ctx).apply {
                        player = exoPlayer
                        useController = false
                        resizeMode = AspectRatioFrameLayout.RESIZE_MODE_ZOOM
                    }
                },
                modifier = Modifier.fillMaxSize()
            )

            // Skip button top-right
            Image(
                painter = painterResource(id = R.drawable.skip),
                contentDescription = "Skip",
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
                    .size(50.dp)
                    .clickable {
                        exoPlayer.stop()
                        videoFinished = true
                        CutsceneState.hasSeenCutscene = true
                        if (BGMState.isOn && !bgmPlayer.isPlaying) {
                            bgmPlayer.start()
                        }
                    }
            )
        } else {
            // After video: photo + "START TO PLAY" + click flash
            Image(
                painter = painterResource(id = R.drawable.phainonphoto),
                contentDescription = "After Video Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "START TO PLAY",
                color = Color.Black,
                fontSize = 28.sp,
                modifier = Modifier.align(Alignment.Center)
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(enabled = !isFlashing) {
                        isFlashing = true
                        scope.launch {
                            flashScale.animateTo(targetValue = 50f, animationSpec = tween(700))
                            navController.navigate("sector") {
                                popUpTo("main") { inclusive = true }
                            }
                        }
                    }
            )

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
}
