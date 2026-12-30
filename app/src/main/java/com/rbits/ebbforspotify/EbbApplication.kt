package com.rbits.ebbforspotify

import android.app.Application

class EbbApplication : Application() {
    val appContainer = AppContainer()
}

class AppContainer {
    var musicService : MusicService? = null
}