# BetaChecker

🌐 EN — English · [🇫🇷 FR — Français](README.md)

Opens an app's Google Play beta page, in an embedded WebView.

## What is it for?

Many apps run a beta program on Google Play, but the opt-in link
(`https://play.google.com/apps/testing/<package>`) is almost invisible.
BetaChecker builds it for you and opens it.

## Usage

The app is **fully invisible**: no launcher icon.
From the Play Store, open an app's listing, tap **Share**, then
**“Check beta”**. The beta page opens in an **embedded WebView**. It also works from
selected text (**“Check beta”** in the selection menu).

The page does not open in the Play Store: the
Play Store sometimes intercepts testing links and shows an error or
“program closed” while the web page works.

An **“Open in browser”** button stays at the top as a fallback. Google
sign-in is blocked inside WebViews (`disallowed_useragent` error), so any
redirect to `accounts.google.com` is automatically opened in the browser,
where sign-in works.

## If the page says “closed” or “full”

The program may still exist:

- maximum tester capacity reached;
- closed test limited to specific accounts (email list, group);
- country or device not eligible;
- program not open yet, or already ended.

BetaChecker cannot bypass these limits: only the app's developer decides
who joins their beta.

## Privacy

- **One permission only: `INTERNET`**, required by the embedded WebView.
- No account, no tracking, no data sent anywhere.
- No data stored.

## Technical

- Kotlin, Android 8.0+ (API 26), target API 35.
- `text/plain` sharing + text selection (`PROCESS_TEXT`).
- No launcher: invisible share activity + embedded WebView (cookies, JavaScript).

## Credits

Inspired by the former *App Public Beta Checker* by Said Tahsin Dane
(last updated in 2018), rewritten from scratch.

Prepared with AI assistance and tested by me.

## Licence

MIT — see [LICENSE](LICENSE). Copyright (c) 2026 Lucas Soboul (AlbatrozX).
