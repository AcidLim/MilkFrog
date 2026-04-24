package com.acid.milkfrog

import com.acid.milkfrog.R
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView


class MainActivity : AppCompatActivity() {

    private var player: ExoPlayer? = null
    private lateinit var playerView: PlayerView
    private lateinit var btnPlayPause: Button

    private lateinit var btnReplay: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        playerView = findViewById(R.id.playerView)
        btnPlayPause = findViewById(R.id.btnPlayPause)
        btnReplay = findViewById(R.id.btnReplay)

        setupPlayer()

        // 按钮点击事件
        btnPlayPause.setOnClickListener {
            player?.let {
                if (it.isPlaying) {
                    it.pause()
                    btnPlayPause.text = "播放"
                } else {
                    it.play()
                    btnPlayPause.text = "暂停"
                }
            }
        }
        btnReplay.setOnClickListener{
            player?.let {
                it.seekTo(0)
                it.play()
                btnPlayPause.text = "暂停"
            }
        }
    }

    private fun setupPlayer() {
        player = ExoPlayer.Builder(this).build().also { exoPlayer ->
            playerView.player = exoPlayer

            // 这里的 my_video 对应 res/raw/my_video.mp4
            val videoUri = Uri.parse("android.resource://$packageName/${R.raw.naiwa}")
            val mediaItem = MediaItem.fromUri(videoUri)

            exoPlayer.setMediaItem(mediaItem)
            exoPlayer.prepare()
            exoPlayer.playWhenReady = true // 自动播放
            exoPlayer.repeatMode = Player.REPEAT_MODE_ALL // 循环
        }
    }

    override fun onPause() {
        super.onPause()
        // 页面不可见时暂停播放
        player?.pause()
        btnPlayPause.text = "播放"
    }

    override fun onResume() {
        super.onResume()
        player?.play()
        btnPlayPause.text = "暂停"
    }

    // 记得在 Activity 销毁时释放播放器
    override fun onDestroy() {
        super.onDestroy()
        player?.release()
        player = null
    }
}
