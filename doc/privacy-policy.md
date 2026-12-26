# Stride privacy policy

*Last updated: December 2026* · [Versão em português](politica-de-privacidade.md)

Stride is an open source workout app maintained by [bezkyn](https://github.com/bezkyn). It is built to work on your phone, with no account, no ads and no tracking. This page explains, plainly, what the app stores, where it stores it, and when anything leaves your device.

## Summary

- There is no Stride account and no Stride server. I don't receive any of your data.
- Everything the app records stays on your phone.
- Nothing is sent to anyone unless you turn the option on first.
- There are no ads, no analytics and no third-party trackers.

## What is stored on your phone

- **Workouts:** GPS points, distance, time, pace, elevation gain, heart rate (if you use a sensor) and any notes you add.
- **Profile:** name, photo, weight, height, age and step length, if you fill them in. They are used to estimate calories, steps and heart rate zones.
- **Daily steps:** when the step counter is on, the app stores the count provided by your phone's own sensor.
- **Settings, goals, shoes, favorite routes and interval sets.**

This data lives only in the app's storage. Your workout history is **not** included in Google's automatic cloud backup.

## Permissions and what they are for

- **Location (including in the background):** to record your route while you work out, even with the screen off. GPS is only used during a recording.
- **Physical activity:** to count steps with the phone's sensor.
- **Bluetooth:** to connect to a heart rate sensor, if you have one.
- **Notifications:** to show the workout in progress, reminders and update notices.
- **Internet:** to load the map and the other features listed below. None of them sends your workouts unless you ask.
- **Install apps:** to install Stride's own updates, downloaded from GitHub.

## When something leaves your phone

Stride only connects to the internet in these cases:

- **Map:** map tiles come from OpenStreetMap (or Humanitarian OSM, if you pick that style). As with any website, the map server sees your IP address and the area being loaded. See the [OpenStreetMap Foundation privacy policy](https://wiki.osmfoundation.org/wiki/Privacy_Policy). With offline maps turned on, the map is read from the downloaded file and this connection doesn't happen.
- **Offline map downloads:** when you download a region, the file comes from a public mirror of the Mapsforge project.
- **Updates:** with "Update automatically" on (it is on by default), the app checks GitHub a few times a day for a new version. GitHub sees your IP address and the app version. You can turn it off in About → Updates.
- **Uploading to OpenStreetMap:** if you choose to upload a workout as a GPS trace to improve the map, the route goes to the OpenStreetMap Foundation, under your account. You pick the visibility (for example, "private") and can trim the start and end of the route so it doesn't show where you live.
- **Health Connect:** if you turn the integration on, the app writes your workouts to Android's Health Connect: exercise type, distance, calories and steps. From then on, that data follows Health Connect's rules and those of the apps you give access to.
- **Automatic export:** if you set it up, the app saves workouts to a folder you choose or sends them to a server address you enter. The destination is yours, and the app warns you when the address is not secure (no HTTPS).
- **Sharing:** images, stickers and GPX files only leave when you tap share and pick the destination app.

## Backup and deletion

- **Backup:** in Profile → Backup you create a file with your data and choose where to keep it. That file is under your control.
- **Deleting:** you can delete workouts one by one in the app. To erase everything, clear Stride's data in Android settings or uninstall the app. Since there is no server, there is nothing stored on my side to request deletion of.

## Children

Stride does not ask for your age to be used and does not collect anyone's data. Age in the profile is optional and is only used to calculate heart rate zones.

## Changes to this policy

If the app starts using any data in a different way, this page will be updated first, and the change will be mentioned in the release notes.

## Transparency and contact

[Stride's source code](https://github.com/bezkyn/Stride) is open: anyone can check that what is written here is true. Questions or problems? Open an [issue on GitHub](https://github.com/bezkyn/Stride/issues).

Stride is derived from [FitoTrack](https://codeberg.org/jannis/FitoTrack) and keeps the same privacy model.
