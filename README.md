# YtAdsSkipper

Android app that taps "Skip" and closes ad banners for you in YouTube and YouTube Music.

The service only reads these two apps. YtAdsSkipper does not have the Internet permission: nothing leaves your phone.

## Installation

Requirement: a phone running Android 8.0 or later.

1. Download the APK from the [latest release](https://github.com/C4hu3t3/YtAdsSkipper/releases/latest) and open it on the phone.
2. Open YtAdsSkipper, then tap **Open accessibility settings**.
3. Choose YtAdsSkipper in the list and turn it on.

## Usage

Open YouTube or YouTube Music: the taps are automatic. In the app, you can turn video ads and banners on or off separately, and see how many were skipped or closed.

## Troubleshooting

**Play Protect blocks the installation.** The APK comes from an unknown source and uses the accessibility service. Install it from a computer with `adb`, which normally avoids this block:

```bash
adb install -r YtAdsSkipper-v0.1.0.apk
```

**Android refuses to turn on the service.** Open the app info page, then ⋮ and **Allow restricted settings**.

## Limitations

- Ads without a "Skip" button play to the end.
- Nothing is detected in the background or with the screen off.
- Detection is designed for English and French. In other languages, banners are not closed and some ads may not be skipped.
- A YouTube update can break detection.
- Bypassing ads may violate YouTube's terms of service.

Independent project, not affiliated with Google or YouTube.

## Development

Requirements: JDK 17 or later and Android SDK 35, set through `ANDROID_HOME`.

```bash
./gradlew testDebugUnitTest assembleDebug
```

The APK is created in `app/build/outputs/apk/debug/`.

## License

[MIT](LICENSE)
