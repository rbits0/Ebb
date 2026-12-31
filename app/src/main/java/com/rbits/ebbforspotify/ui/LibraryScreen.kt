package com.rbits.ebbforspotify.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.rbits.ebbforspotify.data.PlayerState
import com.rbits.ebbforspotify.data.Source
import com.rbits.ebbforspotify.data.database.model.Track
import com.rbits.ebbforspotify.ui.theme.EbbTheme

@Composable
fun LibraryScreen(
    playerState: PlayerState,
    playTrack: (Track) -> Unit,
    modifier: Modifier = Modifier,
) {
    val localContext = LocalContext.current

    // Spotify won't connect if it is not running in the background
    fun openMusicApp() {
        val spotifyIntent = localContext.packageManager.getLaunchIntentForPackage("com.spotify.music")
        localContext.startActivity(spotifyIntent)
        // Spotify will connect when Ebb is opened again
    }

    fun playSong() {
        val trackId = "1k1Bqnv2R0uJXQN4u6LKYt"
        val track = Track(trackId, Source.Spotify, "", "", Source.Spotify, 0, null)
        playTrack(track)
    }


    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Button(
            onClick = ::openMusicApp,
            enabled = !playerState.isConnected,
            modifier = Modifier
                .padding(innerPadding),
        ) {
            Text("Connect")
        }

        Button(
            onClick = ::playSong,
            enabled = playerState.isConnected,
        ) {
            Text("Play")
        }
    }

}
@Preview(showBackground = true)
@Composable
fun LibraryScreenPreview() {
    EbbTheme {
        LibraryScreen(playerState = PlayerState(), playTrack = {})
    }
}
