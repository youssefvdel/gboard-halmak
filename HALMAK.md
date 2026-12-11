# Halmak layout on Gboard (English board replacement) — spec and evidence

checked: 2026-12-11

Status: **v1 built and test-applied in scratch; NOT verified on a device.**
No on-device success is claimed anywhere in this file. The on-device test
protocol is PLAN.md section 3 (pointer below).

## 1. Goal

Halmak layout on Gboard by **replacing the English (US) letter-board
definitions** with Halmak labels **and** outputs, while keeping the English
language/dictionary/prediction/spell-check/voice stock.

Reason (user, 2026-12-11): FUTO's prediction/spell-check is bad, Gboard's is
good. Prediction works on the output text, so the English dictionary must
remain the language: the phone stays on English (US), only the keys shown
and the characters they output change.

## 2. User spec (FUTO screenshot transcription, 2026-12-11)

Letters-only 9-9-9 grid; 26 letters each exactly once; `*` is a literal key
at home-row centre (position 5):

```
w l r b z q u d j
s h n t * a e o i
f m v c g p x k y
```

- Top row (9 keys): `w l r b z q u d j`
- Home row (9 keys): `s h n t * a e o i`
- Bottom row (9 keys): `f m v c g p x k y`
- Function row unchanged stock Gboard: `?123 | shift | globe | wide English
  spacebar | backspace | enter` (bottom row `?123`/globe/space/enter plus
  shift/backspace at the bottom letter row's edges, stock positions).
- Screenshot long-press hints (FUTO, reference only): top row numbers 1-9;
  home row `@ # $ % & - + ( )`; bottom row `* " ' : ; ! ?`. **v1 decision:**
  symbols page stays stock, long-press popups stay stock Gboard English
  behaviour for the letter shown (see section 5). No new long-press
  behaviour is invented in v1.

## 3. Pinned target version and APK evidence

No phone version was supplied for this run (asked twice by the orchestrator;
no reply recorded). One target is pinned for analysis, following the
twelvehouse precedent targets:

| Field | Value (verified 2026-12-11) |
|---|---|
| versionName | `18.6.3.1002251336-release-arm64-v8a` |
| versionCode | `176071766` |
| package | `com.google.android.inputmethod.latin` |
| minSdk / targetSdk | 26 / 37 |
| ABI / file type | arm64-v8a, single APK (nodpi variant) |
| File size | 79,288,776 bytes |
| File SHA-256 | `2b1c28cf650894ead8a95224ac15fce246e61cd54d11e2149c2a13fc24b30d84` (scratch copy) |
| Signing cert SHA-256 | `f0fd6c5b410f25cb25c3b53346c8972fae30f8ee7411df910480ad6b2d60db83` |

Source (opened 2026-12-11): APKMirror listing
<https://www.apkmirror.com/apk/google-inc/gboard/gboard-the-google-keyboard-18-6-3-1002251336-release/gboard-the-google-keyboard-18-6-3-1002251336-release-arm64-v8a-4-android-apk-download/>
("Gboard 18.6.3.1002251336-release (arm64-v8a) (nodpi) (Android 8.0+) APK",
uploaded 2026-11-06, 75.62 MB (79,288,776 bytes), version 176071766 — the
240-640dpi variant of the same version is a BUNDLE of splits; the nodpi
single APK above is the analyzable/patchable file). Download followed the
site's own flow: page → `download/?key=...` thank-you page →
`wp-content/themes/APKMirror/download.php?id=17099379&key=...&forcebaseapk=true`
→ signed R2 URL for
`com.google.android.inputmethod.latin_18.6.3.1002251336-release-arm64-v8a-176071766_minAPI26(arm64-v8a)(nodpi)_apkmirror.com.apk`.
The APK was stored only in scratch (`/tmp/opencode/halmak-work/`), never in
this repo.

Verification (scratch, 2026-12-11):
- `java -jar apktool_2.10.0.jar d -s` decode → `apktool.yml`:
  `versionCode: 176071766`, `versionName: 18.6.3.1002251336-release-arm64-v8a`,
  `minSdkVersion: 26`, `targetSdkVersion: 37`; manifest package
  `com.google.android.inputmethod.latin`. No `aapt2`/`apksigner` exists on
  this box (checked), so badging came from the apktool decode.
- Signing cert from the APK Signature Scheme v2/v3 block (parsed in scratch;
  v2 signer cert, 1095 bytes): SHA-256
  `f0fd6c5b410f25cb25c3b53346c8972fae30f8ee7411df910480ad6b2d60db83` —
  exactly the twelvehouse `Constants.kt` pin for Android 7-12 rotation.
  APKMirror also lists this variant's signature id `3891`.

**Target-version mismatch is a documented limitation, not a silent guess:**
this patch declares only `18.6.3.1002251336-release-arm64-v8a`. On any other
phone version it will refuse to apply (compatibility + resource-id table).
Re-target steps: section 9.

## 4. Stock English board mechanism (from the pinned APK decode)

Resource names are obfuscated (`APKTOOL_DUMMYVAL_0x...` in apktool 2.10
decode); ids below are the pinned build's ids. Chain for English (US)
phone-normal QWERTY prime keyboard:

1. en-US ime definition `xml 0x7f170158` (`language="en-US"`,
   `string_id="ime_english_united_states"`) includes the generic variant
   templates with `lang_def="@xml/0x7f170555"`.
2. `lang_def 0x7f170555` is a softkeys-only fragment → English softkeys
   `xml 0x7f170fd2`: every letter has a distinct softkey id (lowercase and
   uppercase), `press_data` = the letter, some letters carry
   `long_press_data` accent sets (a/c/e/i/n/o/s/u families).
3. QWERTY variant template (`variant="qwerty"`) merges `lang_def` with
   merge-def `xml 0x7f1707eb`, which includes:
   - `xml 0x7f170493` — the prime keyboard (`LatinPrimeKeyboard`, header,
     generic softkeys, function-key mappings);
   - `xml 0x7f1707ec` — body-layout selection: split → layouts
     `0x7f0e03a6/03a7`; phone normal → body `0x7f0e03a5`
     (= letters rows `0x7f0e03b1` + shared bottom row `0x7f0e04f2` +
     trailing stub `0x7f0e01b2`). Its second body view includes the stock
     letter mapping `xml 0x7f170e30` and function mappings (`0x7f170c04`…);
   - `xml 0x7f17078b` — secondary-digit softkeys/merges;
   - `xml 0x7f17075f` — optional number row (separate body layout, stock).
4. Stock letters layout `0x7f0e03b1`: row 1 positions `D01-D10` (10 keys,
   qwertyuiop), row 2 `C01-C09` (9 keys, asdfghjkl; C01/C09 wider with host
   frames), row 3 `key_pos_shift`, `B01-B07` (zxcvbnm), `key_pos_del`.
   Middle `Space` views (style `0x7f15075e`) are `visibility=gone`,
   0.0dip — invisible placeholders, not gaps.
5. Stock mapping `0x7f170e30`: key_mapping blocks (default lowercase,
   `SHIFT,CAPS` uppercase, `CAPS+SHIFT`, email/URI state blocks touching
   `B08/B09/B10` positions that do not exist in the phone layout).
   Cross-check: `D01→q (0x7f0b1971)`, `D02→w`, `C01→a`, `B01→z` … match the
   `0x7f170fd2` softkey inventory letter-for-letter.

Precedent cross-check: twelvehouse's 18.6.3 id table maps its 18.5.4
bottom-row id `0x7f0e04ef → 0x7f0e04f2`, which is exactly the bottom-row
layout id found in this decode — the pinned build's ids line up with the
precedent's table.

## 5. Adaptation decisions (v1)

All decisions below are implemented in `patches/` and mirrored by comments
in the bundled XML. Mechanism follows the twelvehouse bundled-XML
precedent: new files written into the APK, selected for English only,
appended last (Gboard resolves definitions by include order; last include
wins — RESEARCH/PLAN F-18).

1. **Labels and outputs both Halmak.** Each Halmak position maps to the
   stock English *softkey id of that letter* (`halmak_key_mapping.xml`).
   The key therefore shows the Halmak letter and outputs the same letter;
   caps/shift states use the uppercase softkey of the same letter.
2. **Dictionary/prediction rationale:** language stays English (US) (and
   the other English variants in the twelvehouse `ENGLISH` list), its
   dictionary files, decoder, prediction and spell-check untouched. What
   is typed is the intended English text, so Gboard prediction sees normal
   English. No new language/layout registration is attempted.
3. **`*` (home-row centre, position `C05`):** one new softkey
   (`halmak_key_asterisk`, id added to `res/values/ids.xml` by the patch,
   twelvehouse-flick `addIds()` pattern) with `press_data="*"` /
   `press_label="*"` in every state. No long-press popup in v1.
4. **Geometry 9-9-9:** new body `halmak_body.xml` mirrors stock body
   `0x7f0e03a5` (same root/container styles, same shared bottom-row and
   stub includes by placeholder id) with new letters rows
   `halmak_letters_rows.xml`: `D01-D09`, `C01-C09`, then
   `key_pos_shift` (150) + `B01-B09` + `key_pos_del` (150). Position ids
   are the stock phone ids, so stock shift/backspace function mappings
   keep working. Stock extra positions (`D10/D11/D12`, `C10/C11`) have no
   views in the new body; stock mappings to them are ignored. Row-3
   letters are slightly narrower than rows 1-2 because shift/backspace
   keep stock weight 150 each (documented tradeoff; aligning all rows
   would require dropping shift/backspace, which v1 does not do).
5. **Punctuation/long-press/symbols (v1):** symbols page stays stock;
   number row stays stock (separate body layout); long-press popups stay
   stock English behaviour *for the letter at that position* because the
   softkey (with its `long_press_data`) is reused — e.g. the Halmak `a`
   key shows the stock `àáâ…` popup. FUTO hint characters (`@ # $ % …`,
   top-row digits) are **not** added in v1. Email/URI input states keep
   letters at all Halmak positions (stock maps the non-existent phone
   `B08/B09` views to punctuation in those states; Halmak `B08/B09` are
   the letters `k`/`y`, reachable punctuation remains symbols page /
   long-press, as stock).
6. **Scope:** English variants list from the twelvehouse precedent
   (`en|en-US|en-GB|…|en-SG`) on phone-normal mode only. Split keyboard
   and tablet bodies keep stock layouts in v1. The `else_if` body
   selection is inserted before the stock terminal `<else>` in
   `xml 0x7f1707ec`, and the softkeys+mapping `if` is appended last in
   that file's body view — both verified in the test-applied APK
   (section 7).

### Position-by-position vs stock English

| Stock position | Stock key | Halmak key (label = output) |
|---|---|---|
| D01 | q | w |
| D02 | w | l |
| D03 | e | r |
| D04 | r | b |
| D05 | t | z |
| D06 | y | q |
| D07 | u | u |
| D08 | i | d |
| D09 | o | j |
| D10 | p | — (no view in v1 body) |
| C01 | a | s |
| C02 | s | h |
| C03 | d | n |
| C04 | f | t |
| C05 | g | `*` |
| C06 | h | a |
| C07 | j | e |
| C08 | k | o |
| C09 | l | i |
| C10/C11 | (no phone view) | — |
| shift | shift | shift (unchanged) |
| B01 | z | f |
| B02 | x | m |
| B03 | c | v |
| B04 | v | c |
| B05 | b | g |
| B06 | n | p |
| B07 | m | x |
| B08 | (no phone view) | k |
| B09 | (no phone view) | y |
| del | backspace | backspace (unchanged) |

Mapping-table summary: rows emit `wlrbzqudj` / `shnt*aeoi` /
`fmvcgpxky` — 26 letters, each exactly once, plus `*` at `C05`
(lowercase and uppercase softkeys mirror the same positions). This table
was generated from the extracted `0x7f170fd2` softkey inventory and
re-verified in the patched APK decode (section 7).

## 6. Build

Template: MorpheApp/morphe-patches-template opened 2026-12-11
(<https://github.com/MorpheApp/morphe-patches-template>); its README's
local-dev command is `./gradlew buildAndroid` → `patches/build/libs/patches-*.mpp`.
This repo root is that template project; the patches subproject is
`patches/` (see `patches/README.md`).

```
cd patches && ../gradlew buildAndroid
→ BUILD SUCCESSFUL, exit 0 (40s, OpenJDK 25.0.5, Gradle 9.9.3 wrapper)
→ patches/build/libs/patches-1.0.0.mpp (62K)
```

First attempt (repo root, `./gradlew buildAndroid`, exit 1) failed only on
`SDK location not found`: the template's optional Android *extension*
project needs a local Android SDK (none on this box). The extension is
unused by this resource-only patch, so `extensions/` and its settings
block were removed (one comment in `settings.gradle.kts` records why);
the second run above then succeeded with all tasks executed
(`compileKotlin`, `desugarPatchesClasses`, `checkAndroidApi`,
`buildAndroid`). No JDK-25/Gradle incompatibility appeared. The ported
twelvehouse fingerprint/resource APIs compile unchanged against the
template's patcher 2.8.2.

## 7. Test-apply (scratch only)

Tool: official Morphe Desktop CLI v2.6.3
(`morphe-desktop-2.6.3-all.jar`, MorpheApp/morphe-desktop release
2026-12-03, downloaded to scratch). Throwaway keystore created in scratch
only (`keytool`, alias `halmaktest`); it never entered the repo.

```
cp <scratch>/gboard-18.6.3.apk test-apply/input.apk
java -jar morphe-desktop.jar patch test-apply/input.apk \
  -p=<repo>/patches/build/libs/patches-1.0.0.mpp \
  -o=test-apply/patched.apk --keystore=test-apply/test.keystore \
  --keystore-entry-alias=halmaktest --keystore-entry-password=… \
  --keystore-password=… --exclusive -e="Halmak layout (English board)"
→ exit 0; "Applied: Halmak layout (English board)"; "Saved to …/patched.apk"
```

Verification of `patched.apk` (scratch decode with apktool **3.0.3** —
apktool 2.10.0 fails on Morphe-written resources with "empty string is not
allowed for ignorable whitespace", a decoder quirk, not a patch failure;
3.0.3 decodes clean):
- `res/layout/halmak_body.xml` + `halmak_letters_rows.xml` present with
  `D01-D09`, `C01-C09`, `key_pos_shift`, `B01-B09`, `key_pos_del`; bottom
  row include resolves to the stock shared layout.
- `res/xml/halmak_softkeys.xml`: `halmak_key_asterisk`, `press_data="*"`.
- `res/xml/halmak_key_mapping.xml`: all five state blocks present;
  default block starts `D01←w, D02←l, D03←r, D04←b, D05←z, D06←q, D07←u,
  D08←d, D09←j, C05←*` (softkey ids expand to the stock English ids).
- Selector `xml_0x7f1707ec`: halmak `<else_if language="en|en-US|…">`
  inserted before the stock `<else>` body; English `<if>` with
  `halmak_softkeys` + `halmak_key_mapping` appended last in the body view.

This proves resource presence/correctness in the patched APK only. It is
**not** on-device evidence: runtime rendering, defcache behaviour,
secondary-digit long-press hints on Halmak positions, and the 48h
signing-self-check soak remain unverified until PLAN.md section 3 runs.

## 8. On-device protocol

Pointer only (no success claimed): **PLAN.md section 3** — record phone /
Android / ABI / exact stock `versionName`+`versionCode` first
(`adb shell dumpsys package com.google.android.inputmethod.latin`), fixed
test strings covering lowercase, shift/caps, `*`, number row, symbols
page, long-press popups, email-field typing; switch stock↔Halmak;
force-stop + clear data (defcache); reboot; 48h soak watching logcat for
signing self-check crashes. PASS only if every row passes; otherwise FAIL
with the failing row recorded. Until the phone version is known and
re-targeted (section 9), the protocol's precondition row cannot pass for
this pinned build unless the phone is already on 18.6.3.1002251336.

## 9. Re-target instructions (user's real Gboard version)

1. On the phone: `adb shell dumpsys package
   com.google.android.inputmethod.latin` → record exact `versionName`,
   `versionCode`, ABI. Keep this outside the repo tree; never commit APKs.
2. Obtain that exact single-APK build (APKMirror, matching
   versionName+versionCode+ABI+file type) into scratch outside the repo.
3. Decode it and the pinned 18.6.3 APK (`java -jar apktool.jar d -s`).
4. Regenerate the id table with twelvehouse's `tools/map_resource_ids.py`
   (GPL-3.0, clones in scratch): map the ids used in
   `patches/src/main/kotlin/app/halmak/patches` +
   `patches/src/main/resources/halmak` → new
   `patches/src/main/resources/halmak/ids/<version>-release.txt`; review
   every "content differs" line before trusting it.
5. Re-derive the English softkey inventory + body/mapping ids if the
   mechanism moved (section 4 chain: ime def → lang_def → softkeys;
   qwerty merge-def → body selector). Update constants in
   `HalmakPatch.kt`/`Constants.kt` (+ `GBOARD_VERSIONS` entry) if ids
   changed; regenerate `halmak_key_mapping.xml` from the new inventory.
6. Rebuild (`./gradlew buildAndroid`), test-apply in
   scratch with Morphe Desktop, decode-verify as in section 7.
7. Run PLAN.md section 3 on device. Record PASS/FAIL per row; no partial
   success language.

## 10. Credits

- Precedent bundle (resource-patch pattern, bundled XML, per-version
  resource-id table, signature/defcache dependencies, Google cert pins):
  **twelvehouse/gboard-ios-style-jp-en-morphe-patches** (GPL-3.0) —
  <https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches>.
  Its `ResourceIds`/`BundledResources` are adapted and its
  signature-bypass + defcache-refresh patches ported (noted per file).
- Project skeleton and build: **MorpheApp/morphe-patches-template**
  (GPL-3.0) — <https://github.com/MorpheApp/morphe-patches-template>.
- This project: GPL-3.0 (`LICENSE`), Morphe NOTICE terms (`NOTICE`).

## 11. Hygiene

- Scratch only under `/tmp/opencode/halmak-work/` (APKs, keystore,
  Morphe data, decodes). Repo tree contains no `.apk`/`.aab`, no built
  `.mpp` (gitignored; build outputs removed after verification), no
  keystore/private key. Root + `patches/` `.gitignore` carry
  `*.apk *.aab *.mpp *.keystore *.jks morphe-signing.key` and `build/`
  (verified with `git check-ignore`).
- No commits were made in this run; `review/**` untouched; no other
  Projects paths modified.
