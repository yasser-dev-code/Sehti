# Changelog

All notable changes to Sehti will be documented here. The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and release versions follow semantic versioning where practical.

## [Unreleased]

No changes yet.

## [1.0.0] - 2026-12-10

### Added

- Offline-first native Android application in Arabic, Moroccan Darija, and French.
- Onboarding, medical disclaimer, language/theme/text-size settings, and RTL/LTR support.
- Local blood-glucose and gout/uric-acid journals with descriptive charts, edit/delete, and privacy-conscious CSV export.
- Local medication, appointment, laboratory, water, and checklist reminders/trackers with history and centralized deletion.
- Emergency guidance and Moroccan dialer actions without direct-call permission.
- Twenty-two source-linked offline educational articles, a 120-entry Moroccan food guide, global normalized search, favorites, and recent items.
- Eight qualitative Moroccan meal-planning modules, healthier recipe adaptations, shopping guidance, a seven-day example, and Ramadan precautions.
- Room schema migrations through version 5, automated unit/lint/assembly gates, and compact-emulator instrumentation coverage.
- Accessibility semantics for custom charts and interactive content cards.
- A privacy-reviewed set of 24 real compact-emulator screenshots using explicitly fictional data across French, Arabic, and Moroccan Darija.
- Privacy, security, contribution, commercial-license, and third-party dependency documentation.

### Security

- Disabled cloud backup and device transfer for app data, omitted Internet and broad-storage permissions, and added formula-injection mitigation for CSV text fields.
- Completed the final point-in-time OSV audit on 2026-12-10: 176 unique Maven coordinates across the exact 142-coordinate release, 118-coordinate instrumentation, and 151-coordinate unit-test graphs returned zero vulnerability records.
- Signed the optimized, non-debuggable APK with the permanent RSA-4096 Sehti release identity; APK Signature Schemes v2/v3 and 16 KiB ZIP alignment verify successfully.

### Known limitations and external review

- Physical Galaxy A03s sustained-performance, thermal, notification-delivery, and human spoken-accessibility acceptance remain external checks. Emulator TalkBack, the complete 29-test device suite, compact-AVD startup/memory-pressure measurements, and the fictional-data screenshot set are complete.
- Obtain independent clinical, translation, and legal review. No content is represented as clinically reviewed.
