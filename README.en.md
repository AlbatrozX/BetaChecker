# BetaChecker

🌐 EN — English · [🇫🇷 FR — Français](README.md)

Opens an app's Google Play beta page, directly in the browser.

## What is it for?

Many apps run a beta program on Google Play, but the opt-in link
(`https://play.google.com/apps/testing/<package>`) is almost invisible.
BetaChecker builds it for you and opens it.

## Usage

The main behavior is **invisible**. Exceptionally, this test version also has a launcher icon and a small screen confirming installation and version, with a test button.
From the Play Store, open an app's listing, tap **Share**, then
**“Check beta”**. The beta page opens in the browser. It also works from
selected text (**“Check beta”** in the selection menu).

The page deliberately opens in the **browser**, not in the Play Store: the
Play Store sometimes intercepts testing links and shows an error or
“program closed” while the web page works.

## If the page says “closed” or “full”

The program may still exist:

- maximum tester capacity reached;
- closed test limited to specific accounts (email list, group);
- country or device not eligible;
- program not open yet, or already ended.

BetaChecker cannot bypass these limits: only the app's developer decides
who joins their beta.

## Privacy

- **No permission requested.**
- No account, no tracking, no data sent anywhere.
- No data stored.

## Technical

- Kotlin, Android 8.0+ (API 26), target API 35.
- `text/plain` sharing + text selection (`PROCESS_TEXT`).
- No interface, no launcher: a single invisible activity.

## Credits

Inspired by the former *App Public Beta Checker* by Said Tahsin Dane
(last updated in 2018), rewritten from scratch.

Prepared with AI assistance and tested by me.

## Licence

MIT — see [LICENSE](LICENSE). Copyright (c) 2026 Lucas Soboul (AlbatrozX).
