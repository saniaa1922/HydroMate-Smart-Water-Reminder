# HydroMate – Smart Water Reminder
## Android Studio Mini Project Documentation

### Project Overview
HydroMate is a production-ready Android application built with Kotlin and MVVM architecture. It helps users maintain hydration through smart reminders, real-time tracking, and historical data visualization.

### Technology Stack
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Local Database**: Room Persistence Library
- **Background Tasks**: WorkManager & AlarmManager
- **UI Components**: Material Design 3, Navigation Component
- **Data Stream**: LiveData & Coroutines
- **Charts**: MPAndroidChart

### Project Structure
- `data/`: Data models and entity definitions for WaterIntake, User, and Achievements.
- `database/`: Room database configuration, DAOs (Data Access Objects).
- `repository/`: Repository pattern to manage data operations between local DB and ViewModels.
- `ui/`: Fragments and Activities for Dashboard, History, Stats, and Settings.
- `viewmodel/`: Business logic and state management for UI components.
- `worker/`: WorkManager implementation for periodic hydration reminders.
- `notification/`: Notification channel setup and alarm broadcasting logic.
- `utils/`: Constants, Extension functions, and Date/Time formatters.

### Key Features
1. **Personalized Onboarding**: Calculates hydration goals based on user weight.
2. **Real-time Tracking**: Instant logging with immediate progress updates.
3. **Smart Notifications**: Background reminders that persist across device restarts.
4. **Historical Analytics**: Weekly and monthly intake visualization using MPAndroidChart.
5. **Achievement System**: Gamified motivation through streak-based badges.

### Setup Instructions
1. Open Android Studio (Latest Stable).
2. Select 'Open' and navigate to the project directory.
3. Sync Gradle and build the project.
4. Run on a physical device or emulator with API Level 26+.
