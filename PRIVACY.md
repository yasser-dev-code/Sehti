# Privacy policy

Effective date: 2026-12-10

Sehti – صحتي is designed to work entirely offline. It is an educational health companion, not a medical service, diagnostic system, or emergency service.

## Data Sehti stores

When you choose to use a feature, Sehti can store the following information on your Android device:

- blood-glucose readings, optional clinician-defined target ranges, contexts, dates, and notes;
- gout flares, pain information, affected joints, possible triggers, uric-acid laboratory results, dates, and notes;
- medication, appointment, and laboratory reminder details and local completion history;
- water entries, glass sizes, optional goals, reminder times, and history;
- checklist tasks and completion history; and
- language, theme, text-size, disclaimer, favorites, and recently viewed preferences.

The bundled educational articles, food catalog, meal examples, and medical-source metadata are application content, not user profiles.

## Collection, transmission, and tracking

Sehti does not create an account and does not include advertising, analytics, tracking, Firebase, or a cloud database. The Android manifest deliberately omits the `INTERNET` permission, so Sehti cannot open network sockets through normal Android APIs. WorkManager may add `ACCESS_NETWORK_STATE`; that permission observes connectivity and does not grant Internet access.

The app does not transmit health records to the maintainer. Android, the device manufacturer, an app store, or other installed apps may process device or application metadata under their own policies; Sehti does not control those services.

## Storage and retention

App data remains in Sehti's private local storage until you delete individual entries, use **Delete all health data**, clear the app's storage in Android settings, or uninstall the app. Android cloud backup and device-to-device transfer are disabled for Sehti app data.

The in-app delete-all action removes current journals, reminder records and history, water data and goals, and checklist data. It deliberately preserves non-health preferences such as language, theme, text size, and disclaimer acceptance. Previously exported files are not deleted because they are outside Sehti's storage.

## Exports and external links

CSV export is optional, displays a privacy warning, and uses Android's Storage Access Framework so you choose the destination. Exported files may contain sensitive health information. Protect, share, and delete them using the destination storage provider's controls.

Medical references can be read inside the app without Internet access. If you choose an external source link, Android opens another application such as a browser. The destination service can receive normal network information and is governed by its own privacy policy.

## Notifications

Reminder notifications are generated locally. Sehti marks them private and supplies a generic public version for privacy-restricted lock screens. Android settings, connected devices, notification-history features, or other software may still display or retain notification information. Review your lock-screen settings if other people can access your device.

## Security limits

Sehti relies on Android application sandboxing and device encryption. Ordinary Room records are not described as application-level encrypted data. Use a supported Android version, a secure screen lock, and a non-rooted device. See [SECURITY.md](SECURITY.md) for the security model and private reporting process.

## Children and legal rights

Sehti is not directed at children and does not knowingly collect information from any person. Because there is no Sehti server or account, the maintainer normally cannot access, identify, correct, or delete information stored on your device. Use the app's controls or Android's application-storage controls to manage local data.

## Changes and contact

Material changes will be recorded in [CHANGELOG.md](CHANGELOG.md) and in this file. Questions can be raised through the public repository, but never include health records or other sensitive information in an issue. Security concerns must follow [SECURITY.md](SECURITY.md).

Copyright (c) 2026 Yasser Oussahel.
