package com.example.myapplication

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {

    lateinit var bgmPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize BGM MediaPlayer
        bgmPlayer = MediaPlayer.create(this, R.raw.bgm)
        bgmPlayer.isLooping = true
        if (BGMState.isOn) bgmPlayer.start()

        setContent {
            MyApp(bgmPlayer)
        }
    }
}

@Composable
fun MyApp(bgmPlayer: MediaPlayer) {
    val navController = rememberNavController()

    Surface(color = MaterialTheme.colorScheme.background) {
        NavHost(navController = navController, startDestination = "start") {
            composable("start") { StartPage(navController, bgmPlayer) }
            composable("main") { MainPage(navController, bgmPlayer) }
            composable("cutscene") { CutscenePage(navController, bgmPlayer) }
            composable("sector") { SectorPage(navController, bgmPlayer) }

            // Sector pages
            for (s in 1..8) {
                composable("sector$s") {
                    when (s) {
                        1 -> Sector1(navController)
                        2 -> Sector2(navController)
                        3 -> Sector3(navController)
                        4 -> Sector4(navController)
                        5 -> Sector5(navController)
                        6 -> Sector6(navController)
                        7 -> Sector7(navController)
                        8 -> Sector8(navController)
                    }
                }

                // Levels inside sectors
                for (l in 1..5) {
                    composable("sector${s}level$l") {
                        when (s) {
                            1 -> when (l) {
                                1 -> Sector1Level1(navController)
                                2 -> Sector1Level2(navController)
                                3 -> Sector1Level3(navController)
                                4 -> Sector1Level4(navController)
                                5 -> Sector1Level5(navController)
                            }
                            2 -> when (l) {
                                1 -> Sector2Level1(navController)
                                2 -> Sector2Level2(navController)
                                3 -> Sector2Level3(navController)
                                4 -> Sector2Level4(navController)
                                5 -> Sector2Level5(navController)
                            }
                            3 -> when (l) {
                                1 -> Sector3Level1(navController)
                                2 -> Sector3Level2(navController)
                                3 -> Sector3Level3(navController)
                                4 -> Sector3Level4(navController)
                                5 -> Sector3Level5(navController)
                            }
                            4 -> when (l) {
                                1 -> Sector4Level1(navController)
                                2 -> Sector4Level2(navController)
                                3 -> Sector4Level3(navController)
                                4 -> Sector4Level4(navController)
                                5 -> Sector4Level5(navController)
                            }
                            5 -> when (l) {
                                1 -> Sector5Level1(navController)
                                2 -> Sector5Level2(navController)
                                3 -> Sector5Level3(navController)
                                4 -> Sector5Level4(navController)
                                5 -> Sector5Level5(navController)
                            }
                            6 -> when (l) {
                                1 -> Sector6Level1(navController)
                                2 -> Sector6Level2(navController)
                                3 -> Sector6Level3(navController)
                                4 -> Sector6Level4(navController)
                                5 -> Sector6Level5(navController)
                            }
                            7 -> when (l) {
                                1 -> Sector7Level1(navController)
                                2 -> Sector7Level2(navController)
                                3 -> Sector7Level3(navController)
                                4 -> Sector7Level4(navController)
                                5 -> Sector7Level5(navController)
                            }
                            8 -> when (l) {
                                1 -> Sector8Level1(navController)
                                2 -> Sector8Level2(navController)
                                3 -> Sector8Level3(navController)
                                4 -> Sector8Level4(navController)
                                5 -> Sector8Level5(navController)
                            }
                        }
                    }
                }
            }
        }
    }
}
