# Security policy

Sehti is an offline-first Android health education companion. Health information is sensitive, so security and privacy defects are treated as high priority.

## Supported versions

Sehti is still preparing its first public release. Until version 1.0.0 is published, only the latest commit on `main` receives fixes. After release, the latest 1.0.x version will be supported unless this policy is updated.

## Reporting a vulnerability

Please do not disclose a suspected vulnerability in a public issue. Use GitHub's private **Report a vulnerability** form in the repository Security tab. If private reporting is temporarily unavailable, contact the maintainer through the repository owner's GitHub profile and share only enough information to arrange a private channel.

Include, when possible:

- the affected commit or version;
- the Android version and device or emulator;
- reproducible steps and the security impact;
- logs or screenshots with all health data, tokens, device identifiers, and signing information removed; and
- whether you believe active exploitation is occurring.

You should receive an acknowledgement within seven days. Timelines for investigation and disclosure depend on severity and reproducibility. Please allow a coordinated fix before public disclosure.

## Security model and limits

- The app requests no `INTERNET` permission and includes no accounts, analytics, advertising, or tracking SDKs.
- Health records and preferences are stored locally with Room and DataStore. Android cloud backup and device-transfer backup are disabled for app data.
- CSV export uses Android's Storage Access Framework. After export, the destination file is outside Sehti's control and must be protected or deleted by the user.
- External medical-source links are optional and open in another app. That browser or app has its own privacy and security behavior.
- Reminder notifications use a private visibility setting and a generic public version, but notification privacy still depends on Android and lock-screen configuration.
- Android Keystore is reserved for features that require application-managed cryptographic keys. Sehti does not claim that ordinary Room records are encrypted at rest; device encryption and a secure screen lock remain important.
- Rooted devices, compromised operating systems, malicious keyboards, screen-capture tools, and physical access to an unlocked device are outside the app's trust boundary.

## Maintainer checks

Release preparation includes unit tests, Android lint, instrumentation tests where an emulator is available, manifest and permission inspection, dependency review, signature verification, and an airplane-mode smoke test. A clean automated scan does not prove that no vulnerability exists.

The dependency audit performed on 2026-12-10 queried the OSV batch API using exact resolved Maven versions. It returned no known records for 142 release-runtime coordinates, 118 instrumentation-runtime coordinates, and 151 unit-test-runtime coordinates. This is a point-in-time result and must be repeated before every release.

Copyright (c) 2026 Yasser Oussahel.
