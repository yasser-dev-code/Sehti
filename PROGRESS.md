# Sehti – صحتي Development Progress

This file is the authoritative handoff record for continuing Sehti development in a new Codex session. Read it before making changes. Update it after every major milestone and before ending a session, then commit the update locally.

## Current snapshot

- **Last updated:** 2026-12-10 (Africa/Casablanca)
- **Project path:** `C:\Users\yasse\Desktop\Sehti`
- **Current phase:** v1.0.0 delivered; future maintenance and explicitly external physical/human/professional review remain
- **Overall status:** Released; the complete offline/trilingual product scope, testing, documentation, public GitHub source, live CI, permanent production signing, final security/license/permission audits, signed APK verification, offline installation, Desktop export, immutable `v1.0.0` tag, and public GitHub release are complete. Physical Galaxy A03s/human accessibility acceptance and independent medical/translation/legal review remain explicitly unclaimed external work, not unfinished implementation.
- **Application version target:** 1.0.0 (`versionCode` 1)
- **Application ID:** `com.yasserdev.sehti`
- **Minimum Android version:** Android 8.0 / API 26
- **Primary device target:** Samsung Galaxy A03s (SM-A037F/DS)
- **Latest committed checkpoint before this update:** `c922838` — `release: prepare Sehti v1.0.0` (tagged `v1.0.0`)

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

### Milestone 5 — API 37.1 device execution and instrumentation stabilization (2026-12-01)

- Created the `Sehti_API_37_1_LowMem` AVD using the installed Android 37.1 Google Play x86_64 16 KB-page image and a compact 720 × 1280 small-phone profile.
- Confirmed that the Codex shell cannot expose Windows Hypervisor Platform to a directly launched emulator, while the same AVD starts successfully through the installed Android Studio Device Manager.
- Completed first boot, verified ADB state `device` and `sys.boot_completed=1`, and installed both the application and instrumentation APKs.
- Executed all four Android tests on the API 37.1 emulator. The first run correctly exposed two failures: Room's schema helper resolved an incompatible serialization runtime, and the French privacy test did not scroll its destructive action into the compact viewport.
- Aligned debug/AndroidTest `kotlinx.serialization` to 1.8.1, matching Room 2.8.5's migration helper, and made the compact-screen privacy test scroll to and verify the delete button before clicking it.
- Rebuilt, reinstalled, and reran the complete suite. All four tests passed: real Room CRUD/order/delete-all, exported version-1 schema creation/query, unset clinician-defined target guidance, and irreversible deletion confirmation.
- Reran the complete non-device regression gate after the fixes: JVM tests, lint, and instrumentation-APK assembly all passed.
- Created implementation checkpoint commit `3ce5ec3`.

### Milestone 6 — compact-device manual smoke validation (2026-12-01)

- Cold-launched the installed debug APK on `Sehti_API_37_1_LowMem`; `MainActivity` started successfully and Arabic was the first-run default.
- Verified the onboarding content is scrollable on the compact viewport, French switches to LTR without a process restart, and accepting the disclaimer reaches the dashboard.
- Force-stopped and cold-restarted the application; the accepted disclaimer and selected French language persisted. Switched back to Arabic in Settings and verified the screen and dashboard changed to RTL in place.
- Added a fictional 110 mg/dL fasting glucose record. The journal enabled export, rendered the data point, and displayed minimum/average/maximum values of 110 mg/dL.
- Opened the saved record's edit form and verified the original value was prefilled, then cancelled without changing it. Deleted the fictional record and verified the empty-history/trend state returned.
- Opened the target-range dialog and verified it starts empty and visibly warns the user to enter only a clinician/care-team range.
- Verified the emergency screen renders the four configured Morocco numbers (15, 141, 19, and 177) with contextual labels. Tapping 141 opened the system dialer with `141` prefilled and did not place a call.
- Enabled emulator airplane mode, confirmed `airplane_mode_on=1`, cold-launched Sehti successfully with persisted Arabic state, then restored airplane mode and confirmed `airplane_mode_on=0`.

### Milestone 7 — extended fictional-data workflow and deletion preservation (2026-12-02)

- Resumed the persisted API 37.1 emulator state without repeating completed onboarding or instrumentation work.
- Verified the Moroccan Darija UI and dashboard render RTL with distinct Darija copy.
- Created two fictional fasting readings (100 and 140 mg/dL), edited 140 to 150 mg/dL, and verified the chart recalculated minimum/average/maximum to 100/125/150 mg/dL.
- Saved a fictional clinician-defined target of 80–180 mg/dL, verified it rendered in the journal/chart, removed it successfully, and then restaged the same range for the delete-all test.
- Verified the Darija CSV privacy warning, used the Android Storage Access Framework to save an export, and inspected the 156-byte file in Android Downloads. The UTF-8 BOM/header and two normalized rows were correct: 100.0 and 150.0 mg/dL, `FASTING`, UTC timestamps, and empty quoted notes. The emulator-derived filename is `sehti-glucose-2026-12-03.csv` because the emulator timezone had crossed midnight.
- Set Darija, dark theme, and large text, then opened the irreversible delete-all confirmation. After receiving explicit action-time user confirmation, pressed the final delete action and observed the localized success message.
- Verified the journal returned to its empty state, CSV export became disabled, and the 80–180 mg/dL target became unset.
- Force-stopped and cold-launched Sehti after deletion. The accepted disclaimer, Darija language, dark theme, and large text persisted; the app returned directly to the Darija RTL dashboard instead of onboarding.
- Verified the external 156-byte CSV remained in Android Downloads after app-data deletion with SHA-256 `47649d9c03acd47b088fbb952e61c86c89f17565ec99c3dcfb02150a0055a745`.

### Milestone 8 — compact responsive layout matrix (2026-12-02)

- Checked three representative localization/accessibility combinations on the 720 × 1280 API 37.1 AVD: French LTR/light/small, Arabic RTL/light/normal, and Darija RTL/dark/large.
- Verified Settings and dashboard layout direction, typography, chips, cards, and scroll behavior in each combination.
- Verified the empty glucose journal, disabled export state, period controls, unset-target card, and target safety dialog remain readable and reachable at French/small and Darija/large extremes.
- Found no blocking clipping or unreachable actions in this compact-device matrix. Full TalkBack/semantics review and physical Galaxy A03s performance testing remain separate P2 work.

### Milestone 9 — offline gout and uric-acid journal plus Room v2 migration (2026-12-02)

- Added separate normalized Room tables for gout flares and uric-acid readings, with reactive histories and full add/edit/delete DAO, repository, ViewModel, and Compose paths.
- Made the gout dashboard card open a dedicated trilingual journal. The screen records affected joint, 0–10 pain severity, swelling, notes, and uric-acid laboratory results, and presents an explicit no-diagnosis/no-result-interpretation safety boundary.
- Added mg/dL and µmol/L input/display for uric acid while storing one normalized mg/dL value. The conversion is derived from NIST's 168.1103 g/mol molecular weight, is unit-tested, and supplies no application-defined normal range or treatment target.
- Advanced Room from schema version 1 to 2, exported schema 2 (`64ede546c6c1e02264bb43bb90c6a458`), and registered an explicit `MIGRATION_1_2` that creates both new tables without changing the glucose table.
- Extended the centralized delete-all-health-data operation to erase both gout tables as well as glucose while preserving language, theme, font size, and disclaimer preferences.
- Added JVM validation/conversion tests, repository deletion coverage for every current table, real-Room gout CRUD/order/delete-all coverage, v1→v2 migration validation with retained glucose data, trilingual string checks, and a compact Compose journal test.
- Preserved and restored the emulator's existing private app data while replacing an incompatible temporary debug signature. A stable local-only debug key now lives outside the repository under the Codex workspace so future device APKs can update in place; no release signing material was created or committed.
- Created implementation checkpoint commit `e173b97`.

### Milestone 10 — gout analytics, rolling calendar, and combined CSV export (2026-12-02)

- Added threshold-free 24-hour, 7-day, and 30-day gout analytics: flare count, average recorded pain, and uric-acid minimum/average/maximum. No normal range, diagnosis, or treatment target is inferred.
- Added an offline uric-acid line chart that follows the selected mg/dL or µmol/L display unit and shows an explicit empty state when the selected period has no laboratory readings.
- Added a rolling 28-day local-date calendar with separate localized flare and uric-acid markers, counts for multiple same-day records, and semantic descriptions for assistive technology.
- Added a combined gout CSV export through Android's Storage Access Framework. The export has an explicit trilingual sensitive-data warning, UTF-8 BOM, stable record types, UTC timestamps, normalized mg/dL values, CSV escaping, and spreadsheet-formula injection mitigation for joints and notes.
- Added domain tests for timeframe/future/expired filtering, flare and laboratory statistics, empty states, timezone-aware calendar grouping, CSV ordering/shape, normalized values, escaping, and formula mitigation.
- Expanded the gout Compose test to cover trend/calendar reachability on the compact lazy list, disabled export with no data, and the mandatory export warning when records exist.
- Created implementation checkpoint commit `f6f4e79`.

### Milestone 11 — manual gout workflow, real SAF export, and delete-all validation (2026-12-03)

- Cold-launched the compact API 37.1 emulator into the persisted Arabic app state in 3.165 seconds without repeating onboarding.
- Created a fictional swollen big-toe flare at pain 8/10, edited it to 6/10, and created a fictional uric-acid result of 357 µmol/L. Verified history, the one-flare/6-average summaries, chart/calendar markers, and the equivalent rounded 6 mg/dL display after unit switching.
- Checked the populated workflow in Arabic RTL, natural Moroccan Darija RTL, and French LTR. Safety copy remained localized and the fictional records persisted across language changes.
- Completed the real Android Storage Access Framework export to Android Downloads as `sehti-gout-2026-12-03.csv`. The file is 211 bytes, starts with a UTF-8 BOM, contains the expected combined header plus one `GOUT_FLARE` and one `URIC_ACID` row, stores UTC timestamps, and normalizes the laboratory result to `6.00153771` mg/dL. SHA-256: `FD2195087D130E285E052B721B0CB59F403C8E8779085A4EEECBE609AC2B453A`.
- Switched to French, dark theme, and large text before deletion, opened the centralized irreversible dialog, obtained explicit action-time user confirmation, and executed delete-all.
- Verified the gout export became disabled, summaries reset to zero/empty, the 28-day calendar had no markers, and both flare and uric-acid histories were empty. The earlier glucose milestone already verified glucose-row and clinician-target removal through the same centralized path; automated repository/device coverage verifies every current Room table.
- Force-stopped and cold-restarted Sehti after deletion in 4.255 seconds. Disclaimer acceptance plus French/dark/large preferences persisted and onboarding did not reappear.
- Verified both external exports remained outside app deletion: the earlier 156-byte glucose CSV and the 211-byte gout CSV. The gout CSV remained byte-for-byte identical at the recorded SHA-256.
- No application source changed during this milestone.

### Milestone 12 — offline medication and care-event reminders (2026-12-03)

- Added trilingual medication reminders with user-entered medication name, prescribed dose, reminder time, daily or selected-weekday recurrence, enable/disable, edit/delete, and an on-device intake history. Sehti does not infer, recommend, modify, substitute, or stop any dose.
- Added trilingual one-time appointment and laboratory reminders with user-entered title, date/time, notes, edit, and deletion.
- Added Android 13+ runtime notification permission handling, a private lock-screen notification surface with generic localized public text, and a localized medication action that records the dose as taken without opening the app.
- Implemented local-only scheduling through uniquely named one-time WorkManager jobs. Medication workers calculate and enqueue the next occurrence only after delivery; appointment/laboratory workers remain one-time. The UI explicitly warns that Android/Samsung battery optimization or Doze can delay delivery and that Sehti must not be the sole reminder for critical care.
- Advanced Room from schema 2 to 3 with explicit `MIGRATION_2_3`, exported schema 3, medication reminder/intake tables, and a care-event table. The migration is device-tested and preserves all existing glucose/gout data.
- Extended centralized delete-all to erase medication reminders, intake history, appointments, and laboratory reminders and to cancel every tagged Sehti reminder job while preserving disclaimer acceptance, language, theme, and font size.
- Added schedule-calculation, repository, localization, DAO, migration, and compact Compose tests. The complete JVM/lint/debug/debug-AndroidTest gate passed, and the API 37.1 device suite passed all 12 tests.
- Manually created fictional appointment, laboratory, and medication reminders on the 720 × 1280 low-memory AVD; edited the medication, rebooted before delivery, and verified WorkManager restored the jobs and delivered the edited French notification at 10:38.
- Exercised the notification's `Marquer comme pris` action and verified a 10:39 intake-history record, then individually deleted the laboratory event. Central delete-all removed the remaining medication, appointment, and intake history; all Sehti WorkManager jobs and fictional notifications disappeared, while French/dark/large preferences remained.
- Created implementation checkpoint commit `f1193b0`.

### Milestone 13 — offline water tracking, custom glasses, and optional reminders (2026-12-03)

- Added a trilingual offline water tracker with manual timestamped entries, edit/delete, local-date grouping, daily totals, and a lightweight progress indicator.
- Added reusable user-defined glass names/sizes with add/edit/delete and one-tap intake recording. No default glass or intake quantity is presented as medical advice.
- Added an optional user-entered daily goal in DataStore. The app has no universal hydration goal and explicitly says the value must come from the user's clinician/care team; deleting health data removes the goal while preserving language/theme/font preferences.
- Added multiple optional daily water reminder times with enable/disable, edit/delete, localized notifications, reboot-persistent WorkManager scheduling, and the same inexact-delivery/battery behavior as the reminder infrastructure.
- Added source-verified kidney/heart safety wording: NIDDK supports individualized fluid limits for some people with chronic kidney disease, while NICE advises against routine universal restriction in heart failure and identifies clinician-directed exceptions. The app therefore neither prescribes an intake target nor a restriction.
- Advanced Room from schema 3 to 4 with water-intake, glass-preset, and water-reminder tables plus explicit `MIGRATION_3_4` and exported schema 4. The on-device migration test preserves an existing medication reminder.
- Extended centralized delete-all to erase all water entries, glass presets, reminders, and the optional goal and to cancel scheduled water jobs.
- Added water analytics, repository/scheduler, localization, DAO, migration, and compact Compose tests. The complete 89-task JVM/lint/debug/debug-AndroidTest gate passed, and the API 37.1 suite passed all 16 tests.
- Manually entered a fictional clinician-supplied 1,600 ml goal, created a 220 ml fictional glass, recorded 220 ml plus a manual 180 ml entry, and verified the 400/1,600 ml progress and timestamped daily history on the 720 × 1280 low-memory AVD.
- Added a fictional 10:00 water reminder and verified the pending `WaterReminderWorker` job. After a 1.745-second cold launch, goal, glass, history, and reminder remained available.
- Central delete-all removed the goal, both entries, custom glass, and water reminder; the WorkManager job disappeared and every water section returned to its empty state while French/dark/large preferences remained.
- Created implementation checkpoint commit `d55d6c1`.

### Milestone 14 — customizable daily health checklist (2026-12-03)

- Added a trilingual, offline daily checklist with user-created task add/edit/delete, per-local-day completion state, neutral progress, and local completion history.
- Added eight explicitly opt-in examples in Arabic, natural Moroccan Darija, and French. Medication, glucose, hydration, activity, and foot-care wording tells the user to follow only their prescribed or care-team-advised plan; Sehti supplies no medical frequency or treatment plan.
- Kept the experience non-judgmental: there are no default tasks, penalties, streaks, lost-streak language, automatic notifications, or failure colors. The UI explicitly says an incomplete task carries no reproach.
- Advanced Room from schema 4 to 5 with `checklist_tasks` and date-unique `checklist_completions`, explicit `MIGRATION_4_5`, exported schema 5, and on-device proof that existing water data survives.
- Extended centralized delete-all to erase checklist tasks and completion history while preserving disclaimer acceptance, language, theme, and font size. Deleting one task also deletes its own history.
- Added checklist analytics, repository, localization, DAO, migration, centralized-deletion, and compact Compose tests. The complete 89-task JVM/lint/debug/debug-AndroidTest gate passed, and the API 37.1 device suite passed all 20 tests.
- Manually created `Tache fictive du matin`, opted into `Boire selon mes consignes médicales`, verified `0 / 2`, completed the fictional task, verified `1 / 2`, and edited its current title to `Tache fictive du soir` without losing its checked state. History correctly retained the title as it was when completion was recorded.
- Force-stopped and cold-launched the app; both tasks, the edited title, the completion, and `1 / 2` progress persisted offline. Centralized delete-all then removed both tasks and the completion history, restored the checklist empty states, and preserved French/dark/large preferences.
- Created implementation checkpoint commit `b7e2c30`.

### Milestone 15 — source-verified offline health library and trilingual search (2026-12-03)

- Added a fully local educational-content model with stable article/source IDs, topic classification, Arabic/Darija/French translations, structured sections, keywords, per-article citations, verification dates, and explicit source/review status.
- Shipped six readable source-verified articles covering diabetes overview, hypoglycemia, diabetes foot care, gout overview, gout flare/red flags, and combined diabetes/gout/kidney/hydration safety. The packaged registry resolves seven official WHO, NIDDK, NICE, NHS, and ACR sources without needing a network connection.
- Every article is labeled as general education rather than diagnosis or prescription. Source verification is shown separately from the truthful `not yet independently clinically reviewed` boundary; medication, target, kidney, and fluid advice remains individualized to the user's clinician/care team.
- Added an offline library and article reader with topic filters, alphabetical browsing, favorite-only filtering, recent items, saved-article dashboard access, offline source metadata, and optional explicit external-browser links. The manifest still omits `INTERNET`.
- Added global search over titles, summaries, keywords, and section content in all three translations. Matching is cross-language and folds Arabic diacritics/tatweel/alef/hamza/ta-marbuta variants plus French accents; selected-language matches rank first.
- Persisted favorite and recently viewed article IDs in DataStore. They survive force-stop/cold restart and the health-record delete-all operation because they are content preferences rather than private medical measurements.
- Updated the medical inventory and source registry on 2026-12-03; all 10 planned inventory entries now have source-verified status, while only the six implemented articles are presented as readable content and all translations remain review-pending.
- Added catalog-integrity, normalization/ranking, localization, library UI, article-source, recent-item, and favorite-filter tests. The complete JVM/lint/debug/debug-AndroidTest gate passed, and the expanded API 37.1 device suite passed all 22 tests.
- Manually verified the French/dark/large UI offline with airplane mode recorded as on and Wi-Fi disabled: search found and opened `Hypoglycémie`, the complete safety copy and offline NIDDK citation rendered, and the optional external-source control remained explicit. After favoriting, force-stop, and cold restart, both `Consultés récemment` and `Retirer des favoris` proved recent/favorite persistence. Connectivity was restored afterward.
- Created implementation checkpoint commit `4ce6023`.

### Milestone 16 — second encyclopedia batch and executable medical-content integrity (2026-12-03)

- Added four trilingual, source-verified offline articles: glucose monitoring/HbA1c, hyperglycemia/diabetic ketoacidosis red flags, long-term gout treatment/follow-up, and balanced eating when living with both diabetes and gout.
- Verified and registered current official NIDDK and CDC pages for HbA1c, glucose monitoring, DKA, and healthy living with diabetes; reused the verified NICE gout and NIDDK kidney-fluid sources only within their supported scope.
- Preserved the safety boundary throughout: no default glucose/HbA1c/urate target, no diagnosis, no medicine or dose changes, no U.S. emergency number, no universal food bans, no claim that one gout diet prevents flares, and explicit qualifications for diabetes type, insulin/other medicines, pregnancy, kidneys, heart disease, and prescribed fluid plans.
- Increased the readable library from 6 to 10 articles and its runtime source registry from 7 to 11 exact sources. The structured inventory now has 14 total records: the 10 readable articles plus 4 existing feature/emergency safety records.
- Corrected the first six inventory records so each implemented article lists exactly the citations used by its packaged runtime content instead of additional planned references.
- Expanded the catalog tests into an executable integrity gate covering exact inventory-to-runtime citations, resolvable/no-orphan source IDs, HTTPS and approved authoritative hosts, verification/publication date formats, honest review states, stable/unique IDs, non-placeholder translations, duplicate titles/article bodies, minimum readable content, and the manifest's no-`INTERNET`/no-cleartext constraints.
- The focused 39-task compile/unit gate and full 89-task unit/lint/debug/debug-AndroidTest gate passed. The final API 37.1 suite passed all 22 tests after updating one UI assertion to accept multiple valid source-verified labels when two combined articles are visible.
- Manually verified the new batch with airplane mode on and Wi-Fi off in French/dark/large: accent-insensitive searches found HbA1c, acidocétose, long-term gout treatment, and balanced-eating content. The HbA1c reader displayed both NIDDK and CDC offline citation metadata. Connectivity was restored afterward.
- Created implementation checkpoint commit `22be9b4`.

### Milestone 17 — source-verified Moroccan food guide foundation (2026-12-03)

- Added a dedicated Moroccan-food domain model with stable ID, category, green/orange/red guidance level, reusable medical-guidance profile, honest source/review state, and independent Arabic, Moroccan Darija, and French names, aliases, and descriptions.
- Added the first 24 culturally representative entries: seven-vegetable couscous, harira, zaalouk, taktouka, meat-and-olive tagine, rfissa, Moroccan bread, msemen, bissara, lentils, chickpeas, sardines, chicken, organ meats, eggs, olive oil, amlou, dates, honey, sweet mint tea, sweetened soft drinks, fruit juice, plain yogurt, and unsalted nuts.
- Every food detail includes written diabetes, gout, combined-condition, portion, preparation, and kidney/heart precaution guidance. No exact carbohydrate, purine, calorie, or serving value is invented; recipe and portion variability is explicit.
- Added a trilingual food library/detail flow with local cross-language search, 10 category filters, green/orange/red filters, alphabetical results, favorite-only mode, recent items, saved-food dashboard access, complete offline source metadata, and optional external source links.
- Added a real cross-catalog global search screen that queries all packaged articles and foods locally across all three languages. Food favorites and the 10 most recent food IDs persist in DataStore and are preserved by health-record deletion because they are content preferences, not medical measurements.
- Added and verified six exact food source records: the HCP/FAO Moroccan food table for local food identity, WHO healthy-diet principles, NIDDK diabetes meal-planning and kidney qualifications, and NICE/ACR gout evidence boundaries. All 24 inventory records have exact runtime source-ID sets and `translation_review_pending` status.
- The green/orange/red color is never displayed without its full written explanation. Green means generally easier to incorporate with qualifications, orange calls for portion/preparation attention, and red means limit or use caution only in the stated circumstances; none is a universal allowed/forbidden rule.
- Added catalog/source/inventory/review/numeric-claim tests, cross-language food search/filter/recent tests, complete localization tests, compact food library/detail tests, and cross-catalog search tests.
- The focused food JVM gate passed all 8 new tests, AndroidTest source compiled, and the complete 89-task unit/lint/debug/debug-AndroidTest regression gate passed in 4m 7s. The expanded API 37.1 device suite passed all 25 tests in 48.036 seconds.
- Final stable-key debug APK: 15,643,795 bytes, SHA-256 `78BB8C91AC673736B676B8054E1361E8C993C991E942E248E0300036BBACC485`. AndroidTest APK: 1,228,948 bytes, SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manually validated French/dark/large operation with airplane mode set to on and Wi-Fi disabled: `atay` found sweet mint tea; its red label rendered the non-universal written explanation; the full source-linked detail opened offline; favorite state changed to `Retirer des favoris`; and both `Consultés récemment` and the favorite survived a 1.719-second cold restart. Airplane mode was returned to off and Wi-Fi reconnected with a validated network.
- Created implementation checkpoint commit `537633d`.

### Milestone 18 — second Moroccan food batch (2026-12-03)

- Added 24 more source-verified trilingual entries, bringing the packaged food catalog to 48 unique items: harcha, baghrir, barley bread, cooked rice, cooked pasta, fava beans, loubia, green peas, tomatoes, carrots, leafy greens, oranges, watermelon, fresh figs, apples, plain milk, lben/raïb, fresh jben, beef, lamb, kefta, chebakia, ghreyba, and unsweetened mint tea.
- Kept the batch in its own immutable `MoroccanFoodCatalogBatch2` file while retaining one merged local browse/search surface. Exact runtime and structured-inventory citations, three complete translations, unique IDs/names, qualitative guidance, and review-pending status are enforced across all 48 items.
- Added a distinct unsweetened-drink guidance profile so the app can distinguish tea without added sugar from a sweetened drink without claiming it is universally safe. It still qualifies milk/accompaniments, number of cups, and individualized kidney/heart fluid plans.
- Extended cross-language tests to find new entries through Moroccan/French/Arabic aliases including `خيزو`, `karmous`, and `atay sans sucre`.
- The first focused compile caught and prevented a batch-merge typo that appended food objects to the source-ID list; after correction, the focused tests passed in 1m 43s. The full 89-task unit/lint/debug/debug-AndroidTest gate passed in 4m 41s.
- The stable-key API 37.1 suite again passed all 25 tests in 48.059 seconds. Final debug APK: 15,660,179 bytes, SHA-256 `DECD3145C267BD76951AF24CB4E220ED9A34B4BEAF38EF804B870F0A6E415BBA`. AndroidTest APK: 1,228,948 bytes, SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manually cold-launched in 2.600 seconds with airplane mode on and Wi-Fi disabled. `atay sans sucre` found the new unsweetened tea, whose green label included the full written qualification; its detail rendered the no-added-sugar, counted-cups, preparation, and kidney/heart precautions offline. Airplane mode was returned to off and Wi-Fi reconnected.
- Created implementation checkpoint commit `ef52c42`.

### Milestone 19 — third Moroccan food batch (2026-12-03)

- Added a third immutable 24-entry batch, bringing the catalog to 72 unique source-verified foods. New coverage includes mackerel, anchovies, tuna, shrimp, chicken tagine with preserved lemon, turkey, potatoes, sweet potatoes, pumpkin, cauliflower, cabbage, zucchini, green beans, onions, bananas, grapes, pears, peaches, pomegranate, melon, dried figs, unsweetened coffee, tanjia marrakchia, and pastilla.
- Added a specific starchy-side guidance profile for potatoes and sweet potatoes so the app identifies their carbohydrate role, counts them with other starches, and favors boiling/baking with measured oil and salt over frying without inventing a numeric serving.
- Extended cross-language search checks for `batata hlouwa`, `القمرون`, and `rommane`, plus the existing inventory/source/translation/unique-name/review/numeric-claim contract across all 72 items.
- The focused catalog/search gate passed in 1m 44s with 32 tasks. The full 89-task unit/lint/debug/debug-AndroidTest gate passed in 4m 43s, and the stable-key API 37.1 suite passed all 25 tests in 49.921 seconds.
- Final debug APK: 15,660,179 bytes, SHA-256 `EAE36A1C0F73D27DDD362EFC56423692979C2BA14776836FBA389E4B5060077C`. AndroidTest APK: 1,228,948 bytes, SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manually cold-launched in 2.365 seconds with airplane mode on and Wi-Fi disabled. Search `batata hlouwa` found `Patates douces`; its qualified orange explanation, carbohydrate context, defined-portion wording, non-frying preparation, and kidney/heart precautions rendered offline. Airplane mode was returned to off and Wi-Fi reconnected.
- Created implementation checkpoint commit `91fcf92`.

### Milestone 20 — fourth Moroccan food batch (2026-12-03)

- Added a fourth immutable 24-entry batch, bringing the packaged catalog to 96 unique source-verified foods. New coverage includes barley dchicha soup, semolina hssoua, plain oat porridge, whole-wheat bread, split peas, almonds, walnuts, peanuts, sesame seeds, olives, preserved lemon, cucumbers, lettuce, beetroot, turnips, artichokes, okra, khlii, maakouda, briouat, sfenj, seffa medfouna, mechoui, and fish tagine.
- Added a dedicated salty-condiment guidance profile for olives and preserved lemon. The trilingual copy recommends small quantities, counting salt across the whole dish, draining or rinsing when appropriate, and following individualized kidney/heart guidance without inventing a universal serving or sodium limit.
- Extended the exact inventory/source, unique ID/name, translation-completeness, unsupported-number, review-status, and cross-language search contract across all 96 entries. New searches cover Moroccan/French/Arabic aliases including `zenjlane`, `hamd mssayer`, and `gnaouia`.
- A focused test exposed a real ranking defect: Arabic exact-name search for `أملو` could rank almonds first because their description mentioned amlou. Search ranking now gives deterministic priority to exact selected-language names and aliases, then exact cross-language matches, prefixes, substrings, and finally all-token descriptive matches. The corrected focused gate passed in 1m 42s with 32 tasks.
- The full `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` regression gate passed in 4m 17s with 89 tasks. The stable-key API 37.1 suite passed all 25 tests in 49.955 seconds.
- Final debug APK: 15,676,563 bytes, SHA-256 `B76788BF0A30BC6BF94339436682F6F25D4D6CBAC47C7517EE3DD8CBC1CF1CFA`. AndroidTest APK: 1,228,948 bytes, SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manually enabled airplane mode and disabled Wi-Fi, then cold-launched Sehti in 2.357 seconds. Search `hamd mssayer` found `Citron confit`; its qualified orange explanation, small-quantity wording, whole-dish salt accounting, drain/rinse suggestion, and kidney/heart precautions rendered offline. Airplane mode was returned to off and Wi-Fi reconnected to the validated emulator network.
- Created implementation checkpoint commit `9cc8d40`.

### Milestone 21 — completed 120-entry Moroccan food guide (2026-12-03)

- Added the fifth immutable 24-entry batch and reached the requested 120 unique source-verified foods and dishes. New coverage includes barley couscous, corn bread, vermicelli, couscous tfaya, zammita/sellou, lamb-prune tagine, kefta-egg tagine, mrouzia, fried white fish, stuffed sardines, merguez, avocado, strawberries, clementines, dried prunes, raisins, dried apricots, pistachios, sunflower seeds, food-grade argan oil, smen, table sugar, jam, and Moroccan carrot salad.
- Reopened the official HCP/FAO Moroccan Food Composition Table overview. It states that the national reference documents commonly consumed Moroccan foods and dishes and explicitly lists couscous tfaya and zammita among its examples. The app deliberately omits the source's numeric composition values and retains only qualitative, non-prescriptive guidance linked to HCP/FAO, WHO, NIDDK, NICE, and ACR sources.
- Expanded the executable contract to exactly 120 inventory-linked foods with 120 unique IDs, unique localized names, complete Arabic/Darija/French identity, non-empty aliases, all guidance fields, approved HTTPS source hosts, source-verified/review-pending status, and no invented numeric nutrition or serving claims. Added cross-language searches for `tfaya`, `sellou`, and `zbib`.
- Focused `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 52s with 39 tasks. Two earlier launch attempts did not execute source tests: the first omitted the established external Gradle home and the second placed the mirror where the sandboxed Java child could not see it. The verified pass used the documented disposable `%TEMP%` mirror, external Gradle cache, AAPT override, and stable debug key.
- The clean full `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` gate passed in 4m 41s with all 89 tasks executed. The stable-key API 37.1 suite passed all 25 tests in 49.606 seconds.
- Final debug APK: 15,676,563 bytes, SHA-256 `55EFA45F405C5EA518CF515B289CE90BFC8C2186C94152700F134A384DD0B37B`. AndroidTest APK: 1,228,948 bytes, SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manually set airplane mode on, disabled Wi-Fi, and cold-launched the retained French/dark/large app state in 2.467 seconds. Sehti visibly reported `Hors ligne`; search `tfaya` rendered the new `Couscous tfaya` result, its orange written qualification, composite-dish and portion context, and packaged source metadata. The Windows emulator input bridge did not forward typed text, so only text entry used the emulator's Android input channel; the rendered workflow was visually inspected. Airplane mode was restored to off and Wi-Fi reconnected to `AndroidWifi` with a usable connection.
- Created implementation checkpoint commit `d040361`.

### Milestone 22 — third source-verified health-encyclopedia batch (2026-12-03)

- Added six trilingual, source-verified offline articles: diabetes eye/kidney/heart follow-up; diabetes medicines and sick-day planning; gout diagnosis and urate-result boundaries; gout kidney stones, joint protection, and misconceptions; safe activity with diabetes and gout; and medicine safety when the conditions coexist.
- Registered six newly verified official NIDDK/NIAMS sources for diabetic eye, kidney, and cardiovascular disease, diabetes medicines, gout diagnosis/treatment, and kidney stones. The content reuses earlier NIDDK, CDC, NICE, and ACR sources only within their documented scope.
- Preserved the medical boundary throughout: Sehti supplies no diagnosis, universal screening schedule, glucose/HbA1c/urate target, medicine/dose choice, missed-dose or sick-day adjustment, universal exercise prescription, or kidney/heart-unsafe fluid advice. Sudden vision/heart/stroke, infected-joint, kidney-stone, DKA, and severe medicine-reaction red flags direct the user to urgent professional care without substituting for an emergency plan.
- Increased the readable library from 10 to 16 articles and the runtime registry from 11 to 17 exact sources. The structured medical inventory now contains 20 records with 20 unique IDs: 16 readable articles plus the 4 existing emergency/self-management feature records. All three translations remain `translation_review_pending` and every article retains the visible independent-review boundary.
- Corrected cross-language article ranking after the expanded catalog exposed an ambiguity: a broad exact keyword in a related article could outrank the dedicated article whose title matched in another language. Deterministic title exact/prefix/substring matches across all translations now outrank supporting keywords, while selected-language titles still win equivalent title matches.
- The corrected focused `testDebugUnitTest compileDebugAndroidTestKotlin` gate passed in 1m 43s with 39 tasks. The clean full `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` gate passed in 4m 44s with all 89 tasks executed. The stable-key API 37.1 suite passed all 25 tests in 50.343 seconds.
- Final debug APK: 15,692,947 bytes, SHA-256 `F7413E855FD754F1D2EE2127FB2D0D14FE37833DAC9F340ECFEC84D52F1E4D59`. AndroidTest APK: 1,228,948 bytes, SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manually set airplane mode on, disabled Wi-Fi, and cold-launched the retained French/dark/large state. Sehti visibly reported `Hors ligne`; accent-folded search `activite` found `Activité sûre avec diabète et goutte`; the complete packaged guidance, honest review boundary, source title/publisher, publication date, verification date, and optional external-source notice were reachable offline. Airplane mode was restored to off and Wi-Fi reconnected to usable `AndroidWifi`.
- Created implementation checkpoint commit `bbcc2e8`.

### Milestone 23 — completed core encyclopedia coverage and Ramadan safety (2026-12-03)

- Added six trilingual, source-verified offline articles covering daily diabetes care/sleep/stress; gout purines/weight/prevention; combined meal planning; protein/dairy/kidney choices; healthy-weight versus extreme-diet boundaries; and Ramadan fasting with diabetes and gout.
- Opened and checked the current official IDF diabetes-and-fasting page and the IDF/DAR patient guide itself. Added two exact IDF source records and broadened the existing NIDDK chronic-kidney-disease source title/scope to cover its verified protein, potassium, phosphorus, sodium, liquid, nutrition, and dialysis qualifications without duplicating the same source page under a second ID.
- Completed the core topic coverage requested for the diabetes, gout, and combined-condition encyclopedias while preserving strict boundaries: no diagnosis, risk score, medicine or dose change, universal diet, fasting recommendation, stop-fast number, fluid target, renal nutrient target, or claim that diet cures either condition. Pregnancy, insulin/other medicines, prior hypoglycemia/DKA, acute illness, kidney/heart disease, dialysis, and clinical nutrition remain individualized.
- Increased the library from 16 to 22 readable articles and the runtime registry from 17 to 19 exact sources. The structured medical inventory now contains 26 records with 26 unique IDs: 22 readable articles plus the 4 existing emergency/self-management feature records. All translations remain `translation_review_pending`, and the independent clinical-review boundary stays visible.
- Focused `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 41s with all 39 tasks. The clean full `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` gate passed in 4m 03s with all 89 tasks. The stable-key API 37.1 suite passed all 25 tests in 49.799 seconds.
- Final debug APK: 15,709,331 bytes, SHA-256 `99CF524C23FADAEA71B45789797B5323292FFA12AE4545F007C2C51E509A6604`. AndroidTest APK: 1,228,948 bytes, SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manually enabled airplane mode, disabled Wi-Fi, and cold-launched the retained French/dark/large state. Sehti displayed `Hors ligne`; local `ramadan` search opened `Jeûne du Ramadan avec diabète et goutte`; the pre-Ramadan assessment, no-self-adjustment rule, stop-fast safety wording, renal/cardiac fluid boundary, review label, and packaged IDF/IDF-DAR source metadata rendered offline. Airplane mode was restored to off and Wi-Fi reconnected to usable `AndroidWifi`.
- Created implementation checkpoint commit `0ded9ea`.

### Milestone 24 — offline Moroccan meal planning (2026-12-10)

- Added eight trilingual, source-verified, culturally familiar meal modules: two breakfasts, two lunches, two dinners, and two optional snacks. Five are explicitly marked as affordable/flexible choices. Every module links directly to existing offline food records and the combined-condition meal-planning article.
- Added a clearly non-prescriptive seven-day rotation, four lighter Moroccan recipe adaptations (harira, couscous/tfaya, tajine, and mint tea), four shopping/budget principles, seasonal substitutions, safe-leftover guidance, and a dedicated Ramadan card that links to the complete fasting-safety article.
- Preserved strict medical boundaries throughout: no calories, carbohydrate grams, protein target, fluid target, purine number, weight-loss target, fasting decision, or medicine adjustment. Diabetes medicines, gout, kidney/heart disease, pregnancy, allergies, and personal care plans are explicit reasons to adapt or avoid an example.
- Added a packaged seven-source registry for meal planning using the existing HCP/FAO Moroccan food table, WHO healthy-diet principles, NIDDK diabetes/kidney guidance, NICE gout guidance, and IDF/IDF-DAR fasting guidance. The medical inventory now records every meal idea's exact source, food, article, review, and translation links.
- Added home-dashboard/navigation integration, meal-moment filters, affordable labels, related-food deep links, complete source metadata, offline/review-status notices, and compact large-text scrolling behavior without adding persistence, network access, or private user data.
- Added JVM integrity tests for all eight ideas, three complete translations, balanced meal moments, qualitative/no-invented-number wording, exact food/article/source resolution, seven valid sample days, approved source hosts, and exact medical-inventory parity. Added trilingual localization checks and two Compose device tests for safety, food deep-linking, weekly-plan, Ramadan, and source reachability.
- Focused `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 45s with all 39 tasks. The full `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` gate passed in 4m 05s with all 89 tasks executed.
- The first device run exposed only two ambiguous/off-screen selectors in the new tests; anchoring scroll actions to `MEAL_PLANNING_LIST_TEST_TAG` fixed the tests without changing app behavior. Rebuilt `assembleDebugAndroidTest` passed all 52 tasks, and the final API 37.1 suite reported `OK (27 tests)` in 63.331 seconds.
- Final debug APK: 15,758,483 bytes, SHA-256 `CB90CBA737F3AB1093B6F3B009B0AF3B525888BE25FD8BED66D5F1B2FA9E76DD`. AndroidTest APK: 1,232,776 bytes, SHA-256 `76EFFB71B0D8CF1C72B6A81FEE2283B2C6E0E1D3C77A5E09C8F8AA211C83A1B5`.
- Manual airplane-mode walkthrough passed in retained French/dark/large state with Wi-Fi disabled. Sehti showed `Hors ligne`; the dashboard opened the new section; the educational/non-prescriptive and independent-review boundaries were readable; the first meal exposed its diabetes/kidney qualification and related food list; its button opened the packaged `Pain d’orge` detail offline; the seven-day rotation rendered through Sunday; and the packaged IDF/IDF-DAR source titles, publishers, and verification dates remained reachable offline. The emulator later stopped during the multi-day session interruption; no device process is assumed to remain running.
- Created implementation checkpoint commit `283e2ad`.

### Milestone 25 — first accessibility semantics hardening (2026-12-10; device validation pending)

- Audited every custom `Canvas`, raw `Modifier.clickable`, explicit semantics block, and current Compose instrumentation test instead of assuming Material defaults covered custom surfaces.
- Confirmed the gout trend chart and rolling calendar already expose spoken descriptions. Found and fixed two concrete gaps: the glucose trend chart had no accessibility description, and custom dashboard/article/food result cards exposed click actions without an explicit button role.
- Added a localized glucose-chart description containing the chart title plus the displayed minimum, average, maximum, value, and unit. The visible metric formatter and spoken formatter share one implementation so they cannot silently diverge.
- Added explicit `Role.Button` semantics to dashboard navigation cards and tappable education, food, and global-search result cards without merging nested favorite controls or changing tap behavior.
- Added Compose coverage proving a dashboard card exposes both a button role and click action and that a populated glucose chart exposes its localized title and value summary to accessibility services. These raise the expected API 37.1 suite from 27 to 29 tests once device execution is available.
- Focused `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 28s with all 39 tasks. Full `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 3m 47s with all 89 tasks executed.
- Debug APK: 15,758,483 bytes, SHA-256 `0C663F9844727BFD8703B799185D2962F57E0C886DFD220F21E662FBFE07A953`. AndroidTest APK: 1,239,008 bytes, SHA-256 `E3AC2931A44A84732076330BB6D3F576CE4102E4E0AAF8E806BC44D70CFE819F`.
- Android Studio Device Manager started the configured API 37.1 AVD and visibly showed it running, but this resumed Codex sandbox could neither attach to Studio's host-side ADB daemon on port 5037 nor reach the emulator through a separate port-5038 daemon. Therefore the 29-test device suite and real TalkBack traversal are explicitly pending; they are not counted as passed.
- Created implementation checkpoint commit `669daed`.

### Milestone 26 — dependency, license, privacy, and security foundation (2026-12-10)

- Resolved the exact Gradle graphs in a disposable `%TEMP%` mirror. The release runtime contains 142 Maven coordinates; instrumentation runtime contains 118; unit-test runtime contains 151.
- Queried those exact package/version pairs through the official OSV batch API on 2026-12-10. All three point-in-time queries returned zero known vulnerability records. This result is explicitly documented as a dated audit, not a guarantee, and must be repeated before release.
- Reviewed representative cached Maven POM license metadata across every shipped dependency family and verified Guava's minimal `listenablefuture` artifact against its upstream license. All shipped runtime families are Apache-2.0. JUnit's EPL-1.0 and Hamcrest's BSD-3-Clause components are test-only and are absent from the release runtime graph.
- Added the complete, unmodified official GPLv3 text as `LICENSE`; an exact normalized comparison against `https://www.gnu.org/licenses/gpl-3.0.txt` passed. Added `THIRD_PARTY_NOTICES.md` plus full Apache-2.0, EPL-1.0/JUnit, Hamcrest BSD, and MIT license texts.
- Added `PRIVACY.md`, `SECURITY.md`, `COMMERCIAL-LICENSE.md`, `CONTRIBUTING.md`, and `CHANGELOG.md`. They distinguish app-owned code, third-party software, medical facts/sources, external contributions, and trademark/assets; state that GPL permits commercial use; preserve the future proprietary-license path without claiming that a GPL contribution automatically transfers relicensing rights; and require professional legal review for proprietary distribution.
- Added a deterministic `prepareLegalAssets` build task. Every APK now embeds the GPL, third-party inventory, and third-party license copies under `assets/legal/` without weakening the existing META-INF conflict exclusions.
- Full `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` gate passed in 3m 38s with all 90 tasks executed. A separate artifact inspection build passed 70 tasks in 2m.
- Inspected the resulting APK: its embedded `LICENSE` and `THIRD_PARTY_NOTICES.md` bytes exactly match the repository files. The packaged permission audit still omits `INTERNET` and broad-storage permissions; present permissions are notification, wake/reboot/foreground scheduling, connectivity-state observation, and the app-scoped non-exported receiver permission.
- Debug APK: 15,786,185 bytes, SHA-256 `AC97ED0FDD2D63E4F87FD054BB9D8269CE0F21C2E9FEE948CAA5B85EBFAA2E12`. AndroidTest APK: 1,239,008 bytes, SHA-256 `E3AC2931A44A84732076330BB6D3F576CE4102E4E0AAF8E806BC44D70CFE819F`. Inspection copies are local-only under `work/sehti-m26-legal/`.
- Created implementation checkpoint commit `7f32990`.

### Milestone 27 — trilingual project documentation and secret-free CI (2026-12-10)

- Added professional English, French, and Arabic README files with the Sehti identity, features, offline boundary, supported languages/directions, architecture, exact build/test commands, privacy/security limits, medical-source and independent-review status, contribution rules, and GPL/commercial licensing explanation.
- Added a GitHub-renderable SVG branding mark derived exactly from the existing Android vector paths and colors rather than introducing an unrelated logo asset.
- Added an honest screenshot section in all three READMEs. It states that real fictional-data screenshots are pending and does not substitute mockups, private information, or unperformed evidence.
- Added `.github/workflows/android.yml` for pushes to `main`, pull requests, and manual dispatch. The job grants only `contents: read`, disables persisted checkout credentials, has concurrency cancellation and a 35-minute timeout, installs JDK 17 plus Android platform 37.1, uses Gradle caching, and runs `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` without secrets or release-signing material.
- Pinned every workflow action to a full immutable commit SHA, with readable release comments: checkout 7.0.1, setup-java 6.3.0, setup-android 4.0.4, and Gradle setup 6.4.1.
- Verified that Google's current SDK repository contains package `platforms;android-37.1`. Parsed the branding SVG as XML and checked every local README link; all passed.
- Downloaded official `actionlint` 1.7.12 for Windows, verified archive SHA-256 `6E7241B51E6817EA6A047693D8E6FED13B31819C9A0DD6C5A726E1592D22F6E9` against the release checksum file, and linted the workflow with zero findings.
- No application source or dependency changed after milestone 26, so the successful 90-task application gate and inspected APK evidence remain current; no redundant rebuild was claimed for this documentation-only commit. Live GitHub-hosted execution remains pending until the repository is pushed.
- Created implementation checkpoint commit `ea77113`.

### Milestone 28 — complete device suite and emulator TalkBack keyboard smoke (2026-12-10)

- The shell regained access to the already configured `emulator-5554`. Installed the milestone-26 stable-key debug and instrumentation APKs without replacing application data.
- Ran the complete API 37.1 instrumentation suite. `AndroidJUnitRunner` reported `OK (29 tests)` in 73.254 seconds, including the new dashboard role/click semantics test and localized glucose-chart spoken-summary test plus every existing DAO, migration, journal, reminder, tracker, library, search, meal, privacy, and deletion test.
- Enabled the installed real TalkBack 17.0 service temporarily and confirmed it was bound with spoken, haptic, and audible feedback types. This was not a mocked accessibility service.
- Backed up only `files/datastore/sehti_settings.preferences_pb`, removed it temporarily to expose Arabic-default onboarding, and verified keyboard focus reaches Arabic, Darija, French, and the continue action. Restored the exact 437-byte preference file immediately; the retained French dashboard and settings returned, and the temporary backup was removed. Room and WorkManager data were not cleared.
- Used TalkBack keyboard focus and its `Alt+Enter` activation shortcut to enter Settings, the education library, the Moroccan food guide, meal planning, global search, glucose journal, gout/uric-acid journal, medication/appointment reminders, water tracker, daily checklist, and emergency guidance. Each inspected destination exposed localized content and a focused `Retour` control; the emergency focus rectangle was captured as local-only evidence outside Git.
- The accessibility route pass used label-driven focus checks rather than fixed Tab indexes because TalkBack legitimately restores accessibility focus between launches. This avoided counting timing artifacts as failures.
- Restored the pre-test device state: accessibility service list is `null`, `accessibility_enabled` is `0`, temporary notification grants/flags were removed, Sehti is force-stopped, the settings backup is absent, and no test data or screenshot was added to Git.
- This is an emulator TalkBack and hardware-keyboard smoke test, not certification of speech quality or a substitute for a user evaluation. A physical Galaxy A03s-class device, human listening/gesture review, and measured low-end performance remain pending.
- Updated all three README files with the real 29-test/TalkBack status and created documentation checkpoint commit `ba5b4c1`.

### Milestone 29 — compact-AVD release performance and memory-pressure validation (2026-12-10)

- Measured the retained French/dark/large configuration on the 720 × 1280, 320 dpi API 37.1 AVD. The guest reported 4,008,376 kB total RAM, 751,564 kB swap, no `ro.config.low_ram` flag, and the software `emulation` EGL renderer; this is a useful Galaxy A03s-class memory envelope but is not physical-device evidence.
- Five stable-key debug cold starts measured 2,725–2,875 ms (median 2,862 ms). Idle debug memory was 85,498 kB total PSS and 210,416 kB total RSS.
- Built the current minified/resource-shrunk release variant successfully in a disposable `%TEMP%` mirror. The final `assembleRelease` run passed in 2m 41s with 51 tasks (11 executed, 40 up-to-date), including release lint-vital and R8. The one missing release-only Compose compiler artifact was downloaded into the external Gradle cache; no dependency or source file changed.
- Signed only the disposable performance APK with the existing local debug key so it could replace the installed debug package without erasing private state. `apksigner` verified v2/v3 signatures; the 1.9 MB test artifact SHA-256 was `B6BCA1B6F709DC048B3920D75B2BF78365323843E039DF9AD3C21D3375DE1D89`. This is not production signing material and is not a releasable APK.
- Five optimized cold starts measured 1,144–1,541 ms (median 1,280 ms). Idle release memory was 31,046 kB total PSS and 154,560 kB total RSS; after scrolling the long French health library it was 29,532 kB PSS and 151,996 kB RSS with no swap use.
- A `RUNNING_LOW` trim left the app alive and responsive. Android background eviction removed the process; relaunch completed in 759 ms, restored the French health-library route and independent-review status, and did not show onboarding or lose preferences.
- Scripted release scrolling reported 66.04% janky frames on the dashboard and 54.05% on the long health library. The Android Settings control measured 68.15% under the same AVD/software-renderer method, so this setup cannot isolate real device rendering performance. These figures are recorded as an emulator limitation/failure, not concealed or claimed as a Galaxy A03s pass.
- Reinstalled the milestone-26 debug APK, force-stopped Sehti, restored notification permission to ungranted with its original sensitive flags, and confirmed accessibility is disabled with no enabled service. The authoritative worktree remained clean and no generated APK, keystore, export, or device data entered Git.
- No application defect was justified by the renderer-confounded frame data, so no source code changed. Physical sustained-scroll/startup/thermal testing on a Galaxy A03s-class device remains required.

### Milestone 30 — real fictional-data screenshots and compact gout-card correction (2026-12-10)

- Created a temporary instrumentation fixture only in the disposable build mirror. It seeded clearly labeled fictional glucose/gout records, medication and care reminders, water entries/goal, and checklist completions through the real repositories; no fixture source or APK entered Git.
- Captured and visually inspected 27 real application images on the 720 × 1280 API 37.1 AVD, rejected three awkward/intermediate captures, and committed 24 privacy-reviewed PNGs (2,376,626 bytes total) under `docs/screenshots/`.
- The final set covers French LTR/dark, Arabic RTL/light, Moroccan Darija RTL/dark, one large-text view, dashboard/settings, glucose/gout, reminders/care events, hydration, checklist, emergency, education, meal planning, food guidance, and global search. All records are fictional; no patient/account name, phone number, export, device serial, advertising identifier, credential, key, or notification content is shown.
- Visual review exposed a real compact-layout defect: a long French affected-joint label squeezed gout-card edit text into a vertical column. Moved gout and uric-acid edit/delete actions to their own full-width trailing row, preserving complete titles and natural RTL/LTR action order. The replacement compact screenshot passed visual inspection.
- Replaced all three README placeholders with curated six-image galleries and linked a screenshot evidence note that documents fixture/privacy/offline/review boundaries. Updated the changelog accordingly.
- Added `ReleaseDocumentationTest`: requires at least 20 uniquely named 720 × 1280 PNGs with valid PNG signatures, verifies every curated README link exists, and enforces English/French/Arabic independent-medical-review disclosures plus screenshot/changelog boundaries.
- Fresh post-fix full gate passed: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` completed all 90 tasks in 3m 47s. Debug APK: 15,786,185 bytes, SHA-256 `0AB73867C2372E87B7CB3B34E3187D28138952F7E7F40841CA455D4F1C1B2896`; AndroidTest APK: 1,239,008 bytes, SHA-256 `E3AC2931A44A84732076330BB6D3F576CE4102E4E0AAF8E806BC44D70CFE819F`.
- Reinstalled those APKs and reran the complete API 37.1 suite after the source fix: `OK (29 tests)` in 78.334 seconds. A focused release-documentation test plus lint rerun passed in 51 seconds with 42 tasks (7 executed, 35 up-to-date).
- Ran the temporary cleanup fixture successfully, which canceled staged reminders and deleted every fictional Room record plus glucose/water goals. Restored French/dark/large preferences, ungranted notification permission with original flags, disabled accessibility/no service, and force-stopped Sehti.
- Created implementation/documentation commit `9d32f46`.

### Milestone 31 — public GitHub publication and live CI verification (2026-12-10)

- Re-authenticated GitHub CLI as `yasser-dev-code` with `repo` and `workflow` scopes after removing the stale local credential; no token was printed, committed, or added to the project.
- Created the public repository `https://github.com/yasser-dev-code/Sehti`, attached it as `origin`, pushed the complete `main` history, and configured `main` to track `origin/main`.
- Set the public description to “Offline trilingual Android health companion for Morocco — Arabic, Darija, and French” and added the topics `android`, `arabic`, `darija`, `french`, `health`, `jetpack-compose`, `kotlin`, `morocco`, `offline-first`, and `privacy`.
- Verified the pinned, least-privilege `Android CI` workflow live on GitHub. Push run `48620071577` completed successfully in 4m 34s; its `Unit tests, lint, and APK assembly` job passed every step.
- Repository: `https://github.com/yasser-dev-code/Sehti`. Successful run: `https://github.com/yasser-dev-code/Sehti/actions/runs/48620071577`.

### Milestone 32 — permanent production signing and verified v1.0.0 APK (2026-12-10)

- After explicit user authorization, generated the permanent production keystore outside the repository at `C:\Users\yasse\Documents\Codex\Sehti-Release-Signing\sehti-release.jks`. The RSA-4096 certificate is valid through 2054-04-27; certificate SHA-256 is `062CE2CF03011832C08B19B9ED9AEA85F7789C35DB283E2F12402373C78A113A`.
- Generated a 384-bit random signing password without printing it and saved it only in Windows Credential Manager under resource `Sehti.ReleaseSigning`, username `sehti-release`. The keystore directory is ACL-restricted to the current Windows account and SYSTEM; no keystore, password, or signing configuration entered Git.
- Added private backup guidance and a BitLocker-only export helper beside the keystore. The helper refuses unprotected destinations, copies the permanent key and credential directly into the encrypted volume, verifies the keystore hash, and never displays the password.
- Ran the complete release gate in a fresh real `%TEMP%` mirror: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest assembleRelease` passed all 139 tasks in 11m 25s, including lint-vital, R8, resource shrinking, and release assembly.
- Signed the optimized non-debuggable APK with the permanent key. `apksigner` verifies one signer with APK Signature Schemes v2/v3; 16 KiB ZIP alignment passes. Package metadata is `com.yasserdev.sehti`, `versionCode` 1, `versionName` 1.0.0, minimum API 26, target API 37.
- Final APK permission inspection confirms no `INTERNET`, direct-call, or broad-storage permission. All six packaged GPL/third-party notice files match repository bytes exactly.
- Re-resolved the exact 142-coordinate release, 118-coordinate instrumentation, and 151-coordinate unit-test graphs. The final official OSV batch query covered 176 unique Maven coordinates and returned zero vulnerability records on 2026-12-10; release runtime license families match the prior Apache-2.0-compatible review.
- Installed the permanent-key APK on the API 37.1 compact emulator, confirmed non-debuggable package flags, completed cold Arabic first-run launches offline with airplane mode enabled (1.115s and 1.375s observed), and passed a same-key `adb install -r` update test. Airplane mode was restored to disabled and Sehti was force-stopped afterward.
- Exported `C:\Users\yasse\Desktop\Sehti-v1.0.0.apk`: 1,993,453 bytes, SHA-256 `2DD76D311D06970379CF1087828914BD7C94A2813ADD01EC242C2C1D0C7BC42B`.

### Milestone 33 — tagged and published Sehti v1.0.0 (2026-12-10)

- Added dated English/French/Arabic release notes, linked the release from all three READMEs, finalized the changelog, and reran `ReleaseDocumentationTest`; the focused 33-task gate passed in 21 seconds.
- Created release commit `c922838` (`release: prepare Sehti v1.0.0`), pushed it to `main`, and verified live GitHub Actions run `48626751047`; `Unit tests, lint, and APK assembly` passed every step in 38 seconds.
- Created and pushed the annotated immutable tag `v1.0.0` at commit `c9228388e579d6627e4e4335719f7510a3453ee6`.
- Published the non-draft, non-prerelease GitHub release at `https://github.com/yasser-dev-code/Sehti/releases/tag/v1.0.0` and uploaded `Sehti-v1.0.0.apk`.
- Verified GitHub's remote asset metadata: 1,993,453 bytes and digest `sha256:2dd76d311d06970379cf1087828914bd7c94a2813add01ec242c2c1d0c7bc42b`, exactly matching the Desktop and locally verified APK.

## Environment audit

| Component | Observed state | Notes |
| --- | --- | --- |
| Android Studio | Installed | Build `AI-262.10968.63.2622.17032966` |
| Bundled JDK | Installed | JetBrains Runtime / OpenJDK `25.0.4.1`; shell PATH is not configured, so builds must set `JAVA_HOME` explicitly or use Android Studio |
| Android SDK | Installed | `C:\Users\yasse\AppData\Local\Android\Sdk` |
| Android platform | Installed | `android-36.1`, `android-37.0`, and `android-37.1`; the project compiles against 37.1 |
| Android build tools | Installed | `36.0.0` and `37.0.0` |
| ADB | Installed and device-verified | Version `37.0.3-16887417`; `emulator-5554` reached `device` with `sys.boot_completed=1` during validation |
| Emulator | Configured and boot-tested | `Sehti_API_37_1_LowMem`, Android/API 37.1, Google Play x86_64 16 KB-page image, 720 × 1280 compact profile; launch through Android Studio is required in the Codex sandbox |
| Standalone Gradle | Not installed | Checked-in Gradle 9.6.0 Wrapper is the supported entry point |
| Git | Installed | Version `2.56.1.windows.1`; global identity is configured |
| GitHub CLI | Installed and authenticated | Version `2.104.0`; authenticated as `yasser-dev-code` with `repo` and `workflow` scopes; public repository push and live CI verification passed |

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
- Offline educational articles use stable source IDs that resolve through one packaged registry. A source-verified status means the cited official source was checked and bounded the copy; it never implies independent clinical or translation review.
- Search is deliberately local and deterministic: all three translations are indexed at runtime, Arabic orthographic variants and diacritics plus French accents are normalized, exact/prefix/substring title matches outrank broader supporting keywords or body mentions across languages, selected-language titles win equivalent title matches, and no query or reading history leaves the device.
- Article favorites and the 10 most recent article IDs are DataStore content preferences. They are not health measurements, so centralized health-data deletion preserves them; the UI never infers a condition from either list.
- External reference URLs are optional user-initiated browser actions. Complete article text and citation metadata remain packaged in the APK, and Sehti continues to omit Android's `INTERNET` permission.
- Every readable article must have an exact inventory record whose source-ID set matches runtime content. The build rejects missing/unresolvable/orphan citations, duplicate IDs/content, incomplete translations, unsupported source hosts, and false clinical-review states.
- Source-verified content is added in reviewable batch files rather than one ever-growing catalog file. `EducationCatalog` merges those immutable batches into the single local search/browse surface without adding runtime I/O.
- Moroccan foods use stable IDs, trilingual identity/aliases, a culturally specific description, category, qualitative guidance level/profile, exact sources, and review status. Shared profiles keep diabetes/gout/kidney wording consistent, while per-food descriptions preserve recipe context; neither layer supplies invented numeric nutrition values.
- Food colors are explanatory navigation aids, not a score or personalized prescription. The UI must render the written meaning beside every color, avoid universal safe/forbidden language, and defer medicine, kidney/heart, fluid, and meal-plan decisions to the user's care team.
- Food favorites and the 10 most recent food IDs are local DataStore content preferences, parallel to article favorites/recent history. They survive health-record deletion and never infer a diagnosis or recommendation.
- Cross-catalog global search remains entirely local and indexes article and food translations together without persisting or transmitting queries. Category/level/favorite filtering remains specific to the food library so global results stay simple on the Galaxy A03s-class compact viewport.
- Meal planning is an immutable offline content catalog rather than a user diet generator or health record. Its modular ideas resolve to existing food/article/source IDs, and its seven-day rotation is explicitly interchangeable and optional. This avoids storing inferred conditions or presenting a universal menu while keeping every claim traceable and every deep link usable without Internet access.
- Custom visual surfaces must expose equivalent non-visual information. Canvas charts provide localized metric summaries, and custom clickable cards declare their control role explicitly; nested actions such as favorite buttons remain separate semantics nodes rather than being merged into the parent card.
- GPL-3.0-only is the project-code license, with separate commercial licensing information and contributor/relicensing safeguards documented explicitly.
- Release builds deterministically package the root GPL license, third-party inventory, and exact third-party license texts under `assets/legal/`; repository documentation alone is not treated as sufficient attribution for an APK recipient.
- The 2026-12-10 license audit found only Apache-2.0 families in the shipped runtime graph. EPL-1.0 JUnit and BSD-licensed Hamcrest are test-only. Apache-2.0 is compatible with GPLv3, but a future proprietary distributor must still preserve every third-party notice and obtain professional legal review.
- Security scans are point-in-time evidence, not proof of absence. The exact resolved release, instrumentation, and unit-test Maven graphs are queried through OSV before release, while manifest/permission inspection independently verifies the offline boundary.
- GitHub Actions use least-privilege read-only permissions and full commit-SHA pins. CI builds debug artifacts only; signing secrets and release publishing are deliberately outside the pull-request build workflow.
- Build stack pinned after official-source verification on 2026-12-01: Android Gradle Plugin 9.5.0, Gradle 9.6.0, Kotlin/Compose compiler 2.4.21, Compose BOM 2026.11.01, KSP 2.3.14, Navigation 2.10.2, DataStore 1.2.1, Room 2.8.5, and WorkManager 2.12.0.
- `compileSdk` is Android 37.1 because the pinned Compose 1.13 artifacts require it. `targetSdk` remains 37 because compile API access and runtime-behavior opt-in are separate decisions. Android Studio Rabbit 2 supports AGP through 9.5, and AGP 9.5 requires Gradle 9.6.
- AGP 9 built-in Kotlin is used; applying the Compose compiler plugin at 2.4.21 aligns the Kotlin Gradle plugin version without the legacy `kotlin-android` plugin.
- Health measurement values are normalized for storage. Blood glucose is stored as mg/dL and converted for display using glucose's molar factor (18.0182 mg/dL per mmol/L); conversions must remain covered by unit tests.
- Gout flares and uric-acid laboratory results use separate Room tables because they have different fields, validation, timelines, and future analytics/export needs. A flare records joint, 0–10 pain severity, swelling, notes, and start time; a uric-acid row records normalized value, notes, and measurement time.
- Uric acid is stored as mg/dL and may be entered or displayed as mg/dL or µmol/L. The conversion is derived from NIST's molecular weight of 168.1103 g/mol (`1 mg/dL = 10,000 / 168.1103 µmol/L`). This is a unit conversion only; the app does not define a normal range, interpret a result, or recommend a treatment target.
- Room schema version 2 is the first real migration. `MIGRATION_1_2` only creates the two gout-related tables and is covered by an on-device test that validates the exported schema and proves an existing glucose row survives unchanged. Destructive fallback migrations remain prohibited for private health data.
- Room schema version 3 adds medication reminders, medication intake history, and appointment/laboratory reminders. `MIGRATION_2_3` creates only these tables and indexes, is validated against exported schema 3 on-device, and preserves existing data. Destructive fallback migrations remain prohibited.
- Room schema version 4 adds separate tables for water intake, reusable glass presets, and optional reminder times. `MIGRATION_3_4` creates only those tables/indexes and is validated on-device against exported schema 4 while preserving existing reminder data.
- Room schema version 5 adds user-created checklist tasks and per-day completion rows with a unique task/date index. `MIGRATION_4_5` creates only those tables/indexes, is validated on-device against exported schema 5, and preserves existing water data.
- Gout analytics use only locally recorded data and the same fixed retrospective periods as glucose (24 hours, 7 days, and 30 days). They report descriptive counts/averages/extrema only; no application threshold, normal range, diagnostic color, or treatment advice is applied.
- The gout calendar is a rolling 28-day local-date view rather than a diagnostic heat map. It distinguishes flare and laboratory events with localized markers/counts and exposes full per-day counts through semantics.
- Gout export uses one combined CSV with an explicit `record_type` column so chronology is preserved across flares and laboratory results. Uric acid exports in normalized mg/dL, while user-entered text receives the same formula-injection mitigation as glucose export.
- Emergency actions open the system dialer through `ACTION_DIAL`; the app does not request direct-call permission.
- Health-data CSV exports use the system document picker instead of broad storage permission, show a privacy warning before export, and neutralize spreadsheet-formula prefixes in user-entered notes.
- The delete-all operation is scoped to private health records and deliberately preserves accessibility/language preferences. Every future health-record DAO must be added to this centralized repository operation before its feature is considered complete.
- Glucose target ranges are optional, have no application-supplied default, and are stored in normalized mg/dL. They are user-entered records of clinician-defined goals, not app recommendations.
- Trend charts use only local journal data, fixed retrospective windows (24 hours, 7 days, and 30 days), and a Compose Canvas implementation with no third-party chart dependency.
- The packaged APK may retain WorkManager's local scheduling permissions (`WAKE_LOCK`, `ACCESS_NETWORK_STATE`, `RECEIVE_BOOT_COMPLETED`, and `FOREGROUND_SERVICE`). `ACCESS_NETWORK_STATE` only observes connectivity; the APK deliberately omits `INTERNET`, so it cannot open network sockets through normal Android APIs.
- Medication recurrence uses a chain of uniquely named one-time WorkManager requests instead of periodic work or exact alarms. This supports daily/selected-weekday schedules and reboot persistence without requesting exact-alarm privileges; delivery is intentionally documented as inexact because Android/Samsung battery policy may delay background work.
- Reminder notifications use `VISIBILITY_PRIVATE` plus a generic localized public version so medication name/dose are hidden on a privacy-restricted lock screen. Notification data and action history remain local in Room.
- Water goals are optional user data, not application recommendations. They live in DataStore for reactive UI state but are included in centralized health-data deletion; glass sizes and intake/reminder history live in Room. Progress never labels an incomplete day as failure.
- Water reminders are user-selected daily times implemented through the same uniquely named one-time WorkManager chain as medication recurrence. They are optional, use neutral language, and never instruct a user to exceed a clinician-prescribed fluid plan.
- Checklist examples are opt-in templates, never defaults. Completion history stores the task title as it was when checked, so later task-title edits do not rewrite the historical record; deleting a task deliberately removes that task's history. There are no checklist reminders or streak mechanics.
- Codex build verification uses a fresh `%TEMP%` project mirror, a persistent read-mostly dependency cache, `--no-build-cache`, and a mirror-local `ANDROID_USER_HOME`. The authoritative source remains `C:\Users\yasse\Desktop\Sehti`.
- In disposable virtualized build mirrors, AAPT2 must be pointed at the verified cached executable with `-Pandroid.aapt2FromMavenOverride=...\aapt2-9.5.0-16666295-windows\aapt2.exe`; otherwise Windows denies execution from the virtualized transform copy. This is a Codex sandbox workaround, not a project change.
- AndroidTest resolves dependencies consistently with the debug target. The debug and AndroidTest configurations therefore align `kotlinx.serialization` to 1.8.1, the version requested by Room 2.8.5's migration helper, instead of accepting Lifecycle's older 1.7.3 runtime.
- Device APKs built in disposable mirrors must reuse the local-only debug keystore at `C:\Users\yasse\Documents\Codex\2026-12-01\create-and-regularly-update-a-progress\work\sehti-stable-debug\debug.keystore` by copying it into the mirror's `ANDROID_USER_HOME`. This avoids signature churn during emulator updates. The key is not part of the project, is not release material, and must never be committed.
- In the Codex sandbox, Gradle's Java child cannot execute the SDK `adb.exe` even though direct ADB commands are permitted. Device validation therefore builds both APKs with Gradle, then installs them and invokes `AndroidJUnitRunner` directly through ADB. This is an environment workaround, not an application behavior change.

## Test and verification results

### Completed

- Folder inspection: passed; target exists and was empty.
- Android Studio/JDK inspection: passed.
- SDK/build-tools/ADB inspection: passed.
- Connected-device check: passed; zero devices found.
- AVD discovery: passed; zero AVDs found.
- GitHub authentication/publication check: passed; `yasser-dev-code/Sehti` is public, `main` tracks `origin/main`, and live Actions run `48620071577` succeeded.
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
- Target/deletion Compose tests: compile and package with the current `junit4.v2` test rule and pass on the API 37.1 emulator.
- Glucose target/trend combined gate: `testDebugUnitTest lintDebug assembleDebugAndroidTest` passed in 2m 10s with 74 actionable tasks executed and no deprecated Compose-test warning.
- API 37.1 AVD creation and boot: passed. `Sehti_API_37_1_LowMem` booted through Android Studio; ADB reported `emulator-5554 device` and `sys.boot_completed=1`.
- Direct APK installation: passed for both `app-debug.apk` and `app-debug-androidTest.apk`.
- Initial device suite: executed four tests with two passes and two failures. `SehtiDatabaseSchemaTest` failed with `AbstractMethodError` from the resolved serialization 1.7.3/Room 1.8.1 mismatch; `SettingsScreenTest` failed because the compact viewport required scrolling to the delete action. Both causes were fixed rather than suppressing tests.
- Corrected device suite: passed. `AndroidJUnitRunner` reported `OK (4 tests)` in 15.939 seconds on API 37.1.
- Post-device-fix regression gate: `testDebugUnitTest lintDebug assembleDebugAndroidTest` passed in 2m 39s with 74 actionable tasks executed.
- Compact-device cold launch: passed. Initial `MainActivity` launch completed in 2.772s; later persisted-state and airplane-mode cold launches also completed successfully.
- Manual localization/layout smoke test: passed for Arabic RTL and French LTR, including in-process switching, compact onboarding scrolling, disclaimer acceptance, and cold-restart persistence.
- Manual glucose smoke test: passed for fictional-record add, normalized display/chart summary, edit-form prefill/cancel, deletion, empty state, and unset clinician-target safety dialog.
- Manual emergency smoke test: passed. All configured Morocco numbers rendered, and `ACTION_DIAL` opened the system dialer prefilled with 141 without calling.
- Airplane-mode cold launch: passed; the emulator setting was restored to off after the check.
- Darija RTL smoke test: passed for Settings, dashboard, glucose journal, target dialog, and CSV privacy copy.
- Multi-point trend/edit test: passed. Editing 140 to 150 mg/dL updated the record and recalculated 24-hour statistics to minimum 100, average 125, and maximum 150 mg/dL.
- Target save/remove test: passed for a fictional 80–180 mg/dL clinician-defined range; the range was restaged for the pending delete-all verification.
- CSV device export test: passed. Android Downloads contains a 156-byte UTF-8 CSV with the expected header and two normalized fictional rows; no broad storage permission was used.
- User-confirmed delete-all device test: passed. Two fictional Room rows and the fictional target were removed, the localized completion message appeared, and the journal/target/export UI returned to the correct empty state.
- Post-deletion preservation test: passed across a cold 5.084s launch. Darija, dark theme, large text, and disclaimer acceptance persisted; the external CSV remained byte-for-byte unchanged at the recorded SHA-256.
- Compact responsive matrix: passed for French/light/small, Arabic/light/normal, and Darija/dark/large across Settings/dashboard plus representative glucose/target/trend screens.
- Gout/uric-acid regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 2m 57s with 89 actionable tasks executed. This includes joint/pain validation, finite-positive uric-acid validation, NIST-derived mg/dL↔µmol/L round trips, trilingual safety copy, and repository deletion across all three health tables.
- Room schema 2 JSON parse: passed; version 2 contains `blood_glucose_entries`, `gout_flare_entries`, and `uric_acid_entries` with identity hash `64ede546c6c1e02264bb43bb90c6a458`.
- Real app-data migration launch: passed after backing up and restoring the emulator's existing version-1 private data. The updated app cold-launched successfully in 4.051s with the restored preferences/data and without a destructive migration.
- Expanded API 37.1 device suite: passed. `AndroidJUnitRunner` reported `OK (7 tests)` in 22.702 seconds: glucose DAO, gout DAO, version-1 schema, v1→v2 preservation migration, glucose UI, gout UI, and privacy/deletion UI.
- The first gout Compose device run exposed a compact-viewport test assumption: a lazy-list item below the fold was not materialized. The test now scrolls the lazy container to both journal sections; the complete suite passes without weakening visibility assertions.
- Pre-signature-replacement emulator data backup: completed and restored from the local-only artifact `work/sehti-gout-device/pre-gout-app-data.tar`, SHA-256 `53D1180D8B7E710465CECC6C7CFEDFF40D9E3343400941D3A419E90D157AE719`. This artifact is outside Git and contains emulator-only app state.
- Gout analytics/calendar/export gate: `testDebugUnitTest lintDebug assembleDebugAndroidTest` passed in 2m 34s with 74 actionable tasks executed. A final `testDebugUnitTest` rerun after the timezone-default cleanup passed in 1m 22s with 32 tasks.
- Updated debug app and AndroidTest APK build: `assembleDebug assembleDebugAndroidTest` passed in 2m 24s with 69 tasks.
- Expanded API 37.1 device suite after analytics/export: passed. `AndroidJUnitRunner` reported `OK (8 tests)` in 41.456 seconds, including the new recorded-data export-warning test.
- The first expanded compact-screen run correctly found that the older empty-flare assertion no longer scrolled past the new trend/calendar cards. The test now scrolls the lazy container to every asserted section; all eight tests pass.
- Manual fictional gout workflow: passed for flare add/edit, swelling and joint fields, 357 µmol/L laboratory input, 6 mg/dL unit display, descriptive summaries, chart/calendar/history, and Arabic/Darija/French layouts.
- Real gout SAF export: passed. `sehti-gout-2026-12-03.csv` is 211 bytes with UTF-8 BOM, correct combined rows/UTC timestamps/normalized mg/dL value, and SHA-256 `FD2195087D130E285E052B721B0CB59F403C8E8779085A4EEECBE609AC2B453A`.
- User-confirmed centralized delete-all follow-up: passed for the populated gout tables. Empty summaries/calendar/histories and disabled export were verified after a 4.255-second cold restart; French/dark/large/disclaimer preferences and both external CSVs were preserved.
- A fresh 2026-12-03 regression rerun was attempted without source changes. The Codex sandbox made persistent checkout directories read-only to Gradle's Java child; a disposable mirror reached Kotlin compilation and debug signing, then failed because the default `.android` directory was also Java-read-only. A final attempt to redirect `ANDROID_USER_HOME` was stopped after the interactive PowerShell host itself hit a console-buffer access error. This is recorded as an environment-only incomplete rerun, not a passing test and not an application regression; the latest complete automated gates above remain the authoritative results for commit `f6f4e79`.
- Reminder regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 50s with 89 tasks executed. Coverage includes next-occurrence calculations, repository scheduling/cancellation/history, trilingual safety strings, centralized deletion, Room reminder CRUD, schema 2→3 migration, and compact reminder UI reachability.
- Reminder debug APK: 15,299,731 bytes; SHA-256 `5E2416FF73DAFFDE33C6461740BB273FBAE5D9E644F3D7D1FBD8ACDEA867C1F5`. AndroidTest APK SHA-256: `2EFFF34A918DA75AFF6CB5B05F24FF87845BD892D395484083DCC46ECF717A4F`.
- The first reminder instrumentation run found only an ambiguous generic scroll selector in the new compact horizontal controls. The selector now requires `hasScrollToIndexAction()`; the rebuilt API 37.1 suite passed `OK (12 tests)` in 40.91 seconds.
- Real version-2 app upgrade/cold launch: passed in 8.235 seconds with the stable local debug signature. Room migrated to version 3 without destructive reset.
- Manual reboot/delivery test: passed. The edited medication reminder fired after emulator reboot, its private notification carried the localized prescribed-dose prefix and mark-taken action, and the next WorkManager job was scheduled for the following day.
- Manual notification-action and deletion test: passed. The action inserted the intake-history row and dismissed the notification; individual care-event deletion worked; centralized delete-all left all three reminder sections empty, canceled all Sehti jobs/notifications, and preserved French/dark/large preferences.
- Water focused gate: `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 23s with 39 tasks executed and generated exported Room schema 4 (identity hash `a926e9f161aa3849dae959d9b5b84bbb`).
- Water full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 3m 7s with 89 tasks executed. Coverage includes local-day grouping/totals, intake/glass CRUD, reminder scheduling/cancellation, source-bounded trilingual safety copy, centralized deletion, real Room CRUD, schema 3→4 migration, and compact screen reachability/actions.
- Water debug APK: 15,398,035 bytes; SHA-256 `9626A7DA8AA095A47BDDAD7AEB5BF5BA6347DF89BF1B7C2F9724584959BEDF72`. Final AndroidTest APK: 1,211,432 bytes; SHA-256 `50E8CEDB0F6A4B73997675945C9437F05F4BC909DCF11C6227D2BD0D887657B1`.
- The first expanded device run passed all four new water/migration tests but exposed a touch-injection flake in the existing medication action inside a horizontal scroll row. The test now calls the button's Compose `SemanticsActions.OnClick` directly; application code was unchanged.
- Final expanded API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (16 tests)` in 27.996 seconds.
- Manual fictional water workflow: passed for optional clinician-supplied goal, custom glass, one-tap and manual intake, progress/history, optional reminder scheduling, 1.745-second cold-restart persistence, centralized deletion/job cancellation, and preference preservation.
- Checklist focused gate: `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 34s with 39 tasks executed and generated exported Room schema 5 (identity hash `d452c755814aa7dcea0edc72b88fa111`).
- The first checklist Android-test compile found one invalid standalone `onNode` import; the rule exposes `onNode` as a member. Removing that import fixed compilation without changing test behavior. An earlier Gradle attempt also stopped before compilation because the shared build-cache directory was read-only; `--no-build-cache` is now used consistently in disposable mirrors.
- Checklist full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 3m 21s with 89 tasks executed. Coverage includes neutral analytics/history, repository CRUD/completion behavior, all three localizations and eight opt-in examples, centralized deletion, real Room DAO behavior, schema 4→5 migration, and compact checklist reachability/actions.
- Final stable-key checklist debug APK: 15,463,571 bytes; SHA-256 `D1784E5179710538E7AAA6C4F0F43A773AFF686BD04373EBEF81341E39824B15`. AndroidTest APK: 1,219,196 bytes; SHA-256 `93F66492D6F8F1048BE315F2DF5C9D6E1ACD32F08032CB3BD9B28C3EA75E1745`. Both use the established local debug certificate SHA-256 `28b9a934c882ccdfd8da8602c508c78a0554bbff995ed6e3ec94063c18dfd776`.
- Expanded API 37.1 device suite: passed. `AndroidJUnitRunner` reported `OK (20 tests)` in 34.277 seconds, including checklist DAO/UI tests and the real schema 4→5 migration.
- Manual fictional checklist workflow: passed for custom task creation, one opt-in medically bounded example, `0 / 2` to `1 / 2` progress, completion history, edit-with-completion preservation, offline cold-start persistence, centralized task/history deletion, and French/dark/large preference preservation.
- Education/search focused gate: `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 33s with 39 tasks executed. Coverage includes the six-article/three-language catalog contract, source resolution, honest review labeling, Arabic/French normalization, cross-language ranking, topic/favorite filtering, recent ordering, and education localization.
- Education/search full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 4s with 89 tasks executed. The initial launch of this gate failed before project execution only because its prior disposable `%TEMP%` mirror had expired; the immediately recreated single-process mirror completed successfully.
- The first expanded device run passed 21/22 tests and exposed only an ambiguous Compose test selector: both the vertical article list and horizontal filter row supported indexed scrolling. The library list now has a stable test tag; corrected `testDebugUnitTest assembleDebug assembleDebugAndroidTest` passed in 2m 6s with 80 tasks.
- Final expanded API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (22 tests)` in 38.461 seconds, including the new offline library/review-boundary and article/source/recent callback tests.
- Final stable-key education debug APK: 15,545,491 bytes; SHA-256 `252489776B5DAB86DD1060D9A2C8B7D3612A8F869D84320B82A48F82CEF1BD5F`. AndroidTest APK: 1,223,644 bytes; SHA-256 `A85E0C81CA684AA9A0B3A007046063377058A9789010FE0B3C1BD808ED1BCFBB`. The established local debug certificate remains SHA-256 `28b9a934c882ccdfd8da8602c508c78a0554bbff995ed6e3ec94063c18dfd776`.
- Manual offline education workflow: passed in retained French/dark/large state. With airplane mode on and Wi-Fi off, search returned `Hypoglycémie`, the full source-linked article opened, the favorite state changed to `Retirer des favoris`, and after force-stop/cold restart the library showed both `Consultés récemment` and the retained favorite state. Airplane mode was returned to off and Wi-Fi to on.
- Second encyclopedia batch focused gate: `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 37s with 39 tasks. A nullable Java-property warning in the new project-file locator was removed before the full gate.
- Second encyclopedia batch full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed cleanly in 4m 2s with 89 tasks. This executes the new exact inventory/source, duplicate-content, translation, review-status, authoritative-host, and offline-manifest checks.
- The first device run passed 21/22 tests in 37.806s. The only failure was an obsolete uniqueness assumption: the expanded combined library correctly rendered two visible `Sources vérifiées` labels. The assertion now checks a concrete matching label; `testDebugUnitTest assembleDebugAndroidTest` passed in 1m 52s with 65 tasks.
- Final second-batch API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (22 tests)` in 38.219 seconds.
- Final stable-key second-batch debug APK: 15,545,491 bytes; SHA-256 `8FF99E780D47E545688E7A49AFF0CA3003193B024DEBCF44F03C622CF2D4F9D3`. AndroidTest APK: 1,223,660 bytes; SHA-256 `A64C2692E4A0CCBB6FCC2CD45AF6E1E52E11889A06D1CE59EA94D4C145B4240D`.
- Manual second-batch offline check: passed with airplane mode on/Wi-Fi off. French searches `HbA1c`, `acidocetose`, `traitement`, and accent-folded `equilibre` returned the four new articles; the HbA1c detail exposed both NIDDK and CDC offline source metadata. Connectivity was restored to airplane off/Wi-Fi on.
- Moroccan-food focused gate: passed all 8 new JVM tests; food/global-search AndroidTest sources compiled. The first Android-test compile found one invalid standalone `onNode` import and the first numeric-claim test rejected the legitimate qualitative word `purines`; both test defects were corrected without changing application behavior or weakening the no-invented-numbers contract.
- Moroccan-food full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 7s with 89 tasks executed.
- Stable-key device APK rebuild: `assembleDebug assembleDebugAndroidTest` passed in 2m 12s with 69 tasks. The first ADB install attempt referenced an already-expired disposable `%TEMP%` mirror and did not reach the emulator; rebuilding and copying the APKs to the persistent local `work/sehti-food-device` folder resolved the environment-only issue.
- Expanded Moroccan-food API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (25 tests)` in 48.036 seconds, including food library/detail and global article/food search coverage.
- Final first-food-batch debug APK: 15,643,795 bytes; SHA-256 `78BB8C91AC673736B676B8054E1361E8C993C991E942E248E0300036BBACC485`. AndroidTest APK: 1,228,948 bytes; SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manual first-food-batch offline workflow: passed in retained French/dark/large state. With airplane mode on and Wi-Fi disabled, cross-language alias search `atay` found sweet mint tea; its red category included the explicit non-universal explanation; the source-linked detail remained readable; favorite/recent state persisted through a 1.719-second cold restart; and connectivity was restored and validated afterward.
- Second food-batch focused run: the first compile correctly failed because the merge suffix had been attached to the source-ID list, yielding `List<Any>` instead of `List<String>`. The catalog merge was corrected to append batch 2 to the food list; the subsequent focused run passed in 1m 43s with 32 tasks.
- Second food-batch full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 41s with 89 tasks executed. The inventory parsed as 48 records with 48 unique IDs before the gate.
- Second food-batch API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (25 tests)` in 48.059 seconds.
- Final second-food-batch debug APK: 15,660,179 bytes; SHA-256 `DECD3145C267BD76951AF24CB4E220ED9A34B4BEAF38EF804B870F0A6E415BBA`. AndroidTest APK: 1,228,948 bytes; SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manual second-food-batch offline check: passed in French/dark/large with airplane mode on and Wi-Fi off. Search `atay sans sucre` exposed both the existing sweet tea and new unsweetened tea, the latter showed a qualified green explanation plus counted-cups and kidney/heart precautions, and all content remained available offline. Connectivity was restored afterward.
- Third food-batch focused gate: passed in 1m 44s with 32 tasks after validating 72 structured inventory records and 72 unique IDs.
- Third food-batch full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 43s with 89 tasks executed.
- Third food-batch API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (25 tests)` in 49.921 seconds.
- Final third-food-batch debug APK: 15,660,179 bytes; SHA-256 `EAE36A1C0F73D27DDD362EFC56423692979C2BA14776836FBA389E4B5060077C`. AndroidTest APK: 1,228,948 bytes; SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manual third-food-batch offline check: passed in French/dark/large with airplane mode on and Wi-Fi off. Darija-transliterated `batata hlouwa` found sweet potatoes, and the starchy-side detail exposed portion/preparation/kidney-heart qualifications offline. Connectivity was restored afterward.
- Fourth food-batch initial focused run: one search assertion failed because a description-level mention could outrank an exact Arabic food name. The application ranking was corrected to prefer exact names and aliases before prefix, substring, and descriptive token matches; the corrected focused gate passed in 1m 42s with 32 tasks.
- Fourth food-batch full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 17s with 89 tasks executed after validating 96 structured inventory records and 96 unique IDs.
- Fourth food-batch API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (25 tests)` in 49.955 seconds.
- Final fourth-food-batch debug APK: 15,676,563 bytes; SHA-256 `B76788BF0A30BC6BF94339436682F6F25D4D6CBAC47C7517EE3DD8CBC1CF1CFA`. AndroidTest APK: 1,228,948 bytes; SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manual fourth-food-batch offline check: passed in French/dark/large with airplane mode on and Wi-Fi off. Moroccan alias search `hamd mssayer` found preserved lemon and exposed its qualified salty-condiment guidance offline. Connectivity was restored to airplane off and Wi-Fi connected afterward.
- Final food-batch source/inventory preflight: passed with 120 JSON records, 120 unique IDs, and 24 entries in the immutable fifth batch. `git diff --check` was clean apart from expected Windows line-ending notices.
- Final food-batch focused gate: `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 52s with 39 tasks. Two prior build-start attempts were environment-only failures before source tests: one lacked the external Gradle home and one used a mirror not visible to the sandboxed Java child.
- Final food-batch full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 41s with 89 tasks executed.
- Final food-batch API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (25 tests)` in 49.606 seconds.
- Final 120-food debug APK: 15,676,563 bytes; SHA-256 `55EFA45F405C5EA518CF515B289CE90BFC8C2186C94152700F134A384DD0B37B`. AndroidTest APK: 1,228,948 bytes; SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manual final-batch offline check: passed in retained French/dark/large state with airplane mode on and Wi-Fi disabled. Sehti showed `Hors ligne`; `tfaya` found `Couscous tfaya`, and the detail exposed its written orange qualification, portion context, and packaged sources. Airplane mode was restored to off and Wi-Fi reconnected to usable `AndroidWifi`.
- Third encyclopedia-batch preflight: passed with 16 runtime articles, 17 exact runtime sources, 20 structured medical-inventory records, 20 unique inventory IDs, six third-batch articles, and clean `git diff --check` apart from expected Windows line-ending notices.
- Two focused runs exposed the same central-topic ranking defect for Arabic `هبوط السكر`: broad exact keywords in new related articles outranked the dedicated hypoglycemia article whose Darija title starts with the query. The final ranking correction prioritizes titles across every packaged language before supporting keywords; the corrected focused gate passed in 1m 43s with all 39 tasks executed.
- Third encyclopedia-batch full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 44s with all 89 tasks executed, including 54 JVM tests, lint, debug APK assembly, and AndroidTest APK assembly.
- Third encyclopedia-batch API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (25 tests)` in 50.343 seconds.
- Final third-encyclopedia-batch debug APK: 15,692,947 bytes; SHA-256 `F7413E855FD754F1D2EE2127FB2D0D14FE37833DAC9F340ECFEC84D52F1E4D59`. AndroidTest APK: 1,228,948 bytes; SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manual third encyclopedia-batch offline check: passed in retained French/dark/large state. With airplane mode on and Wi-Fi disabled, Sehti displayed `Hors ligne`; normalized `activite` returned the dedicated new combined-condition article; its complete safety copy, independent-review boundary, NIDDK source metadata, publication/verification dates, and optional external-link notice rendered offline. Connectivity was restored to airplane off and usable `AndroidWifi` afterward.
- Fourth encyclopedia-batch preflight: passed with 22 runtime articles, 19 exact sources, 26 structured medical-inventory records, 26 unique inventory IDs, and six fourth-batch articles. Exact citations, approved hosts, complete translations, review state, unique IDs/titles/bodies, offline manifest constraints, and new cross-language `sommeil`/`رمضان` searches passed in the executable integrity suite.
- Fourth encyclopedia-batch focused gate: `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 41s with all 39 tasks executed.
- Fourth encyclopedia-batch full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 03s with all 89 tasks executed.
- Fourth encyclopedia-batch API 37.1 suite: passed. `AndroidJUnitRunner` reported `OK (25 tests)` in 49.799 seconds.
- Final fourth-encyclopedia-batch debug APK: 15,709,331 bytes; SHA-256 `99CF524C23FADAEA71B45789797B5323292FFA12AE4545F007C2C51E509A6604`. AndroidTest APK: 1,228,948 bytes; SHA-256 `D89EFF872A69EF8FDDA80491C88B681C9A623FEE5509E72DD77990AB9A7FD1EE`.
- Manual fourth encyclopedia-batch offline check: passed in retained French/dark/large state. With airplane mode on and Wi-Fi disabled, Sehti showed `Hors ligne`; `ramadan` found the dedicated combined-condition fasting article; its risk-assessment, medicine, meal, hydration, acute-symptom, review-status, and packaged IDF/IDF-DAR source information rendered offline. Connectivity was restored afterward.
- Meal-planning focused gate: `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 45s with all 39 tasks executed. The first attempt stopped before compilation because PowerShell passed the AAPT override as a task; the corrected `--project-prop` invocation was used for every successful gate.
- Meal-planning full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 4m 05s with all 89 tasks executed.
- Meal-planning API 37.1 suite: final run passed. `AndroidJUnitRunner` reported `OK (27 tests)` in 63.331 seconds. The preceding run passed every existing test and exposed only two new-test selector defects; both were corrected by targeting the tagged vertical list and scrolling the lazy item into composition.
- Final meal-planning debug APK: 15,758,483 bytes; SHA-256 `CB90CBA737F3AB1093B6F3B009B0AF3B525888BE25FD8BED66D5F1B2FA9E76DD`. AndroidTest APK: 1,232,776 bytes; SHA-256 `76EFFB71B0D8CF1C72B6A81FEE2283B2C6E0E1D3C77A5E09C8F8AA211C83A1B5`.
- Manual meal-planning airplane-mode check: passed in retained French/dark/large state with Wi-Fi disabled. The home route, non-prescriptive/review boundary, qualitative meal content, affordable label, food deep-link, seven-day rotation, and packaged IDF/IDF-DAR source metadata were observed offline. The emulator was no longer running when the interrupted session resumed on 2026-12-10; stable build artifacts and hashes remained intact.
- Accessibility-semantics focused gate: `testDebugUnitTest compileDebugAndroidTestKotlin` passed in 1m 28s with 39 tasks executed. One prior run found only an invalid test-only standalone `assertExists` import; removing it fixed compilation without changing app behavior.
- Accessibility-semantics full regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 3m 47s with all 89 tasks executed.
- Accessibility-semantics APKs: debug 15,758,483 bytes / SHA-256 `0C663F9844727BFD8703B799185D2962F57E0C886DFD220F21E662FBFE07A953`; AndroidTest 1,239,008 bytes / SHA-256 `E3AC2931A44A84732076330BB6D3F576CE4102E4E0AAF8E806BC44D70CFE819F`.
- Dependency/security audit: official OSV batch queries returned zero known records for 142 exact release-runtime, 118 instrumentation-runtime, and 151 unit-test-runtime Maven coordinates on 2026-12-10.
- Legal-documentation regression gate: `testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest` passed in 3m 38s with all 90 tasks executed. Artifact-only inspection build passed all 70 tasks in 2m.
- Legal-documentation APK inspection: debug 15,786,185 bytes / SHA-256 `AC97ED0FDD2D63E4F87FD054BB9D8269CE0F21C2E9FEE948CAA5B85EBFAA2E12`; AndroidTest 1,239,008 bytes / SHA-256 `E3AC2931A44A84732076330BB6D3F576CE4102E4E0AAF8E806BC44D70CFE819F`. Six expected files were present under `assets/legal/`, and the packaged GPL/notice contents exactly matched source.
- Legal-documentation permission audit: passed. The fresh APK omits `INTERNET`, `CALL_PHONE`, and broad-storage permissions; WorkManager/notification scheduling permissions remain as previously documented.
- README/CI static validation: all local README targets exist, the branding SVG parses as XML, Google's repository lists `platforms;android-37.1`, and checksum-verified `actionlint` 1.7.12 reports zero workflow findings.
- Release-documentation focused gate: passed `ReleaseDocumentationTest` in 21 seconds after finalizing the dated changelog, trilingual release notes, README release links, and progress evidence.
- Release-commit live CI: GitHub Actions run `48626751047` passed unit tests, lint, and debug/test APK assembly in 38 seconds on commit `c922838`.
- Latest API 37.1 device suite: passed. `AndroidJUnitRunner` reported `OK (29 tests)` in 73.254 seconds, including both accessibility-semantics additions.
- TalkBack 17 emulator smoke: real service binding, onboarding controls, dashboard keyboard focus, localized core-route activation, settings restoration, and final accessibility-state restoration passed. Audible speech quality, gesture ergonomics with a human user, and physical-device behavior were not measured.
- Compact-AVD optimized-build validation: `assembleRelease` passed in a disposable mirror; five release cold starts were 1.144–1.541 seconds (median 1.280 seconds), idle total PSS was 31,046 kB, long-library PSS was 29,532 kB, low-memory trim/background process death recovery passed, and retained French/dark/large state survived. Software-renderer scroll jank was 54–66%, with Android Settings at 68% under the same method, so physical rendering performance remains unverified.
- Screenshot/compact-card full regression gate: passed all 90 tasks in 3m 47s. The post-fix device suite reported `OK (29 tests)` in 78.334 seconds. The new PNG/link/review-disclosure integrity test and lint passed again in a focused 51-second run.

### Not yet run

- Human-evaluated spoken TalkBack output, gesture ergonomics, and physical low-end performance validation remain. The full 29-test suite, real TalkBack keyboard/focus smoke, compact-AVD startup/memory-pressure run, and software-renderer control comparison now pass or are explicitly bounded as documented above.
- Physical Galaxy A03s sustained scrolling, thermal behavior, notification delivery, and real-user accessibility acceptance.

No unexecuted test is considered passing.

## Current errors and blockers

1. **Physical-device and human accessibility validation:** the compact API 37.1 AVD now passes all 29 device tests and the TalkBack 17 keyboard/focus smoke. No physical Samsung Galaxy A03s is connected, and automation cannot judge pronunciation, speech clarity, gesture comfort, or sustained low-end performance; those claims remain blocked on human/device access.
2. **Independent medical review:** content may be researched and source-verified, but it must not be described as clinically reviewed until a qualified healthcare professional completes that review.
3. **Independent legal review:** the GPL/commercial/contributor and third-party files are an engineering compliance foundation, not legal advice. Professional review remains required before relying on proprietary relicensing, external contributor agreements, trademark claims, or regulated commercial distribution.
There are currently no known source-compilation, unit-test, lint, or debug-assembly blockers.

## Remaining tasks and priorities

### P0 — safety, build foundation, and core offline app

- [x] Verify stable compatible Android Gradle Plugin, Kotlin, Compose BOM, Room, Navigation, DataStore, and WorkManager versions from official sources.
- [x] Initialize Git on branch `main` and make the baseline checkpoint commit.
- [x] Create the Gradle/Android project and confirm a debug build with unit tests and lint.
- [x] Implement the initial design system, app shell, navigation, localization framework, Arabic default, RTL/LTR switching, theme modes, and font scaling.
- [x] Implement onboarding and the medical disclaimer in Arabic, natural Moroccan Darija, and French.
- [x] Design Room entities/DAOs and DataStore preferences with migrations and backup exclusions. (Room schema 5 and explicit, device-tested 1→2, 2→3, 3→4, and 4→5 data-preserving migrations are committed; every future schema change still requires its own exported schema and migration test.)
- [x] Add privacy controls and confirmed deletion for every current health-record table; preserve non-health accessibility/language preferences.
- [x] Establish medical-source methodology, content inventory, review statuses, and per-claim references before broad content authoring.
- [x] Implement the first emergency guidance screen after verifying Morocco-specific numbers through authoritative sources. (Independent clinical/translation review and user-configured contacts remain.)

### P1 — core health records and reminders

- [x] Blood glucose journal, validated unit conversions, charts, edit/delete, targets, and CSV export. (Source, unit/lint/build gates, all four API 37.1 tests, the full fictional-data workflow, SAF export content, delete-all preservation, and the compact three-language/font/theme matrix pass. TalkBack and physical-device performance remain cross-cutting P2 work.)
- [x] Gout flare/uric-acid journal, history, calendar, charts, and export. (Trilingual CRUD/history, units, Room v2 migration, centralized deletion, descriptive trends/chart, rolling calendar, privacy-safe combined CSV, full fictional-data workflow, real SAF inspection, and post-wipe preservation checks pass on the compact API 37.1 AVD. TalkBack and physical-device performance remain cross-cutting P2 work.)
- [x] Medication, appointment, and laboratory reminders with local notifications and history. (Trilingual CRUD, prescription-only safety boundary, WorkManager recurrence/reboot persistence, private notification surface, mark-taken history, Room v3 migration, compact UI/device tests, manual reboot delivery, and centralized cancellation/deletion all pass.)
- [x] Water intake tracker with user-defined goals and cautions. (Trilingual manual CRUD, custom glass sizes, daily totals/history/progress, optional daily reminders, Room v4 migration, NIDDK/NICE safety boundary, compact automated/device tests, cold-restart persistence, and centralized deletion all pass.)
- [x] Customizable daily health checklist with non-judgmental progress/history. (Trilingual user-created and opt-in example tasks, per-day completion/history, neutral progress, Room v5 migration, centralized deletion, automated/device tests, persistence, and manual delete-all validation pass.)

### P1 — educational content and discovery

- [x] Diabetes encyclopedia with article-level citations and review status. (Core requested coverage now includes types/symptoms, monitoring/HbA1c, hypo/hyperglycemia and DKA, food/activity, foot/eye/kidney/heart follow-up, medicines/sick days, sleep/stress/daily habits, weight/prevention, and Ramadan safety. Independent clinical/translation review remains required.)
- [x] Gout encyclopedia with article-level citations and review status. (Core requested coverage now includes causes/urate, diagnosis, flares/red flags, prescribed treatment/follow-up, diet/purines/hydration/weight, activity/joint protection, kidney stones, prevention, misconceptions, and medicine/fasting qualifications. Independent clinical/translation review remains required.)
- [x] Combined diabetes/gout guidance with kidney-health qualifications. (Balanced eating, portions, sugary drinks/refined carbohydrates/purines, activity, hydration, medicines, meal planning, protein/dairy, weight/extreme diets, kidney health, and Ramadan/fasting safety are packaged offline with individualized-care boundaries. Independent clinical/translation review remains required.)
- [x] Moroccan food encyclopedia (120/120 source-verified entries complete with trilingual identity, exact citations, qualitative diabetes/gout/kidney guidance, filters, favorites, recent items, offline detail UI, executable integrity checks, full regression/device gates, and real airplane-mode discovery. Independent clinical and translation review remain release-quality requirements and no content is labeled clinically reviewed.)
- [x] Moroccan meal ideas, healthier recipes, sample seven-day plan, shopping guidance, and Ramadan precautions. (Eight trilingual qualitative modules, five affordable/flexible choices, four recipe adaptations, a non-prescriptive seven-day rotation, shopping guidance, Ramadan safety, exact catalog/source links, 89-task/device gates, and a real airplane-mode walkthrough pass. Independent clinical/translation review remains required.)
- [x] Global trilingual offline search with Arabic normalization, article/food results, favorites, filters, alphabetical browsing, and recent items. (Cross-language JVM coverage, compact 25-test device suite, and manual airplane-mode food/article persistence checks pass.)

### P2 — quality, documentation, and delivery

- [x] Automated test suite for domain logic, storage, search, localization, reminders, journals, exports, deletion, UI/navigation, and offline constraints. (The 90-task local gate, complete 29-test API 37.1 device suite, and first live GitHub-hosted unit/lint/assembly run pass; physical-device and human checks remain separate.)
- [x] Translation completeness and RTL/LTR validation. (Executable resource/catalog completeness checks, trilingual safety-copy tests, the compact localization matrix, 24 reviewed screenshots, and the full device suite pass; independent professional translation review remains recommended.)
- [x] Medical-reference integrity, missing-citation, and duplicate-content validation. (Executable checks cover every readable article, all 120 foods, and all eight meal modules with exact inventory/source links, review states, translation presence, duplicate IDs/names, and unsupported numeric-claim checks. Release-documentation tests now also enforce the real screenshot set, README links, and independent-review disclosures.)
- [ ] Accessibility and low-end performance checks. (Static semantics audit, full 29-test AVD suite, real TalkBack 17 emulator keyboard/focus smoke, optimized cold-start/memory measurements, low-memory trim, and process-death restoration are complete. Software-renderer frame data is control-confounded; physical-device sustained performance and human spoken-output/gesture acceptance remain.)
- [x] Create/configure a compact API-compatible AVD and run the current Room/Compose instrumentation suite.
- [x] Capture at least 20 real application screenshots in `docs/screenshots/` using fictional data. (24 privacy-reviewed 720 × 1280 PNGs cover the requested French/Arabic/Darija, RTL/LTR, light/dark, records, reminders, education, food, meal, search, privacy/settings, and emergency surfaces; the temporary fixture and all staged data were removed.)
- [x] Complete README files (English/French/Arabic), privacy, security, medical-source, contribution, change log, licensing, and third-party notices. (All three READMEs now include curated real screenshot galleries and explicit independent-review boundaries.)
- [x] Add a secret-free GitHub Actions build/test workflow. (Least-privilege workflow, local checksum-verified `actionlint`, and live GitHub-hosted run `48620071577` all pass.)
- [x] Audit dependency licenses for GPL and potential proprietary-distribution concerns. (All shipped runtime families are Apache-2.0 and GPLv3-compatible; EPL JUnit and BSD Hamcrest are test-only; exact notices/licenses are packaged; professional legal review remains required for proprietary distribution.)
- [x] Re-authenticate GitHub CLI, create or safely connect the public repository, push `main`, add description/topics, and verify CI. (`https://github.com/yasser-dev-code/Sehti`; first live run succeeded in 4m 34s.)
- [x] Create release signing material through a secure user-approved process, build/sign/verify the release APK, install and test it in airplane mode, and export it to `C:\Users\yasse\Desktop\Sehti-v1.0.0.apk`. (Permanent RSA-4096 key stored outside Git; credential stored in Windows Credential Manager; v2/v3, alignment, non-debuggable, offline launch, same-key update, final audits, and Desktop hash all pass.)
- [x] Generate SHA-256, tag `v1.0.0`, and publish source release notes that disclose the medical review status. (Annotated tag `v1.0.0` points to live-CI-verified commit `c922838`; the public release asset's GitHub digest matches the Desktop APK SHA-256.)

## Exact next steps

1. Create two encrypted offline backups of the permanent keystore and Credential Manager secret using `C:\Users\yasse\Documents\Codex\Sehti-Release-Signing\BACKUP-INSTRUCTIONS.md`; keep them in separate secure locations. Every future Sehti update must use this same key.
2. When a physical Galaxy A03s-class device and human listener are available, complete spoken Arabic/Darija/French, gesture, contrast, notification privacy, deletion/emergency action, sustained-scroll, startup, memory, and thermal acceptance. Do not repeat the completed 29-test/TalkBack/AVD/screenshot/release work unless relevant code changes.
3. Obtain independent qualified medical, professional translation, and legal review before making any clinical-review, regulated-distribution, or proprietary-licensing claim.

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
| 2026-12-01 | API 37.1 AVD validation and stabilized on-device Room/Compose tests | `3ce5ec3` | Completed; all 4 device tests and 74-task regression gate passed |
| 2026-12-02 | Offline gout/uric-acid CRUD journal, Room schema 2, and data-preserving 1→2 migration | `e173b97` | Completed; 89-task regression gate and all 7 API 37.1 device tests passed |
| 2026-12-02 | Threshold-free gout analytics/chart, rolling calendar, and combined SAF CSV export | `f6f4e79` | Implemented; 74-task regression gate and all 8 API 37.1 device tests passed |
| 2026-12-03 | Manual fictional gout workflow, real SAF export inspection, and confirmed delete-all preservation | `f6f4e79` + progress checkpoint | Completed; all manual checks passed, fresh automated rerun environment-blocked after compilation began |
| 2026-12-03 | Offline medication/appointment/laboratory reminders, Room v3, reboot delivery, notification action, and centralized deletion | `f1193b0` | Completed; 89-task gate and all 12 API 37.1 tests passed; manual reboot/action/delete-all workflow passed |
| 2026-12-03 | Offline water tracking, custom glasses, optional goals/reminders, Room v4, and centralized deletion | `d55d6c1` | Completed; 89-task gate and all 16 API 37.1 tests passed; manual persistence/delete-all workflow passed |
| 2026-12-03 | Customizable daily health checklist, neutral progress/history, Room v5, and centralized deletion | `b7e2c30` | Completed; 89-task gate and all 20 API 37.1 tests passed; manual persistence/delete-all workflow passed |
| 2026-12-03 | Source-verified offline health library, trilingual normalized search, favorites, and recent items | `4ce6023` | Completed; 89-task gate and all 22 API 37.1 tests passed; manual airplane-mode favorite/recent persistence passed |
| 2026-12-03 | Second source-verified encyclopedia batch and executable article/source integrity gate | `22be9b4` | Completed; 10 articles, 89-task gate, all 22 API 37.1 tests, and manual offline discovery/source checks passed |
| 2026-12-03 | First source-verified Moroccan food batch, trilingual food library, and cross-catalog offline search | `537633d` | Completed; 24 foods, 89-task gate, all 25 API 37.1 tests, and manual airplane-mode favorite/recent persistence passed |
| 2026-12-03 | Second source-verified Moroccan food batch | `ef52c42` | Completed; 48 foods, 89-task gate, all 25 API 37.1 tests, and manual offline unsweetened-drink guidance passed |
| 2026-12-03 | Third source-verified Moroccan food batch | `91fcf92` | Completed; 72 foods, 89-task gate, all 25 API 37.1 tests, and manual offline starchy-side guidance passed |
| 2026-12-03 | Fourth source-verified Moroccan food batch and exact-name search ranking correction | `9cc8d40` | Completed; 96 foods, 89-task gate, all 25 API 37.1 tests, and manual offline salty-condiment guidance passed |
| 2026-12-03 | Final source-verified Moroccan food batch and 120-entry catalog target | `d040361` | Completed; 120 foods, 89-task gate, all 25 API 37.1 tests, and manual offline couscous-tfaya workflow passed |
| 2026-12-03 | Third source-verified health-encyclopedia batch and cross-language title-priority search correction | `bbcc2e8` | Completed; 16 articles, 17 sources, 89-task gate, all 25 API 37.1 tests, and manual offline activity/source workflow passed |
| 2026-12-03 | Fourth source-verified encyclopedia batch and core diabetes/gout/combined coverage | `0ded9ea` | Completed; 22 articles, 19 sources, 89-task gate, all 25 API 37.1 tests, and manual offline Ramadan/IDF workflow passed |
| 2026-12-10 | Offline Moroccan meal planning, recipes, shopping, seven-day example, and Ramadan precautions | `283e2ad` | Completed; 8 meal modules, 89-task gate, all 27 API 37.1 tests, and manual offline food/weekly/source workflow passed |
| 2026-12-10 | First accessibility semantics hardening | `669daed` | Implemented; 89-task gate passed, latest 29-test device/TalkBack validation pending due resumed ADB boundary |
| 2026-12-10 | Dependency, security, privacy, and licensing foundation with packaged legal assets | `7f32990` | Completed; OSV returned zero known records across all audited graphs, 90-task gate passed, and APK legal/permission inspection passed |
| 2026-12-10 | Trilingual README files, repository branding, and pinned least-privilege Android CI | `ea77113` | Implemented; local links/SVG/SDK package checks passed and checksum-verified actionlint reported zero findings; live CI awaits GitHub push |
| 2026-12-10 | Full 29-test API 37.1 suite and real TalkBack 17 emulator keyboard/focus smoke | `ba5b4c1` | Passed; preferences and accessibility/notification state restored, physical/human validation still pending |
| 2026-12-10 | Compact-AVD optimized startup, memory pressure, process-death, and renderer-control validation | `docs: record compact performance validation` | Release build/install checks passed with a disposable debug signature; 1.280-second median cold start and ~31 MB PSS measured; physical renderer/thermal validation remains pending |
| 2026-12-10 | Privacy-reviewed fictional-data screenshot set, README galleries, documentation integrity gate, and compact gout-card fix | `9d32f46` | Completed; 24 real PNGs, 90-task gate, all 29 device tests, fixture cleanup, and restored emulator state passed |
| 2026-12-10 | Public GitHub publication, repository metadata, and first live Android CI run | `docs: record GitHub publication milestone` | Completed; public `main` push passed and Actions run `48620071577` succeeded in 4m 34s |
| 2026-12-10 | Permanent production signing, full release gate, final audits, offline installation, and Desktop APK export | `release: prepare Sehti v1.0.0` | Completed; 139-task gate, v2/v3 signature, alignment, non-debuggable/offline/same-key install, zero-record OSV query, legal-byte audit, and Desktop SHA-256 passed |
| 2026-12-10 | Live-CI-verified source tag and public GitHub v1.0.0 release with signed APK | `c922838` / `v1.0.0` | Completed; Actions run `48626751047` passed and GitHub's remote asset digest exactly matches the verified Desktop APK |
