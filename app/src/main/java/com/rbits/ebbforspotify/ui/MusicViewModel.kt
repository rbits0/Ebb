package com.rbits.ebbforspotify.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.rbits.ebbforspotify.data.PlaybackRepository
import com.rbits.ebbforspotify.data.TrackId

class MusicViewModel(
    private val playbackRepository: PlaybackRepository,
) : ViewModel() {
    val playerState = playbackRepository.playerState

    fun playTrack(trackId: TrackId) {
        playbackRepository.playTrack(trackId)
    }

    companion object {
        fun factory(playbackRepository: PlaybackRepository) = viewModelFactory {
            initializer {
                MusicViewModel(playbackRepository)
            }
        }
    }
}
