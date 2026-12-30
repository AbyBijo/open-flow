# OpenFlow v2.4.5

**Speak anywhere. Your words land where your cursor is.**

A fix release, one day after the first public release — because the
first person to try the on-device models properly found a real bug.

## Fixed

- **On-device model downloads verify correctly now.** Tiny, Base,
  Small, Tiny.en, Base.en and Small.en always failed with "Downloaded
  model failed verification (SHA-256 mismatch)", no matter how clean
  the download was. The catalogue pinned SHA-1 hashes from the
  whisper.cpp table while the downloader verifies SHA-256 — a check
  that could never pass. All 14 models now pin their true SHA-256
  from Hugging Face, so every download is verified properly.
- **Medium Q5_0 points at a real file.** The catalogue named a
  `ggml-medium-q5_1.bin` that does not exist upstream; the actual
  quantised Medium is `ggml-medium-q5_0.bin`, and the entry now
  downloads it.

The Groq cloud engine and the Q5_1 models were never affected.

## Which APK should I download?

| APK | For |
| --- | --- |
| **OpenFlow-v2.4.5-arm64-v8a.apk** | Most phones (64-bit ARM). **Start here** — smallest download, fastest on-device Whisper. |
| OpenFlow-v2.4.5-armeabi-v7a.apk | Older 32-bit phones. Cloud dictation is full speed; on-device Whisper works but is slow on 32-bit hardware. |
| OpenFlow-v2.4.5-x86_64.apk | Android Studio emulators and Chromebooks. |
| OpenFlow-v2.4.5-universal.apk | Any device — every architecture in one APK, at a larger download size. |
| OpenFlow-v2.4.5-debug.apk | Developers and testers. Installs side by side with the release app. |

SHA-256 checksums for every file are published with this release.
Updating from v2.4.4: install over the top — same signing key, your
settings, history and downloaded models stay.

## About OpenFlow

Free, open-source voice dictation for Android: a floating bubble that
dictates into any app, powered by your own free Groq key or by Whisper
running entirely on your phone. No account, no subscription, no
server. Requires **Android 8.0 (API 26) or newer**.

Privacy: with the Groq engine your recording goes to Groq under your
own API key and nowhere else; the key is stored encrypted on the
phone. With the on-device engine, no audio leaves the phone.
OpenFlow never inserts into password fields or banking and
password-manager apps.

## Licence

MIT — see [LICENSE](https://github.com/AbyBijo/open-flow/blob/main/LICENSE).
On-device transcription uses [whisper.cpp](https://github.com/ggml-org/whisper.cpp) (MIT).

Built by **Aby Bijo** —
[GitHub](https://github.com/AbyBijo) ·
[LinkedIn](https://www.linkedin.com/in/aby-bijo-102359282) ·
[Website](https://abybijo.web.app) ·
[Buy Me a Coffee](https://www.buymeacoffee.com/AbyBijo)
