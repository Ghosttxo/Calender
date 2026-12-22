Calender APK builder (updated)

Features added in this version:
- Easter and Good Friday are calculated for any year. Fixed-date holidays continue beyond 2027.
- Approximate India festival dates are included through 2030. Lunar dates can vary by region and moon sighting.
- Tap a reminder card to edit its title, date, time, or repeat setting.
- Android reminder notifications include Snooze 10 min and Done actions.
- One-time alarms request allowWhileIdle; Capacitor Local Notifications includes Android boot-restore support. Exact-alarm permission and device battery settings still affect delivery.

Build:
1. Keep this repository private because it contains your Android signing keystore.
2. Upload the project files to your GitHub repository.
3. Open Actions -> Build APK -> Run workflow (or push a commit).
4. Download the Calender artifact, unzip it, and install Calender.apk.

Phone test checklist:
1. Install the new APK and allow notifications.
2. Create a one-time reminder for about 2 minutes from now.
3. Lock the screen and wait for it to fire.
4. Repeat after a phone restart.
5. Test Snooze 10 min and Done from the notification shade.
6. For best reliability, allow exact alarms if Android asks and exempt Calender from aggressive battery restrictions if your phone offers that setting.

Note: Battery-saver behavior differs by Android manufacturer. The app cannot guarantee exact delivery when the OS or manufacturer blocks alarms. Repeating alarms can be deferred by Android Doze.

Liquid Glass appearance update:
- Open Settings -> Calendar -> Liquid Glass to enable or disable the translucent glass appearance.
- The preference is saved locally and applies to the bottom navigation, view selector (Year/Month/Week/Day/Agenda), header controls, reminder cards, settings cards, holiday cards, and reminder sheet.
- Uses CSS backdrop blur and translucent highlights; older Android WebViews without backdrop-filter use solid fallback surfaces.

Polish update:
- Android notification Allow button now invokes the native Android 13+ POST_NOTIFICATIONS runtime permission dialog; if permission is already blocked, open Calender's notification settings from Android app settings.
- Light haptic feedback on interactive taps and month swipes.
- Month navigation now slides horizontally in the direction of travel.
- Android 12+ launch screen uses the Calender calendar launcher icon on the app's splash background.
