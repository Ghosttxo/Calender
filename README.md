# Calender

A lightweight, customizable Android calendar and reminder app built with **Capacitor**, HTML, CSS and JavaScript.

Calender combines calendar views, holiday and festival annotations, local reminders, and a choice of classic or Liquid Glass styling.

> **Distribution:** Calender is shared through GitHub. It is not currently distributed through Google Play. Download APKs only from the project's [GitHub Releases](https://github.com/Ghosttxo/Calender/releases) page.

## Features

### Calendar
- Calendar views and year/agenda navigation.
- Holiday and festival annotations.
- Fixed-date observances and calculated Easter-related dates.
- Festival dates are provided for a limited range of years; lunar and moon-sighting dates are approximate and can vary by region.
- Customizable week-start preference.

### Reminders and notifications
- Create, edit and delete reminders.
- Set reminder dates and times, with repeat options supported by the app.
- Android local notifications after permission is granted.
- Notification actions for **Snooze 10 min** and **Done**.
- Reminder data is stored locally on the device.

Notification delivery depends on Android permission, device settings, battery optimization and manufacturer-specific background restrictions. Do not rely on Calender as the only alert for critical events.

### Appearance and personalization
- Light, dark and system themes.
- Custom accent colors.
- Optional Liquid Glass appearance.
- Haptic feedback on supported devices.
- Animated horizontal month transitions.
- App launch screen styling.

### Support
- Optional Support entry in Settings.
- Copy the project's UPI ID or continue to a compatible UPI app.
- Supporting development is optional. The app does not preselect a payment amount.

## Privacy

The app is designed to work without an account. Calendar preferences and reminders are stored locally by the app, and notifications are scheduled on the device. The current project does not include an app-operated account backend, analytics SDK or advertising SDK.

See [www/privacy.html](www/privacy.html). Before announcing a release, publish the privacy policy at a stable public URL and review it against the exact APK being distributed. Update it if data practices or dependencies change.

## Download and install

1. Visit [GitHub Releases](https://github.com/Ghosttxo/Calender/releases).
2. Download the APK attached to a release.
3. Install it on Android. Android may ask you to allow installation from the app used to download the APK.
4. Open Calender and grant notification permission if you want reminder alerts.

Only install APKs published by the project maintainer. Android can show an external-install warning for APKs downloaded outside Google Play.

## Build from source

The repository contains a GitHub Actions workflow under `.github/workflows/`. The workflow builds and signs the Android APK.

Before running a signed build, the maintainer must:
1. Resolve the signing-key exposure described below.
2. Create or select a safe release signing key, taking existing installed APKs into account.
3. Configure these GitHub Actions repository secrets:
   - `ANDROID_KEYSTORE_BASE64`: base64-encoded release keystore.
   - `ANDROID_KEYSTORE_PASSWORD`: keystore password.
   - `ANDROID_KEY_ALIAS`: key alias.
   - `ANDROID_KEY_PASSWORD`: key password.

Never commit signing files or paste secret values into issues, chat, source files or workflow logs. The workflow should fail if required secrets are missing.

## Security notice for maintainers

**The repository's previous history included `calender.jks` and a hardcoded signing password. Treat that signing material as compromised.** Removing the keystore from the latest tree does not remove it from Git history.

- Do not reuse the exposed key for new public releases.
- If APKs signed with the exposed key have already been distributed, do not simply replace it: Android may reject updates signed by a different certificate. Work out the signing transition before publishing.
- Remove the keystore and password from all Git history, then rotate/revoke any related credentials where applicable.
- Keep signing material in GitHub Actions secrets only.
- Review workflow logs and artifacts to ensure no secret is printed or uploaded.
- Never commit a keystore, password, access token, private key or local environment file.

## Release checklist

- [ ] Confirm the signing-key plan and clean the full Git history of exposed signing material.
- [ ] Build from a clean checkout using GitHub Actions.
- [ ] Install and test the exact release APK on real devices.
- [ ] Test notification permission grant and denial, reminder delivery with the screen locked, reboot restoration, Snooze and Done actions, and battery-saver behaviour.
- [ ] Test calendar navigation, recurring reminders, themes, Liquid Glass, settings and UPI support.
- [ ] Verify app ID, version name/code, signing certificate and APK checksum.
- [ ] Publish release notes and attach only the tested APK.
- [ ] Publish the privacy policy at a stable public URL.
- [ ] Provide an issue-reporting channel and respond to security reports privately.

## Known limitations

- Lunar and moon-sighting festival dates are approximate and may differ from locally announced dates.
- Holiday coverage is limited to the years included in the app's date data.
- Notification delivery can be delayed or restricted by Android and device battery-management policies.
- The project has not been independently security-audited or tested on every Android device.

## Feedback and contributions

Bug reports and feature suggestions are welcome through [GitHub Issues](https://github.com/Ghosttxo/Calender/issues).

Please include your Android version, device model, app version/release tag, reproduction steps, and expected versus actual behaviour. Do not post personal data, passwords, signing keys, tokens or other secrets in public issues.

## License

A license file is not currently included. Until the maintainer adds one, standard copyright restrictions apply; ask before reusing or redistributing the source.
