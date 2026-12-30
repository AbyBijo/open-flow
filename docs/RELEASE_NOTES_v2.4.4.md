# OpenFlow v2.4.4

**Speak anywhere. Your words land where your cursor is.**

OpenFlow is free, open-source voice dictation for Android: a floating
bubble that dictates into any app, powered by your own free Groq key
or by Whisper running entirely on your phone. No account, no
subscription, no server. This is the first public release.

## Highlights

- **Dictate in any app.** Tap the floating bubble, speak, tap again —
  your words are inserted at the cursor. Hold to talk, tap the cross
  to cancel, drag the bubble to the dismiss target to turn it off.
- **Two engines.** Groq cloud transcription
  (`whisper-large-v3-turbo`) with your own free API key — verified
  live during onboarding, good for 8 hours of dictation a day on
  Groq's free tier — or on-device Whisper with 14 downloadable models
  (Tiny to Large, including English-only and quantized builds) that
  works fully offline. Switch any time in Settings.
- **No length cap** on dictation, on either engine.
- **Insert where you type,** with clipboard fallback when there is no
  editable field. OpenFlow never inserts into password fields or
  banking and password-manager apps.
- **Start and stop sounds** (rising and falling tones, toggle in
  Settings), a live voice-reactive waveform, haptics, and
  stop-on-long-pause after five seconds of silence.
- **Cleaner text:** optional auto-punctuation, transcript cleanup,
  and review-before-insert.
- **History and stats:** recent dictations grouped by day, lifetime
  words, today's words, speaking speed, remaining free usage — all
  stored only on the phone.
- **Customisation:** bubble size, opacity, colour, shape,
  snap-to-edge and waveform; system, light and dark themes. Every
  icon is custom-made; there are no emojis anywhere in the app.

## Which APK should I download?

| APK | For |
| --- | --- |
| **OpenFlow-v2.4.4-arm64-v8a.apk** | Most phones (64-bit ARM). **Start here** — smallest download, fastest on-device Whisper. |
| OpenFlow-v2.4.4-armeabi-v7a.apk | Older 32-bit phones. Cloud dictation is full speed; on-device Whisper works but is slow on 32-bit hardware. |
| OpenFlow-v2.4.4-x86_64.apk | Android Studio emulators and Chromebooks. |
| OpenFlow-v2.4.4-universal.apk | Any device — every architecture in one APK, at a larger download size. |
| OpenFlow-v2.4.4-debug.apk | Developers and testers. Installs side by side with the release app. |

SHA-256 checksums for every file are published with this release.

## Installing

Requires **Android 8.0 (API 26) or newer**. Download the APK, open it,
and allow installation from your browser or file manager if Android
asks. The release APKs are signed with the developer's release key, so
future versions will install as updates.

On first run, onboarding walks you through:

1. **Choosing an engine** — paste a free
   [Groq API key](https://console.groq.com/keys) (verified live), or
   download an on-device Whisper model sized for your phone.
2. **Microphone permission** — required, to hear your dictation.
3. **Display over other apps** — required for the floating bubble.
4. **Accessibility (optional)** — lets OpenFlow insert text at the
   cursor in other apps. Without it, dictations are copied to the
   clipboard for you to paste. It never inserts into password fields
   or banking and password-manager apps.

## Privacy

There is no OpenFlow account and no OpenFlow server; nothing is
collected or tracked. With the Groq engine, your recording goes to
Groq under your own API key and nowhere else; your key is stored
encrypted on the phone and never logged. With the on-device engine,
transcription happens on the phone and no audio leaves it. History,
usage, and settings live in the app's private storage.

## Known limitations

- **English dictation only** for now, on both engines. More languages
  are on the roadmap.
- **On-device speed depends on your phone.** Larger Whisper models
  need more RAM (the app recommends one that fits); on 32-bit
  (armeabi-v7a) devices on-device transcription is slow, and the
  cloud engine is the better choice there.
- **Insert-at-cursor needs the accessibility service.** Without it,
  dictation still works — the text waits on your clipboard.
- Some apps' text fields resist programmatic insertion; in those
  cases OpenFlow falls back to the clipboard rather than losing your
  words.

## Licence

MIT — see [LICENSE](https://github.com/AbyBijo/open-flow/blob/main/LICENSE).
On-device transcription uses
[whisper.cpp](https://github.com/ggerganov/whisper.cpp) (MIT).

Built by **Aby Bijo** —
[GitHub](https://github.com/AbyBijo) ·
[LinkedIn](https://www.linkedin.com/in/aby-bijo-102359282) ·
[Website](https://abybijo.web.app) ·
[Buy Me a Coffee](https://www.buymeacoffee.com/AbyBijo)
