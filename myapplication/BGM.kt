package com.example.myapplication

import android.content.Context
import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.common.Player

object BGM {
    private var player: ExoPlayer? = null

    // Call once at app start
    fun init(context: Context, resId: Int) {
        if (player == null) {
            val uri = Uri.parse("android.resource://${context.packageName}/raw/${context.resources.getResourceEntryName(resId)}")
            player = ExoPlayer.Builder(context).build().apply {
                setMediaItem(MediaItem.fromUri(uri))
                repeatMode = Player.REPEAT_MODE_ONE
                prepare() // preload
            }
        }
    }

    fun play() {
        if (BGMState.isOn) {
            player?.playWhenReady = true
        }
    }

    fun pause() {
        player?.pause()
    }

    fun release() {
        player?.release()
        player = null
    }
}
