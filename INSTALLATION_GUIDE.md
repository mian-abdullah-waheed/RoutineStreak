# Installation guide for beginners

## Requirements
- Android Studio (a recent stable version).
- JDK 17. Android Studio's bundled JBR 17 is suitable.
- Android SDK Platform 35 and Build Tools installed through SDK Manager.
- Internet access for the first Gradle sync, because Gradle and Android Gradle Plugin may need to download.

## Open the project
1. Download and extract `RoutineStreak.zip` to a normal folder, for example `Documents/AndroidProjects/`.
2. Start Android Studio.
3. Choose **Open** (not New Project).
4. Select the extracted `RoutineStreak` folder. Select the folder containing `settings.gradle`, not the `app` folder.
5. If Android Studio asks whether to trust the project, choose Trust.
6. Wait for Gradle sync to finish. The first sync can take several minutes.
7. If prompted, install Android SDK Platform 35 from SDK Manager.

## Run on an emulator
1. In Android Studio, open **Tools > Device Manager**.
2. Choose **Create Device**.
3. Pick a phone profile such as Pixel 6, then Next.
4. Download a system image for API 35 (or a newer compatible image), then Finish.
5. Start the emulator with its Play/launch icon.
6. In the top toolbar, select the emulator.
7. Press the green Run triangle. Android Studio builds, installs, and launches the app.

## Run on a physical phone
1. On the phone, open Settings > About phone.
2. Tap Build number seven times to enable Developer options (wording differs by phone).
3. Open Developer options and enable USB debugging.
4. Connect the phone to the computer using a data-capable USB cable.
5. Accept the RSA debugging prompt on the phone.
6. Select the phone in Android Studio's device list and press Run.

## Generate an APK
1. Choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
2. Wait for the build notification and choose **locate**.
3. The debug APK is normally at `app/build/outputs/apk/debug/app-debug.apk`.
4. Copy the APK to your phone and open it. If Android blocks installation, allow installation from that source in Android settings.

## Gradle sync troubleshooting
- Confirm Android Studio is using JDK 17: Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK.
- Confirm SDK Platform 35 is installed in SDK Manager.
- Check internet access and retry **File > Sync Project with Gradle Files**.
- If Gradle reports an incompatible Java version, select the bundled JDK 17.
- If a proxy or firewall blocks downloads, configure it in Android Studio settings.
- Do not randomly upgrade only one Gradle version. The project pairs AGP 8.7.3 with Gradle 8.9.

## Gradle wrapper note
The project includes `gradle-wrapper.properties`, which pins Gradle 8.9. The wrapper JAR and OS launcher scripts are not included in this generated archive because the build environment could not retrieve the official wrapper binary. Android Studio can still open the project and use its Gradle integration. To generate wrapper launchers on a machine with Gradle installed, run `gradle wrapper --gradle-version 8.9` from the project root. This creates `gradlew`, `gradlew.bat`, and `gradle/wrapper/gradle-wrapper.jar`.
