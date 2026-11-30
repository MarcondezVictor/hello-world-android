# Android Labs

Android exercises from the Mobile Systems course at Politechnika Białostocka, Erasmus 2026.

## Labs

| # | Lab | What it practises | Screenshot |
|---|-----|-------------------|------------|
| 01 | [Hello World](01-hello-world/) | Setting up Android Studio, a first Activity and a Jetpack Compose UI (`setContent`, `Column`, `Text`, `Modifier`, `@Preview`) | <img src="01-hello-world/screenshots/hello-world.png" alt="Hello World screen" width="180"> |
| 02 | [Lifecycle](02-lifecycle/) | The Activity lifecycle (`onCreate` → `onDestroy`), logging each callback with timestamps and keeping the log across rotation with a `ViewModel` | <img src="02-lifecycle/screenshots/lifecycle.png" alt="Lifecycle log screen" width="180"> |

## Opening a lab in Android Studio

Each folder is a standalone Gradle project, so open the lab folder itself, not the repository root.

1. Clone the repository:
   ```bash
   git clone https://github.com/MarcondezVictor/android-labs.git
   ```
2. In Android Studio choose **File → Open** and select a lab folder, e.g. `android-labs/01-hello-world`.
3. Wait for the Gradle sync, pick an emulator or a device and press **Run ▶**.

To build from the command line, run `./gradlew assembleDebug` inside the lab folder.

## Tech stack

Kotlin · Jetpack Compose · Material 3 · Gradle (Kotlin DSL)

## License

[MIT](LICENSE)
