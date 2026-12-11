# Halmak for Gboard

A [Morphe](https://morphe.software) patch that adds the **Halmak keyboard
layout** to Gboard as a separate, selectable layout. English (US) QWERTY
stays stock — Halmak lives in the old Colemak slot (display name renamed
to "Halmak") and is picked in **Languages > English (US) > Layouts >
Halmak**.

Labels and outputs are Halmak; the language stays English (US), so
Gboard's dictionary, next-word prediction, spell-check and voice typing
work exactly as stock. Only the keys change.

```
w l r b z q u d j
s h n t * a e o i
f m v c g p x k y
```

Bottom row (FUTO-style): `?123 | Shift | globe | wide spacebar |
Backspace | Enter` — deliberately no `/` or `.` keys beside the
spacebar; punctuation lives on the `?123` symbols page and long-presses.

## Requirements

- Android phone, `arm64-v8a`
- Gboard **exactly** `18.6.3.1002251336-release-arm64-v8a`
  (check Settings > Apps > Gboard). Other versions need the patch
  re-targeted first — see `HALMAK.md`.
- Morphe (app on the phone, or Morphe Desktop CLI) and your own copy of
  the matching stock Gboard APK.

## Quick start

1. Build the patch bundle:

   ```sh
   ./gradlew buildAndroid
   # -> patches/build/libs/patches-1.0.4.mpp
   ```

2. Get the matching stock Gboard APK (from your device or a reputable
   APK mirror; single `arm64-v8a` APK, not a bundle). The build this
   patch targets is 79,288,776 bytes,
   SHA-256 `2b1c28cf650894ead8a95224ac15fce246e61cd54d11e2149c2a13fc24b30d84`.

3. Apply with Morphe Desktop CLI — Halmak patch plus the official
   MorpheApp universal **Clone app** patch so it installs side-by-side
   with the preinstalled system Gboard:

   ```sh
   java -jar morphe-desktop.jar patch <stock-18.6.3.apk> \
     -p patches-1.0.4.mpp -e="Halmak layout (English board)" \
     -p patches-2.5.0.mpp -OpackageName=com.google.android.inputmethod.latin.halmak \
     -e="Clone app" -o patched-halmak.apk
   ```

   (`patches-2.5.0.mpp` = the official MorpheApp patches bundle from
   <https://github.com/MorpheApp/morphe-patches/releases>.)

   Or do the same in the Morphe app on your phone: import
   `patches-1.0.4.mpp`, select the Halmak patch + Clone app, patch.

4. Transfer `patched-halmak.apk` to the phone, install it, enable it
   under Settings > Languages & input > On-screen keyboard, switch to
   it, then pick **Halmak** under English (US) layouts.

Full install steps, first-run tests (including the hit-target
near-miss test) and rollback: [`PHONE-INSTALL.md`](PHONE-INSTALL.md).

## Custom layouts

The layout is typed, not hard-coded. Four patch-time string options
generate the key mapping when you patch:

| Option | Default | Meaning |
|---|---|---|
| `topRow` | `wlrbzqudj` | Top row, 9 chars |
| `homeRow` | `shnt*aeoi` | Home row, 9 chars (`*` anywhere, once total) |
| `bottomRow` | `fmvcgpxky` | Bottom letter row, 9 chars |
| `layoutName` | `Halmak` | Name shown in the layouts list (max 24 chars) |

Rules: each row exactly 9 chars from `a-z` (any case) plus `*`; `*`
exactly once across all rows; every letter at most once — together that
forces a full alphabet permutation. Invalid input aborts the patch
naming the row and character. Example:

```sh
java -jar morphe-desktop.jar patch <stock-18.6.3.apk> \
  -p patches-1.0.4.mpp -OtopRow=abcdefghi -OhomeRow=jklmnopqr \
  -ObottomRow=stuvwxyz* -OlayoutName=TestLayout \
  -e "Halmak layout (English board)" -o patched.apk
```

In the Morphe app the same options appear as text fields. Details and
limits (fixed 9/9/9 geometry): `HALMAK.md` section 5b.

## Status & limitations

- Built, test-applied and decode-verified against the pinned Gboard
  build on 2026-12-11 (scratch only). First real-device test is the
  installer's — see the test protocol in `PHONE-INSTALL.md`.
- The Colemak slot is consumed by Halmak (Dvorak slot untouched).
- The clone is a separate app (`…inputmethod.latin.halmak`) signed with
  its own keystore: Play/system Gboard updates do **not** update it.
  Re-patch to update; reuse the same keystore or install fresh.
- Exact-version pin: a different Gboard version needs the resource-id
  table regenerated (documented in `HALMAK.md`).

## Docs

- [`HALMAK.md`](HALMAK.md) — layout spec, geometry decisions,
  patch mechanics, build/test evidence, customizer reference.
- [`PHONE-INSTALL.md`](PHONE-INSTALL.md) — phone install guide and
  first-run test protocol.
- [`PLAN.md`](PLAN.md) / [`RESEARCH.md`](RESEARCH.md) — research and
  planning background (why a patch, what already existed upstream).
- `patches/` — the Morphe patch source (Kotlin + bundled XML resources).

## Credits

- Built with the Morphe patcher/template
  ([MorpheApp](https://github.com/MorpheApp)).
- Layout-resource mechanism follows
  [twelvehouse/gboard-ios-style-jp-en-morphe-patches](https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches)
  (GPL-3.0).
- Halmak layout by Nikolay Nemshilov
  ([kaievns/halmak](https://github.com/kaievns/halmak), MIT).

## License

GPL-3.0 — see [`LICENSE`](LICENSE).

Not affiliated with Google, Morphe, or the Halmak author. Gboard is a
trademark of Google LLC. Patch only an APK you obtained legally for
your own personal use.
