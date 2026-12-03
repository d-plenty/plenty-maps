# Security and privacy

Plenty Maps keeps everything on your phone: no account, no ads, no analytics, no tracking. See [PRIVACY.md](PRIVACY.md)
for exactly what touches the internet (map downloads from CoMaps' servers, and only what you turn on).

## How it's protected

- **Phone-to-phone sync** is direct over your Wi-Fi. Pairing uses a random 256-bit secret in the QR code; every sync
  proves both devices know it (HMAC-SHA256 challenges, compared in constant time) and is encrypted with AES-256-GCM.
- **WebDAV folder sync** must use https:// (http:// only to a server on your own network), so the password is never
  sent in the open.
- **No cloud backups**: Android's backup is off for the app (`allowBackup="false"`).
- **Logs** are only made when you ask for them, and only go where you send them.

## What it can't protect against

- Folder-sync and backup files are not encrypted by the app: anyone who can read that folder can read your places
  and tracks. Choose a folder only you can reach.
- Someone with your unlocked phone.

## Reporting a problem

Please report security problems privately with a
[security advisory](https://github.com/plentysoftware/plenty-maps/security/advisories/new). You'll get an answer within a week.
