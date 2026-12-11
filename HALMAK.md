# Halmak layout on Gboard (separate selectable layout in the Colemak slot) — spec and evidence

checked: 2026-12-11

Status: **v3 built and test-applied in scratch (Halmak as a selectable
layout in the Colemak slot, renamed display string; QWERTY untouched);
NOT verified on a device.**
No on-device success is claimed anywhere in this file. The on-device test
protocol is PLAN.md section 3 (pointer below).

## 1. Goal

Halmak layout on Gboard as a **new selectable layout occupying the stock
Colemak slot** (display string renamed "Colemak" → "Halmak"), with Halmak
labels **and** outputs. English (US) **QWERTY stays stock and selectable**
(its prime def `0x7f1707ec` is untouched); Halmak is selected separately
in Languages > English (US) > Layouts. The English
language/dictionary/prediction/spell-check/voice stay stock in both
layouts.

*Historical note:* v1/v2 replaced the English board definitions directly
via the QWERTY def (`0x7f1707ec`); that approach is **superseded** by v3
(decision 8) and survives only as fallback history in sections 6–7.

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
- Function row (v2/v3 Halmak bottom row): `?123 | shift | globe | wide
  English spacebar | backspace | enter` — shift/backspace moved down from
  the stock letter-row edges into the bottom row (decision 7); stock
  QWERTY keeps its stock positions.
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

## 5. Adaptation decisions (v1–v3)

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
4. **Geometry 9-9-9 + v2 bottom row:** new body `halmak_body.xml` mirrors
   stock body `0x7f0e03a5` (same root/container styles, same stub include
   by placeholder id) with new letters rows `halmak_letters_rows.xml`:
   `D01-D09`, `C01-C09`, `B01-B09` — all three rows letters-only, full
   width, equal weights. Stock extra positions (`D10/D11/D12`, `C10/C11`)
   have no views in the new body; stock mappings to them are ignored.
   **v2 (2026-12-11):** Shift and Backspace moved **down** into the bottom
   function row, as in the user's FUTO screenshot (decision 7 below).
   v1 kept them at row-3 edges (`key_pos_shift`/`key_pos_del`, weight 150,
   letters-row style `0x7f1506bd`); v2 supersedes that layout.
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
   and tablet bodies keep stock layouts. Since v3 the `else_if` body
   selection + softkeys/mapping append live in the **Colemak** phone def
   `xml 0x7f17073e` (decision 8); the QWERTY def `xml 0x7f1707ec` is
   untouched — both verified in the test-applied APK (section 7).
7. **v2 bottom row (`halmak_bottom_row.xml`, from pinned stock `0x7f0e04f2`):**
   visible order `?123 | Shift | globe | wide spacebar | Backspace | Enter`
   (`key_pos_switch_to_symbol`, `key_pos_shift`,
   `key_pos_switch_to_next_language`, `key_pos_space`, `key_pos_del`,
   `key_pos_ime_action` — each id exactly once). Same
   `ExpandedChildLinearLayout` root (weightSum 1000, style `0x7f1501ef`,
   expanded-child attr naming `key_pos_space`), same stock styles/globe
   attr. The emoji placeholder keeps its stock slot/semantics: `A02`
   (100, emoji/emoticon slot left of globe, starts `gone` as stock;
   state mappings show it when emoji is available). **v5 (2026-12-11):**
   the stock punctuation slots `A06`/`A08` (comma/period-class in text
   states, slash/dot-class in URI/email states) are **removed entirely**
   at the user's request — FUTO-style clean bottom row, no `/` or `.`
   keys flanking the spacebar in any input state; punctuation remains
   available via the symbols page and long-presses. Trade-off recorded
   plainly: no comma/period/slash/@ shortcuts beside the spacebar in
   text, URI or email fields.
   Weights (unchanged from v4, weightSum 1000): `?123` 125, Shift 125,
   `A02` 100, globe 125, space 375 (expanded), Backspace 125, Enter 125.
   Ratio reasoning, verified against ExpandedChild semantics (gone views
   consume no width; the expanded child takes the leftover, narrowing
   only when A-slots appear — twelvehouse upstream comment + v2 decode
   comments): with globe visible space renders at 375 = 3× a side key;
   single-language (globe gone) leftover 125 goes to space (effective
   500 = 4×). Removing the *gone* A06/A08 therefore does not change
   plain-state widths (375/500, not 575/700 — hidden slots never held
   width); the v5 gain is in states where those slots formerly appeared
   and narrowed the spacebar: it now keeps full width. Exact ratio
   remains state-dependent (globe/A02 visibility); verify on device.
   **Why moving the ids is safe:** stock mappings bind shift/backspace by
   view id (`key_pos_shift`/`key_pos_del`), not by layout position, so
   relocating the views changes only geometry. Style evidence (decoded
   `styles.xml`): letters-row function style `0x7f1506bd` is
   `.keytop.dark` with no `.for-bottom-key`; all stock bottom-row keys
   descend from `0x7f1506dc` (`.keytop.for-bottom-key`) with dark variant
   `0x7f1506dd`. Shift/Backspace in the bottom row therefore use
   `0x7f1506dd` (bottom-row family, non-pill like stock shift/backspace),
   not `0x7f1506bd` — see the XML comment in `halmak_bottom_row.xml`.
   **Test points (on device):** bottom-left Shift toggles caps (one tap
   + double-tap caps-lock if stock provides it there), bottom-right
   Backspace deletes/repeats/long-presses, space is the wide centre key,
   globe switches language when shown, `?123` opens symbols, Enter acts.
8. **v3 selectable layout (Colemak slot):** Halmak is now a **new
   selectable layout** instead of replacing QWERTY. Evidence from the
   pinned decode (2026-12-11): en-US's ime def `0x7f170158` includes
   per-variant templates (`variant="qwerty"` merge `0x7f1707eb`,
   `"colemak"` merge `0x7f17073d`, `"dvorak"` merge `0x7f170747`, …);
   each variant has a full phone-normal prime def (Colemak phone:
   `0x7f17073e` — body `0x7f0e02c5`, softkeys `0x7f170f94`, mapping
   `0x7f170aa9`; QWERTY phone: `0x7f1707ec`); the dex contains the
   subtype string `ENGLISH_US_COLEMAK`; array `0x7f030021`
   (`res/values/arrays.xml:2149`) pairs layout ids to display strings
   (`colemak`→`0x7f141464` "Colemak", `dvorak`→`0x7f141480`). So
   Colemak/Dvorak are on-screen selectable layouts for en-US in this
   build, selected by variant — not physical-keyboard-only (the
   separate `enable_pk_simulator` branch is the PK path). v3 therefore:
   (a) **removes** the v1/v2 English `else_if` + mapping append from the
   QWERTY def `0x7f1707ec` (QWERTY stock, untouched — decode-verified:
   no `halmak` string in patched `xml_0x7f1707ec`, stock body/mapping
   intact); (b) inserts the same English `else_if` (→ `halmak_body`)
   before the terminal `<else>` in the **Colemak** phone def
   `0x7f17073e`, and appends the English softkeys+mapping `if` last in
   that file's body view — scoped exactly where stock scopes its
   Colemak mapping, so QWERTY cannot be contaminated; (c) renames the
   slot's display string `0x7f141464` "Colemak" → "Halmak" (single
   default-values occurrence; patcher 2.8.2 values files are virtual —
   `elements("string")`/`resourceFile` fail, `resourceOrNull`+append/set
   `text` is the upstream branding pattern). **Trade-off:** the clone's
   Colemak slot is consumed by Halmak (stock app keeps real Colemak).
   Selection on device: Languages > English (US) > Layouts > Halmak;
   QWERTY remains the default/selectable stock layout.
9. **Dynamic key hit-target resizing (touch decoding) — statically
   compatible, device verification required.** Why Halmak's changed
   geometry should still decode touches correctly: every Halmak letter
   key is a stock `SoftKeyView` (stock style `0x7f1506d4`) with a stock
   position id (`D01-D09`/`C01-C09`/`B01-B09`) mapped to the stock
   English softkey id of that letter, so Gboard's touch decoding —
   view bounds plus key id, including its invisible boundary resizing
   between neighbouring keys (Dynamic Key Hit-Target Resizing) — sees
   the correct letters at the correct positions regardless of where the
   key sits. Stock code also tolerates variable key counts (many stock
   layouts lack `D10`; key counts per layout range widely), so the
   missing `D10`/`C10` views and dropped invisible spacers do not break
   iteration. The stock `C01`/`C09` host-frame/style variant affects
   visuals/anchoring only — the touch rectangle is the outer view's
   weight slot in both the stock and Halmak designs. **Residual risks,
   stated plainly:** (a) the ML touch decoder's priors are calibrated to
   stock QWERTY positions, so its boundary-shift/correction behaviour
   may be miscalibrated for Halmak geometry — near-miss taps may decode
   to a neighbour more (or less) often than on stock QWERTY, and
   corrections may differ; (b) our `C01`/`C09` omit the stock `@id/host`
   frame, which could affect long-press popup or label anchoring at
   runtime. Conclusion: **statically compatible; device verification
   required** — see the near-miss and popup-anchor steps in
   `PHONE-INSTALL.md` (first-run test). Record pass only if decoding,
   corrections and popups behave comparably to QWERTY with no crash or
   misplaced popup; otherwise report as a known limitation.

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
| D10 | p | — (no view in Halmak body) |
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
| shift | shift (row-3 left edge) | shift (bottom row, after `?123`) |
| B01 | z | f |
| B02 | x | m |
| B03 | c | v |
| B04 | v | c |
| B05 | b | g |
| B06 | n | p |
| B07 | m | x |
| B08 | (no phone view) | k |
| B09 | (no phone view) | y |
| del | backspace (row-3 right edge) | backspace (bottom row, after space) |

Mapping-table summary: rows emit `wlrbzqudj` / `shnt*aeoi` /
`fmvcgpxky` — 26 letters, each exactly once, plus `*` at `C05`
(lowercase and uppercase softkeys mirror the same positions). This table
was generated from the extracted `0x7f170fd2` softkey inventory and
re-verified in the patched APK decode (section 7).

## 5b. Customizer (v4, patch-time layout options)

Since v4 the layout is **typed, not hard-coded**: four string patch
options generate the key mapping at patch time. Fixed geometry stays
9/9/9 (variable row lengths are future work); the custom layout always
occupies the Colemak slot (Dvorak slot untouched, QWERTY untouched).

| Option | Default | Meaning |
|---|---|---|
| `topRow` | `wlrbzqudj` | Top row, 9 chars |
| `homeRow` | `shnt*aeoi` | Home row, 9 chars (`*` anywhere, once total) |
| `bottomRow` | `fmvcgpxky` | Bottom letter row, 9 chars |
| `layoutName` | `Halmak` | Name in Languages > English (US) > Layouts (≤24 chars) |

**Validation** (runs first in `execute`, before any file is written;
failures abort the patch naming the row and character): spaces are
removed; each row must then be exactly 9 chars from `[a-zA-Z*]`
(case-insensitive, normalized lowercase); `*` exactly once across all
rows; letters a-z each at most once — with 27 slots and one `*` that
forces a full alphabet permutation (missing/duplicated letters are
reported); `layoutName` non-empty, ≤24 chars, no control/newline chars.

**Generation:** `halmak_key_mapping.xml` is generated in Kotlin from
the validated rows (the bundled file was deleted in v4; git history
preserves it) — same 5 state blocks in the same order (default,
`SHIFT,CAPS`, `CAPS+SHIFT`, email, URI), 27 mappings each in
`D01-D09/C01-C09/B01-B09` order. Letter→softkey ids are the pinned
build's stock English softkey ids (52 entries embedded in
`HalmakPatch.kt`, extracted 2026-12-11 from en-US softkeys
`xml 0x7f170fd2` in the decoded 18.6.3 APK, cross-checked against the
stock QWERTY mapping). Scheme (one consistent choice): generated text
carries `{{0x…}}` reference placeholders like the bundled XML files and
is expanded via `ResourceIds`, then written with
`resourceFile(..., copy = false)` — the same write mechanism as
`BundledResources.kt`. `layoutName` drives the display-string rename
(string `0x7f141464`, decision 8).

**DSL evidence (opened 2026-12-11):** declaration syntax
`stringOption(key, default, values, title, description, required,
validator)` verified in the installed patcher 2.8.2 jar
(`app.morphe.patcher.patch.OptionKt`, gradle cache) and the template's
`PatchListGenerator` serializes option metadata (verified: all four
options appear in `list-patches --with-options` output with defaults).
CLI syntax `-Okey=value`, tied to the bundle whose `-p` it follows:
Morphe Desktop documentation
<https://github.com/MorpheApp/morphe-desktop/blob/main/docs/documentation.md>
("`-O`, `--options` … e.g. `-Okey=value`"; name-based flags apply to
the bundle they follow). In the Morphe app the same options render as
text fields in the patch-selection options editor (same docs page, GUI
section). **Honest scope note:** literal YAML/XML *file* import is NOT
implemented — the three row text options ARE the rows-as-text
equivalent (type rows as text at patch time). Geometry is fixed
9/9/9 in v4.

**Worked example (CLI):**

```
java -jar morphe-desktop.jar patch <stock-18.6.3.apk> \
  -p patches-1.0.3.mpp -OtopRow=abcdefghi -OhomeRow=jklmnopqr \
  -ObottomRow=stuvwxyz* -OlayoutName=TestLayout \
  -e "Halmak layout (English board)" -o patched.apk
```

Verified 2026-12-11 in scratch: default-options output's mapping is
identical to the v3 bundled mapping (normalized per-state
key_id/view_id sequences equal); the example above decodes to exactly
those letters at every position/state with display string
`TestLayout`; a duplicate-letter input fails patch execution with the
validation message and no APK output.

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

v2: bundle version bumped in `gradle.properties` (`1.0.0` → `1.0.1`);
`./gradlew buildAndroid` at repo root → exit 0 →
`patches/build/libs/patches-1.0.1.mpp` (64K), copied to the scratch
release dir. Repo build outputs removed afterwards as before.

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
- v1: `halmak_body.xml` + `halmak_letters_rows.xml` present with
  `D01-D09`, `C01-C09`, `key_pos_shift`, `B01-B09`, `key_pos_del`; bottom
  row include resolved to the stock shared layout. (Superseded by v2.)
- v2 (2026-12-11): re-applied Halmak 1.0.1 + official "Clone app" rename
  (`packageName=com.google.android.inputmethod.latin.halmak`) to the
  re-verified stock APK in scratch → exit 0, both patches "Applied".
  Decode of the result verifies: letters rows `D01-D09`, `C01-C09`,
  `B01-B09` with **no** `key_pos_shift`/`key_pos_del` in row 3;
  `halmak_bottom_row.xml` ids in order `key_pos_switch_to_symbol`,
  `key_pos_shift`, `A02`, `key_pos_switch_to_next_language`,
  `key_pos_space`, `A06`, `A08`, `key_pos_del`, `key_pos_ime_action`
  (each once; visible order `?123`, Shift, globe, space, Backspace,
  Enter); `halmak_key_mapping.xml` unchanged (5 blocks × 27 mappings,
  `*` at `C05` in all blocks); English `else_if` before the stock
  `<else>`; manifest package renamed; versionName pinned. Final APK:
  80,337,867 bytes, SHA-256
  `d737c533f67c24ae5b9b24b884579faf2446349d9158cd5e43b9d31e95bb1caa`
  (scratch release dir; copy at repo root `patched-halmak.apk`,
  gitignored, identical hash).
- v3 (2026-12-11, Route A): Halmak 1.0.2 selectability rebuild — same
  scratch apply flow (Halmak + Clone rename, exit 0). Decode verifies:
  QWERTY def `xml_0x7f1707ec` byte-for-byte stock in structure (no
  halmak, stock `layout_0x7f0e03a5` + `xml_0x7f170e30`); Colemak def
  `xml_0x7f17073e` English `else_if` → `@layout/halmak_body` before
  stock `layout_0x7f0e02c5`, English softkeys+mapping appended last;
  string `0x7f141464` = "Halmak" (no "Colemak" left in default values);
  v2 letters/bottom/key-mapping unchanged; package renamed,
  versionName pinned. Final APK: 80,337,867 bytes, SHA-256
  `ec941f21d174c2fd6a2c94302e6eeb9092eeaba27c98f4256e35b62b4d03ad46`
  (repo-root `patched-halmak.apk` copy, gitignored, identical hash;
  supersedes the v2 hash above).
- v4 (2026-12-11, customizer): default-options rebuild (bundle 1.0.3)
  decodes with a generated key mapping **identical** to the v3 bundled
  mapping (normalized per-state sequences equal), display string
  "Halmak", QWERTY untouched, v2 bottom row intact. Final default APK:
  80,337,867 bytes, SHA-256
  `e259bff42e433f82a53a249bdaaf9b5cba21489230709705e581a04bcf90a4e8`
  (changes from the v3 hash — generated code/resources differ; layout
  behaviour identical by the equality proof above).
- v5 (2026-12-11): A06/A08 punctuation slots removed from
  `halmak_bottom_row.xml` (bundle 1.0.4, defaults only; customizer
  untouched). Scratch apply + Clone rename exit 0; decode verifies
  bottom ids exactly `[switch_to_symbol, key_pos_shift, A02,
  switch_to_next_language, key_pos_space, key_pos_del, ime_action]`
  (A06/A08 absent), letters rows and generated default mapping
  unchanged (26 letters + `*`, `shnt*aeoi` home row), Colemak selector
  intact, QWERTY halmak-free, string "Halmak", package renamed,
  versionName pinned. Final APK: 80,337,867 bytes, SHA-256
  `b817646f9734a73ae2c383ff9dc8ceadaffe5efcfb98d5864c57e4a4319e630d`
  (supersedes the v4 hash above).
- `res/xml/halmak_softkeys.xml`: `halmak_key_asterisk`, `press_data="*"`.
- `res/xml/halmak_key_mapping.xml`: all five state blocks present;
  default block starts `D01←w, D02←l, D03←r, D04←b, D05←z, D06←q, D07←u,
  D08←d, D09←j, C05←*` (softkey ids expand to the stock English ids).
- Selector (v3 current): Colemak def `xml_0x7f17073e` halmak
  `<else_if language="en|en-US|…">` inserted before the stock `<else>`
  body; English `<if>` with `halmak_softkeys` + `halmak_key_mapping`
  appended last in the Colemak body view; QWERTY def `xml_0x7f1707ec`
  untouched (v1/v2 selected Halmak there — superseded, decision 8).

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
