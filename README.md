# BetaChecker

🇫🇷 FR — Français · [🌐 EN — English](README.en.md)

Ouvre la page bêta Google Play d'une application, directement dans le navigateur.

## À quoi ça sert ?

Beaucoup d'applications ont un programme bêta sur Google Play, mais le lien
d'inscription (`https://play.google.com/apps/testing/<package>`) est presque
invisible. BetaChecker le construit pour vous et l'ouvre.

## Utilisation

Le comportement principal est **invisible**. Exceptionnellement, cette version de test a aussi une icône et un mini-écran qui confirme l'installation et la version, avec un bouton d'essai.
Depuis le Play Store, ouvrez la fiche d'une application, touchez
**Partager**, puis **« Vérifier la bêta »**. La page bêta s'ouvre dans le
navigateur. Elle fonctionne aussi depuis un texte sélectionné
(**« Vérifier la bêta »** dans le menu de sélection).

La page s'ouvre volontairement dans le **navigateur** et non dans le Play
Store : celui-ci intercepte parfois les liens de test et affiche une erreur ou
« programme fermé » alors que la page web fonctionne.

## Si la page dit « fermé » ou « complet »

Le programme peut quand même exister :

- capacité maximale de testeurs atteinte ;
- test fermé réservé à certains comptes (liste d'e-mails, groupe) ;
- pays ou appareil non éligible ;
- programme pas encore ouvert, ou déjà terminé.

BetaChecker ne peut pas contourner ces limites : seul le développeur de
l'application décide qui entre dans sa bêta.

## Confidentialité

- **Aucune permission demandée.**
- Aucun compte, aucun suivi, aucune donnée envoyée.
- Aucune donnée conservée.

## Technique

- Kotlin, Android 8.0+ (API 26), cible API 35.
- Partage `text/plain` + sélection de texte (`PROCESS_TEXT`).
- Aucune interface, aucun lanceur : une seule activité invisible.

## Crédits

Inspiré de l'ancien *App Public Beta Checker* de Said Tahsin Dane
(dernière mise à jour en 2018), réécrit de zéro.

Préparé avec l'aide d'une IA et testé par moi-même.

## Licence

MIT — voir [LICENSE](LICENSE). Copyright (c) 2026 Lucas Soboul (AlbatrozX).
