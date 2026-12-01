# Sehti – صحتي Development Progress

This file is the authoritative handoff record for continuing Sehti development in a new Codex session. Read it before making changes. Update it after every major milestone and before ending a session, then commit the update locally.

## Current snapshot

- **Last updated:** 2026-12-01 (Africa/Casablanca)
- **Project path:** `C:\Users\yasse\Desktop\Sehti`
- **Current phase:** Phase 0 — environment and repository initialization
- **Overall status:** In progress
- **Application version target:** 1.0.0 (`versionCode` 1)
- **Application ID:** `com.yasserdev.sehti`
- **Minimum Android version:** Android 8.0 / API 26
- **Primary device target:** Samsung Galaxy A03s (SM-A037F/DS)
- **Latest local commit:** To be recorded after the first checkpoint commit

## Completed features and tasks

### Milestone 0 — initial audit (2026-12-01)

- Read the complete product brief and converted it into a phased delivery backlog below.
- Confirmed that the requested project folder exists and was empty at the start.
- Inspected the local Android development environment.
- Created the initial `.gitignore`, including rules for signing keys, local properties, APKs, generated outputs, private exports, and local health data.
- Created this persistent progress and recovery record.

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

## Test and verification results

### Completed

- Folder inspection: passed; target exists and was empty.
- Android Studio/JDK inspection: passed.
- SDK/build-tools/ADB inspection: passed.
- Connected-device check: passed; zero devices found.
- AVD discovery: passed; zero AVDs found.
- GitHub authentication check: failed with HTTP 401 (expected blocker recorded below).

### Not yet run

- Gradle sync and dependency resolution.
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

## Remaining tasks and priorities

### P0 — safety, build foundation, and core offline app

- [ ] Verify stable compatible Android Gradle Plugin, Kotlin, Compose BOM, Room, Navigation, DataStore, and WorkManager versions from official sources.
- [ ] Initialize Git on branch `main` and make the baseline checkpoint commit.
- [ ] Create the Gradle/Android project and confirm a minimal debug build.
- [ ] Implement the design system, app shell, navigation, localization framework, Arabic default, RTL/LTR switching, theme modes, and font scaling.
- [ ] Implement onboarding and the medical disclaimer in Arabic, natural Moroccan Darija, and French.
- [ ] Design Room entities/DAOs and DataStore preferences with migrations and backup exclusions.
- [ ] Add privacy controls and full local-data deletion.
- [ ] Establish medical-source methodology, content inventory, review statuses, and per-claim references before broad content authoring.
- [ ] Implement emergency guidance conservatively after verifying Morocco-specific numbers through authoritative sources.

### P1 — core health records and reminders

- [ ] Blood glucose journal, validated unit conversions, charts, edit/delete, targets, and CSV export.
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

1. Initialize the repository on `main`, commit `.gitignore` and `PROGRESS.md`, then record the resulting commit hash here.
2. Verify current stable Android build/dependency versions using official sources and document the compatibility decision.
3. Generate the Gradle Kotlin DSL project skeleton with the app module, wrapper, API 26 minimum, application ID, version 1.0.0, and no internet permission.
4. Run Gradle help/sync, unit tests, lint, and a debug APK build; record exact command results and errors.
5. Implement the first vertical slice: trilingual onboarding/disclaimer, locale switching, theme switching, app shell/navigation, and dashboard.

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
| 2026-12-01 | Environment audit and progress tracking initialized | Pending | In progress |
