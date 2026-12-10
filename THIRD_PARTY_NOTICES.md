# Third-party notices

Audit date: 2026-12-10

Sehti's project-owned code is licensed separately under `GPL-3.0-only`. This document identifies third-party software used by the project; those components remain under their own licenses. It is an engineering inventory, not legal advice.

## Software shipped in the Android application

The resolved `releaseRuntimeClasspath` contained 142 Maven coordinates. They belong to the following upstream families:

| Upstream family | Resolved versions observed | License | Project |
| --- | --- | --- | --- |
| AndroidX / Jetpack, including Activity, Compose, Core, DataStore, Lifecycle, Navigation, Room, SQLite, Startup, Window, and WorkManager | Multiple; direct pins include Activity 1.13.0, Compose BOM 2026.11.01, DataStore 1.2.1, Lifecycle 2.11.1, Navigation 2.10.2, Room 2.8.5, WorkManager 2.12.0; transitive resolution includes Core 1.19.0 and Compose UI 1.13.0 | Apache-2.0 | https://github.com/androidx/androidx |
| Kotlin standard library | 2.4.21 | Apache-2.0 | https://github.com/JetBrains/kotlin |
| kotlinx.coroutines | 1.11.0 | Apache-2.0 | https://github.com/Kotlin/kotlinx.coroutines |
| kotlinx.serialization | 1.7.3 in release runtime | Apache-2.0 | https://github.com/Kotlin/kotlinx.serialization |
| Okio | 3.9.1 | Apache-2.0 | https://github.com/square/okio |
| Guava `listenablefuture` compatibility artifact | 1.0 | Apache-2.0 | https://github.com/google/guava |
| JetBrains annotations | 23.0.0 | Apache-2.0 | https://github.com/JetBrains/java-annotations |
| JSpecify | 1.0.0 | Apache-2.0 | https://github.com/jspecify/jspecify |

The full Apache License 2.0 text is provided in `docs/licenses/Apache-2.0.txt`. Cached Maven POM metadata was checked for representative artifacts in every runtime family. Guava's upstream `LICENSE` supplies the license omitted from the minimal compatibility artifact's POM.

## Build, test, and automation tools

These tools are used to build or test Sehti and are not intended to be packaged as application runtime code:

| Component | Version or line | License |
| --- | --- | --- |
| Gradle Wrapper / Gradle | 9.6.0 | Apache-2.0 |
| Android Gradle Plugin | 9.5.0 | Apache-2.0 |
| Kotlin Compose compiler plugin | 2.4.21 | Apache-2.0 |
| Kotlin Symbol Processing (KSP) | 2.3.14 | Apache-2.0 |
| JUnit 4 | 4.13.2 | EPL-1.0 |
| Hamcrest Core, pulled by JUnit | 1.3 | BSD-3-Clause |
| AndroidX Test, Espresso, Compose testing, Room testing | Direct pins 1.3.0, 1.7.0, 3.7.0, Compose 1.13.0, Room 2.8.5 | Apache-2.0 |
| kotlinx.coroutines test | 1.11.0 | Apache-2.0 |
| kotlinx.serialization debug/test alignment | 1.8.1 BOM | Apache-2.0 |
| GitHub-maintained workflow actions, when enabled | Checkout, Java setup, Gradle setup | See each action repository; currently MIT |

Copies of EPL-1.0, the Hamcrest BSD notice, and MIT are provided under `docs/licenses/`. Test-only licenses do not change the license of the shipped APK because those components are not included in its runtime graph.

## Compatibility and proprietary-distribution notes

- Apache-2.0 is compatible with GPLv3 according to the Free Software Foundation. The audited shipped families use Apache-2.0.
- EPL-1.0 is used only by the JUnit test tool and is not shipped in the application.
- Permissive dependency licenses do not override Sehti's GPL obligations for project-owned code. A proprietary distributor needs a separate license for the project-owned code and must still comply with every third-party license.
- Medical facts and source titles are attributed in `MEDICAL_SOURCES.md` and the structured inventory. Sehti's original summaries do not claim ownership of underlying medical facts, third-party publications, names, or trademarks.
- The Sehti name, logo, and other project assets may involve rights separate from software copyright. No trademark license is implied beyond what applicable law requires.
- Professional legal review remains appropriate before proprietary, healthcare, app-store, or jurisdiction-specific distribution.

## Vulnerability audit

Exact resolved Maven coordinates were submitted to the official OSV batch API on 2026-12-10. It returned zero known vulnerability records for 142 release-runtime coordinates, 118 Android instrumentation-runtime coordinates, and 151 unit-test-runtime coordinates. This is a point-in-time database result, not a warranty. Repeat the audit before each release.

Copyright notices remain with their respective owners.
