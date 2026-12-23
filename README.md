<p align="center"><img src="assets/trocit-logo.png" width="420" alt="Trocit"></p>

<p align="center"><b>English</b> | <a href="README.fr.md">Français</a></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8-1f6f63" alt="Java">
  <img src="https://img.shields.io/badge/JavaFX-desktop-1f6f63" alt="JavaFX">
  <img src="https://img.shields.io/badge/MySQL-database-1f6f63" alt="MySQL">
  <img src="https://img.shields.io/badge/ESPRIT-team%20project-8b1a1a" alt="ESPRIT">
</p>

Trocit is a desktop application where people swap goods instead of buying them. It also has communities, donations, deliveries and expert reviews. A team of six built it at ESPRIT in 2022–2023.

The mobile version is in [TrocMobile](https://github.com/IhebZaidi/TrocMobile).

## Features

| Module | What it does |
|---|---|
| **Users** | Sign up, sign in, profile, password reset by code, and a wallet with tokens |
| **Offers** | Publish an offer, sort it into a category, and see recommendations |
| **Swaps and deliveries** | Record a swap, plan its delivery, and see it on a map with the weather |
| **Communities** | Create communities and clubs, join them, and rate them |
| **Donations** | Associations, donations and shared money pots, with card payment |
| **Expert reviews** | Ask for an expert review and export the report to PDF with a QR code |

Each module has screens for users and screens for administrators.

## How it is built

```mermaid
flowchart LR
    A["Screens<br/>gui, views"] --> B["Controllers<br/>controller"]
    B --> C["Services<br/>services"]
    C --> D[("MySQL")]
    C --> E["Email, SMS,<br/>card payment"]
    B --> F["PDF and<br/>QR code"]
```

1. A **screen** is an FXML file. It shows data and buttons.
2. Its **controller** reads what the user types and reacts to clicks.
3. A **service** applies the rules and reads or writes in the database.

| Folder | Content |
|---|---|
| `gui/`, `views/`, `css/`, `img/` | Screens, styles and images |
| `controller/` | One controller for each screen |
| `models/` | User, offer, swap, delivery, club, donation and others |
| `interfaces/`, `services/` | Business rules and database queries |
| `utilities/` | Database connection, SMS, weather |
| `modules/` | Original version of each module, before they were put together |

## Libraries

JavaFX, JDBC for MySQL, JavaMail (email), Twilio (SMS), Stripe (card payment), iText (PDF), ZXing (QR code) and ControlsFX (notifications).

## Run the project

You need Java 8 with JavaFX, MySQL, and NetBeans or another Java editor.

1. Clone the project:
   ```bash
   git clone https://github.com/IhebZaidi/trocit.git
   ```
2. Create a MySQL database named `trocit3`. The connection is set in `utilities/Connexion.java`.
3. Open the folder in your editor and add the libraries listed above.
4. Set the environment variables below, then run `gui/NewFXMain.java`.

The repository has the tables of the community module only, in `modules/communaute/trocit (3).sql`. Create the other tables from the classes in `models/`.

### Environment variables

No password is stored in the code. Copy the names from `.env.example` and give them your own values.

| Variable | Used for |
|---|---|
| `TROCIT_MAIL_USER`, `TROCIT_MAIL_PASSWORD` | Sending emails |
| `TWILIO_ACCOUNT_SID`, `TWILIO_AUTH_TOKEN` | Sending SMS |
| `STRIPE_SECRET_KEY` | Card payment, with a test key |
| `WEATHER_API_KEY` | Weather for deliveries |

## About this project

This is a student project. It shows how we worked as a team, and it is not ready for real users.
