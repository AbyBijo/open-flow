package com.abybijo.openflow

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.os.Handler
import android.os.Looper
import kotlin.math.PI
import kotlin.math.sin

/**
 * Start/stop dictation sounds, like Wispr Flow: a rising two-tone
 * "du du" when a dictation starts, a falling two-tone when it stops,
 * so the two are distinguishable by ear alone.
 *
 * Why not ToneGenerator any more: the v2.4.3 chime used
 * ToneGenerator on STREAM_MUSIC with the quiet in-call property
 * tones (TONE_PROP_BEEP / BEEP2, 90/110 ms). On the user's phone it
 * was simply not heard — media volume is commonly turned down, and
 * those tones are subtle even at full volume. These sounds are
 * synthesised PCM instead (no binary asset — the app ships none),
 * played as a notification-sonification: that volume is independent
 * of the media volume and is normally up. Silent and vibrate mode
 * are respected explicitly — no sound when the ringer is not normal.
 *
 * Best effort only: any failure is swallowed. A sound must never
 * break starting or stopping a recording.
 */
object DictationChime {

    private const val SAMPLE_RATE = 44100

    /** Rising: low then high — "starting". */
    private val startBuffer: ShortArray by lazy {
        synth(listOf(880.0 to 90, 1318.5 to 140))
    }

    /** Falling: high then low — "stopping". */
    private val stopBuffer: ShortArray by lazy {
        synth(listOf(1318.5 to 90, 880.0 to 140))
    }

    fun playStart(context: Context) = play(context, startBuffer)

    fun playStop(context: Context) = play(context, stopBuffer)

    private fun play(context: Context, buffer: ShortArray) {
        try {
            val audioManager =
                context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager ?: return
            // Respect the phone's silent / vibrate mode.
            if (audioManager.ringerMode != AudioManager.RINGER_MODE_NORMAL) return
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(SAMPLE_RATE)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(buffer.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            track.write(buffer, 0, buffer.size)
            track.setVolume(1.0f)
            track.play()
            val durationMs = buffer.size * 1000L / SAMPLE_RATE
            Handler(Looper.getMainLooper()).postDelayed({
                try { track.stop() } catch (_: Exception) { }
                try { track.release() } catch (_: Exception) { }
            }, durationMs + 120)
        } catch (_: Exception) {
            // No sound — the recording still starts / stops.
        }
    }

    /**
     * Sine notes back to back, each with a raised-cosine envelope so
     * there are no clicks at the joins. Amplitude is deliberately
     * strong (0.55 of full scale): this has to be clearly audible
     * over room noise, which the old property tones were not.
     */
    private fun synth(notes: List<Pair<Double, Int>>): ShortArray {
        val totalSamples = notes.sumOf { SAMPLE_RATE * it.second / 1000 }
        val out = ShortArray(totalSamples)
        var offset = 0
        for ((freq, ms) in notes) {
            val count = SAMPLE_RATE * ms / 1000
            for (i in 0 until count) {
                val t = i.toDouble() / SAMPLE_RATE
                val envelope = 0.5 - 0.5 * kotlin.math.cos(2.0 * PI * i / count)
                val sample = sin(2.0 * PI * freq * t) * envelope * 0.55
                out[offset + i] = (sample * Short.MAX_VALUE).toInt().toShort()
            }
            offset += count
        }
        return out
    }
}
