# AutoLoc Pro — Gestion d'une agence de location de véhicules

Application **console en Java** qui gère une agence de location de véhicules multi-catégories (voitures, motos, utilitaires, véhicules de luxe avec chauffeur optionnel) pour des clients particuliers ou des entreprises.

Le projet est réalisé dans le cadre d'un module de **programmation orientée objet** (Java 1, Efrei, 2026-2027). Il illustre l'encapsulation, l'héritage, le polymorphisme, les classes abstraites et les interfaces sur un cas concret.

---

## Sommaire

1. [Fonctionnalités](#fonctionnalités)
2. [Technologies](#technologies)
3. [Architecture du projet](#architecture-du-projet)
4. [Modèle objet](#modèle-objet)
5. [Règles métier](#règles-métier)
6. [Notions de POO illustrées](#notions-de-poo-illustrées)
7. [Installation et lancement](#installation-et-lancement)
8. [Utilisation](#utilisation)
9. [Tests](#tests)
10. [Documentation Javadoc](#documentation-javadoc)
11. [Choix de conception](#choix-de-conception)
12. [Limites connues](#limites-connues)
13. [Difficultés rencontrées](#difficultés-rencontrées)
14. [Répartition des tâches](#répartition-des-tâches)
15. [Auteurs](#auteurs)

---

## Fonctionnalités

Fonctionnalités accessibles depuis le **menu interactif** :

- Gérer le **catalogue des véhicules** : ajout (avec refus des doublons d'immatriculation), affichage de la flotte complète, des véhicules disponibles et d'un catalogue regroupé par catégorie.
- Gérer les **clients** (particuliers et entreprises) avec détection des doublons sur le numéro de permis.
- Créer des **contrats de location** reliant un client, un véhicule et une période, avec refus si le véhicule n'est pas disponible.
- **Retourner un véhicule** : clôture du contrat en cours et remise du véhicule à l'état disponible.
- Détecter les véhicules à **entretenir** selon le kilométrage et **effectuer l'entretien** d'un véhicule.
- Produire des **statistiques** : chiffre d'affaires (contrats clôturés), taux d'occupation et nombre de véhicules à réviser.
- **Menu robuste** : toute saisie invalide (texte à la place d'un nombre, valeur hors limites, champ vide) est redemandée sans faire planter le programme.

Fonctionnalités présentes dans le **code métier** (`AgenceLocation`, modèle) mais non reliées au menu, utilisées dans les programmes de test :

- **Calcul du tarif** selon la catégorie du véhicule, la durée, le chauffeur éventuel et la remise du client (appliqué automatiquement à la création et à l'affichage d'un contrat).
- **Historique des contrats** d'un client (`afficherHistoriqueClient`).
- **Comptage des véhicules par catégorie** (`compterVehiculesParCategorie`).
- **Assurance** d'un véhicule : calcul de la prime et souscription avec franchise (`Assurable`).
- **Planification de l'entretien** : choix du prochain seuil kilométrique (`planifierEntretien`).

## Technologies

| Élément | Détail |
|---|---|
| Langage | Java 17 ou supérieur |
| IDE | IntelliJ IDEA |
| Interface | Console (`Scanner`) |
| Dépendances externes | Aucune (pas de JUnit : les tests sont des programmes `main`) |
| Versionnement | Git / GitHub |

## Architecture du projet

```
.
├── src/
│   ├── vehicules/
│   │   ├── Vehicule.java          classe abstraite, racine de la hiérarchie
│   │   ├── Voiture.java
│   │   ├── Moto.java
│   │   ├── Utilitaire.java
│   │   ├── VehiculeLuxe.java      hérite de Voiture
│   │   └── EtatVehicule.java      énumération (DISPONIBLE, LOUE, EN_MAINTENANCE)
│   ├── interfaces/
│   │   ├── Assurable.java
│   │   ├── Maintenable.java
│   │   └── Reservable.java
│   ├── clients/
│   │   ├── Client.java
│   │   ├── Particulier.java       hérite de Client
│   │   └── Entreprise.java        hérite de Client
│   ├── location/
│   │   ├── ContratLocation.java
│   │   └── AgenceLocation.java    classe de gestion centrale
│   ├── app/
│   │   └── MenuPrincipal.java     point d'entrée (méthode main)
│   └── test/
│       ├── TestVehicules.java
│       ├── TestClients.java
│       └── TestAgence.java
├── .gitignore                     ignore .idea et out/
└── README.md
```

| Package | Rôle |
|---|---|
| `vehicules` | Modèle des véhicules et de leur état |
| `interfaces` | Comportements transversaux (assurance, entretien, réservation) |
| `clients` | Modèle des clients et de leurs remises |
| `location` | Contrats et logique métier de l'agence |
| `app` | Interface utilisateur console et jeu de données de démonstration |
| `test` | Programmes de test par domaine |

## Modèle objet

### Hiérarchie des véhicules

```
                 «abstract» Vehicule
           (implements Assurable, Reservable)
                 /        |         \
            Voiture      Moto     Utilitaire
       (Maintenable) (Maintenable) (Maintenable)
               |
         VehiculeLuxe
```

`VehiculeLuxe` hérite de `Voiture` et récupère donc l'implémentation de `Maintenable`.

### Hiérarchie des clients

```
          Client
         /      \
 Particulier   Entreprise
```

### Relations principales

| Relation | Type | Signification |
|---|---|---|
| `Voiture`, `Moto`, `Utilitaire` → `Vehicule` | Héritage | Chaque catégorie est un véhicule |
| `VehiculeLuxe` → `Voiture` | Héritage (2 niveaux) | Spécialisation haut de gamme |
| `Particulier`, `Entreprise` → `Client` | Héritage | Deux profils de client |
| `Vehicule` implémente `Assurable`, `Reservable` | Interface | Tout véhicule peut être assuré et réservé |
| `Voiture`, `Moto`, `Utilitaire` implémentent `Maintenable` | Interface | Les catégories concrètes nécessitent un entretien |
| `ContratLocation` → `Client`, `Vehicule` | Association | Relie un client à un véhicule |
| `AgenceLocation` → `Vehicule[]`, `Client[]`, `ContratLocation[]` | Agrégation | Gère les collections métier |
| `Vehicule` → `EtatVehicule` | Association | Cycle de vie du véhicule |
| `Vehicule` → `Client` | Association | Client ayant réservé le véhicule (réservation en cours) |

### Les trois interfaces

| Interface | Méthodes | Constante | Implémentée par |
|---|---|---|---|
| `Assurable` | `calculerPrimeAssurance()`, `estAssure()`, `souscrireAssurance(double)` | `TAUX_BASE_ASSURANCE = 0.03` | `Vehicule` |
| `Maintenable` | `planifierEntretien(int)`, `necessiteEntretien()`, `effectuerEntretien()` | `KM_ENTRE_ENTRETIENS = 10000` | `Voiture`, `Moto`, `Utilitaire` |
| `Reservable` | `estDisponiblePourReservation()`, `reserver(Client, int)`, `libererReservation()` | — | `Vehicule` |

## Règles métier

### Tarif de location (avant remise)

| Catégorie | Règle |
|---|---|
| Voiture | tarif × jours, **-10 %** si la durée est de 7 jours ou plus |
| Moto | tarif × jours (pas de remise) |
| Utilitaire | tarif × jours **+ 20 EUR** de frais fixes |
| Véhicule de luxe | tarif Voiture (remise de 10 % incluse dès 7 jours) **× 1,5**, puis **+ 80 EUR × jours** si chauffeur inclus |

### Remise client

Le montant d'un contrat est `tarif de location × (1 - remise du client)`.

| Client | Remise |
|---|---|
| Client de base (`Client`) | 0 % |
| Particulier assuré depuis plus d'un an | 5 % |
| Particulier assuré depuis moins d'un an | 0 % |
| Entreprise | 10 % |

### Assurance, entretien et réservation

- **Assurance** : la prime journalière vaut `0,03 × tarif journalier` ; la souscription mémorise la franchise, marque le véhicule comme assuré et journalise l'action. La prime n'est pas ajoutée au montant du contrat.
- **Entretien** : un véhicule nécessite un entretien lorsque `kilométrage ≥ kmProchainEntretien` (10 000 km au départ). L'entretien passe le véhicule en maintenance, le journalise, fixe le prochain seuil à `kilométrage + 10 000` puis le remet disponible.
- **Réservation** : seul un véhicule `DISPONIBLE` peut être loué. Un véhicule `LOUE` ou `EN_MAINTENANCE` est refusé avec un message. La création d'un `ContratLocation` réserve le véhicule (il passe à `LOUE`, avec le client et la durée mémorisés) et la clôture du contrat le libère.
- **Chiffre d'affaires** : seuls les contrats clôturés sont comptabilisés.
- **Égalité** : deux véhicules sont égaux s'ils sont de la même classe et ont la même immatriculation ; deux clients sont égaux s'ils ont le même numéro de permis (même entre un `Client` et une sous-classe).

## Notions de POO illustrées

| Notion | Où la voir dans le code |
|---|---|
| Constructeurs (défaut, initialisation, copie) | `Vehicule` et ses sous-classes, `Client` et ses sous-classes |
| Encapsulation et accesseurs | `Vehicule`, `Client`, `ContratLocation`, `AgenceLocation` |
| Validation dans les setters | `Vehicule.setKilometrage()` et `Vehicule.setTarif()` (valeurs négatives refusées) |
| Copie profonde | `VehiculeLuxe` (tableau d'options copié) |
| Attributs et méthodes `static` | Compteurs de véhicules et de clients, constante `DEVISE` |
| Redéfinition (`toString`, `equals`, `hashCode`) | `Vehicule`, `Client` (`toString` aussi dans les sous-classes et `ContratLocation`) |
| Héritage et `super(...)` | `Voiture`, `Moto`, `Utilitaire`, `VehiculeLuxe`, `Particulier`, `Entreprise` |
| Polymorphisme | `calculerTarifLocation()`, `calculerRemise()`, `toString()` sur des tableaux de `Vehicule` et `Client` |
| `instanceof` et downcast | `AgenceLocation`, `TestVehicules`, `TestClients` |
| Classe et méthodes abstraites | `Vehicule` (`calculerTarifLocation`, `getCategorie`) |
| Interfaces et constantes d'interface | `Assurable`, `Maintenable`, `Reservable` |
| Énumération | `EtatVehicule` |

## Installation et lancement

### Prérequis

- JDK 17 ou supérieur
- IntelliJ IDEA (recommandé) ou un terminal

### Avec IntelliJ IDEA

1. Cloner le dépôt : `git clone https://github.com/raphaelnabi07/Agence-Location-Java.git`
2. `File > Open` et sélectionner le dossier du projet.
3. Clic droit sur `src` puis `Mark Directory as > Sources Root`.
4. Vérifier que le JDK du projet est en version 17 ou supérieure.
5. Lancer `app.MenuPrincipal`.

### En ligne de commande

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out app.MenuPrincipal
```

La commande `find` nécessite un terminal Unix (Linux, macOS, Git Bash). Sous Windows, si les accents s'affichent mal, passer la console en UTF-8 avec `chcp 65001`.

## Utilisation

Au démarrage, un jeu de données de démonstration est chargé et affiché : 2 clients et 5 véhicules.

| Clients | Permis | Remise |
|---|---|---|
| Marie Dupont (particulier, assurée depuis plus d'un an) | `P001` | 5 % |
| Paul Martin (entreprise TransExpress) | `P002` | 10 % |

| Véhicule | Immatriculation | Particularité |
|---|---|---|
| Peugeot 308 (voiture) | `AA-111-BB` | — |
| Yamaha MT-07 (moto) | `AA-222-BB` | — |
| Renault Master (utilitaire) | `AA-333-BB` | — |
| Mercedes Classe S (véhicule de luxe) | `AA-444-BB` | chauffeur inclus, options WiFi et Bar |
| Toyota Yaris (voiture) | `AA-555-BB` | 12 000 km : a dépassé le seuil d'entretien |

```
========== AUTOLOC PRO ==========
1. Ajouter un véhicule
2. Ajouter un client
3. Louer un véhicule
4. Retourner un véhicule
5. Afficher la flotte complète
6. Afficher les véhicules disponibles
7. Afficher les véhicules à entretenir
8. Effectuer l'entretien d'un véhicule
9. Afficher les statistiques de l'agence
10. Afficher le catalogue par catégorie
0. Quitter
```

Contrôles de saisie du menu : nombre de places entre 1 et 9, cylindrée entre 50 et 3000 cm3, année de naissance entre 1900 et 2010, jour de début et durée de location entre 1 et 365. Le jour de début est un numéro de jour dans l'année. Les messages `Constructeur ... appelé` s'affichent dans la console à chaque création d'objet.

L'agence du menu a une capacité de 50 véhicules, 50 clients et 100 contrats.

## Tests

Les programmes du package `test` s'exécutent indépendamment. Ce sont des programmes `main` (sans JUnit). `TestVehicules` et `TestClients` affichent chaque vérification en vert (`[OK - VALIDE]`) ou en rouge (`[ECHEC]`) ; `TestAgence` déroule un scénario dont les affichages sont à lire.

| Classe | Contenu |
|---|---|
| `TestVehicules` | Constructeurs (défaut, initialisation, copie), protection des setters contre les valeurs négatives, `equals` et compteur statique, flotte polymorphe (tarif sur 7 jours et prime d'assurance strictement positifs), downcasts `Moto` et `Utilitaire`, souscription d'assurance, entretien, copie profonde des options de `VehiculeLuxe` |
| `TestClients` | Constructeurs, copie, âge, `equals` et `hashCode`, compteur statique, remises polymorphes, downcast `Entreprise` |
| `TestAgence` | Scénario complet : ajout avec refus des doublons, location, refus d'une double location, entretien, retour, statistiques, historique |

```bash
java -cp out test.TestVehicules
java -cp out test.TestClients
java -cp out test.TestAgence
```

`TestVehicules` demande au démarrage de saisir au clavier une marque et un modèle. Les codes couleur ANSI peuvent ne pas s'afficher dans certaines consoles Windows.

Les fichiers de test ont été écrits au fil des étapes, en parallèle des commits de chaque partie du code.

**Scénario de recette manuel du menu** : affichage des données de démonstration, ajout d'un véhicule et d'un client, location, disparition du véhicule loué des disponibles, entretien, retour, statistiques, catalogue, refus de location d'un véhicule déjà loué, saisie invalide et sortie propre.

## Documentation Javadoc

La Javadoc n'est pas versionnée dans le dépôt. Pour la générer depuis la racine du projet :

```bash
javadoc -encoding UTF-8 -d docs -sourcepath src app clients interfaces location test vehicules
```

Ouvrir ensuite `docs/index.html` dans un navigateur. Dans IntelliJ : `Tools > Generate JavaDoc`.

## Choix de conception

- **Tableaux à capacité fixe** dans `AgenceLocation` (version de base), avec des compteurs d'éléments. Le remplacement par des `ArrayList` est une évolution possible.
- **Traces de constructeurs** : chaque constructeur affiche un message (`Constructeur ... appelé`) pour visualiser l'ordre d'appel. Elles restent actives dans les tests comme dans le menu.
- **Validations sans exceptions** : dans `Vehicule`, `setKilometrage` et `setTarif` ignorent une valeur négative et affichent un message d'erreur. Seul le constructeur de copie de `Vehicule` lève une `IllegalArgumentException` (véhicule à copier `null`).
- **Séparation menu et logique** : `MenuPrincipal` gère la saisie et l'orchestration, la logique métier est dans `AgenceLocation`, `ContratLocation` et le modèle.
- **Saisies sécurisées** : lecture des entiers avec `hasNextInt()`, des décimaux avec `hasNextDouble()` (le séparateur accepté dépend de la locale du système, la virgule en locale française), texte non vide, réponses o/n, boucle de redemande en cas d'erreur.
- **Constructeur de copie protégé** dans `Vehicule` (classe abstraite).
- **`Maintenable` dans les classes concrètes** : `Voiture`, `Moto` et `Utilitaire` implémentent chacune l'interface avec leur propre seuil `kmProchainEntretien` ; `VehiculeLuxe` en hérite via `Voiture`.
- **Réservation portée par le contrat** : le constructeur de `ContratLocation` appelle `reserver(...)` sur le véhicule et `cloturerContrat()` appelle `libererReservation()`.
- **Dates simplifiées** : le début d'un contrat est un entier (jour de l'année).

## Limites connues

- L'entretien depuis le menu ne vérifie pas l'état du véhicule : entretenir un véhicule loué le remet à l'état disponible.
- L'historique d'un client, le comptage par catégorie, la souscription d'assurance et la planification de l'entretien existent dans le code mais n'ont pas d'entrée dans le menu.
- `ContratLocation` ne redéfinit pas `equals` ni `hashCode`.
- Les constructeurs et les autres setters (`Vehicule` et `Client`) ne valident pas leurs valeurs, et les constructeurs de copie des sous-classes ne testent pas la valeur `null`.
- Le constructeur de copie de `Vehicule` ne recopie pas la réservation en cours.
- La Javadoc n'est pas générée dans le dépôt.

## Difficultés rencontrées

- **Travail en parallèle sur Git** : à trois sur le même dépôt, plusieurs fusions ont été nécessaires et les dossiers `.idea` et `out/` avaient été suivis par erreur avant d'être ajoutés au `.gitignore`.
- **Passage de `Vehicule` en classe abstraite** : l'ajout de `calculerTarifLocation` et `getCategorie` a obligé à adapter toutes les sous-classes, les constructeurs et les tests.
- **Hiérarchie à deux niveaux** : `VehiculeLuxe` réutilise le tarif de `Voiture` (remise de 7 jours) avant d'appliquer le coefficient 1,5 et le supplément chauffeur.
- **Égalité** : choisir ce qui rend deux véhicules, deux clients ou un client et une de ses sous-classes « égaux » (immatriculation, numéro de permis) et la cohérence avec `hashCode`.
- **Saisies au clavier** : éviter les plantages et les boucles infinies avec `Scanner` (nettoyage du retour à la ligne après `nextInt`, redemande en cas de saisie invalide).

## Répartition des tâches

| Membre | Réalisations |
|---|---|
| Raphaël Nabi | Package `vehicules` (`Vehicule`, `Voiture`, `Moto`, `Utilitaire`, `VehiculeLuxe`, `EtatVehicule`), interfaces `Maintenable` et `Reservable`, package `location` (`ContratLocation`, `AgenceLocation`), implémentation de `Assurable` et `Reservable` dans `Vehicule` |
| Bimen Ishak | Package `clients` (`Client`, `Particulier`, `Entreprise`), interface `Assurable`, implémentation de `Maintenable` dans les classes filles (`Voiture`, `Moto`, `Utilitaire`), menu principal (`MenuPrincipal`) et jeu de données de test |
| Alexandre LAFAGE--LANDRY | Rédaction de tous les fichiers de test (`TestVehicules`, `TestClients`, `TestAgence`), pour chaque partie du code, en parallèle des commits de l'équipe |

## Auteurs

| Membre | GitHub |
|---|---|
| Raphaël Nabi | [@raphaelnabi07](https://github.com/raphaelnabi07) |
| Bimen Ishak | [@bimen-ishak](https://github.com/bimen-ishak) |
| Alexandre LAFAGE--LANDRY | [@Alexandre34420](https://github.com/Alexandre34420) |

Dépôt : [Agence-Location-Java](https://github.com/raphaelnabi07/Agence-Location-Java)

Module Java 1 — Programmation orientée objet, enseignant : Mohamed Hamidi — Efrei, 2026-2027.
