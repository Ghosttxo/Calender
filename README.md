# Calender Android app

## Features
- Calendar views, holiday/festival annotations, and reminders.
- Optional Liquid Glass appearance.
- Reminder editing, notification actions, and Android notification permission request.
- Haptic feedback, horizontal month transitions, and app launch screen.
- Optional Support entry in Settings, immediately above About. The UPI flow opens the Android UPI app chooser and does not prefill an amount.

## Privacy and data handling
The current app stores preferences and reminder data locally. It has no account system, analytics SDK, advertising SDK, or app-operated backend. See `www/privacy.html`. Before public release, publish that policy at a stable public URL and verify it against the exact final build. Update it if the app's data practices change.

## Release security
- Never commit a signing keystore, keystore password, key password, or private signing material to the repository.
- The old project archive contained a signing keystore and a hardcoded signing password. This release source removes those materials. Treat that old signing key as exposed. If it was ever used for a public release, get qualified help before changing keys because Android update signing continuity matters.
- Configure these GitHub Actions repository secrets before running the release workflow:
  - `ANDROID_KEYSTORE_BASE64`: base64-encoded release keystore file.
  - `ANDROID_KEYSTORE_PASSWORD`: keystore password.
  - `ANDROID_KEY_ALIAS`: key alias.
  - `ANDROID_KEY_PASSWORD`: key password.
- Keep the repository private while configuring secrets. Do not paste secret values into issues, chat, commits, or workflow logs.
- The workflow verifies the signed APK before uploading it as an artifact.

## Known Google Play release blocker
This project still uses Capacitor 6.2.0. It has not been migrated or verified against Android 16 / API level 36. As of 31 August 2026, Google Play requires new apps and app updates to target API 36 or higher. Do not treat this ZIP as Play Store-ready until the Android toolchain is upgraded, the generated APK's target SDK is verified as 36+, and the app is retested. See the official Play target API policy.

## Public-release checklist
1. Build from a clean checkout and install the exact release APK on supported Android versions and at least one lower-end device.
2. Test notification permission grant, denial, re-enabling in Android Settings, reminder delivery with screen locked, reboot restore, snooze, and done actions. Battery restrictions vary by manufacturer.
3. Check that calendar navigation, reminders, theme, Liquid Glass, settings, and UPI support work in both light and dark themes.
4. Confirm app name, icon, screenshots, version name/code, package ID, target SDK 36+, and release signing key.
5. Review Google Play's current target API, exact-alarm, privacy, Data safety, and payments policies before Play distribution. Do not claim alarm delivery is guaranteed.
6. Publish the privacy policy at a public URL and complete the store listing and Data safety form truthfully.
7. Add a clear support contact, issue-reporting channel, and a process for responding to bug reports. Avoid promising features or support you cannot maintain.
8. Test the support UPI flow with no amount selected. Make sure the payee details are correct and the account is intended for public donations.
9. Ask a trusted adult to review the public payment details and release setup before publishing.

## Build
The GitHub Actions workflow builds and signs `Calender.apk`. Configure the four signing secrets above first, then run **Actions → Build APK → Run workflow**. Download the `Calender` artifact after the workflow succeeds.
