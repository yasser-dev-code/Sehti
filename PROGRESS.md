# Sehti – صحتي Development Progress

This file is the authoritative handoff record for continuing Sehti development in a new Codex session. Read it before making changes. Update it after every major milestone and before ending a session, then commit the update locally.

## Current snapshot

- **Last updated:** 2026-12-01 (Africa/Casablanca)
- **Project path:** `C:\Users\yasse\Desktop\Sehti`
- **Current phase:** Phase 1 — offline app foundation and build verification
- **Overall status:** In progress
- **Application version target:** 1.0.0 (`versionCode` 1)
- **Application ID:** `com.yasserdev.sehti`
- **Minimum Android version:** Android 8.0 / API 26
- **Primary device target:** Samsung Galaxy A03s (SM-A037F/DS)
- **Latest implementation commit:** `4d17769d0b19642b9f41cf84b1a0d721f3acf800` — `feat: add offline app foundation and glucose journal`

## Completed features and tasks

### Milestone 0 — initial audit (2026-12-01)

- Read the complete product brief and converted it into a phased delivery backlog below.
- Confirmed that the requested project folder exists and was empty at the start.
- Inspected the local Android development environment.
- Created the initial `.gitignore`, including rules for signing keys, local properties, APKs, generated outputs, private exports, and local health data.
- Created this persistent progress and recovery record.

### Milestone 1 — offline app foundation and first health record (2026-12-01)

- Initialized Git on `main`; baseline commit is `8cdf47a7e52c0a223f7791a7a7af3de68a775390`.
- Verified current build-stack compatibility against official Android, Kotlin, Gradle, and AndroidX documentation.
- Added the single-module native Android project using Kotlin, Compose, Material 3, Gradle Kotlin DSL, API 26 minimum, application ID `com.yasserdev.sehti`, and version 1.0.0 (code 1).
- Added a custom emerald Sehti shield/heart launcher and splash mark.
- Added Arabic-default onboarding with the required medical disclaimer, plus natural Moroccan Darija and French versions.
- Added persistent in-app language, light/dark/system theme, and font-size preferences using DataStore. Arabic/Darija render RTL and French renders LTR without restarting the process.
- Added the dashboard/app shell and Navigation Compose routes.
- Added Room database foundation and a blood glucose journal vertical slice: manual entry, date/time, measurement context, notes, history, unit display in mg/dL, g/L, or mmol/L, tested normalization math, and deletion.
- Added source-verified emergency red flags and tap-to-dial Moroccan numbers 15, 141, 19, and 177 without requesting call permission.
- Disabled Android cloud backup/device transfer for private app data, disabled cleartext traffic, and added no internet permission.
- Created `MEDICAL_SOURCES.md` with research/review methodology and a structured `docs/medical-content-inventory.json`. No content is falsely labeled clinically reviewed.
- Added initial unit tests for glucose conversions/input validation and required trilingual safety copy.
- Created implementation checkpoint commit `4d17769d0b19642b9f41cf84b1a0d721f3acf800`.

## Environment audit

| Component | Observed state | Notes |
| --- | --- | --- |
| Android Studio | Installed | Build `AI-262.10968.63.2622.17032966` |
| Bundled JDK | Installed | JetBrains Runtime / OpenJDK `25.0.4.1`; shell PATH is not configured, so builds must set `JAVA_HOME` explicitly or use Android Studio |
| Android SDK | Installed | `C:\Users\yasse\AppData\Local\Android\Sdk` |
| Android platform | Installed | `android-36.1` |
| Android build tools | Installed | `36.0.0` and `37.0.0` |
| ADB | Installed | Version `37.0.3-16887417`; no connected devices |
| Emulator | Installed | No AVD is currently configured |
| Standalone Gradle | Not installed | The project will use the Gradle Wrapper |
| Git | Installed | Version `2.56.1.windows.1`; global identity is configured |
| GitHub CLI | Installed | Version `2.104.0`; saved authentication for `yasser-dev-code` is invalid (HTTP 401) |

Android platform 37 is required by the selected current Compose release. Its installation is pending; the project enables AGP SDK auto-download as a fallback because the new Android CLI bootstrap stalled.

## Technical decisions

- Native Kotlin application using Jetpack Compose and Material 3.
- Gradle Kotlin DSL with a checked-in Gradle Wrapper; dependency versions will be pinned to mutually compatible stable releases verified against official documentation.
- MVVM with clean separation between UI, domain, and local data layers.
- Room for structured health records and content indexes; DataStore for user preferences.
- Coroutines and Flow for asynchronous/reactive state.
- Navigation Compose for app navigation and WorkManager/Android scheduling APIs for local reminders.
- Arabic is the application-controlled default language; Arabic and Moroccan Darija use RTL, while French uses LTR. Language switching must not require a process restart.
- Runtime behavior is offline-first and must not request the Android internet permission. Medical reference URLs may only open in an external browser following an explicit user action.
- Private health data remains on-device, is excluded from Android cloud backup, is never logged, and requires explicit warnings before local export.
- The medical content will be labeled as educational and not independently clinician-reviewed until a qualified reviewer actually signs it off.
- GPL-3.0-only is the project-code license, with separate commercial licensing information and contributor/relicensing safeguards documented explicitly.
- Build stack pinned after official-source verification on 2026-12-01: Android Gradle Plugin 9.5.0, Gradle 9.6.0, Kotlin/Compose compiler 2.4.21, Compose BOM 2026.11.01, KSP 2.3.14, Navigation 2.10.2, DataStore 1.2.1, Room 2.8.5, and WorkManager 2.12.0.
- `compileSdk`/`targetSdk` are 37 because Compose 1.12+ requires API 37; Android Studio Rabbit 2 supports AGP through 9.5, and AGP 9.5 requires Gradle 9.6.
- AGP 9 built-in Kotlin is used; applying the Compose compiler plugin at 2.4.21 aligns the Kotlin Gradle plugin version without the legacy `kotlin-android` plugin.
- Health measurement values are normalized for storage. Blood glucose is stored as mg/dL and converted for display using glucose's molar factor (18.0182 mg/dL per mmol/L); conversions must remain covered by unit tests.
- Emergency actions open the system dialer through `ACTION_DIAL`; the app does not request direct-call permission.

## Test and verification results

### Completed

- Folder inspection: passed; target exists and was empty.
- Android Studio/JDK inspection: passed.
- SDK/build-tools/ADB inspection: passed.
- Connected-device check: passed; zero devices found.
- AVD discovery: passed; zero AVDs found.
- GitHub authentication check: failed with HTTP 401 (expected blocker recorded below).
- Static JSON parsing for the medical inventory: passed.
- Static XML parsing for Android resources/manifest: passed.
- Git whitespace/conflict-marker check (`git diff --check`): passed before implementation checkpoint.

### Not yet run

- Gradle sync and dependency resolution (Gradle 9.6 distribution is currently downloading from the official service with published SHA-256 verification enabled).
- Android lint.
- Unit tests.
- Instrumentation and Compose UI tests.
- Debug/release builds.
- APK installation, launch, and airplane-mode verification.
- Accessibility, performance, and low-memory validation.
- Dependency/license/security audits.

No unexecuted test is considered passing.

## Current errors and blockers

1. **GitHub authentication:** `gh auth status` reports an invalid token for `yasser-dev-code` (HTTP 401). Local development and commits can continue. Re-authentication will be requested only when remote repository work is ready.
2. **No emulator device:** no Android Virtual Device exists and no physical device is connected. Project creation, unit tests, lint, and builds can continue; instrumentation, screenshots, installation, launch, and airplane-mode tests require creating an AVD or attaching a device.
3. **Release signing credentials:** no release keystore/password has been provided. Do not create or commit signing secrets without a secure user-approved flow. This blocks only the final signed release.
4. **Independent medical review:** content may be researched and source-verified, but it must not be described as clinically reviewed until a qualified healthcare professional completes that review.
5. **Build bootstrap in progress:** the verified Gradle 9.6 distribution download is slow. No Gradle task has completed yet; source presence must not be treated as a successful build.
6. **Android 37 platform pending:** only platform 36.1 is currently installed. The Android CLI bootstrap stalled while downloading its own replacement binary; AGP automatic SDK download is enabled for the first build attempt.

## Remaining tasks and priorities

### P0 — safety, build foundation, and core offline app

- [x] Verify stable compatible Android Gradle Plugin, Kotlin, Compose BOM, Room, Navigation, DataStore, and WorkManager versions from official sources.
- [x] Initialize Git on branch `main` and make the baseline checkpoint commit.
- [ ] Create the Gradle/Android project and confirm a minimal debug build. (Source created; build not yet verified.)
- [x] Implement the initial design system, app shell, navigation, localization framework, Arabic default, RTL/LTR switching, theme modes, and font scaling.
- [x] Implement onboarding and the medical disclaimer in Arabic, natural Moroccan Darija, and French.
- [ ] Design Room entities/DAOs and DataStore preferences with migrations and backup exclusions.
- [ ] Add privacy controls and full local-data deletion.
- [x] Establish medical-source methodology, content inventory, review statuses, and per-claim references before broad content authoring.
- [x] Implement the first emergency guidance screen after verifying Morocco-specific numbers through authoritative sources. (Independent clinical/translation review and user-configured contacts remain.)

### P1 — core health records and reminders

- [ ] Blood glucose journal, validated unit conversions, charts, edit/delete, targets, and CSV export. (Add/history/delete/unit conversion implemented; edit, charts, targets, export, and UI/device tests remain.)
- [ ] Gout flare/uric-acid journal, history, calendar, charts, and export.
- [ ] Medication, appointment, and laboratory reminders with local notifications and history.
- [ ] Water intake tracker with user-defined goals and cautions.
- [ ] Customizable daily health checklist with non-judgmental progress/history.

### P1 — educational content and discovery

- [ ] Diabetes encyclopedia with article-level citations and review status.
- [ ] Gout encyclopedia with article-level citations and review status.
- [ ] Combined diabetes/gout guidance with kidney-health qualifications.
- [ ] Moroccan food encyclopedia (target at least 120 evidence-supported entries; omit or mark claims that cannot be verified).
- [ ] Moroccan meal ideas, healthier recipes, sample seven-day plan, shopping guidance, and Ramadan precautions.
- [ ] Global trilingual offline search with Arabic normalization, favorites, filters, alphabetical browsing, and recent items.

### P2 — quality, documentation, and delivery

- [ ] Automated test suite for domain logic, storage, search, localization, reminders, journals, exports, deletion, UI/navigation, and offline constraints.
- [ ] Translation completeness and RTL/LTR validation.
- [ ] Medical-reference integrity, missing-citation, and duplicate-content validation.
- [ ] Accessibility and low-end performance checks.
- [ ] Create/configure a low-memory API-compatible AVD and run instrumentation tests.
- [ ] Capture at least 20 real application screenshots in `docs/screenshots/` using fictional data.
- [ ] Complete README files (English/French/Arabic), privacy, security, medical-source, contribution, change log, licensing, and third-party notices.
- [ ] Add a secret-free GitHub Actions build/test workflow.
- [ ] Audit dependency licenses for GPL and potential proprietary-distribution concerns.
- [ ] Re-authenticate GitHub CLI, create or safely connect the public repository, push `main`, add description/topics, and verify CI.
- [ ] Create release signing material through a secure user-approved process, build/sign/verify the release APK, install and test it in airplane mode, and export it to `C:\Users\yasse\Desktop\Sehti-v1.0.0.apk`.
- [ ] Generate SHA-256, tag `v1.0.0`, and publish source release notes that disclose the medical review status.

## Exact next steps

1. Finish the official Gradle 9.6.0 download, verify it against SHA-256 `bbaeb2fef8710818cf0e261201dab964c572f92b942812df0c3620d62a529a01`, and generate the checked-in wrapper.
2. Run `gradlew help`; fix build-script/plugin errors before attempting application tasks.
3. Run unit tests, Android lint, and `assembleDebug`. Allow AGP to install platform 37 if needed, then record exact task results and errors here.
4. Fix all reproducible foundation errors, verify the manifest contains no internet permission, and inspect the debug APK manifest.
5. Create a compatible low-memory AVD after the Android CLI/bootstrap issue is resolved; install and launch the debug APK.
6. Complete the glucose vertical slice with edit, privacy-warning CSV export, optional clinician-defined target ranges, daily/weekly/monthly charts, Room DAO tests, and Compose UI tests.

## Session continuation procedure

At the beginning of every new session:

1. Read this entire file.
2. Run `git status --short --branch` and `git log -5 --oneline --decorate` in the project folder.
3. Inspect the latest test results and blockers above; do not repeat completed work unless verification is needed after a relevant change.
4. Continue from **Exact next steps** in order, adjusting only when new evidence requires it.
5. After every major milestone, update all relevant sections of this file and make a meaningful local commit.

Before ending a session:

1. Record completed work, remaining priorities, decisions, commands/tests and their real results, current blockers, and exact next actions.
2. Ensure no credentials, keystores, private health data, device identifiers, or generated exports are staged.
3. Commit the checkpoint locally and record the commit hash or commit subject here.

## Milestone log

| Date | Milestone | Commit | Result |
| --- | --- | --- | --- |
| 2026-12-01 | Environment audit and progress tracking initialized | `8cdf47a` | Completed |
| 2026-12-01 | Offline app foundation, source registry, emergency screen, and glucose journal source | `4d17769` | Implemented; Gradle build pending |
