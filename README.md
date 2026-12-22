::: {align="center"}
```{=html}
<h1>
```
📅 Calender
```{=html}
</h1>
```
```{=html}
<p>
```
`<strong>`{=html}A clean, customizable calendar and reminder app for
Android.`</strong>`{=html}
```{=html}
</p>
```
```{=html}
<p>
```
`<a href="https://github.com/Ghosttxo/Calender/releases">`{=html}Downloads`</a>`{=html}
· `<a href="https://github.com/Ghosttxo/Calender/issues">`{=html}Report
an issue`</a>`{=html}
```{=html}
</p>
```
:::

------------------------------------------------------------------------

## About

Calender is an Android calendar app focused on keeping your schedule and
reminders in one simple place. It combines calendar navigation, local
reminders, notification actions, and a customizable appearance.

> **Note:** This README is a project overview. Screenshots can be added
> to the `screenshots/` folder using the filenames shown below.

## Screenshots

Add real screenshots of the app to the repository, then replace or keep
these image paths:

            Calendar                     Reminder
  ---------------------------- ----------------------------
   `screenshots/calendar.png`   `screenshots/reminder.png`

            Appearance                 Agenda / Year view
  ------------------------------ -------------------------------
   `screenshots/appearance.png`   `screenshots/agenda-year.png`

To display them here, use:

``` md
![Calendar view](screenshots/calendar.png)
![Reminder screen](screenshots/reminder.png)
![Appearance settings](screenshots/appearance.png)
![Agenda or year view](screenshots/agenda-year.png)
```

## Features

-   **Calendar navigation** -- browse dates and move between calendar
    views.
-   **Agenda and year navigation** -- move through your schedule and
    year at a glance.
-   **Reminders** -- create, edit, and delete reminders.
-   **Repeat options** -- set reminders to repeat when needed.
-   **Local notifications** -- receive reminder notifications through
    Android.
-   **Notification actions** -- use available actions such as *Snooze 10
    min* and *Done*.
-   **Flexible appearance** -- light, dark, and system themes.
-   **Personalization** -- custom accent colors and optional Liquid
    Glass styling.
-   **Comfort features** -- optional haptic feedback and horizontal
    month transitions.
-   **Week start setting** -- choose the first day of the week.

## Reminders and notifications

Reminders are stored locally by the app and use Android local
notifications. Notification delivery can depend on Android permissions,
battery settings, and device-manufacturer background restrictions. For
important events, check that notification permission is enabled and that
your device allows Calender to send notifications.

## Installation

1.  Open the [Releases
    page](https://github.com/Ghosttxo/Calender/releases).
2.  Download the available APK.
3.  Open the APK on your Android device and follow Android's
    installation prompts.

Only install APKs from a source you trust. If Android asks for
permission to install apps from that source, review the prompt and
change the setting only if you intend to install the APK.

## Build from source

Calender uses Capacitor and a web-based app interface.

### Requirements

-   Node.js and npm
-   Android Studio
-   Android SDK
-   Java / Android build tooling compatible with the project

### Steps

``` bash
git clone https://github.com/Ghosttxo/Calender.git
cd Calender
npm install
npx cap sync android
```

Then open the Android project in Android Studio, allow Gradle to sync,
and build the app from there.

## Privacy

Calender is designed around local calendar and reminder use. Review the
project's [privacy policy source](www/privacy.html) for the current
details. Before publishing a public release, make sure the privacy
policy is hosted at a stable public URL and that its statements match
the final app and its dependencies.

## Known limitations

-   Holiday and festival coverage may be limited.
-   Some lunar or moon-sighting dates are approximate and may differ by
    region.
-   Android battery optimization and manufacturer-specific background
    limits may affect notification delivery.

## Contributing and feedback

Found a bug or have an idea? Open an issue in the [GitHub issue
tracker](https://github.com/Ghosttxo/Calender/issues). Please include
your Android version and a clear description of the problem. Avoid
posting personal information, passwords, signing keys, or other secrets.

## License

See the repository's license file for the terms that apply to this
project.
