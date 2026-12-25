# AquaBuddy

[![Android CI](https://github.com/eliftrnl/AquaBuddy/actions/workflows/android.yml/badge.svg)](https://github.com/eliftrnl/AquaBuddy/actions/workflows/android.yml)

[Türkçe](README.tr.md)

An Android app that records daily water intake and shows progress towards a 2000 ml goal. It uses Firebase for sign-in and data.

![AquaBuddy screens](docs/images/screens.png)

## Features

- Sign-up and sign-in with email and password (Firebase Authentication)
- Adding water records and listing the records of the day
- Progress bar for the daily goal
- Live updates with Firebase Realtime Database
- Each user sees only their own records

## Built with

- Java 11, Android SDK (min API 24 / Android 7.0, target API 36)
- Firebase Authentication, Firebase Realtime Database
- Material Design, RecyclerView
- Gradle (Kotlin DSL), GitHub Actions

## Getting started

```bash
git clone https://github.com/eliftrnl/AquaBuddy.git
cd AquaBuddy
```

1. Create a project in the [Firebase Console](https://console.firebase.google.com) and add an Android app with the package name `com.bilgi.aquabuddy`.
2. Turn on email/password sign-in and Realtime Database.
3. Put `google-services.json` in the `app/` folder. This file is not in the repository.
4. Replace the database address in `AnalysisActivity.java` with your own.
5. Paste the rules from `database.rules.json` into your Realtime Database rules.
6. Install the app:

```bash
./gradlew installDebug
```

## Code structure

| Class | Role |
|---|---|
| `MainActivity` | Sign-up and sign-in |
| `InfoActivity` | Information screen |
| `ReminderActivity` | Reminder settings screen |
| `AnalysisActivity` | Water records, list and progress bar |
| `SuKaydi` | Firebase data model |

Records are stored under `WaterRecords/{user}/{date}`.

## Next steps

- The reminder screen lets you choose times and frequency, but notifications are not sent yet.

## License

[MIT](LICENSE)
