# Contributing to Sehti

Thank you for helping improve Sehti. The project prioritizes medical safety, offline operation, privacy, accessibility, and clear Arabic, Moroccan Darija, and French language.

## Before opening a change

- Use an issue to discuss substantial product, architecture, medical-content, schema, or licensing changes.
- Never include real patient information, personal health records, device identifiers, credentials, signing material, private exports, or proprietary source material.
- Follow [SECURITY.md](SECURITY.md) for vulnerabilities; do not open a public security issue.
- Do not describe content as clinically reviewed unless the review is documented and performed by a qualified professional.

## Development baseline

Requirements include JDK 17, Android SDK 37.1, and the checked-in Gradle Wrapper. From the repository root, run:

```bash
./gradlew testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest
```

On Windows, use `gradlew.bat`. Run relevant instrumentation tests on an API-compatible emulator when your change affects Room, Compose UI, notifications, migrations, or Android behavior.

## Change requirements

- Keep runtime features fully usable without Internet and do not add `INTERNET` permission, analytics, advertising, accounts, Firebase, or remote APIs.
- Preserve Arabic as the default, RTL behavior for Arabic/Darija, and complete French LTR copy.
- Add or update tests for behavior changes. Every Room schema change requires an exported schema and a data-preserving migration test.
- Extend centralized delete-all behavior before considering a new health-record store complete.
- Use original summaries and authoritative sources for medical content. Update both `MEDICAL_SOURCES.md` and the structured inventory, including review status and verification date.
- Avoid diagnostic, prescriptive, or universal medical claims. Keep clinician-dependent decisions explicit.
- Update `CHANGELOG.md`, relevant README files, legal notices, and `PROGRESS.md` when applicable.
- Keep commits focused and use meaningful subjects.

## Translation review

Arabic, Darija, and French changes should preserve meaning rather than mirror sentence structure. Flag medical terminology that needs professional translation review. Automated completeness tests are necessary but do not replace human review.

## Copyright and dual licensing

Project-owned code is distributed under `GPL-3.0-only`. The maintainer also intends to retain the ability to offer separate commercial licenses. Before an external contribution can be merged, the contributor may be asked to sign a separate contributor agreement granting the copyright holder permission to use and relicense that contribution, while the contributor retains the rights stated in that agreement.

Submitting a pull request does not guarantee acceptance, and no contribution requiring a separate agreement will be merged until that agreement is complete. This policy avoids implying that ordinary GPL submission alone transfers copyright or proprietary relicensing rights. Seek independent legal advice before relying on this process for commercial distribution.
