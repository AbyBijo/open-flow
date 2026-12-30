package com.abybijo.openflow

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator

/**
 * Haptic feedback, driven straight at the vibration motor.
 *
 * The Keel lesson: a polite request to Android's touch-feedback
 * system can be silently ignored when the phone's system
 * touch-vibration is off, and a 12 ms tick is below what many
 * motors make felt at all — the toggle is on and nothing happens.
 * So every buzz here is an explicit duration and amplitude:
 * a 30 ms tick at a firm amplitude is felt on real hardware
 * without being a jolt. Callers check the user's haptic
 * preference themselves; [test] is the Settings button, which
 * exists so the user can prove the motor answers.
 */
object Haptics {

    /** One firm tick: tap, start, stop, inserted, dismiss hover. */
    fun tick(context: Context) = buzz(context, longArrayOf(0, 30), intArrayOf(0, 160))

    /** Two ticks: the Copied state, distinct from Inserted. */
    fun doubleTick(context: Context) =
        buzz(context, longArrayOf(0, 30, 90, 30), intArrayOf(0, 160, 0, 160))

    /** Settings "Test vibration": unmistakable, proves the motor works. */
    fun test(context: Context) =
        buzz(context, longArrayOf(0, 45, 110, 45), intArrayOf(0, 200, 0, 200))

    private fun buzz(context: Context, timings: LongArray, amplitudes: IntArray) {
        try {
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator ?: return
            if (!vibrator.hasVibrator()) return
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(timings, -1)
            }
        } catch (_: Exception) {
            // A phone without a working motor must never crash dictation.
        }
    }
}
