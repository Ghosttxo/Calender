<!-- Calender README -->

<div align="center">

# Calender

**A simple, customizable calendar and reminder app for Android.**

Plan your days, keep track of reminders, and make the calendar feel like yours.

[<img src="https://img.shields.io/badge/Download-Android%20APK-2ea44f?style=for-the-badge&logo=android&logoColor=white" alt="Download Android APK" />](https://github.com/Ghosttxo/Calender/raw/refs/heads/main/releases/Calender.apk)

[Report a bug](https://github.com/Ghosttxo/Calender/issues) · [View source](https://github.com/Ghosttxo/Calender)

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

## Screenshots

<div align="center">

<table>
  <tr>
    <td align="center"><img src="https://github.com/user-attachments/assets/e99a8f89-d0c1-48c4-a8e6-1807b82723e7" width="230" alt="Calender app screenshot 1" /></td>
    <td align="center"><img src="https://github.com/user-attachments/assets/731656b1-6f1d-46b9-a720-fc2d61a961b8" width="230" alt="Calender app screenshot 2" /></td>
  </tr>
  <tr>
    <td align="center"><img src="https://github.com/user-attachments/assets/88088d87-5acc-436b-bd20-2573b7e53d8b" width="230" alt="Calender app screenshot 3" /></td>
    <td align="center"><img src="https://github.com/user-attachments/assets/95fa559c-0dd4-4cb9-88fc-5e831b0eee2f" width="230" alt="Calender app screenshot 4" /></td>
  </tr>
</table>

</div>

## Download

<div align="center">

### Get Calender for Android

Download the APK directly from this repository.

[**⬇ Download Calender.apk**](https://github.com/Ghosttxo/Calender/raw/refs/heads/main/releases/Calender.apk)

<sub>APK size: approximately 2.8 MB · Android installation file</sub>

</div>

### Installation

1. Download **Calender.apk** using the link above.
2. Open the downloaded file on your Android device.
3. If Android asks, allow your browser or file manager to install apps from that source.
4. Continue with the installation and open Calender.
5. Grant notification permission if you want reminder alerts.

> **Note:** Calender is distributed as an APK from this GitHub repository and is not currently listed on Google Play. Android may show a warning when installing apps from outside the Play Store.

## Privacy

Calender is designed to work without an account. Calendar preferences and reminders are stored locally, and notifications are scheduled on the device. The current project does not include an app-operated account backend, analytics SDK or advertising SDK.

Read the [privacy policy source](www/privacy.html). Before a public release, publish the policy at a stable public URL and verify that its statements match the exact APK being distributed. Update it if the app's data practices or dependencies change.

## Build from source

Calender is built with HTML, CSS and JavaScript and packaged for Android using Capacitor.

### Setup

```bash
git clone https://github.com/Ghosttxo/Calender.git
cd Calender
npm install
npx cap sync android
```

Open the Android project in Android Studio, allow Gradle to sync, and build the app.

## Feedback and contributions

Bug reports and feature suggestions are welcome in [GitHub Issues](https://github.com/Ghosttxo/Calender/issues).

When reporting a bug, include your Android version, device model, app version or release tag, steps to reproduce, and expected versus actual behavior. Never post personal information, passwords, signing keys, tokens or other secrets in public issues.
