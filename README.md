<!--
  Calender README
  Screenshot asset: screenshots/calendar-month.webp
-->

<div align="center">

# Calender

**A clean, customizable calendar and reminder app for Android.**

Calendar views, local reminders, festival annotations, and a choice of classic or Liquid Glass styling.

[Download APKs](https://github.com/Ghosttxo/Calender/releases) · [Report an issue](https://github.com/Ghosttxo/Calender/issues) · [Source code](https://github.com/Ghosttxo/Calender)

</div>

---

## Preview

<div align="center">
  <img src="screenshots/calendar-month.webp" alt="Calender showing the December 2026 month view in dark theme" width="300">
  <br>
  <sub>Month view · Dark theme</sub>
</div>

## What’s inside

| Calendar | Reminders | Personalization |
| --- | --- | --- |
| Month, year, week, day and agenda navigation | Create, edit and delete reminders | Light, dark and system themes |
| Holiday and festival annotations | Repeat options | Custom accent colors |
| Customizable week start | Android local notifications | Optional Liquid Glass appearance |
| Horizontal month transitions | Snooze and Done notification actions | Haptic feedback on supported devices |

### Calendar at a glance
- Navigate between calendar views and dates.
- See holiday and festival annotations.
- Choose which day the week starts on.
- Fixed-date observances and calculated Easter-related dates are included.
- Festival coverage is limited to the years included in the app. Lunar and moon-sighting dates are approximate and may vary by region.

### Reminders that stay on your device
- Create, edit and delete reminders with dates and times.
- Choose from the repeat options supported by the app.
- Receive Android local notifications after granting permission.
- Use **Snooze 10 min** or **Done** from supported notification actions.
- Reminder data is stored locally by the app.

> **Notification note:** Android permissions, battery optimization and manufacturer-specific background restrictions can delay or prevent notifications. Do not rely on Calender as the only alert for critical events.

### Make it yours
- Light, dark and system appearance.
- Custom accent colors.
- Optional Liquid Glass styling.
- Haptic feedback on supported devices.
- Animated horizontal month transitions and customized launch-screen styling.

## Download

1. Open the [GitHub Releases](https://github.com/Ghosttxo/Calender/releases) page.
2. Download the APK attached to a release.
3. Install it on your Android device. Android may ask you to allow installation from the app used to download the APK.
4. Open Calender and grant notification permission if you want reminder alerts.

**Calender is not currently distributed through Google Play.** Install APKs only from releases published by this project.

## Privacy

Calender is designed to work without an account. Calendar preferences and reminders are stored locally, and notifications are scheduled on the device. The current project does not include an app-operated account backend, analytics SDK or advertising SDK.

Read the [privacy policy source](www/privacy.html). Before a public release, the policy should be published at a stable public URL and checked against the exact APK being distributed. Update it if the app's data practices or dependencies change.

## Build from source

Calender uses Capacitor, HTML, CSS and JavaScript. The Android project includes a GitHub Actions workflow under `.github/workflows/` to build and sign the APK.

Before running a signed build, the maintainer must:
1. Resolve the signing-key exposure described in the security notice below.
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
- If APKs signed with the exposed key have already been distributed, plan the signing transition before publishing. Android may reject updates signed by a different certificate.
- Remove the keystore and password from all Git history, then rotate or revoke related credentials where applicable.
- Keep signing material in GitHub Actions secrets only.
- Review workflow logs and artifacts to ensure no secret is printed or uploaded.
- Never commit a keystore, password, access token, private key or local environment file.

## Known limitations

- Lunar and moon-sighting festival dates are approximate and may differ from locally announced dates.
- Holiday coverage is limited to the years included in the app's date data.
- Notification delivery can be delayed or restricted by Android and device battery-management policies.
- The project has not been independently security-audited or tested on every Android device.

## Feedback and contributions

Bug reports and feature suggestions are welcome through [GitHub Issues](https://github.com/Ghosttxo/Calender/issues).

When reporting a bug, include your Android version, device model, app version or release tag, reproduction steps, and expected versus actual behaviour. Do not post personal data, passwords, signing keys, tokens or other secrets in public issues.

## License

A license file is not currently included. Until the maintainer adds one, standard copyright restrictions apply; ask before reusing or redistributing the source.
