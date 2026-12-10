package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

/**
 * 100% offline synthesized PCM sound effects engine (Web Audio API equivalent on Android).
 * Generates xylophone chimes, bubble pops, sparkle sweeps, celebration fanfare, and applause.
 */
class SoundSynthEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val sampleRate = 22050

    fun playPop() {
        playToneSequence(
            listOf(
                Note(freq = 520.0, durationMs = 55, slideToFreq = 880.0, volume = 0.35),
            )
        )
    }

    fun playXylophoneClick(noteIndex: Int = 0) {
        val pentatonic = doubleArrayOf(523.25, 587.33, 659.25, 783.99, 880.0, 1046.50, 1174.66, 1318.51)
        val freq = pentatonic[noteIndex.mod(pentatonic.size)]
        playToneSequence(
            listOf(
                Note(freq = freq, durationMs = 170, volume = 0.38, isBell = true)
            )
        )
    }

    fun playSuccessChime() {
        playToneSequence(
            listOf(
                Note(freq = 523.25, durationMs = 110, volume = 0.35, isBell = true),
                Note(freq = 659.25, durationMs = 110, volume = 0.38, isBell = true),
                Note(freq = 783.99, durationMs = 120, volume = 0.40, isBell = true),
                Note(freq = 1046.50, durationMs = 260, volume = 0.44, isBell = true)
            )
        )
    }

    fun playGentleTryAgain() {
        playToneSequence(
            listOf(
                Note(freq = 330.0, durationMs = 140, volume = 0.28),
                Note(freq = 277.18, durationMs = 200, volume = 0.25)
            )
        )
    }

    fun playCelebrationAndApplause() {
        scope.launch {
            runCatching {
                val melodySamples = renderNotes(
                    listOf(
                        Note(freq = 523.25, durationMs = 100, volume = 0.36, isBell = true),
                        Note(freq = 659.25, durationMs = 100, volume = 0.38, isBell = true),
                        Note(freq = 783.99, durationMs = 100, volume = 0.40, isBell = true),
                        Note(freq = 1046.50, durationMs = 220, volume = 0.44, isBell = true),
                        Note(freq = 783.99, durationMs = 100, volume = 0.38, isBell = true),
                        Note(freq = 1046.50, durationMs = 340, volume = 0.48, isBell = true)
                    )
                )
                val applauseLen = (sampleRate * 0.85).toInt()
                val applause = ShortArray(applauseLen)
                val rand = Random(42)
                var prev = 0.0
                for (i in 0 until applauseLen) {
                    val t = i.toDouble() / sampleRate
                    val clapPulse = 0.55 + 0.45 * sin(2.0 * PI * 9.5 * t) * sin(2.0 * PI * 14.0 * t)
                    val env = sin(PI * (i.toDouble() / applauseLen))
                    val white = rand.nextDouble(-1.0, 1.0)
                    // Simple band-ish smoothing for soft crowd clap texture
                    prev = prev * 0.65 + white * 0.35
                    val sample = (prev * clapPulse * env * 0.28 * Short.MAX_VALUE).toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    applause[i] = sample.toShort()
                }
                val combined = ShortArray(melodySamples.size + applause.size)
                melodySamples.copyInto(combined, 0)
                // Overlap slightly for lively feel
                val overlapStart = (melodySamples.size * 0.55).toInt().coerceAtMost(melodySamples.size)
                for (i in applause.indices) {
                    val idx = overlapStart + i
                    if (idx < combined.size) {
                        val mixed = (combined[idx].toInt() + applause[i].toInt())
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                        combined[idx] = mixed.toShort()
                    }
                }
                playPcm(combined)
            }
        }
    }

    private data class Note(
        val freq: Double,
        val durationMs: Int,
        val slideToFreq: Double? = null,
        val volume: Double = 0.35,
        val isBell: Boolean = false
    )

    private fun playToneSequence(notes: List<Note>) {
        scope.launch {
            runCatching {
                val pcm = renderNotes(notes)
                playPcm(pcm)
            }
        }
    }

    private fun renderNotes(notes: List<Note>): ShortArray {
        val totalSamples = notes.sumOf { (sampleRate * it.durationMs) / 1000 }
        val buffer = ShortArray(totalSamples)
        var offset = 0
        for (note in notes) {
            val count = (sampleRate * note.durationMs) / 1000
            for (i in 0 until count) {
                val progress = i.toDouble() / count.coerceAtLeast(1)
                val t = i.toDouble() / sampleRate
                val currentFreq = if (note.slideToFreq != null) {
                    note.freq + (note.slideToFreq - note.freq) * progress
                } else {
                    note.freq
                }
                val attack = (i / (sampleRate * 0.008)).coerceAtMost(1.0)
                val decay = exp(-progress * if (note.isBell) 4.2 else 2.5)
                val fundamental = sin(2.0 * PI * currentFreq * t)
                val harmonic = if (note.isBell) {
                    0.35 * sin(2.0 * PI * currentFreq * 2.0 * t) +
                        0.12 * sin(2.0 * PI * currentFreq * 3.0 * t)
                } else {
                    0.15 * sin(2.0 * PI * currentFreq * 2.0 * t)
                }
                val value = ((fundamental + harmonic) * attack * decay * note.volume * Short.MAX_VALUE)
                    .toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                if (offset + i < buffer.size) {
                    buffer[offset + i] = value.toShort()
                }
            }
            offset += count
        }
        return buffer
    }

    private fun playPcm(pcm: ShortArray) {
        if (pcm.isEmpty()) return
        val byteLen = pcm.size * 2
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(byteLen)
        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(minBuf)
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()
        try {
            track.write(pcm, 0, pcm.size)
            track.play()
            val durationMs = (pcm.size * 1000L) / sampleRate + 60L
            Thread.sleep(durationMs)
        } finally {
            runCatching {
                track.stop()
                track.release()
            }
        }
    }
}
