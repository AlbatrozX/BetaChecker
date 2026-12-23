# BetaChecker

🇫🇷 FR — Français · [🌐 EN — English](README.en.md)

Ouvre la page bêta Google Play d'une application, dans une WebView intégrée.

## À quoi ça sert ?

Beaucoup d'applications ont un programme bêta sur Google Play, mais le lien
d'inscription (`https://play.google.com/apps/testing/<package>`) est presque
invisible. BetaChecker le construit pour vous et l'ouvre.

## Utilisation

L'application est **invisible totalement** : aucune icône au lanceur.
Depuis le Play Store, ouvrez la fiche d'une application, touchez
**Partager**, puis **« Vérifier la bêta »**. La page bêta s'ouvre dans une
**WebView intégrée**. Elle fonctionne aussi depuis un texte sélectionné
(**« Vérifier la bêta »** dans le menu de sélection).

La page ne s'ouvre pas dans le Play Store : celui-ci intercepte parfois les
liens de test et affiche une erreur ou « programme fermé » alors que la page
web fonctionne. Un bouton **« Ouvrir dans le navigateur »** reste visible en
haut en secours. La connexion Google étant bloquée dans les WebView
(erreur `disallowed_useragent`), toute redirection vers
`accounts.google.com` est automatiquement ouverte dans le navigateur, où la
connexion fonctionne.

## Si la page dit « fermé » ou « complet »

Le programme peut quand même exister :

- capacité maximale de testeurs atteinte ;
- test fermé réservé à certains comptes (liste d'e-mails, groupe) ;
- pays ou appareil non éligible ;
- programme pas encore ouvert, ou déjà terminé.

BetaChecker ne peut pas contourner ces limites : seul le développeur de
l'application décide qui entre dans sa bêta.

## Confidentialité

- **Une seule permission : `INTERNET`**, indispensable à la WebView intégrée.
- Aucun compte, aucun suivi, aucune donnée envoyée.
- Aucune donnée conservée, hors les cookies de session de la WebView (compte Google).

## Technique

- Kotlin, Android 8.0+ (API 26), cible API 35.
- Partage `text/plain` + sélection de texte (`PROCESS_TEXT`).
- Aucun lanceur : activité de partage invisible + WebView intégrée (cookies, JavaScript).

## Crédits

Inspiré de l'ancien *App Public Beta Checker* de Said Tahsin Dane
(dernière mise à jour en 2018), réécrit de zéro.

Préparé avec l'aide d'une IA et testé par moi-même.

## Licence

MIT — voir [LICENSE](LICENSE). Copyright (c) 2026 Lucas Soboul (AlbatrozX).
