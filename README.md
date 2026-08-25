<div align="center">

# 💧 HydroMate — Smart Water Reminder

**A native Android app that helps you build a consistent hydration habit** with quick logging, smart reminders, streaks, and weekly insights.

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-26-blue)
![License](https://img.shields.io/badge/License-MIT-green)

</div>

---

## 📖 Overview

HydroMate is an offline-first Android app for tracking daily water intake. It calculates a personalized hydration goal from your body weight, lets you log drinks in one tap, reminds you on a schedule you control, and turns consistency into streaks and unlockable achievements.

Built as a hands-on Android Lab project using **Kotlin + MVVM + Room + WorkManager + Navigation Component + Material 3**.

## ✨ Features

- **Personalized daily goal** — calculated from your weight during onboarding (editable anytime)
- **One-tap quick logging** — 100 ml / 250 ml / 500 ml presets, plus a custom amount + beverage type (water, coffee, tea, juice, soda) with hydration-factor weighting
- **Animated progress ring** — a custom-drawn circular view showing today's intake vs. goal
- **Smart reminders** — periodic notifications (WorkManager + exact alarms) with inline "Drink 250 ml / 500 ml" quick-log actions, survives device reboot
- **History** — chronological log grouped into Today / Yesterday / Earlier, with swipe-to-undo delete
- **Weekly statistics** — bar chart of the last 7 days, average daily intake, best day, and longest streak
- **Achievements** — unlockable badges (First Drink, 3/7-day streaks, Early Bird, Night Owl, Goal Champion…)
- **Dark mode** — full light/dark theming
- **Local & private** — all data stays on-device in a Room (SQLite) database; nothing is sent anywhere

## 📱 Screenshots

| Onboarding | Dashboard | Custom Intake |
|:---:|:---:|:---:|
| ![Onboarding](screenshots/02_onboarding.png) | ![Dashboard](screenshots/01_dashboard.png) | ![Custom Intake](screenshots/03_custom_intake.png) |

| History | Statistics | Achievements | Settings |
|:---:|:---:|:---:|:---:|
| ![History](screenshots/04_history.png) | ![Statistics](screenshots/05_statistics.png) | ![Achievements](screenshots/06_achievements.png) | ![Settings](screenshots/07_settings.png) |

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| Architecture | MVVM (ViewModel + LiveData + Repository) |
| Local storage | Room (SQLite) |
| Preferences | SharedPreferences |
| Background work | WorkManager + AlarmManager |
| Navigation | Jetpack Navigation Component (Safe Args) |
| UI | View Binding, Material 3 (Material Components) |
| Charts | [MPAndroidChart](https://github.com/PhilJay/MPAndroidChart) |
| Concurrency | Kotlin Coroutines |
| Build | Gradle Kotlin DSL (`build.gradle.kts`), KSP |
| Testing | JUnit4, Espresso, kotlinx-coroutines-test |

## 🏗️ Architecture

```
UI (Activities / Fragments)
        │  observes LiveData
        ▼
   ViewModel  ──────────────►  Repository  ──────────►  Room DAOs / SharedPreferences
        ▲                           │
        │                           ▼
  ViewModelFactory        WorkManager / AlarmManager → NotificationHelper
```

- `data/model` — Room entities (`User`, `WaterIntake`, `Achievement`) and plain data classes
- `data/database` — Room DAOs and the `HydroMateDatabase`
- `data/repository` — single source of truth (`HydroMateRepository`) + `PreferencesRepository`
- `viewmodel` — one `ViewModel` per screen, built via `ViewModelFactory`
- `ui` — Activities/Fragments/Adapters, grouped by feature (`dashboard`, `history`, `statistics`, `achievements`, `settings`, `onboarding`)
- `notification` / `worker` — reminder scheduling, notification building, and broadcast receivers
- `utils` — `DateTimeUtils`, `Constants`

## 📂 Project Structure

```
app/src/main/java/com/sania/hydromate/
├── data/
│   ├── database/       # Room DAOs + Database
│   ├── model/           # Entities & data classes
│   └── repository/      # Repository layer
├── notification/         # NotificationHelper, BroadcastReceivers
├── ui/                   # Activities, Fragments, Adapters (by feature)
├── utils/                # Constants, DateTimeUtils
├── viewmodel/            # ViewModels + ViewModelFactory
└── worker/               # WorkManager + AlarmManager scheduling
```

## 🚀 Getting Started / How to Use

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (Koala/2024.1 or newer recommended)
- JDK 17
- An Android device or emulator running **API 26 (Android 8.0)** or higher

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/hydromate.git
cd hydromate
```

### 2. Open in Android Studio

- `File → Open` → select the project's root folder
- Let Gradle sync (Android Studio will download the Android Gradle Plugin, Kotlin, and all dependencies automatically)

### 3. Run the app

- Select a device/emulator from the toolbar dropdown
- Click **Run ▶** (or `Shift + F10`)

Or from the command line:

```bash
./gradlew assembleDebug            # build a debug APK
./gradlew installDebug             # build + install on a connected device/emulator
```

The APK will be generated at `app/build/outputs/apk/debug/app-debug.apk`.

### 4. Using the app

1. **Onboarding** — enter your name, weight, wake-up/sleep time. Your daily goal is calculated automatically (weight × 35 ml).
2. **Dashboard** — tap a quick-log card (100/250/500 ml) or **Custom** to log any amount and beverage type. Watch the progress ring fill up.
3. **History** — review everything you've logged, grouped by day; swipe an entry to delete (with Undo).
4. **Statistics** — check your weekly bar chart, average intake, best day, and longest streak.
5. **Achievements** — unlock badges as you build consistency.
6. **Settings** — edit your profile/goal, toggle reminders and pick an interval, switch dark mode, or reset all data.

### Running tests

```bash
./gradlew test              # unit tests (JVM)
./gradlew connectedCheck    # instrumented tests (requires a device/emulator)
```

## 🔐 Permissions Used

| Permission | Why |
|---|---|
| `POST_NOTIFICATIONS` | Show hydration reminder notifications (Android 13+) |
| `SCHEDULE_EXACT_ALARM` | Deliver reminders at the exact chosen interval |
| `RECEIVE_BOOT_COMPLETED` | Re-schedule reminders after the device restarts |
| `VIBRATE` | Notification vibration |

## 🗺️ Roadmap

- [ ] Cloud backup / sync
- [ ] Home-screen widget
- [ ] Wear OS companion
- [ ] Custom reminder windows (skip during sleep hours automatically)
- [ ] Export history as CSV

## 🤝 Contributing

Contributions are welcome! Please open an issue to discuss what you'd like to change before submitting a pull request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

<div align="center">
Made with 💙 for a healthier, more hydrated you.
</div>
