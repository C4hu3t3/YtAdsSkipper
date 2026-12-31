# V1 specification

## Goal
Automatically tap "Skip" and close ad banners in the official YouTube and YouTube Music apps.

## Decisions
- **Approach:** Android accessibility service, without root or changes to YouTube.
- **Devices:** phones, Android 8.0 and later. Reference device: Pixel 9a.
- **Distribution:** source code on GitHub, no Play Store.
- **Privacy:** service limited to the two apps, no Internet permission.

## Features
1. Tap the "Skip" button as soon as it is visible and enabled.
2. Close banners whose button explicitly mentions an ad.
3. Single screen: service status, access to settings, one switch and one counter per feature.

## Limitations
- Ads that cannot be skipped play to the end.
- Nothing is detected if the app is not displayed (YouTube Music in the background or with the screen off).
- Label detection covers English and French; ID detection does not depend on the language.

## Out of scope
Muting, Android TV, Chromecast, iOS, sponsored segments, full ad removal.

## Acceptance criteria on Pixel 9a
- [ ] Skippable ad skipped automatically in YouTube, in portrait and full screen
- [ ] Skippable ad skipped automatically in YouTube Music
- [ ] Banner closed in YouTube
- [ ] No unwanted taps during 30 minutes of normal use
