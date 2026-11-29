# Testing guide and delivery report

## Environment report
This workspace did not have Gradle or an Android SDK installed. Therefore, no Android compilation, APK generation, emulator launch, installation, or real notification delivery was claimed or performed. XML and Java source files were generated and reviewed structurally, but a full Android build must be completed in Android Studio.

## Automated unit tests
`StreakRulesTest` checks:
- First completion starts at one.
- Consecutive calendar date increments the streak.
- A gap of more than one date restarts the streak at one.

Run tests in Android Studio with **Run > Run 'All Tests'**, or use the Gradle test task after generating wrapper launchers.

## Manual scenario checklist
1. **New profile:** Clear app storage, launch app, enter a name and routine, leave optional fields blank, save.
2. **Timer:** Start, pause, resume, background the app for a while, return and verify elapsed time continues accurately.
3. **Completion:** Complete today's routine and verify the current streak changes.
4. **Duplicate completion:** Press Complete routine again on the same date. It should not increment twice.
5. **Failure:** Report a failure, confirm, and verify current streak becomes zero while best streak remains unchanged.
6. **Restart:** Close and reopen the app while the routine timer is running. Verify the displayed elapsed time includes background time.
7. **Reminder:** Set a time a few minutes ahead. Grant notification permission on Android 13+. Verify the reminder arrives. Test again after device reboot.
8. **Exercise:** Select a preset, start, pause, resume, reset, and allow it to reach zero.
9. **Profile edit:** Tap the profile icon, change the profile and save. Verify the dashboard reflects the change.

## Known behavior and limitations
- Completion and failure are mutually exclusive for a calendar date. Whichever action is recorded first blocks the other action for that date.
- Reminder delivery on Android 12+ may be inexact if exact alarm access is unavailable. Android 13+ requires notification permission.
- The routine stopwatch uses `SystemClock.elapsedRealtime()`, so it handles app backgrounding and process restarts during the same device boot. A reboot resets the elapsed realtime clock; persistent wall-clock recovery across reboot is not implemented.
- Exercise countdown is a foreground screen timer. It is cancelled when the Activity is destroyed.
- Completion history is represented by the last completion date and failure date, not a full calendar log.
