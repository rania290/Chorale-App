#  SingClub - Application de Gestion de Club de Chant

Une application Android moderne et intuitive pour gérer les événements, les membres et les finances d'un club de chant.

##  Table des Matières

- [Caractéristiques](#-caractéristiques)
- [Prérequis](#-prérequis)
- [Installation](#-installation)
- [Architecture](#-architecture)
- [Fonctionnalités](#-fonctionnalités)
- [Technologies Utilisées](#-technologies-utilisées)
- [Structure du Projet](#-structure-du-projet)
- [Permissions](#-permissions)
- [Contribution](#-contribution)
- [Licence](#-licence)

##  Caractéristiques

- ** Interface Moderne** : Design élégant avec palette de couleurs vibrantes (Rose corail, Turquoise, Jaune doré)
- ** Mode Sombre** : Support complet du thème sombre avec adaptation automatique
- ** Gestion des Membres** : Ajout, modification et suppression de membres
- ** Gestion des Événements** : Création et suivi des événements avec calendrier
- ** Gestion des Finances** : Suivi des dépenses et revenus du club
- ** Localisation Géographique** : Utilise Google Play Services pour la localisation
- ** Notifications** : Notifications push intégrées
- ** Stockage Local** : Base de données Room pour la persistance des données
- ** Paramètres Personnalisés** : Préférences utilisateur configurables

##  Prérequis

- **Android Studio** : Version Arctic Fox ou ultérieure
- **JDK** : Java 8 ou ultérieur
- **SDK Android** :
  - Minimum SDK : 24 (Android 7.0 Nougat)
  - Target SDK : 34 (Android 14)
  - Compile SDK : 35 (Android 14L Preview)
- **Gradle** : 8.x

##  Installation

### 1. Cloner le Repository

```bash
git clone <repository-url>
cd singclub
```

### 2. Ouvrir dans Android Studio

1. Ouvrir **Android Studio**
2. Sélectionner **File** > **Open**
3. Naviguer vers le dossier `singclub` et cliquer **OK**
4. Attendre la synchronisation du projet Gradle

### 3. Configurer les Variables Locales

Un fichier `local.properties` est nécessaire avec le chemin du SDK :

```properties
sdk.dir=/path/to/android/sdk
```

### 4. Compiler et Exécuter

```bash
# Compiler le projet
gradlew build

# Exécuter sur un appareil ou émulateur
gradlew installDebug
```

##  Architecture

L'application suit l'architecture MVVM (Model-View-ViewModel) :

### Couches

- **UI Layer** : Activités et adaptateurs Android
- **ViewModel Layer** : Gestion de l'état et logique métier
- **Data Layer** : Room Database et SharedPreferences
- **Utility Layer** : Fonctions utilitaires et helpers

### Technologies d'Architecture

- **Room** : Persistance des données (ORM SQLite)
- **SharedPreferences** : Stockage des préférences utilisateur
- **ViewModel** : Gestion de l'état du cycle de vie
- **LiveData** : Observation réactive des données

##  Fonctionnalités

### 1. Dashboard Principal (MainActivity)
- Vue d'ensemble du club
- Accès rapide aux différentes sections
- Affichage des événements à venir
- Statistiques du club

### 2. Gestion des Membres (MemberListActivity, AddMemberActivity)
- **Lister** tous les membres avec avatars
- **Ajouter** de nouveaux membres avec détails
- **Modifier** les informations des membres
- **Supprimer** des membres
- **Rechercher** et **filtrer** les membres
- Voir le **profil détaillé** (ProfileActivity)

### 3. Gestion des Événements (EventsActivity, AddEventActivity, EventDetailActivity)
- **Créer** de nouveaux événements avec date et heure
- **Consulter** la liste des événements
- **Voir les détails** d'un événement
- **Modifier** ou **supprimer** des événements
- **Intégration calendrier** pour la gestion temporelle
- **Notifications** pour les événements à venir

### 4. Gestion des Finances (FinanceActivity)
- Suivi des dépenses du club
- Suivi des revenus
- Génération de rapports financiers
- Historique des transactions

### 5. Paramètres (SettingsActivity)
- Préférences de l'application
- Gestion des notifications
- Options d'affichage
- À propos de l'application (AboutActivity)

##  Technologies Utilisées

### Framework et Bibliothèques

| Technologie | Version | Utilisation |
|-------------|---------|------------|
| **AndroidX** | Latest | Compatibilité Android moderne |
| **Material Design 3** | Latest | Composants UI modernes |
| **Room** | Latest | Base de données locale |
| **ViewModel** | Latest | Gestion d'état |
| **LiveData** | Latest | Observation réactive |
| **Google Play Services** | 21.1.0 | Localisation GPS |
| **Google Material Components** | Latest | Widgets Material Design |
| **AndroidX Preference** | Latest | Gestion des paramètres |

### Build Tools

- **Gradle KTS** : Configuration du build en Kotlin
- **Android Gradle Plugin** : Plugin de compilation Android

##  Structure du Projet

```
singclub/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml          # Configuration de l'app
│   │   │   ├── java/com/example/singclub/
│   │   │   │   ├── MainActivity.java        # Écran principal
│   │   │   │   ├── MemberListActivity.java  # Liste des membres
│   │   │   │   ├── AddMemberActivity.java   # Ajout membre
│   │   │   │   ├── ProfileActivity.java     # Profil détaillé
│   │   │   │   ├── EventsActivity.java      # Liste événements
│   │   │   │   ├── AddEventActivity.java    # Ajout événement
│   │   │   │   ├── EventDetailActivity.java # Détails événement
│   │   │   │   ├── FinanceActivity.java     # Gestion finances
│   │   │   │   ├── SettingsActivity.java    # Paramètres
│   │   │   │   ├── AboutActivity.java       # À propos
│   │   │   │   ├── SingClubApplication.java # Classe application
│   │   │   │   ├── adapter/                 # Adaptateurs RecyclerView
│   │   │   │   ├── data/                    # Entités et DAO
│   │   │   │   ├── util/                    # Utilitaires
│   │   │   │   └── viewmodel/               # ViewModels
│   │   │   └── res/                         # Ressources
│   │   │       ├── layout/                  # Fichiers XML des layouts
│   │   │       ├── drawable/                # Images vectorielles
│   │   │       ├── values/                  # Chaînes, couleurs, styles
│   │   │       └── ...
│   │   ├── androidTest/
│   │   └── test/
│   ├── build.gradle.kts                     # Configuration Gradle de l'app
│   └── proguard-rules.pro                   # Règles ProGuard/R8
├── gradle/
│   ├── libs.versions.toml                   # Versions des dépendances
│   └── wrapper/
├── build.gradle.kts                         # Configuration Gradle du projet
├── settings.gradle.kts                      # Configuration des modules
├── gradle.properties                        # Propriétés Gradle
├── local.properties                         # Propriétés locales (SDK)
└── README.md                                # Ce fichier
```

##  Permissions

L'application demande les permissions suivantes :

```xml
<!-- Localisation -->
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />

<!-- Notifications -->
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
<uses-permission android:name="android.permission.VIBRATE" />
<uses-permission android:name="android.permission.WAKE_LOCK" />

<!-- Calendrier -->
<uses-permission android:name="android.permission.READ_CALENDAR" />
<uses-permission android:name="android.permission.WRITE_CALENDAR" />
```

**Note** : L'application demande les permissions au runtime selon les requirements Android 6.0+ (API 23+).

##  Design et Thème

### Palette de Couleurs

| Couleur | Hex Code | Utilisation |
|---------|----------|------------|
| Primary (Rose Corail) | #FF6B9D | Boutons, toolbar principale |
| Primary Dark (Rose Magenta) | #E91E63 | États enfoncés |
| Primary Light (Rose Poudré) | #FFB3D1 | Arrière-plans légers |
| Accent (Turquoise) | #4ECDC4 | Accents, bordures |
| Secondary (Jaune Doré) | #FFD93D | Éléments secondaires |
| Background | #FAFAFA | Fond d'écran |

### Fonctionnalités de Design

- **Dégradés Artistiques** : Dégradés du rose au turquoise sur toolbar
- **Élévations et Ombres** : Cartes avec ombres douces (12dp)
- **Animations** : Transitions fluides entre les écrans
- **Coins Arrondis** : Rayon de 20dp pour les cartes, 16dp pour boutons
- **Mode Sombre** : Adaptation automatique aux préférences système

Pour plus de détails sur les améliorations de design, consultez `DESIGN_IMPROVEMENTS.md`.

##  Démarrage Rapide

### Pour les Développeurs

1. **Créer un nouvel événement** :
   ```java
   // Dans EventsActivity ou AddEventActivity
   Event event = new Event("Concert Printemps", "2024-05-15", "19:00");
   viewModel.addEvent(event);
   ```

2. **Ajouter un membre** :
   ```java
   // Dans AddMemberActivity
   Member member = new Member("Alice Dupont", "alice@email.com");
   viewModel.addMember(member);
   ```

3. **Accéder aux finances** :
   ```java
   // Dans FinanceActivity
   viewModel.getFinances().observe(this, finances -> {
       // Afficher les finances
   });
   ```

##  Tests

```bash
# Exécuter les tests unitaires
gradlew test

# Exécuter les tests d'instrumentation
gradlew connectedAndroidTest
```

##  Convention de Code

- **Langage** : Français pour les commentaires et les noms dans les ressources
- **Style** : Suivre les guidelines Android officiales
- **Nommage** :
  - Classes : PascalCase (ex: `MainActivity`)
  - Variables : camelCase (ex: `memberList`)
  - Constantes : UPPER_SNAKE_CASE (ex: `MAX_MEMBERS`)

##  Débogage

### Logs

L'application utilise le système de logs Android standard :

```java
Log.d("SingClub", "Message de débogage");
Log.e("SingClub", "Erreur", exception);
```

Visualiser les logs dans Android Studio :
```bash
gradlew logcat
```

### Émulateur

Pour un meilleur performance de débogage, utiliser l'émulateur avec accélération :
- Intel HAXM (pour processeurs Intel)
- AMD Hypervisor (pour processeurs AMD)

##  Contribution

Les contributions sont bienvenues ! Pour contribuer :

1. **Fork** le repository
2. **Créer une branche** : `git checkout -b feature/ma-fonctionnalite`
3. **Commits** : `git commit -am 'Ajouter ma fonctionnalité'`
4. **Push** : `git push origin feature/ma-fonctionnalite`
5. **Pull Request** : Ouvrir une PR sur le repository principal

### Guidelines de Contribution

- Respecter le style de code existant
- Ajouter des tests pour les nouvelles fonctionnalités
- Mettre à jour la documentation
- Utiliser des messages de commit descriptifs

##  Licence

Ce projet est soumis à une licence [À définir]. Consultez le fichier `LICENSE` pour les détails.

##  Support et Contact

Pour les questions, bug reports ou suggestions :
- **Issues** : Ouvrir une issue GitHub
- **Email** : [À définir]
- **Discord** : [À définir]

##  Changelog

### Version 1.0
-  Lancement initial
-  Gestion complète des membres
- Gestion complète des événements
-  Gestion des finances
-  Design moderne avec Material Design 3
-  Support du mode sombre
-  Intégration localisation GPS
-  Notifications push

## Ressources Utiles

- [Documentation Android](https://developer.android.com/)
- [Material Design 3 Guidelines](https://m3.material.io/)
- [Room Database Guide](https://developer.android.com/training/data-storage/room)
- [ViewModel Architecture Components](https://developer.android.com/topic/libraries/architecture/viewmodel)

---


