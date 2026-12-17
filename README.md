# Chatting AI

A minimal native Android chat app written in Kotlin.

## Run

Open this repository in Android Studio, install Android SDK Platform 35 if prompted, sync the Gradle project, and run the `app` configuration on a device or emulator. The project uses Gradle 8.9 and JDK 17.

To build from a terminal with Android SDK Platform 35 installed, run `./gradlew :app:assembleDebug`.

The current chat response is a local placeholder; the app is not connected to an AI service.

## Download a cloud-built APK

Pushing a commit to any branch runs the **Android Debug APK** GitHub Actions workflow. When it finishes, open the workflow run under the repository's **Actions** tab and download the `chattingai-debug-apk` artifact. The workflow can also be started manually with **Run workflow**.
