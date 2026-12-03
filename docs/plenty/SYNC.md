# How Plenty Maps sync works

This is for anyone curious, and for building a compatible app later (such as the planned iPhone and iPad version).

## Phone to phone

1. **Pairing.** Device A listens on a random TCP port and shows a QR code:
   `plentymaps-pair:v1?id=<A's id>&name=<A's name>&host=<A's local IPv4>&port=<port>&secret=<32 random bytes, base64url>`.
   Device B scans it, saves A, and connects straight away.
2. **Finding each other later.** While the app is open, each device advertises `_plentymaps._tcp` with mDNS
   (service name `plentymaps-<first 12 characters of its id>`). Paired devices are matched by that prefix.
   Only the device with the smaller id starts an automatic sync, so two phones don't wait on each other.
3. **Each connection.** Messages are length-prefixed (4-byte big-endian length, then bytes).
   - B → A: `{"t":"hello","id","name","nonce","pairing"}`
   - A → B: `{"t":"challenge","id","name","nonce","proof": HMAC-SHA256(secret, B's nonce)}`
   - B → A: `{"t":"proof","proof": HMAC-SHA256(secret, A's nonce)}`
   - B sends its snapshot, then A sends its own. Both are encrypted with AES-256-GCM,
     key = SHA-256(secret + "|plenty-sync-key"), sent as a 12-byte IV followed by the ciphertext and tag.
4. Each side merges the other's snapshot.

## Snapshots

A zip with `manifest.json` (`kind: "plenty-maps-sync"`, device id and name, each list's name, hash and file, plus Home, Work and parked car)
and one KML per list in `lists/`. The hash is SHA-256 of the list's KML, with lines that change on every export left out.

## Merging

Plenty Maps remembers, for each paired device, how each list looked (its hash) on both sides after the last sync.

| What changed since last time | What happens |
|---|---|
| Only on the other device | Their list replaces ours |
| Only on this device | Ours stays; they take ours |
| On both | Ours stays, and theirs is added as "Name (from Their device)" |
| A list they added | It's added here |
| A list they deleted, unchanged here | It's deleted here too |

Home, Work and parked car are copied over only if this device doesn't have them yet.

## Folder sync

Each device writes its snapshot as `<device id>.plentysync` into the chosen folder, then merges every other device's file the same way.
WebDAV uses only GET and PUT, plus a `devices.json` index listing the device ids.
