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

- size: 80,337,867 bytes
- SHA-256: `b817646f9734a73ae2c383ff9dc8ceadaffe5efcfb98d5864c57e4a4319e630d`
- **v5 is current** (same filename; replaces v3/v4 APKs — install over
  them, same signing key, or uninstall first): v3's selectable Halmak
  layout (old Colemak slot, renamed "Halmak"; English (US) **QWERTY
  stock again** inside the clone) with v2's bottom row
  (`?123 | Shift | globe | wide spacebar | Backspace | Enter`), and
  since v5 **no `/` or `.` keys beside the spacebar** (removed slots;
  use ?123 symbols / long-presses). Then pick the Halmak layout as below.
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
4. Inside the clone's Gboard settings: **Languages > English (US) >
   Layouts > Halmak** (the slot formerly named Colemak). QWERTY remains
   available there as the stock layout — Halmak is chosen separately,
   exactly like Colemak/Dvorak were. Switching back to QWERTY in that
   list restores the stock English board instantly.

## First-run test (do all of these)

1. Open any text field. Rows must read, left to right:
   `w l r b z q u d j` / `s h n t * a e o i` / `f m v c g p x k y`.
2. Tap each key once: `*` key (home-row centre) types `*`; letters type
   themselves. Type a full sentence — next-word suggestion must appear
   in the strip (proves English prediction is alive).
3. **Shift (bottom row, second from left):** tap it, type `HALMAK` —
   uppercase at the same positions. Confirm caps behaviour matches stock.
4. **Backspace (bottom row, right of the spacebar):** hold it down —
   repeats deleting; long-press shows its stock popup/options.
5. **Bottom row left→right:** `?123` | Shift | globe (only shows with
   2+ languages) | **wide spacebar** (widest key, centre) | Backspace |
   Enter. Check each: `?123` opens the stock symbols page/number row,
   globe switches language when present, Enter inserts a newline /
   confirms. Spacebar should read ~3× a side key (up to ~4× with one
   language — stock expansion behaviour, see HALMAK.md decision 7).
   **No `/` or `.` key beside the spacebar** — check in normal text
   **and** in a URI/email field (browser address bar, mail app):
   Backspace must sit directly right of the spacebar in both, and the
   spacebar keeps its full width. Type `.` and `/` via `?123` symbols
   (and via long-press where stock offers it) to confirm punctuation
   still works.
6. Long-press `a`: stock accented popup (`à á â…`). Voice input: mic in
   the suggestion strip works.
7. **Near-miss / hit-target test** (Dynamic Key Hit-Target Resizing —
   Halmak keys are stock views/ids, so decoding *should* follow the
   touched key; risk: Gboard's touch priors are calibrated to QWERTY
   positions, see HALMAK.md decision 9): type `th` so prediction expects
   a next letter, then tap **near the boundary toward the predicted
   next key** — e.g. aim at `e` (home-row position 7) but slightly
   off-centre toward its neighbours. Repeat ~10 times, varying the
   offset. PASS only if the intended letter / correction behaviour is
   comparable to stock (no constant neighbour substitution, no crash);
   otherwise report it as a known limitation with what you tapped vs
   what appeared.
8. **Popup anchor check:** long-press the first home-row key (`s`,
   position C01) and the last (`i`, position C09) — popups must anchor
   on the key itself, not drift or misplace (our C01/C09 omit stock's
   host frame; this is the runtime risk to watch).
9. **If labels still show old QWERTY order:** the clone cached old
   definitions — clear the clone's data once (Settings > Apps >
   Halmak/Gboard clone > Storage > Clear data), reopen, retest.
10. **QWERTY intact check:** Languages > English (US) > Layouts >
    **QWERTY** — type `qwertyuiop` row: must be stock QWERTY order with
    stock bottom row (Shift/Backspace back at letter-row edges). Repeat
    the step-7 near-miss taps here and compare feel/accuracy with
    Halmak. Switch back to **Halmak** and retest row 1. Both layouts
    must work side by side; switching must not need a restart.
11. Reboot the phone, reselect the clone keyboard, type the rows again.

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

## Custom variant (your own rows)

The APK above is the **default Halmak build — unchanged behaviour**
from v3 (same layout, same signing key; reinstall/update only if you
want it). Since patch bundle 1.0.3 the layout itself is customizable at
patch time with four text options (`topRow`, `homeRow`, `bottomRow`,
`layoutName` — defaults are Halmak). To build your own variant:

1. Build/fetch `patches-1.0.3.mpp` (repo `patches/` subproject,
   `./gradlew buildAndroid`) — or use the Morphe-app path below.
2. In Morphe Manager's options editor (or CLI `-OtopRow=…` etc.) type
   your three 9-character rows and a layout name. Rules and a worked
   example: HALMAK.md "Customizer" section. Invalid rows fail loudly
   before anything is written.
3. Apply + Clone rename exactly as in the alternative path below, then
   install; pick your named layout under Languages > English (US) >
   Layouts. QWERTY remains stock either way.

## Alternative: patch on the phone with Morphe Manager

If you prefer signing by the Morphe app instead of this box's keystore:

1. In Morphe Manager, add this repo's patch source / import
   `patches-1.0.3.mpp` (in scratch release dir; transfer it like the APK).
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
