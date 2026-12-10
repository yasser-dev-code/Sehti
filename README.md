<div align="center">
  <img src="docs/branding/sehti-mark.svg" width="128" height="128" alt="Sehti shield and heart logo">
  <h1>Sehti – صحتي</h1>
  <p>An offline, multilingual Android health education companion for diabetes and gout.</p>

  [![Android CI](https://github.com/yasser-dev-code/Sehti/actions/workflows/android.yml/badge.svg)](https://github.com/yasser-dev-code/Sehti/actions/workflows/android.yml)
  [![License: GPL v3 only](https://img.shields.io/badge/license-GPL--3.0--only-087F5B.svg)](LICENSE)
  [![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-21B58A.svg)](#requirements)
  [![Languages](https://img.shields.io/badge/languages-Arabic%20%7C%20Darija%20%7C%20French-0E7490.svg)](#languages)
</div>

> [!IMPORTANT]
> Sehti is for health education and habit organization. It is not a diagnostic system, a treatment service, or a replacement for a clinician or emergency services. Do not change medicines or a prescribed care plan without professional advice.

Translations: **English** · [Français](README.fr.md) · [العربية](README.ar.md)

Release: [Sehti v1.0.0](https://github.com/yasser-dev-code/Sehti/releases/tag/v1.0.0) · [release notes and SHA-256](RELEASE_NOTES.md)

## Why Sehti

Sehti was designed for Arabic-speaking families, with particular attention to Moroccan culture and entry-level Android phones such as the Samsung Galaxy A03s. All reading, searching, journals, charts, reminders, and settings work on first launch without an account or Internet connection.

The application requests no `INTERNET` permission and includes no advertising, analytics, tracking, Firebase, cloud database, or remote runtime API. External medical links open only after the user chooses them.

## Main features

- Arabic-default interface, natural Moroccan Darija, and French; live language switching with RTL/LTR support.
- Light, dark, and system themes plus adjustable text size and large touch targets.
- Twenty-two trilingual, source-linked educational articles covering diabetes, gout, combined kidney/diet considerations, emergencies, and Ramadan safety.
- A searchable 120-entry Moroccan food guide with written green/orange/red context, favorites, recent items, and practical preparation guidance without invented nutrient values.
- Eight qualitative Moroccan meal modules, lighter recipe ideas, shopping guidance, a seven-day example, affordable alternatives, and Ramadan precautions.
- Blood-glucose journal with mg/dL, g/L, and mmol/L conversion; clinician-defined optional targets; daily/weekly/monthly descriptive charts; edit/delete; and local CSV export.
- Gout flare and uric-acid journal with history, rolling calendar, descriptive chart, edit/delete, and combined local CSV export.
- Local medication, appointment, and laboratory reminders with history and private lock-screen notification behavior.
- Water intake and customizable daily checklist trackers with user-defined—not universal—goals.
- Global offline search across all three languages, including Arabic normalization.
- Visible emergency guidance and Moroccan dialer actions using `ACTION_DIAL`, without direct-call permission.
- Centralized deletion of current health records while preserving accessibility and language preferences.

## Screenshots

Twenty-four real compact-emulator screenshots have been privacy-reviewed. All displayed records and reminders are explicitly fictional; no mockup or private user data is used. See the [complete screenshot evidence and capture notes](docs/screenshots/README.md).

| Arabic dashboard | Darija dashboard | French glucose journal |
| --- | --- | --- |
| ![Arabic RTL light dashboard](docs/screenshots/25-home-ar-light.png) | ![Moroccan Darija RTL dark dashboard](docs/screenshots/27-home-darija-dark.png) | ![French dark glucose journal with fictional target](docs/screenshots/07-glucose-target-fr-dark.png) |
| French gout history | Offline health library | Moroccan food guide |
| ![French dark gout history with fictional data](docs/screenshots/10-gout-history-fr-dark.png) | ![French offline source-linked health library](docs/screenshots/17-education-library-fr-dark.png) | ![French Moroccan food guide](docs/screenshots/21-food-library-fr-dark.png) |

## Languages

| Language | Direction | Notes |
| --- | --- | --- |
| Modern Standard Arabic | RTL | Default regardless of the device language |
| Moroccan Darija in Arabic script | RTL | Written for natural Moroccan comprehension |
| French | LTR | Complete application and notification copy |

Automated completeness and layout checks do not replace independent medical translation review.

## Architecture and stack

Sehti is a single-module native Android project with a deliberately small dependency surface:

```text
Compose screens + Navigation
        │
   SehtiViewModel
        │
Repositories and domain logic
   ├── Room database (health records and history)
   ├── DataStore (preferences and user-defined settings)
   ├── WorkManager (inexact local reminders)
   └── Immutable offline catalogs (articles, foods, meals, sources)
```

- Kotlin, Jetpack Compose, Material 3, MVVM, Coroutines, and Flow.
- Room schema 5 with exported schemas and explicit 1→2→3→4→5 migrations.
- Navigation Compose, DataStore, and WorkManager.
- Gradle Kotlin DSL, JDK 17, Gradle 9.6.0, and Android Gradle Plugin 9.5.0.
- API 26 minimum, target SDK 37, and compile SDK 37.1.

## Requirements

- Android Studio with JDK 17.
- Android SDK Platform 37.1 and platform tools.
- An Android 8.0 (API 26) or newer device for installation.

The checked-in Gradle Wrapper verifies the Gradle 9.6.0 distribution checksum. Install the SDK platform through Android Studio, or with the current Android SDK tool:

```bash
sdkmanager "platform-tools" "platforms;android-37.1"
```

## Build and test

Clone the repository, open it in Android Studio, or run from the project root:

```bash
./gradlew testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest
```

On Windows use `gradlew.bat`. The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`. It is a development build, not the signed 1.0.0 release.

Instrumentation tests require an API-compatible emulator or device:

```bash
./gradlew connectedDebugAndroidTest
```

The project has been exercised on a compact 720 × 1280, low-memory API 37.1 AVD. The latest source compiles, unit tests pass, lint passes, both debug APKs assemble, and the complete 29-test instrumentation suite passes. A TalkBack 17 emulator smoke test covered onboarding and keyboard focus/activation across the core destinations. Physical Galaxy A03s performance and a human evaluation of spoken output remain pending. See [PROGRESS.md](PROGRESS.md) for exact evidence and blockers.

## Offline and privacy guarantees

- No account, Internet permission, runtime network client, analytics, ads, or tracking SDK.
- App data stays in Android private local storage; cloud backup and device-transfer backup are disabled.
- Exports are optional, use the Storage Access Framework, warn about sensitivity, and remain outside Sehti's control after saving.
- Reminder notifications are local and marked private, but Android and lock-screen settings still affect visibility.
- Ordinary Room records are not claimed to have app-level encryption; device encryption and a secure screen lock remain important.
- Deleting all health data does not delete previously exported files.

Read the complete [privacy policy](PRIVACY.md) and [security model/reporting process](SECURITY.md).

## Medical sources and review status

Sehti contains original educational summaries linked to authoritative sources including WHO, NIDDK, NICE, NHS, ACR, IDF, and official nutritional references. Source titles, publishers, URLs, dates when available, verification dates, and review status are bundled for offline reading. Executable integrity tests connect readable content to the structured inventory.

Current content is **source-verified but not independently clinically reviewed**. It must not be presented as doctor-approved or relied upon for diagnosis, medication decisions, individualized nutrition, fasting decisions, or emergency triage. See [MEDICAL_SOURCES.md](MEDICAL_SOURCES.md) and `docs/medical-content-inventory.json`.

## Contributing and security

Read [CONTRIBUTING.md](CONTRIBUTING.md) before proposing code, translation, or medical-content changes. Never submit patient data, private exports, device identifiers, credentials, or signing material. Report vulnerabilities privately as described in [SECURITY.md](SECURITY.md).

## Licensing

Project-owned code is licensed under the [GNU General Public License version 3.0 only](LICENSE). The GPL permits commercial use and sale when its terms are followed. Separate proprietary terms may be negotiated for needs beyond the GPL; see [COMMERCIAL-LICENSE.md](COMMERCIAL-LICENSE.md).

Third-party components retain their own licenses. Exact notices and license texts are documented in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) and are packaged inside the APK under `assets/legal/`. Medical facts, third-party publications, names, and trademarks are not claimed as exclusive project property.

Copyright (c) 2026 Yasser Oussahel.
