<!-- Calender README -->

<div align="center">

# Calender

**A simple, customizable calendar and reminder app for Android.**

Plan your days, keep track of reminders, and make the calendar feel like yours.

[**Download**](https://github.com/Ghosttxo/Calender/releases) · [Report a bug](https://github.com/Ghosttxo/Calender/issues) · [View source](https://github.com/Ghosttxo/Calender)

</div>

---

## Features

| Calendar | Reminders | Personalization |
|:--|:--|:--|
| Month, year, week, day and agenda navigation | Create, edit and delete reminders | Light, dark and system themes |
| Holiday and festival annotations | Repeat options | Custom accent colors |
| Customizable week start | Android local notifications | Optional Liquid Glass styling |
| Horizontal month transitions | Snooze and Done notification actions | Haptic feedback on supported devices |

### Calendar

- Browse dates using the available calendar views.
- View holiday and festival annotations.
- Choose the first day of the week.
- Includes fixed-date observances and calculated Easter-related dates.
- Festival coverage is limited to the years included in the app. Lunar and moon-sighting dates are approximate and may vary by region.

### Reminders

- Create, edit and delete reminders.
- Set reminders to repeat using the available repeat options.
- Receive local Android notifications after granting notification permission.
- Use **Snooze 10 min** and **Done** from supported notification actions.
- Reminder data is stored locally by the app.

> **Notification reliability:** Android permissions, battery optimization and manufacturer-specific background restrictions can delay or prevent notifications. For important events, keep another reminder method as a backup.

### Make it yours

- Light, dark and system themes.
- Custom accent colors.
- Optional Liquid Glass appearance.
- Haptic feedback on supported devices.
- Horizontal month transitions and customized launch-screen styling.

---

## Screenshots

Screenshots will be added here once the latest app captures are available.

---

## Download and install

1. Open the [GitHub Releases](https://github.com/Ghosttxo/Calender/releases) page.
2. Download the APK attached to the release.
3. Open the APK on your Android device and follow Android's installation prompts.
4. Grant notification permission if you want reminder alerts.

**Calender is not currently distributed through Google Play.** Only install APKs from releases published by this project.

## Privacy

Calender is designed to work without an account. Calendar preferences and reminders are stored locally, and notifications are scheduled on the device. The current project does not include an app-operated account backend, analytics SDK or advertising SDK.

Read the [privacy policy source](www/privacy.html). Before a public release, publish the policy at a stable public URL and verify that its statements match the exact APK being distributed. Update it if the app's data practices or dependencies change.

## Build from source

Calender is built with HTML, CSS and JavaScript and packaged for Android using Capacitor.

### Requirements

- Node.js and npm
- Android Studio
- Android SDK
- Java and Android build tools compatible with the project

### Setup

```bash
git clone https://github.com/Ghosttxo/Calender.git
cd Calender
npm install
npx cap sync android
```

Open the Android project in Android Studio, allow Gradle to sync, and build the app.

## Known limitations

- Lunar and moon-sighting festival dates are approximate and may differ from locally announced dates.
- Holiday coverage is limited to the years included in the app's date data.
- Notification delivery can be affected by Android and device battery-management policies.
- The project has not been independently security-audited or tested on every Android device.

## Feedback and contributions

Bug reports and feature suggestions are welcome in [GitHub Issues](https://github.com/Ghosttxo/Calender/issues).

When reporting a bug, include your Android version, device model, app version or release tag, steps to reproduce, and expected versus actual behavior. Never post personal information, passwords, signing keys, tokens or other secrets in public issues.
