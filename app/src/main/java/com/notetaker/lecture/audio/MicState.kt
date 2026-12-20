package com.notetaker.lecture.audio

/**
 * Lifecycle states of the microphone session.
 *
 * The microphone always starts [Off]. Transitions between states are
 * enforced by the session owner (implemented in step 3). States:
 *
 * - [Off]: no capture, mic released.
 * - [Requesting]: RECORD_AUDIO permission request in flight (user action only).
 * - [Enrolling]: capturing the teacher sample (10-20 s, consented, teacher alone).
 * - [Confirming]: sample captured, mic released while the user confirms.
 * - [Listening]: capturing and transcribing teacher speech.
 * - [Stopping]: teardown in progress; session ID already invalidated.
 */
enum class MicState {
    Off,
    Requesting,
    Enrolling,
    Confirming,
    Listening,
    Stopping;

    val label: String
        get() = when (this) {
            Off -> "Off"
            Requesting -> "Requesting permission"
            Enrolling -> "Learning teacher voice"
            Confirming -> "Confirm sample"
            Listening -> "Listening"
            Stopping -> "Stopping"
        }
}