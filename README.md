# Français

# BetaChecker

<p align="center">
  <a href="https://github.com/AlbatrozX/BetaChecker/releases/latest"><img src="https://img.shields.io/github/v/release/AlbatrozX/BetaChecker?style=for-the-badge&color=89b4fa&labelColor=1e1e2e&label=Derni%C3%A8re%20version" alt="Dernière version" /></a>
  <a href="https://github.com/AlbatrozX/BetaChecker/releases"><img src="https://img.shields.io/github/downloads/AlbatrozX/BetaChecker/total?style=for-the-badge&color=a6da95&labelColor=1e1e2e&label=T%C3%A9l%C3%A9chargements" alt="Téléchargements" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/licence-MIT-f9e2af?style=for-the-badge&labelColor=1e1e2e" alt="Licence MIT" /></a>
</p>

![BetaChecker](preview-fr.png)

## Télécharger l'APK

[![Build](https://github.com/AlbatrozX/BetaChecker/actions/workflows/build.yml/badge.svg)](https://github.com/AlbatrozX/BetaChecker/actions/workflows/build.yml) [![Dernière version](https://img.shields.io/github/v/release/AlbatrozX/BetaChecker?label=Version&color=89b4fa&labelColor=1e1e2e)](https://github.com/AlbatrozX/BetaChecker/releases/latest)

**[⬇ Télécharger BetaChecker (APK)](https://github.com/AlbatrozX/BetaChecker/releases/latest)** · [Page vitrine](https://albatrozx.github.io/BetaChecker/) · [Sécurité](SECURITY.md) · [Changelog](CHANGELOG.md) · [Contribuer](CONTRIBUTING.md)

🇫🇷 FR — Français · [🌐 EN — English](#english)

Ouvre la page bêta Google Play d'une application, en Custom Tab du navigateur, sans aucune permission.

🇫🇷 FR — Page vitrine : https://albatrozx.github.io/BetaChecker/

## À quoi ça sert ?

Beaucoup d'applications ont un programme bêta sur Google Play, mais le lien
d'inscription (`https://play.google.com/apps/testing/<package>`) est presque
invisible. BetaChecker le construit pour vous et l'ouvre.

## Utilisation

L'application est **invisible totalement** : aucune icône au lanceur.
Depuis le Play Store, ouvrez la fiche d'une application, touchez
**Partager**, puis **« Vérifier la bêta »**. La page bêta s'ouvre en **Custom Tab** du
navigateur, avec votre session Google habituelle. Elle fonctionne aussi depuis un texte sélectionné
(**« Vérifier la bêta »** dans le menu de sélection).

La page ne s'ouvre pas dans le Play Store : celui-ci intercepte parfois les
liens de test et affiche une erreur ou « programme fermé » alors que la page
web fonctionne. Le Custom Tab profite de la session Google du navigateur,
donc la connexion fonctionne, et le retour ramène à l'application d'origine.
Aucun arrière-plan : dès qu'on quitte, le processus s'arrête.

## Si la page dit « fermé » ou « complet »

Le programme peut quand même exister :

- capacité maximale de testeurs atteinte ;
- test fermé réservé à certains comptes (liste d'e-mails, groupe) ;
- pays ou appareil non éligible ;
- programme pas encore ouvert, ou déjà terminé.

BetaChecker ne peut pas contourner ces limites : seul le développeur de
l'application décide qui entre dans sa bêta.

## Confidentialité

- **Aucune permission**, pas même `INTERNET` : c'est le navigateur qui affiche la page.
- Aucun compte, aucun suivi, aucune donnée envoyée ni conservée.
- Aucun service, aucun arrière-plan.

## Technique

- Kotlin, Android 8.0+ (API 26), cible API 35.
- Partage `text/plain` + sélection de texte (`PROCESS_TEXT`).
- Aucun lanceur, aucun service : activité de partage invisible qui ouvre un Custom Tab puis se ferme.

## Crédits

Inspiré de l'ancien *App Public Beta Checker* de Said Tahsin Dane
(dernière mise à jour en 2018), réécrit de zéro.

Préparé avec l'aide d'une IA et testé par moi-même.

## Licence

MIT — voir [LICENSE](LICENSE). Copyright (c) 2026 Lucas Soboul (AlbatrozX).

Licence MIT au nom de Lucas Soboul (AlbatrozX) : réécriture de zéro, aucun code de l'application d'origine repris, donc aucune licence d'origine ne s'impose ; crédit à Said Tahsin Dane pour l'idée d'origine.

---

# English

# BetaChecker

<p align="center">
  <a href="https://github.com/AlbatrozX/BetaChecker/releases/latest"><img src="https://img.shields.io/github/v/release/AlbatrozX/BetaChecker?style=for-the-badge&color=89b4fa&labelColor=1e1e2e" alt="Latest release" /></a>
  <a href="https://github.com/AlbatrozX/BetaChecker/releases"><img src="https://img.shields.io/github/downloads/AlbatrozX/BetaChecker/total?style=for-the-badge&color=a6da95&labelColor=1e1e2e" alt="Downloads" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-f9e2af?style=for-the-badge&labelColor=1e1e2e" alt="MIT license" /></a>
</p>

![BetaChecker](preview-en.png)

## Download the APK

[![Build](https://github.com/AlbatrozX/BetaChecker/actions/workflows/build.yml/badge.svg)](https://github.com/AlbatrozX/BetaChecker/actions/workflows/build.yml) [![Latest release](https://img.shields.io/github/v/release/AlbatrozX/BetaChecker?label=Release&color=89b4fa&labelColor=1e1e2e)](https://github.com/AlbatrozX/BetaChecker/releases/latest)

**[⬇ Download BetaChecker (APK)](https://github.com/AlbatrozX/BetaChecker/releases/latest)** · [Showcase page](https://albatrozx.github.io/BetaChecker/?lang=en) · [Security](SECURITY.md) · [Changelog](CHANGELOG.md) · [Contributing](CONTRIBUTING.md)

🌐 EN — English · [🇫🇷 FR — Français](README.md)

Opens an app's Google Play beta page, in a browser Custom Tab, with no permissions at all.

🌐 EN — Project page: https://albatrozx.github.io/BetaChecker/?lang=en

## What is it for?

Many apps run a beta program on Google Play, but the opt-in link
(`https://play.google.com/apps/testing/<package>`) is almost invisible.
BetaChecker builds it for you and opens it.

## Usage

The app is **fully invisible**: no launcher icon.
From the Play Store, open an app's listing, tap **Share**, then
**“Check beta”**. The beta page opens in a browser **Custom Tab**,
with your usual Google session. It also works from
selected text (**“Check beta”** in the selection menu).

The page does not open in the Play Store: the
Play Store sometimes intercepts testing links and shows an error or
“program closed” while the web page works.

The Custom Tab uses the browser's Google session, so sign-in works, and
going back returns to the original app. No background activity: leaving
stops the process.

## If the page says “closed” or “full”

The program may still exist:

- maximum tester capacity reached;
- closed test limited to specific accounts (email list, group);
- country or device not eligible;
- program not open yet, or already ended.

BetaChecker cannot bypass these limits: only the app's developer decides
who joins their beta.

## Privacy

- **No permissions at all**, not even `INTERNET`: the browser displays the page.
- No account, no tracking, no data sent or stored.
- No service, no background activity.

## Technical

- Kotlin, Android 8.0+ (API 26), target API 35.
- `text/plain` sharing + text selection (`PROCESS_TEXT`).
- No launcher, no service: an invisible share activity that opens a Custom Tab, then closes.

## Credits

Inspired by the former *App Public Beta Checker* by Said Tahsin Dane
(last updated in 2018), rewritten from scratch.

Prepared with the help of an AI and tested by myself.

## Licence

MIT — see [LICENSE](LICENSE). Copyright (c) 2026 Lucas Soboul (AlbatrozX).

MIT licence in the name of Lucas Soboul (AlbatrozX): rewritten from scratch, no code from the original app reused, so no original licence applies; credit to Said Tahsin Dane for the original idea.
