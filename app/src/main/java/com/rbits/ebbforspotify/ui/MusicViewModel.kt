package com.rbits.ebbforspotify.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.rbits.ebbforspotify.data.PlaybackRepository
import com.rbits.ebbforspotify.data.database.model.Track

class MusicViewModel(
    private val playbackRepository: PlaybackRepository,
) : ViewModel() {
    val playerState = playbackRepository.playerState

    fun playTrack(track: Track) {
        playbackRepository.playTrack(track)
    }

    companion object {
        fun factory(playbackRepository: PlaybackRepository) = viewModelFactory {
            initializer {
                MusicViewModel(playbackRepository)
            }
        }
    }
}
