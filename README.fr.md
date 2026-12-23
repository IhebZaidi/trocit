<p align="center"><img src="assets/trocit-logo.png" width="420" alt="Trocit"></p>

<p align="center"><a href="README.md">English</a> | <b>Français</b></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8-1f6f63" alt="Java">
  <img src="https://img.shields.io/badge/JavaFX-desktop-1f6f63" alt="JavaFX">
  <img src="https://img.shields.io/badge/MySQL-database-1f6f63" alt="MySQL">
  <img src="https://img.shields.io/badge/ESPRIT-team%20project-8b1a1a" alt="ESPRIT">
</p>

Trocit est une application de bureau pour échanger des objets au lieu de les acheter. Elle propose aussi des communautés, des dons, des livraisons et des expertises. Une équipe de six l'a réalisée à ESPRIT en 2022–2023.

La version mobile est dans [TrocMobile](https://github.com/IhebZaidi/TrocMobile).

## Fonctionnalités

| Module | Ce qu'il fait |
|---|---|
| **Utilisateurs** | Inscription, connexion, profil, mot de passe oublié avec un code, et portefeuille de jetons |
| **Offres** | Publier une offre, la classer dans une catégorie et voir des recommandations |
| **Trocs et livraisons** | Enregistrer un troc, prévoir sa livraison et la voir sur une carte avec la météo |
| **Communautés** | Créer des communautés et des clubs, les rejoindre et les noter |
| **Dons** | Associations, dons et cagnottes, avec paiement par carte |
| **Expertises** | Demander une expertise et exporter le rapport en PDF avec un QR code |

Chaque module a des écrans pour les utilisateurs et des écrans pour les administrateurs.

## Comment c'est construit

```mermaid
flowchart LR
    A["Écrans<br/>gui, views"] --> B["Contrôleurs<br/>controller"]
    B --> C["Services<br/>services"]
    C --> D[("MySQL")]
    C --> E["E-mail, SMS,<br/>paiement par carte"]
    B --> F["PDF et<br/>QR code"]
```

1. Un **écran** est un fichier FXML. Il affiche les données et les boutons.
2. Son **contrôleur** lit ce que l'utilisateur écrit et réagit aux clics.
3. Un **service** applique les règles, puis lit ou écrit dans la base de données.

| Dossier | Contenu |
|---|---|
| `gui/`, `views/`, `css/`, `img/` | Écrans, styles et images |
| `controller/` | Un contrôleur pour chaque écran |
| `models/` | Utilisateur, offre, troc, livraison, club, don et autres |
| `interfaces/`, `services/` | Règles métier et requêtes vers la base |
| `utilities/` | Connexion à la base, SMS, météo |
| `modules/` | Version d'origine de chaque module, avant leur réunion |

## Bibliothèques

JavaFX, JDBC pour MySQL, JavaMail (e-mail), Twilio (SMS), Stripe (paiement par carte), iText (PDF), ZXing (QR code) et ControlsFX (notifications).

## Lancer le projet

Il faut Java 8 avec JavaFX, MySQL, et NetBeans ou un autre éditeur Java.

1. Téléchargez le projet :
   ```bash
   git clone https://github.com/IhebZaidi/trocit.git
   ```
2. Créez une base MySQL nommée `trocit3`. La connexion est réglée dans `utilities/Connexion.java`.
3. Ouvrez le dossier dans votre éditeur et ajoutez les bibliothèques ci-dessus.
4. Définissez les variables d'environnement ci-dessous, puis lancez `gui/NewFXMain.java`.

Le dépôt contient seulement les tables du module communauté, dans `modules/communaute/trocit (3).sql`. Créez les autres tables à partir des classes de `models/`.

### Variables d'environnement

Aucun mot de passe n'est écrit dans le code. Reprenez les noms du fichier `.env.example` et donnez-leur vos propres valeurs.

| Variable | Utilisation |
|---|---|
| `TROCIT_MAIL_USER`, `TROCIT_MAIL_PASSWORD` | Envoi des e-mails |
| `TWILIO_ACCOUNT_SID`, `TWILIO_AUTH_TOKEN` | Envoi des SMS |
| `STRIPE_SECRET_KEY` | Paiement par carte, avec une clé de test |
| `WEATHER_API_KEY` | Météo pour les livraisons |

## À propos du projet

C'est un projet étudiant. Il montre notre travail en équipe et n'est pas prêt pour de vrais utilisateurs.
