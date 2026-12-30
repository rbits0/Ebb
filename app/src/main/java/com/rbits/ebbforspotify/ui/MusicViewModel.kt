package com.rbits.ebbforspotify.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.rbits.ebbforspotify.data.PlaybackRepository

class MusicViewModel(
    private val playbackRepository: PlaybackRepository,
) : ViewModel() {
    val playerState = playbackRepository.playerState

    companion object {
        fun factory(playbackRepository: PlaybackRepository) = viewModelFactory {
            initializer {
                MusicViewModel(playbackRepository)
            }
        }
    }
}
