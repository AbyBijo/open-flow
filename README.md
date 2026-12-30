<div align="center">

<img src="assets/openflow-logo-mark.svg" alt="OpenFlow logo" width="110" />

# OpenFlow

**Speak anywhere. Your words land where your cursor is.**

Free, open-source voice dictation for Android — a floating bubble that
dictates into any app, powered by your own free Groq key or by Whisper
running entirely on your phone. No account, no subscription, no server.

[![Latest release](https://img.shields.io/github/v/release/AbyBijo/open-flow?label=release&color=5B5BF0)](https://github.com/AbyBijo/open-flow/releases/latest)
[![Licence](https://img.shields.io/github/license/AbyBijo/open-flow?color=8B5CF6)](LICENSE)
[![Android](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)](#download)
[![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white)](#architecture)

[Download](#download) · [Features](#features) · [Two engines](#two-engines) · [Privacy](#privacy) · [Permissions](#permissions) · [Build from source](#build-from-source)

</div>

---

## Download

Get the latest build from the [v2.4.6 release](https://github.com/AbyBijo/open-flow/releases/tag/v2.4.6).
Pick the APK for your device — when in doubt, take **arm64-v8a**, which
covers almost every phone made since 2017.

| APK | For | Notes |
| --- | --- | --- |
| [**OpenFlow-v2.4.6-arm64-v8a.apk**](https://github.com/AbyBijo/open-flow/releases/download/v2.4.6/OpenFlow-v2.4.6-arm64-v8a.apk) | Most phones (64-bit ARM) | **Recommended.** Smallest download, fastest on-device Whisper. |
| [OpenFlow-v2.4.6-armeabi-v7a.apk](https://github.com/AbyBijo/open-flow/releases/download/v2.4.6/OpenFlow-v2.4.6-armeabi-v7a.apk) | Older 32-bit phones | Cloud dictation is full speed; on-device Whisper works but is slow on 32-bit hardware. |
| [OpenFlow-v2.4.6-x86_64.apk](https://github.com/AbyBijo/open-flow/releases/download/v2.4.6/OpenFlow-v2.4.6-x86_64.apk) | Emulators and Chromebooks | For Android Studio emulators and x86_64 devices. |
| [OpenFlow-v2.4.6-universal.apk](https://github.com/AbyBijo/open-flow/releases/download/v2.4.6/OpenFlow-v2.4.6-universal.apk) | Any device | One APK with every architecture inside. Larger download, works everywhere. |
| [OpenFlow-v2.4.6-debug.apk](https://github.com/AbyBijo/open-flow/releases/download/v2.4.6/OpenFlow-v2.4.6-debug.apk) | Developers and testers | Debug build; installs side by side with the release app. |

Requires **Android 8.0 (API 26) or newer**. The release APKs are signed;
if Android asks, allow installation from your browser or file manager.

## Features

- **Dictate in any app.** A floating bubble sits over whatever you are
  using. Tap it, speak, tap again — your words are inserted at the
  cursor. Hold to talk, tap the cross to cancel, drag the bubble to
  the dismiss target to turn it off.
- **Two engines, your choice.** Groq cloud transcription with your own
  free API key, or Whisper models running fully on-device. Switch any
  time in Settings; if on-device transcription ever fails and a Groq
  key is set, that one dictation falls back to the cloud and the app
  tells you.
- **No length cap.** Dictate for as long as you like. Long recordings
  are chunked for the cloud and transcribed in one pass on-device.
- **Insert where you type.** Text lands at the cursor in the focused
  field, with the clipboard as a clean fallback when there is no
  editable field. It never inserts into password fields or banking and
  password-manager apps.
- **Sounds and feel.** A rising tone when dictation starts, a falling
  tone when it stops (toggle in Settings), haptics, a live waveform
  that reacts to your voice, and a stop-on-long-pause option that
  finishes the dictation after five seconds of silence.
- **Cleaner text.** Optional auto-punctuation and transcript cleanup,
  plus a review-before-insert screen when you want to check the words
  before they land.
- **History and stats.** Recent dictations grouped by day, lifetime
  words spoken, today's words, words-per-minute speed, and your
  remaining free Groq usage — all stored only on the phone.
- **Make it yours.** Bubble size, opacity, colour, shape, snap-to-edge
  and waveform, plus system / light / dark themes. Every icon in the
  app is a custom-made vector — there are no emojis anywhere.

## Two engines

### Groq cloud — bring your own key

OpenFlow has no server and no account system. You paste your own free
[Groq](https://console.groq.com/keys) API key during onboarding, the
app verifies it live, and dictation runs on Groq's
`whisper-large-v3-turbo` under your quota. Groq's free tier covers
**8 hours of dictation a day** (28,800 audio seconds, 2,000 requests,
20 requests per minute) with no credit card. Your key is stored
encrypted on the phone and is sent only to `api.groq.com`.

### On-device Whisper — fully offline

Prefer nothing to leave the phone? Download a Whisper model inside the
app — 14 to choose from, Tiny to Large, including English-only and
quantized builds for smaller downloads — and dictate with no network
at all. Models live in the app's private storage, the app recommends
one that fits your phone's RAM, and transcription runs on
[whisper.cpp](https://github.com/ggerganov/whisper.cpp) with
clip-sized encoder contexts and big-core thread selection for speed.

Dictation is currently English-only on both engines; more languages
are on the roadmap.

## Privacy

- There is **no OpenFlow account and no OpenFlow server**. Nothing is
  collected, tracked, or phoned home.
- With the **Groq engine**, your recording is sent to Groq under your
  own API key to be turned into text, and nowhere else. OpenFlow does
  not store your audio.
- With the **on-device engine**, transcription happens on the phone
  and no audio leaves it. (The one exception is the automatic Groq
  fallback described above, which only happens if local transcription
  fails, a key is set, and the app tells you.)
- Your Groq key is kept in encrypted storage on the device and is
  never logged. History, usage, and settings live in the app's
  private internal storage.

## Permissions

OpenFlow asks for exactly what dictation needs, and explains each one
during onboarding:

| Permission | Why | Required? |
| --- | --- | --- |
| Microphone | To hear your dictation. | Yes |
| Display over other apps | To show the floating bubble over any app. | Yes, for the bubble |
| Accessibility | To insert text at the cursor in other apps. Without it, dictations are copied to the clipboard for you to paste. | Optional |
| Internet | Groq transcription and on-device model downloads. | For those features |
| Notifications | The bubble runs as a foreground service with a quiet, permanent notification. | — |

The accessibility service exists for one job: putting your words into
the focused text field. It never inserts into password fields or
banking and password-manager apps — in those places the text goes to
the clipboard instead — and dictation works without it.

## How it works

1. **Onboard once.** Choose your engine: paste a free Groq key
   (verified live) or download an on-device Whisper model sized for
   your phone.
2. **Tap the bubble** in any app and speak. The waveform follows your
   voice; tap again, hold-and-release, or pause for five seconds to
   finish. Tap the cross to cancel instead.
3. **Your words land at the cursor** — or on the clipboard when there
   is no field to type into. The dictation is saved to your local
   history and counted in your lifetime stats.

## Build from source

You need JDK 17, the Android SDK (API 36), NDK `27.2.12479018`, and
CMake `3.22.1`. whisper.cpp is fetched automatically at build time, so
the repository stays small.

```sh
git clone https://github.com/AbyBijo/open-flow.git
cd open-flow
./gradlew :app:assembleRelease
```

That produces one release APK per ABI (arm64-v8a, armeabi-v7a,
x86_64) plus a universal APK under
`app/build/outputs/apk/release/`. `./gradlew :app:assembleDebug`
builds the debug variants, and `./gradlew :app:bundleRelease` builds
the app bundle.

Release signing is read from environment variables
(`KEYSTORE_PATH`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`);
without them the release build is unsigned. CI
(`.github/workflows/android.yml`) builds debug, release, and bundle on
every push to `main`, signing from repository secrets when present.
See [`docs/signing.md`](docs/signing.md) for the keystore setup —
never commit a keystore to the repo.

## Architecture

- **Kotlin + Jetpack Compose** UI, Gradle Kotlin DSL, minSdk 26,
  targetSdk 36.
- **BubbleService** — the floating overlay (classic Views, no
  recomposition): waveform, sounds, drag-to-dismiss, tap and
  hold-to-talk.
- **OpenFlowAccessibilityService** — cursor insertion with
  splice-first writes for empty fields, paste for fields with
  content, post-write verification, and clipboard fallback.
- **SttEngine** — one interface over two engines: `GroqClient`
  (OkHttp, `whisper-large-v3-turbo`) and the on-device engine
  (JNI bridge to whisper.cpp v1.7.5, per-ABI optimised native
  builds).
- **Store** — DataStore preferences for settings, history, and stats;
  the Groq key lives separately in EncryptedSharedPreferences.

## Roadmap

Directions, not promises: a Parakeet on-device engine for flat
latency on long dictations, per-app tone and memory, a personal
dictionary, one-tap undo of the last insert, more cloud engines
beside Groq, and multi-language dictation.

## Licence

OpenFlow is released under the [MIT Licence](LICENSE).
Copyright (c) 2026 Aby Bijo.

On-device transcription uses
[whisper.cpp](https://github.com/ggerganov/whisper.cpp) (MIT).

## Developer

Built by **Aby Bijo** — Android and web developer, Computer
Applications student at Mar Augustinos College, Ramapuram, Kerala.

- GitHub: https://github.com/AbyBijo
- LinkedIn: https://www.linkedin.com/in/aby-bijo-102359282
- Website: https://abybijo.web.app
- Buy Me a Coffee: https://www.buymeacoffee.com/AbyBijo

If OpenFlow saves you time, a coffee or a star on the repo is always
appreciated.
