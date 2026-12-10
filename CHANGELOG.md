# Changelog

All notable changes to Sehti will be documented here. The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and release versions follow semantic versioning where practical.

## [Unreleased]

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
- Completed a point-in-time OSV audit on 2026-12-10 with no known records returned for the exact resolved release, instrumentation, or unit-test Maven graphs.

### Known pre-release work

- Complete physical-device/human accessibility and sustained-performance checks, production release signing, and final publication validation. Emulator TalkBack, compact-AVD startup/memory-pressure measurements, and the fictional-data screenshot set are complete.
- Obtain independent clinical, translation, and legal review. No content is represented as clinically reviewed.

## [1.0.0] - Unreleased

The first production tag will be created only after release signing and final validation are complete.
