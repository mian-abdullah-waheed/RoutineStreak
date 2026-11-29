# Routine Streak

Routine Streak is an offline-first Android habit and routine tracker built in **Java and XML** for a Mobile Application Development mini project.

## Problem statement
People often struggle to stay consistent with personal routines. Routine Streak provides a simple daily place to track a routine, time focused work, record progress, and recover constructively after a missed day.

## Objectives
- Create a simple local user profile.
- Track daily routine completions using calendar dates.
- Maintain current and longest streaks.
- Time a routine and short exercise sessions.
- Schedule a daily reminder.
- Keep the core experience usable without an internet connection.

## Features
- First-run profile setup, with optional height, weight, and gender fields.
- Dashboard with greeting, routine, current streak, and best streak.
- Start, pause, resume, and reset routine stopwatch.
- Complete routine confirmation and duplicate-day protection.
- Failure reporting, current-streak reset, and category-based motivational quotes.
- Eight exercise countdown presets.
- Daily local notification reminder, including reboot rescheduling.
- Local SharedPreferences storage.

## Screenshots
See `screenshots/README.md`. No emulator was available in the build workspace, so this delivery includes labeled design mockups rather than screenshots of a running app.

## Technologies
- Java 17
- Android SDK, minimum API 26
- XML layouts and Android framework views
- SharedPreferences
- AlarmManager, BroadcastReceiver, CountDownTimer, SystemClock
- Gradle 8.9 and Android Gradle Plugin 8.7.3

## Project structure
See [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md).

## Installation and running
See [INSTALLATION_GUIDE.md](INSTALLATION_GUIDE.md). Open the `RoutineStreak` folder in Android Studio, allow Gradle sync, select an emulator or connected device, then press Run.

## Testing
See [TESTING_GUIDE.md](TESTING_GUIDE.md). Unit tests cover the pure streak date rules. The Android build and emulator scenarios must be run on a machine with Android Studio, SDK 35, and JDK 17.

## Streak rules
- One completion is allowed per calendar date.
- A completion on the day after the previous completion increments the streak.
- A gap of more than one calendar day starts a new streak at one.
- A failure sets the current streak to zero, but does not erase the best streak or last completion history.
- Failure and completion cannot both be recorded for the same date. The first confirmed action wins.
- A failure does not delete previous completion records.

## Data and privacy
All profile and progress data is stored locally in SharedPreferences. The app does not send data to a server. SharedPreferences is suitable for this small project, but it is not an encrypted database and is not ideal for large histories or complex queries. Uninstalling the app or clearing its data removes locally stored information. Height and weight are optional and are not used for health recommendations.

## Future improvements
- Export and import progress.
- A calendar history view.
- Editable exercise durations.
- A more detailed reminder settings screen.
- Database-backed history if the app grows.

## Developer
Developer: **[Your Name]**
Course: Mobile Application Development
