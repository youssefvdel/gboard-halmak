# Halmak layout for Gboard — Morphe patches

Replaces the English (US) letter-board definitions of Gboard with the
Halmak layout (labels **and** outputs), while keeping the English
language/dictionary/prediction/spell-check/voice stock. See `../HALMAK.md`
for the full spec, evidence, adaptation decisions and re-target steps.

```
w l r b z q u d j
s h n t * a e o i
f m v c g p x k y
```

## Build

Template structure and build command follow the official
MorpheApp/morphe-patches-template (opened 2026-12-11):
<https://github.com/MorpheApp/morphe-patches-template> — its README says
build with `./gradlew buildAndroid`, output `patches/build/libs/patches-*.mpp`.
This repo is that template project at its root, so from the repo root:

```
./gradlew buildAndroid
```

(Equivalently from this directory: `../gradlew buildAndroid`. Both were run;
the latter is the recorded command in HALMAK.md.)

Requires a JDK (build verified on OpenJDK 25.0.5 with the template's
Gradle 9.9.3 wrapper, which self-downloads). No Android SDK is needed for
this build: the template's optional Android extension project is omitted
(resource patch only, no bytecode extension).

## Target version (pinned)

- Gboard `18.6.3.1002251336-release-arm64-v8a`, versionCode `176071766`,
  package `com.google.android.inputmethod.latin`, single APK (APK file type).
- Patch compatibility pins exactly this version. For the phone's real
  version, follow the re-target instructions in `../HALMAK.md`.

## Layout of this bundle

- `src/main/kotlin/app/halmak/patches/halmak/HalmakPatch.kt` — the patch.
- `src/main/kotlin/app/halmak/patches/shared/` — compatibility constants,
  per-version resource-id resolution and bundled-resource writing.
- `src/main/kotlin/app/halmak/patches/signature/`,
  `src/main/kotlin/app/halmak/patches/defcache/` — internal dependency
  patches (signature-check bypass, keyboard-def cache refresh).
- `src/main/resources/halmak/` — bundled XML written into the APK
  (`halmak_body.xml`, `halmak_letters_rows.xml`, `halmak_softkeys.xml`,
  `halmak_key_mapping.xml`) and the per-version resource-id table under
  `ids/18.6.3.1002251336-release.txt`.

## Credits and license

- Mechanism precedent and ported code: **twelvehouse/gboard-ios-style-jp-en-morphe-patches**
  (GPL-3.0), <https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches>.
  The resource-id resolution, bundled-XML writing, signature-check bypass
  and keyboard-def-cache-refresh patches are adapted/ported from it
  (noted in each file); the per-version resource-id table pattern is its.
- Project skeleton/build: MorpheApp/morphe-patches-template (GPL-3.0),
  <https://github.com/MorpheApp/morphe-patches-template>.
- This bundle is licensed GPL-3.0 (see `../LICENSE`); Morphe NOTICE terms
  are in `../NOTICE`.
