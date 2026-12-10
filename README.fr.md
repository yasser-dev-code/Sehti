<div align="center">
  <img src="docs/branding/sehti-mark.svg" width="128" height="128" alt="Logo Sehti avec bouclier et cœur">
  <h1>Sehti – صحتي</h1>
  <p>Un compagnon Android hors ligne et multilingue d’éducation à la santé sur le diabète et la goutte.</p>

  [![Android CI](https://github.com/yasser-dev-code/Sehti/actions/workflows/android.yml/badge.svg)](https://github.com/yasser-dev-code/Sehti/actions/workflows/android.yml)
  [![Licence GPL v3 uniquement](https://img.shields.io/badge/licence-GPL--3.0--only-087F5B.svg)](LICENSE)
  [![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-21B58A.svg)](#prérequis)
</div>

> [!IMPORTANT]
> Cette application est destinée à l'information et à l'éducation en matière de santé. Elle ne remplace pas une consultation médicale, un diagnostic ou un traitement prescrit. Ne modifiez jamais votre traitement sans consulter votre médecin.

Traductions : [English](README.md) · **Français** · [العربية](README.ar.md)

Version : [Sehti v1.0.0](https://github.com/yasser-dev-code/Sehti/releases/tag/v1.0.0) · [notes de version et SHA-256](RELEASE_NOTES.md)

## Pourquoi Sehti

Sehti est pensé pour les familles arabophones, la culture marocaine et les téléphones Android d’entrée de gamme comme le Samsung Galaxy A03s. La lecture, la recherche, les journaux, les graphiques, les rappels et les réglages fonctionnent dès le premier lancement, sans compte ni connexion Internet.

L’application ne demande pas l’autorisation `INTERNET` et n’intègre ni publicité, ni analyse d’usage, ni suivi, ni Firebase, ni base de données distante, ni API distante à l’exécution. Les références médicales externes ne s’ouvrent qu’à la demande de l’utilisateur.

## Fonctions principales

- Interface en arabe standard, darija marocaine naturelle et français, avec changement immédiat de langue et prise en charge RTL/LTR.
- Thèmes clair, sombre et système, taille de texte réglable et grandes zones tactiles.
- 22 articles trilingues reliés à leurs sources sur le diabète, la goutte, les considérations communes, les urgences et le Ramadan.
- Guide consultable de 120 aliments et plats marocains avec explications écrites des niveaux vert/orange/rouge, favoris et historique récent.
- Huit modules qualitatifs de repas marocains, adaptations de recettes, conseils d’achat, exemple sur sept jours, options économiques et précautions liées au Ramadan.
- Journal de glycémie avec conversions mg/dL, g/L et mmol/L, objectifs facultatifs définis par un professionnel, graphiques descriptifs, modification, suppression et export CSV local.
- Journal des crises de goutte et de l’uricémie avec historique, calendrier, graphique descriptif et export CSV local.
- Rappels locaux de médicaments, rendez-vous, examens, eau et liste quotidienne, sans recommandations de dose ou objectif universel.
- Recherche globale hors ligne dans les trois langues, avec normalisation de l’arabe.
- Consignes d’urgence visibles et ouverture du composeur pour les numéros marocains, sans autorisation d’appel direct.
- Suppression centralisée des données de santé actuelles tout en conservant les préférences d’accessibilité et de langue.

## Captures d’écran

Vingt-quatre captures réelles sur émulateur compact ont été contrôlées du point de vue de la confidentialité. Tous les dossiers et rappels affichés sont explicitement fictifs ; aucun mockup ni donnée privée n’est utilisé. Consultez [le jeu complet et les notes de capture](docs/screenshots/README.md).

| Accueil arabe | Accueil en darija | Journal de glycémie français |
| --- | --- | --- |
| ![Accueil clair en arabe RTL](docs/screenshots/25-home-ar-light.png) | ![Accueil sombre en darija marocaine RTL](docs/screenshots/27-home-darija-dark.png) | ![Journal de glycémie sombre avec objectif fictif](docs/screenshots/07-glucose-target-fr-dark.png) |
| Historique de goutte | Bibliothèque santé hors ligne | Guide alimentaire marocain |
| ![Historique de goutte sombre avec données fictives](docs/screenshots/10-gout-history-fr-dark.png) | ![Bibliothèque santé française reliée aux sources](docs/screenshots/17-education-library-fr-dark.png) | ![Guide français des aliments marocains](docs/screenshots/21-food-library-fr-dark.png) |

## Langues

| Langue | Direction | Remarque |
| --- | --- | --- |
| Arabe standard moderne | RTL | Langue par défaut, indépendamment de la langue du téléphone |
| Darija marocaine en écriture arabe | RTL | Formulations naturelles adaptées au Maroc |
| Français | LTR | Interface et notifications complètes |

Les contrôles automatisés de complétude et de mise en page ne remplacent pas une relecture médicale et linguistique indépendante.

## Architecture et technologies

```text
Écrans Compose + Navigation
        │
   SehtiViewModel
        │
Dépôts et logique de domaine
   ├── Room : dossiers de santé et historiques
   ├── DataStore : préférences et réglages personnels
   ├── WorkManager : rappels locaux inexacts
   └── Catalogues hors ligne immuables : articles, aliments, repas, sources
```

Le projet natif mono-module utilise Kotlin, Jetpack Compose, Material 3, MVVM, Coroutines/Flow, Room, DataStore, Navigation Compose et WorkManager. Le schéma Room 5 possède des schémas exportés et des migrations explicites 1→2→3→4→5. Le minimum est Android 8.0/API 26 ; la cible est l’API 37 et la compilation utilise 37.1.

## Prérequis

- Android Studio avec JDK 17.
- Android SDK Platform 37.1 et platform tools.
- Appareil Android 8.0/API 26 ou plus récent pour l’installation.

Le Wrapper vérifie la somme de contrôle de Gradle 9.6.0. Installation en ligne de commande :

```bash
sdkmanager "platform-tools" "platforms;android-37.1"
```

## Compiler et tester

Depuis la racine du dépôt :

```bash
./gradlew testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest
```

Sous Windows, utilisez `gradlew.bat`. L’APK de développement est créé dans `app/build/outputs/apk/debug/app-debug.apk` ; ce n’est pas encore la version 1.0.0 signée.

Pour les tests instrumentés :

```bash
./gradlew connectedDebugAndroidTest
```

Le projet a été testé sur un AVD API 37.1 compact 720 × 1280 avec mémoire limitée. La source actuelle compile, les tests unitaires et lint passent, les APK de développement s’assemblent et la suite instrumentée complète de 29 tests réussit. Un contrôle TalkBack 17 sur émulateur a couvert l’accueil initial et le focus/l’activation au clavier des destinations principales. Les performances sur un Galaxy A03s physique et une évaluation humaine de la restitution vocale restent en attente. Les preuves exactes figurent dans [PROGRESS.md](PROGRESS.md).

## Hors ligne, confidentialité et sécurité

- Aucun compte, accès Internet, client réseau, publicité, analyse ou SDK de suivi.
- Données conservées dans le stockage privé Android ; sauvegarde cloud et transfert d’appareil désactivés.
- Exports CSV facultatifs via le Storage Access Framework avec avertissement ; après enregistrement, le fichier n’est plus contrôlé par Sehti.
- Notifications locales marquées privées, sous réserve des réglages Android et de l’écran verrouillé.
- Les données Room ordinaires ne sont pas présentées comme chiffrées par l’application ; le chiffrement de l’appareil et un verrouillage sûr restent importants.
- La suppression globale ne peut pas effacer les fichiers déjà exportés.

Consultez [PRIVACY.md](PRIVACY.md) et [SECURITY.md](SECURITY.md).

## Sources médicales et statut de relecture

Sehti contient des résumés originaux liés notamment à l’OMS, au NIDDK, à NICE, au NHS, à l’ACR, à l’IDF et à des références nutritionnelles officielles. Les titres, éditeurs, URL, dates disponibles, dates de vérification et statuts sont intégrés pour une consultation hors ligne.

Le contenu est **vérifié par rapport aux sources, mais n’a pas encore fait l’objet d’une relecture clinique indépendante**. Il ne doit pas servir au diagnostic, à la modification d’un médicament, à une prescription nutritionnelle personnelle, à une décision de jeûne ou au triage d’urgence. Voir [MEDICAL_SOURCES.md](MEDICAL_SOURCES.md) et `docs/medical-content-inventory.json`.

## Contribution, licence et usage commercial

Lisez [CONTRIBUTING.md](CONTRIBUTING.md) avant toute proposition et [SECURITY.md](SECURITY.md) pour signaler une vulnérabilité en privé. N’envoyez jamais de données de patient, exports privés, identifiants d’appareil, secrets ou clés de signature.

Le code appartenant au projet est sous [GNU GPL version 3 uniquement](LICENSE). La GPL autorise l’usage commercial et la vente si ses obligations sont respectées. Des conditions propriétaires séparées peuvent être négociées pour des besoins allant au-delà de la GPL : voir [COMMERCIAL-LICENSE.md](COMMERCIAL-LICENSE.md).

Les composants tiers conservent leurs licences. Les avis et textes exacts sont dans [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) et intégrés dans l’APK sous `assets/legal/`.

Copyright (c) 2026 Yasser Oussahel.
