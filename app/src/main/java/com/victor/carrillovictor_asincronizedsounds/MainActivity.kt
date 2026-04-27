package com.victor.carrillovictor_asincronizedsounds

import android.media.MediaPlayer
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private var mediaPlayer1: MediaPlayer? = null
    private var mediaPlayer2: MediaPlayer? = null
    private val TAG = "AsyncSounds"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnSound1 = findViewById<Button>(R.id.btnSound1)
        val btnSound2 = findViewById<Button>(R.id.btnSound2)

        btnSound1.setOnClickListener {
            loadAndPlay(1, R.raw.asereje)
        }

        btnSound2.setOnClickListener {
            loadAndPlay(2, R.raw.imblue)
        }
    }

    private fun loadAndPlay(songId: Int, resourceId: Int) {
        lifecycleScope.launch {
            Log.i(TAG, "Button $songId pressed: Initializing Async Load...")

            // Release the specific player if it's already in use
            if (songId == 1) {
                mediaPlayer1?.stop()
                mediaPlayer1?.release()
                mediaPlayer1 = null
            } else {
                mediaPlayer2?.stop()
                mediaPlayer2?.release()
                mediaPlayer2 = null
            }

            try {
                val mp = MediaPlayer()
                val afd = resources.openRawResourceFd(resourceId)
                mp.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()

                mp.setOnPreparedListener { player ->
                    Log.i(TAG, "Song $songId is PREPARED. Starting playback now.")
                    player.start()
                }

                mp.setOnErrorListener { _, what, extra ->
                    Log.e(TAG, "Error in Song $songId: what=$what, extra=$extra")
                    true
                }

                // Load the file asynchronously
                Log.d(TAG, "Song $songId: prepareAsync() called...")
                mp.prepareAsync()

                // Save reference to the player
                if (songId == 1) mediaPlayer1 = mp else mediaPlayer2 = mp

            } catch (e: Exception) {
                Log.e(TAG, "Failed to initialize MediaPlayer for Song $songId", e)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer1?.release()
        mediaPlayer2?.release()
        mediaPlayer1 = null
        mediaPlayer2 = null
    }
}
