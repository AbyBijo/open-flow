# OpenFlow v2.4.6

**Speak anywhere. Your words land where your cursor is.**

A refinement release: the dismiss target now centres exactly, Settings
and Home are more compact, better aligned and more accessible, the
bubble preview is fluid — and on-device model downloads verify
correctly.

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
- **The bubble lands in the centre of the dismiss circle.** Dragging
  the bubble onto the red target used to leave it sitting below the
  circle's centre — the magnetise mixed two coordinate spaces that
  differ by the status bar height. It now measures that offset live
  and centres exactly, for the idle bubble and the speaking pill
  alike. The circle itself is smaller and neater (72 dp), and the
  bubble eases down to sit inside it while you hold it there.

## Refined

- **Settings and Home, compact and aligned.** One spacing rhythm,
  one muted-text tone, values on a common right edge, model-card
  actions aligned with the model name on every card, and history
  tiles that no longer stretch to the length of a long dictation.
- **Accessibility.** Every switch setting is now one full-row toggle
  with its title, subtitle and on/off state as a single TalkBack
  node; model Download/Pause/Retry actions and segmented controls
  have proper 48 dp touch targets; accent-coloured text meets
  contrast requirements in dark mode too; layouts hold up at large
  font scales.
- **Fluid bubble preview.** Changing size, shape, colour or opacity
  glides the preview to its new look instead of snapping, the
  waveform and thinking dots move continuously, and the preview now
  honours your opacity preset. System animations-off is respected.

The Groq cloud engine was never affected by any of the above.

## Which APK should I download?

| APK | For |
| --- | --- |
| **OpenFlow-v2.4.6-arm64-v8a.apk** | Most phones (64-bit ARM). **Start here** — smallest download, fastest on-device Whisper. |
| OpenFlow-v2.4.6-armeabi-v7a.apk | Older 32-bit phones. Cloud dictation is full speed; on-device Whisper works but is slow on 32-bit hardware. |
| OpenFlow-v2.4.6-x86_64.apk | Android Studio emulators and Chromebooks. |
| OpenFlow-v2.4.6-universal.apk | Any device — every architecture in one APK, at a larger download size. |
| OpenFlow-v2.4.6-debug.apk | Developers and testers. Installs side by side with the release app. |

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
