# Sehti v1.0.0 release notes

Release date: 2026-12-10

Sehti v1.0.0 is the first production-signed release of the offline Android health companion for Arabic-speaking and Moroccan families. It works without an account or Internet permission and supports Modern Standard Arabic, Moroccan Darija, and French.

## Download and integrity

- APK: `Sehti-v1.0.0.apk`
- Application ID: `com.yasserdev.sehti`
- Version: `1.0.0` (`versionCode` 1)
- Minimum Android: 8.0 / API 26
- Target Android API: 37
- APK size: 1,993,453 bytes
- APK SHA-256: `2DD76D311D06970379CF1087828914BD7C94A2813ADD01EC242C2C1D0C7BC42B`
- Signing certificate SHA-256: `062CE2CF03011832C08B19B9ED9AEA85F7789C35DB283E2F12402373C78A113A`

The APK is non-debuggable, 16 KiB ZIP-aligned, and verified with Android APK Signature Schemes v2 and v3. Preserve the certificate fingerprint when checking future Sehti updates.

## Included

- Arabic-default UI, Moroccan Darija, and French with RTL/LTR switching, theme selection, and text scaling.
- Local blood-glucose and gout/uric-acid journals, descriptive charts, editing/deletion, optional clinician-defined glucose targets, and privacy-conscious CSV exports.
- Local medication, care-event, hydration, and daily-checklist tools with private notification behavior and centralized health-data deletion.
- Twenty-two source-linked trilingual health articles, 120 Moroccan food entries, eight qualitative meal-planning modules, favorites, recent items, and normalized offline search.
- Moroccan emergency guidance and dialer actions without direct-call permission.
- No account, ads, analytics, tracking, cloud database, Firebase, or Android `INTERNET` permission.

## Verification completed

- Full release gate: 139 tasks passed in 11m25s, including unit tests, lint, debug/test APK assembly, lint-vital, R8, resource shrinking, and release assembly.
- Complete API 37.1 device suite: 29 tests passed; the production-signed APK also installed, cold-launched offline in airplane mode, and passed a same-key update reinstall.
- First live GitHub Actions run passed unit tests, lint, and debug APK assembly.
- Final OSV query covered 176 unique Maven coordinates across the exact release, instrumentation, and unit-test graphs and returned zero vulnerability records on 2026-12-10.
- The APK permissions omit `INTERNET`, direct-call, and broad-storage access. All packaged legal and third-party notice files match the repository bytes.

## Important medical and validation boundaries

Sehti is educational and organizational software. It does not diagnose, prescribe, interpret laboratory results, supply universal treatment targets, or replace clinicians or emergency services.

Medical content is source-verified but has not been independently clinically reviewed. Professional medical, Arabic/Darija/French translation, and legal review remain recommended before regulated or clinical distribution.

The compact Android emulator passed automated, offline, TalkBack keyboard/focus, startup, and memory-pressure checks. Sustained scrolling, thermal behavior, notification delivery, and spoken/gesture accessibility have not been accepted by a human on a physical Samsung Galaxy A03s; no physical-device claim is made.

---

## Notes de version — français

Sehti v1.0.0 est la première version signée pour la production. L’application fonctionne hors ligne, sans compte ni autorisation `INTERNET`, en arabe standard, darija marocaine et français. La somme SHA-256 de l’APK est `2DD76D311D06970379CF1087828914BD7C94A2813ADD01EC242C2C1D0C7BC42B`.

Sehti est un outil d’éducation et d’organisation, pas un dispositif de diagnostic ou de traitement. Le contenu est relié à des sources, mais n’a pas encore fait l’objet d’une validation clinique indépendante. Les performances prolongées et l’accessibilité parlée sur un Samsung Galaxy A03s physique restent à valider par une personne.

## ملاحظات الإصدار — العربية

صحتي 1.0.0 هو أول إصدار موقّع للإنتاج. يعمل التطبيق بلا حساب وبلا إذن `INTERNET`، ويدعم العربية الفصحى والدارجة المغربية والفرنسية. بصمة SHA-256 لملف APK هي `2DD76D311D06970379CF1087828914BD7C94A2813ADD01EC242C2C1D0C7BC42B`.

صحتي أداة للتثقيف والتنظيم وليست وسيلة للتشخيص أو العلاج. المحتوى مرتبط بمصادر موثوقة لكنه لم يخضع بعد لمراجعة سريرية مستقلة. كما أن الأداء الطويل وإمكانية الوصول المنطوقة على هاتف Samsung Galaxy A03s حقيقي ما زالا يحتاجان إلى تقييم بشري.
