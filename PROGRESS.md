# Sehti – صحتي Development Progress

This file is the authoritative handoff record for continuing Sehti development in a new Codex session. Read it before making changes. Update it after every major milestone and before ending a session, then commit the update locally.

## Current snapshot

- **Last updated:** 2026-12-01 (Africa/Casablanca)
- **Project path:** `C:\Users\yasse\Desktop\Sehti`
- **Current phase:** Phase 2 — verified core foundation and journal expansion
- **Overall status:** In progress
- **Application version target:** 1.0.0 (`versionCode` 1)
- **Application ID:** `com.yasserdev.sehti`
- **Minimum Android version:** Android 8.0 / API 26
- **Primary device target:** Samsung Galaxy A03s (SM-A037F/DS)
- **Latest implementation commit:** `1ca7052` — `feat: add glucose targets and offline trend charts`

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

### Milestone 2 — reproducible build and completed glucose edit/export path (2026-12-01)

- Downloaded Gradle 9.6.0 from the official distribution service and verified SHA-256 `bbaeb2fef8710818cf0e261201dab964c572f92b942812df0c3620d62a529a01` before use.
- Generated and checked in the Gradle Wrapper. The wrapper JAR SHA-256 is `497c8c2a7e5031f6aa847f88104aa80a93532ec32ee17bdb8d1d2f67a194a9c7`, and the wrapper properties pin the official distribution checksum.
- Installed Android SDK Platform 37.1 from Google's repository after verifying its declared size (67,500,655 bytes), SHA-1 `62aeba1ec09c2b1fdf888e79549daf678fa0d75f`, and ZIP structure.
- Updated the project to AGP's official minor API syntax for `compileSdk` 37.1 while retaining `targetSdk` 37.
- Fixed current Compose API/import compatibility for layout direction, row weights, and `TextUnit` scaling.
- Added blood-glucose entry editing with original timestamp preservation.
- Added a Storage Access Framework CSV export with an explicit privacy warning, UTF-8 BOM, stable normalized columns, CSV escaping, and spreadsheet-formula injection mitigation.
- Added unit tests for normalized CSV values, UTC timestamps, escaping, and formula mitigation.
- Completed the first verified end-to-end Gradle gate: unit tests, Android lint, and debug APK assembly all pass.
- Created implementation checkpoint commit `fd6f2c5`.

### Milestone 3 — privacy deletion and Room schema baseline (2026-12-01)

- Added a trilingual privacy-and-data section to Settings.
- Added an irreversible confirmation dialog that deletes every current health record from Room while preserving language, theme, font size, and disclaimer preferences.
- Added explicit copy explaining that previously exported CSV files are outside the app and cannot be deleted by this operation.
- Added completion feedback after the database deletion finishes.
- Added a repository deletion unit test using an in-memory fake DAO; the test verifies that all current glucose records disappear and the DAO wipe runs exactly once.
- Exported and committed Room schema version 1 for future migration testing.
- Added Android instrumentation tests for real Room insert/update/order/delete-all behavior and for creating/querying the exported version-1 schema.
- Added stable AndroidX Test 1.7.0 and Room testing 2.8.5 dependencies, and packaged the schema as Android-test assets with the current AGP 9 DSL.
- Verified JVM tests, lint, application compilation, Room/KSP generation, and the Android instrumentation-test APK in a 74-task gate.
- Created implementation checkpoint commit `6b1386e`.

### Milestone 4 — clinician-defined targets and offline glucose trends (2026-12-01)

- Added an opt-in glucose target range with no medical default. The UI explicitly tells the user to enter only the range supplied by their clinician or care team.
- Normalized target bounds to mg/dL in DataStore and converted them for display/input in mg/dL, g/L, or mmol/L.
- Added validation requiring finite positive bounds with the upper bound greater than the lower bound.
- Included the target range in the delete-all-health-data operation while continuing to preserve language, theme, and font-size preferences.
- Added last-24-hours, last-7-days, and last-30-days trend periods with tested chronological filtering and min/average/max calculations.
- Added a dependency-free Compose Canvas trend chart, optional user-defined target band, period filters, localized empty state, and localized summary metrics.
- Added JVM tests for timeframe filtering, ordering, statistics, empty states, inclusive target bounds, and invalid target rejection.
- Added Compose instrumentation tests proving the target starts unset, the clinician-defined warning is shown, and health-data deletion requires irreversible confirmation.
- Migrated Compose tests to the current `junit4.v2` rule API so no deprecated test rule is committed.
- Created implementation checkpoint commit `1ca7052`.

## Environment audit

| Component | Observed state | Notes |
| --- | --- | --- |
| Android Studio | Installed | Build `AI-262.10968.63.2622.17032966` |
| Bundled JDK | Installed | JetBrains Runtime / OpenJDK `25.0.4.1`; shell PATH is not configured, so builds must set `JAVA_HOME` explicitly or use Android Studio |
| Android SDK | Installed | `C:\Users\yasse\AppData\Local\Android\Sdk` |
| Android platform | Installed | `android-36.1`, `android-37.0`, and `android-37.1`; the project compiles against 37.1 |
| Android build tools | Installed | `36.0.0` and `37.0.0` |
| ADB | Installed | Version `37.0.3-16887417`; no connected devices |
| Emulator | Installed | No AVD is currently configured |
| Standalone Gradle | Not installed | Checked-in Gradle 9.6.0 Wrapper is the supported entry point |
| Git | Installed | Version `2.56.1.windows.1`; global identity is configured |
| GitHub CLI | Installed | Version `2.104.0`; saved authentication for `yasser-dev-code` is invalid (HTTP 401) |

The current Compose 1.13 artifacts require compile SDK 37.1 or newer. Platform 37.1 is now installed and checksum-verified. In the Codex sandbox, Gradle verification must use a disposable mirror under `%TEMP%` because Java child processes cannot write to otherwise authorized persistent paths; this does not affect normal Android Studio or local wrapper usage.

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
- `compileSdk` is Android 37.1 because the pinned Compose 1.13 artifacts require it. `targetSdk` remains 37 because compile API access and runtime-behavior opt-in are separate decisions. Android Studio Rabbit 2 supports AGP through 9.5, and AGP 9.5 requires Gradle 9.6.
- AGP 9 built-in Kotlin is used; applying the Compose compiler plugin at 2.4.21 aligns the Kotlin Gradle plugin version without the legacy `kotlin-android` plugin.
- Health measurement values are normalized for storage. Blood glucose is stored as mg/dL and converted for display using glucose's molar factor (18.0182 mg/dL per mmol/L); conversions must remain covered by unit tests.
- Emergency actions open the system dialer through `ACTION_DIAL`; the app does not request direct-call permission.
- Health-data CSV exports use the system document picker instead of broad storage permission, show a privacy warning before export, and neutralize spreadsheet-formula prefixes in user-entered notes.
- The delete-all operation is scoped to private health records and deliberately preserves accessibility/language preferences. Every future health-record DAO must be added to this centralized repository operation before its feature is considered complete.
- Glucose target ranges are optional, have no application-supplied default, and are stored in normalized mg/dL. They are user-entered records of clinician-defined goals, not app recommendations.
- Trend charts use only local journal data, fixed retrospective windows (24 hours, 7 days, and 30 days), and a Compose Canvas implementation with no third-party chart dependency.
- The packaged APK may retain WorkManager's local scheduling permissions (`WAKE_LOCK`, `ACCESS_NETWORK_STATE`, `RECEIVE_BOOT_COMPLETED`, and `FOREGROUND_SERVICE`). `ACCESS_NETWORK_STATE` only observes connectivity; the APK deliberately omits `INTERNET`, so it cannot open network sockets through normal Android APIs.
- Codex build verification uses a fresh `%TEMP%` project mirror, a persistent read-mostly dependency cache, `--no-build-cache`, and a mirror-local `ANDROID_USER_HOME`. The authoritative source remains `C:\Users\yasse\Desktop\Sehti`.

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
- Gradle configuration check (`gradle help` with Gradle 9.6.0): passed in 9m 21s on the first cold-cache run.
- Gradle Wrapper generation and wrapper checksum verification: passed.
- Android SDK Platform 37.0 official archive SHA-1 verification: passed (`ed8ebf7f8822a4de5686d427f237d2fa30ff7410`).
- Android SDK Platform 37.1 official archive SHA-1 verification: passed (`62aeba1ec09c2b1fdf888e79549daf678fa0d75f`).
- Kotlin/Room/KSP compilation: passed.
- Unit tests (`testDebugUnitTest`): passed, including glucose conversion, trilingual safety-copy, and CSV export tests.
- Android lint (`lintDebug`): passed; HTML and SARIF reports were generated in the disposable build mirror.
- Debug APK build (`assembleDebug`): passed.
- Combined verified gate: `testDebugUnitTest lintDebug assembleDebug` completed successfully in 2m 19s with 58 actionable tasks executed.
- Debug APK from the verified gate: 15,020,379 bytes; SHA-256 `22183131a56a360380d10792a1b870ef45c052dff95e13524cd6f5974e92383a`.
- Git staged whitespace/conflict-marker check before commit `fd6f2c5`: passed.
- Packaged-permission audit (`aapt2 dump permissions` on a fresh debug APK): passed. `INTERNET`, `CALL_PHONE`, `READ_EXTERNAL_STORAGE`, `WRITE_EXTERNAL_STORAGE`, and `MANAGE_EXTERNAL_STORAGE` are absent. WorkManager contributes `WAKE_LOCK`, `ACCESS_NETWORK_STATE`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, and an app-scoped non-exported dynamic-receiver permission.
- Permission-audit rebuild (`assembleDebug`): passed in 59s with 37 actionable tasks executed; APK size remained 15,020,379 bytes. Its debug-signature-dependent SHA-256 was `6bb32c29c47d54e582a5ebc291a6be657e7a029a739c0e242a6aad29ea5eb026`.
- Privacy/data JVM gate: passed. `HealthRepositoryTest` verifies the centralized delete-all path clears every current health record; localization tests verify the destructive-flow copy exists in all three languages.
- Room schema export: passed. `app/schemas/com.yasserdev.sehti.data.local.SehtiDatabase/1.json` parses as format 1, database version 1, one `blood_glucose_entries` entity, identity hash `caf79ddc55e8c7c5f0250283dee199a5`.
- Android instrumentation source compilation and APK assembly: passed. `BloodGlucoseDaoTest` and `SehtiDatabaseSchemaTest` compile and package successfully.
- Post-cleanup combined gate: `testDebugUnitTest lintDebug assembleDebugAndroidTest` passed in 2m 8s with 74 actionable tasks executed and no AGP schema-DSL warning.
- Glucose target/trend unit tests: passed. Coverage includes period filtering, future/expired entry exclusion, ordering, min/average/max values, empty statistics, target validation, and inclusive bounds.
- Target/deletion Compose tests: compile and package in the instrumentation APK using the current `junit4.v2` test rule; device execution remains pending.
- Glucose target/trend combined gate: `testDebugUnitTest lintDebug assembleDebugAndroidTest` passed in 2m 10s with 74 actionable tasks executed and no deprecated Compose-test warning.

### Not yet run

- Instrumentation and Compose UI test execution. Room DAO/schema tests are authored and compiled but cannot execute without a device.
- Release build/signing verification.
- APK installation, launch, and airplane-mode verification.
- Accessibility, performance, and low-memory validation.
- Dependency/license/security audits.

No unexecuted test is considered passing.

## Current errors and blockers

1. **GitHub authentication:** `gh auth status` reports an invalid token for `yasser-dev-code` (HTTP 401). Local development and commits can continue. Re-authentication will be requested only when remote repository work is ready.
2. **No emulator device:** no Android Virtual Device exists and no physical device is connected. Project creation, unit tests, lint, and builds can continue; instrumentation, screenshots, installation, launch, and airplane-mode tests require creating an AVD or attaching a device.
3. **Release signing credentials:** no release keystore/password has been provided. Do not create or commit signing secrets without a secure user-approved flow. This blocks only the final signed release.
4. **Independent medical review:** content may be researched and source-verified, but it must not be described as clinically reviewed until a qualified healthcare professional completes that review.

There are currently no known source-compilation, unit-test, lint, or debug-assembly blockers.

## Remaining tasks and priorities

### P0 — safety, build foundation, and core offline app

- [x] Verify stable compatible Android Gradle Plugin, Kotlin, Compose BOM, Room, Navigation, DataStore, and WorkManager versions from official sources.
- [x] Initialize Git on branch `main` and make the baseline checkpoint commit.
- [x] Create the Gradle/Android project and confirm a debug build with unit tests and lint.
- [x] Implement the initial design system, app shell, navigation, localization framework, Arabic default, RTL/LTR switching, theme modes, and font scaling.
- [x] Implement onboarding and the medical disclaimer in Arabic, natural Moroccan Darija, and French.
- [ ] Design Room entities/DAOs and DataStore preferences with migrations and backup exclusions. (Version-1 schema export and baseline schema test are complete; no real migration exists until the schema advances to version 2.)
- [x] Add privacy controls and confirmed deletion for every current health-record table; preserve non-health accessibility/language preferences.
- [x] Establish medical-source methodology, content inventory, review statuses, and per-claim references before broad content authoring.
- [x] Implement the first emergency guidance screen after verifying Morocco-specific numbers through authoritative sources. (Independent clinical/translation review and user-configured contacts remain.)

### P1 — core health records and reminders

- [ ] Blood glucose journal, validated unit conversions, charts, edit/delete, targets, and CSV export. (All requested source features are implemented; unit/lint/build gates pass; real Room and Compose tests are authored/compiled, but device execution and visual/accessibility validation remain.)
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

1. Create a compatible low-memory AVD; execute the compiled Room DAO/schema and Compose tests, then install the debug APK and test onboarding, Arabic/Darija/French switching, RTL/LTR, add/edit/delete/export/delete-all, target entry/removal, trend periods, emergency dialer intents, process restart persistence, and airplane-mode behavior.
2. Perform visual and accessibility validation of the trend chart and target dialog at small/normal/large font scales and in RTL/LTR layouts.
3. Begin the gout flare/uric-acid journal using the verified Room/MVVM pattern and add its DAO to the centralized delete-all operation.
4. Add the first real Room migration only when the schema advances to version 2, then test data preservation from version 1.
5. Continue source-verified diabetes/gout/nutrition content authoring only with per-claim citations and explicit review status.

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
| 2026-12-01 | Glucose editing/export, Gradle Wrapper, Android 37.1, and verified test/lint/debug build | `fd6f2c5` | Completed; 58-task gate passed |
| 2026-12-01 | Confirmed local health-data deletion, exported Room schema, and DAO/schema test packaging | `6b1386e` | Completed; 74-task gate passed |
| 2026-12-01 | Optional clinician-defined glucose targets, offline trend charts, and Compose test coverage | `1ca7052` | Completed; 74-task gate passed |
