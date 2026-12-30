package com.rbits.ebbforspotify

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItem
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.rbits.ebbforspotify.ui.theme.EbbTheme

const val TAG: String = "com.rbits.ebbforspotify"

class MainActivity : ComponentActivity() {
    private var musicService: MusicService? = null

    private val musicConnection = object : ServiceConnection {
        override fun onServiceConnected(className: ComponentName, service: IBinder) {
            val binder = service as MusicService.LocalBinder
            musicService = binder.getService()
            (applicationContext as EbbApplication).appContainer.musicService = musicService
            musicService?.connect()
            Log.i(TAG, "musicService connected")
        }

        override fun onServiceDisconnected(className: ComponentName) {
            onMusicServiceDisconnected()
        }
    }

    fun onMusicServiceDisconnected() {
        musicService?.disconnect()
        musicService = null
        (applicationContext as EbbApplication).appContainer.musicService = null
        Log.i(TAG, "musicService disconnected")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EbbTheme {
                EbbApp()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        val musicServiceIntent = Intent(this, MusicService::class.java)
        bindService(musicServiceIntent, musicConnection, Context.BIND_AUTO_CREATE)
    }

    override fun onStop() {
        super.onStop()
        unbindService(musicConnection)
        onMusicServiceDisconnected()
    }
}

@PreviewScreenSizes
@Composable
fun EbbApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    NavigationSuiteScaffold(
        navigationItems = {
            AppDestinations.entries.forEach {
                NavigationSuiteItem(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label,
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Greeting(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    HOME("Home", R.drawable.ic_home),
    FAVORITES("Favorites", R.drawable.ic_favorite),
    PROFILE("Profile", R.drawable.ic_account_box),
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val localContext = LocalContext.current

//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )

    Button(
        onClick = {
            (localContext.applicationContext as EbbApplication).appContainer
                .musicService
                ?.openMusicApp()
        },
        modifier = modifier,
    ) { }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EbbTheme {
        Greeting("Android")
    }
}