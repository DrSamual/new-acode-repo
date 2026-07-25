package com.beat.play.utils

sealed class NetworkState {
    data object Available : NetworkState()
    data object Unavailable : NetworkState()
    data object Losing : NetworkState()
    data object Lost : NetworkState()
}