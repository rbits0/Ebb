package com.rbits.ebbforspotify

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.rbits.ebbforspotify.ui.EbbApp
import com.rbits.ebbforspotify.ui.theme.EbbTheme

const val TAG: String = "com.rbits.ebbforspotify"

class MainActivity : ComponentActivity() {
    private val appContainer by lazy { (application as EbbApplication).appContainer }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EbbTheme {
                EbbApp(appContainer.musicViewModelFactory)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        appContainer.spotifyConnection.connect()
    }

    override fun onStop() {
        super.onStop()
        appContainer.spotifyConnection.disconnect()
    }

}
