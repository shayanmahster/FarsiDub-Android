package com.farsidub.android.providers

import com.farsidub.android.models.DubConfiguration

enum class ConnectionStatus {
    Disconnected,
    Connecting,
    Connected,
    Error
}

/**
 * Public contract implemented by live dubbing providers
 * (Gemini 4 Live & OpenAI Realtime).
 */
interface LiveDubProvider {
    var onStateChanged: ((ConnectionStatus, String) -> Unit)?
    var onAudioData: ((ByteArray) -> Unit)?
    var onTranscriptDelta: ((String) -> Unit)?
    var onTurnComplete: (() -> Unit)?
    var onInterrupted: (() -> Unit)?
    var onError: ((String) -> Unit)?

    fun connect(config: DubConfiguration)
    fun sendAudioChunk(pcm16Data: ByteArray)
    fun disconnect()
}
