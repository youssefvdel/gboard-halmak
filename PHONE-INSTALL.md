# Phone install guide — Halmak Gboard (side-by-side clone)

checked: 2026-12-11 · **Not tested on your device yet.** This run verifies
build + apply + decode in scratch only. First real test is your install
below (full protocol: PLAN.md section 3).

## What this is

- `patched-halmak.apk` — Gboard with the **Halmak layout on the English
  board** (labels and outputs: `wlrbzqudj / shnt*aeoi / fmvcgpxky`, `*` at
  home-row centre). Spec: `HALMAK.md`.
- Installed **side-by-side** as a second keyboard app
  (`com.google.android.inputmethod.latin.halmak`). Your stock system
  Gboard is **untouched** and stays available.
- Language stays **English (US)** inside the clone, so dictionary,
  prediction, spell-check and voice are Gboard's English ones — only the
  keys change. That is the whole point (FUTO prediction was the problem).

Final APK (scratch release dir on this box,
`/tmp/opencode/halmak-work/release/patched-halmak.apk`):

- size: 80,337,789 bytes
- SHA-256: `bae5531c7d19a5db35a015c6aabd91965bcb16e90402aecbb6f00dd9565c0220`
- manifest package (verified by decode): `com.google.android.inputmethod.latin.halmak`
- signed with the scratch throwaway keystore (alias recorded in scratch
  release README only — never in this repo)

## Before install — check these

1. **Exact version match.** This build patches **only**
   `18.6.3.1002251336-release-arm64-v8a`. Check:
   Settings > Apps > Gboard > App info — version must read
   `18.6.3.1002251336`. If it differs, **do not install**; say so and the
   patch gets re-targeted first (HALMAK.md section 9).
2. **Fresh start.** The clone has its own app data. Gboard clipboard,
   learned words and settings do **not** carry over from stock Gboard.
3. **Keep a fallback.** Leave FUTO (if installed) and stock Gboard enabled
   as keyboards until the clone survives the first-run test below.

## Transfer the APK to the phone (pick one)

**USB cable**

1. Connect phone by USB, set file transfer mode.
2. Copy `patched-halmak.apk` from the scratch release dir on this box to
   the phone's `Download/` folder.
3. Unplug. Open Files > Download on the phone.

**LocalSend (same Wi-Fi)**

1. Install/open LocalSend on the phone; open it on this box too
   (same Wi-Fi network).
2. Send `patched-halmak.apk` from box to phone; accept on phone.
3. Open Files > Download (or where LocalSend saved it).

**adb (only if USB debugging is on)**

1. Phone: Settings > System > Developer options > USB debugging ON.
2. Connect USB. On this box:

   ```
   adb install /tmp/opencode/halmak-work/release/patched-halmak.apk
   ```

   (`adb` is not installed on this box today — the command is for a box
   that has it. USB/LocalSend above need no extra tools.)

## Install

1. Tap `patched-halmak.apk`. If blocked, allow "install from this source"
   for Files (or your browser/LocalSend) when Android asks.
2. Tap **Install**. (It installs next to stock Gboard — no clash, because
   the package was renamed. Stock Gboard cannot be disabled/removed, and
   it stays as-is.)
3. Open the new Gboard/Halmak app once if it prompts you.

## Enable and switch

1. Settings > System > Languages & input (wording varies by OEM — on some
   phones: Settings > Additional settings > Keyboard & input method, or
   search "On-screen keyboard").
2. **On-screen keyboard** > enable the new **Gboard** entry (the clone;
   its name may look identical to stock Gboard — if two entries exist,
   the newly added one is the clone; system stock can't be toggled the
   same way if it is preinstalled).
3. Switch the current keyboard to the clone (keyboard icon in the
   navigation bar, or the setting above).
4. If asked to pick a layout inside, choose **English (US)** — Halmak
   replaces the English board definitions.

## First-run test (do all of these)

1. Open any text field. Rows must read, left to right:
   `w l r b z q u d j` / `s h n t * a e o i` / `f m v c g p x k y`.
2. Tap each key once: `*` key (home-row centre) types `*`; letters type
   themselves. Type a full sentence — next-word suggestion must appear
   in the strip (proves English prediction is alive).
3. Shift/caps: tap shift, type `HALMAK` — uppercase at the same positions.
4. `?123` (bottom left): symbols page and number row look stock.
5. Long-press `a`: stock accented popup (`à á â…`). Voice input: mic in
   the suggestion strip works.
6. **If labels still show old QWERTY order:** the clone cached old
   definitions — clear the clone's data once (Settings > Apps >
   Halmak/Gboard clone > Storage > Clear data), reopen, retest.
7. Reboot the phone, reselect the clone keyboard, type the rows again.

PASS = every row above correct, no crash. Any failure = report which row
failed (plus a screenshot); no partial-success claims.

## Rollback

1. Settings > Apps > Halmak clone > **Uninstall**.
2. Reselect stock Gboard as current keyboard.
Stock Gboard was never modified — nothing to restore.

## Updates warning — read this

- Play/system updates to stock Gboard do **not** update the clone. The
  clone stays on the patched 18.6.3 build forever until rebuilt.
- The clone is signed with a scratch keystore on this box (not in the
  repo). Future Halmak rebuilds **must reuse the same keystore** or the
  phone will refuse the update (uninstall + fresh install instead).
- Gboard periodically self-checks its signing cert. The patch bundle
  includes a signature-bypass patch for this; still watch for delayed
  crashes over the first 48h as active keyboard (PLAN.md section 3 soak).
  A delayed crash = FAIL row: uninstall clone, back to stock, report it.

## Alternative: patch on the phone with Morphe Manager

If you prefer signing by the Morphe app instead of this box's keystore:

1. In Morphe Manager, add this repo's patch source / import
   `patches-1.0.0.mpp` (in scratch release dir; transfer it like the APK).
2. Also import the official MorpheApp universal bundle
   (`patches-2.5.0.mpp`, release v2.5.0) for its **Clone app** patch.
3. Select your exact stock Gboard APK (18.6.3.1002251336-release-arm64-v8a),
   enable **Halmak layout (English board)** + **Clone app** with package
   name `com.google.android.inputmethod.latin.halmak`, apply, install the
   output the same way as above.

## Status

- Rename: **achieved** — official MorpheApp "Clone app" universal patch
  (bundle v2.5.0, <https://github.com/MorpheApp/morphe-patches/releases/tag/v2.5.0>,
  opened 2026-12-11), option `packageName=com.google.android.inputmethod.latin.halmak`.
  Note its upstream warning: cloning can break features in some apps —
  the first-run test above is how we find out. Tested here by decode only.
- **Not tested on your device yet.** Build/apply/decode verified in
  scratch; signature verified at APK v2-block level (signer cert matches
  scratch keystore; no `apksigner` on this box, `jarsigner` N/A for
  v2-only signing). On-device PASS/FAIL per PLAN.md section 3.
