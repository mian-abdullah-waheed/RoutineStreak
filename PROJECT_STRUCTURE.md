# Project structure

```text
RoutineStreak/
├── app/
│   ├── build.gradle
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/routinestreak/
│       │   │   ├── MainActivity.java
│       │   │   ├── ProfileActivity.java
│       │   │   ├── PreferenceManager.java
│       │   │   ├── StreakManager.java
│       │   │   ├── StreakRules.java
│       │   │   ├── QuoteManager.java
│       │   │   ├── ReminderScheduler.java
│       │   │   ├── ReminderReceiver.java
│       │   │   └── BootReceiver.java
│       │   └── res/
│       │       ├── drawable/
│       │       ├── layout/
│       │       ├── mipmap-anydpi-v26/
│       │       └── values/
│       └── test/java/com/example/routinestreak/
├── gradle/wrapper/gradle-wrapper.properties
├── .gitignore
├── build.gradle
├── gradle.properties
├── settings.gradle
├── README.md
├── INSTALLATION_GUIDE.md
├── TESTING_GUIDE.md
└── screenshots/
```

The project uses two Activities. Profile and reminder settings are handled without adding unnecessary screens. The launcher icon is an adaptive vector icon.
