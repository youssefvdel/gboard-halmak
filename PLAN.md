# Plan: Gboard custom layouts — preset reuse path and ready-to-build plan for importable layouts

Package: `com.google.android.inputmethod.latin`
checked: 2026-12-11

Verdict context (from RESEARCH.md, definition pinned there): no
user-importable / arbitrary user-defined letter layout, selectable as a new
layout, was found in the searched Morphe/ReVanced-derived sets on 2026-12-11.
This file gives (1) the verified reuse path for preset patches present today,
(2) a ready-to-build plan for importable/user-defined layouts, and (3) the
on-device test protocol plus the skeleton decision. **No on-device evidence
in this run** — no claim of on-device apply/test success is made anywhere in
this file.

## Section 1: Adjacent preset patches (reuse path, no duplicate implementation started)

### 1.1 Primary: twelvehouse/gboard-ios-style-jp-en-morphe-patches

- Repo: https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches — checked: 2026-12-11
- Patches: "iOS QWERTY layout" and "iOS flick layout" (plus "Immediate globe
  key" and "Change package name"). — https://raw.githubusercontent.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches/main/patches-list.json — checked: 2026-12-11
- Release: v1.4.0, released 2026-11-26. — https://api.github.com/repos/twelvehouse/gboard-ios-style-jp-en-morphe-patches/releases/latest — checked: 2026-12-11
- License / upstream activity: GPL-3.0, pushed 2026-12-02. —
  https://api.github.com/repos/twelvehouse/gboard-ios-style-jp-en-morphe-patches — checked: 2026-12-11
- Builder spot re-verification on 2026-12-11 reproduced v1.4.0 (2026-11-26),
  GPL-3.0, pushed 2026-12-02, and all four patch entries from the same URLs.
- Supported targets (arm64-v8a, APK file type, `isExperimental=false`):
  Gboard 18.6.3.1002251336-release-arm64-v8a, and
  18.5.11.993608717-release-arm64-v8a, 18.5.10.993608717-release-arm64-v8a,
  18.5.9.993608717-release-arm64-v8a, 18.5.6.993608717-release-arm64-v8a,
  18.5.4.993608717-release-arm64-v8a. Short form: 18.6.3.1002251336 plus the
  18.5.4–18.5.11 arm64-v8a APK builds. First candidate version for section 2
  is 18.6.3.1002251336-release-arm64-v8a. —
  https://raw.githubusercontent.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches/main/patches-list.json — checked: 2026-12-11
- Options: `bottomLeftKeys` on "iOS QWERTY layout", `markActiveModeKey` on
  "iOS flick layout". — same raw patches-list URL — checked: 2026-12-11
- Semantics (load-bearing): always-on rearrangements, **not** a new
  selectable/importable layout. "iOS QWERTY layout" moves the globe key
  bottom-left on letter keyboards (shared bottom-row layout) and re-maps the
  English symbol keyboard to iOS 123/#+= order; "iOS flick layout" changes
  the Japanese 12-key flick keyboard. No user-supplied layout file, no
  Dvorak-style letter remapping, no language-settings entry for a new
  layout. — https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches — checked: 2026-12-11
- Mechanism precedent: Morphe resource patches with bundled XML resources
  under `patches/src/main/resources/<name>/`, a per-version resource-id
  table (`ids/<version>-release.txt`), and dependencies
  `signatureCheckBypassPatch` + `keyboardDefCacheRefreshPatch`
  (signature-check bypass and keyboard-def-cache refresh). Google cert
  SHA-256 pins recorded from `apksigner verify --print-certs`:
  `7ce83c1b...` (Android 13+) and `f0fd6c5b...` (Android 7-12). —
  https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches — checked: 2026-12-11
- Cache note: Gboard caches parsed keyboard definitions, so updating a
  patched install shows the change only after a data clear / defcache
  refresh (see steps below). — same repo URL — checked: 2026-12-11

#### Exact non-root Morphe apply steps (preset path)

1. In Morphe Manager, add
   `https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches`
   as a patch source (or use the `morphe.software/add-source` deep link
   from its README). — https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches — checked: 2026-12-11
2. Obtain the **exactly matching** stock Gboard APK the user-side way
   (Play / device extraction / a reputable APK source for the exact
   versionName+versionCode+ABI), stored **outside the project tree**.
   For this bundle that means one of the targets listed above, e.g.
   18.6.3.1002251336-release-arm64-v8a. Verify it before applying with
   `aapt2 dump badging <apk>` and `apksigner verify --print-certs <apk>`
   outside the tree (section 2a).
3. In Morphe, select the matching stock APK as the target, select the
   "iOS QWERTY layout" and/or "iOS flick layout" patches, and apply.
4. If stock Gboard is a preinstalled system app on the device, use the
   "Change package name" patch/option so the patched build installs
   **side-by-side** with the system app.
5. Install the patched output side-by-side (no root, no system-app
   replacement).
6. After updating a patched install, clear Gboard data / defcache
   (Settings > Apps > Gboard > Storage > Clear data, or the defcache
   refresh path above) so the cached keyboard definitions refresh.
7. Enable the patched Gboard in Android keyboard settings
   (Settings > System > Languages & input > On-screen keyboard), then
   select it as the active keyboard.

No step above was executed on a device in this run. **No on-device
evidence in this run.**

### 1.2 Secondary: GLYPHCHEMY (assc0d3r/GLYPHCHEMY) — provenance warning

- Repo: https://github.com/assc0d3r/GLYPHCHEMY — checked: 2026-12-11
- Release v1.1.0, 2026-12-10 (builder spot re-verified 2026-12-11 via
  https://api.github.com/repos/assc0d3r/GLYPHCHEMY/releases/latest — checked: 2026-12-11).
- Its "iOS QWERTY layout" / "iOS flick layout" patches declare targets
  18.8.1-beta, 18.8.3-beta, and 18.8.3-release (arm64), and their descriptions
  are textually identical to twelvehouse's. — https://github.com/assc0d3r/GLYPHCHEMY — checked: 2026-12-11
- License signal: GitHub API reports NOASSERTION; the LICENSE file head is
  GPLv3. — https://api.github.com/repos/assc0d3r/GLYPHCHEMY — checked: 2026-12-11
- Its own README reports apply failures on 18.8.3-release (81 applied /
  ~88 failed / 2 skipped in a recent run) and states no device/runtime
  verification was performed. — https://github.com/assc0d3r/GLYPHCHEMY — checked: 2026-12-11

**Required pre-reuse check (provenance gate):** before any reuse of
GLYPHCHEMY material, read `THIRD-PARTY-NOTICES.md` in that repo and run
`git log` / `git blame` on the iOS patch files to establish provenance and
license chain (port vs copy of twelvehouse). Do not reuse until that check
is done and recorded. twelvehouse (GPL-3.0, section 1.1) is the primary
documented path; GLYPHCHEMY is secondary only.

No duplicate patch implementation is started in this run.

## Section 2: Ready-to-build plan for an importable/user-defined layout

Decision gate first (before any build coding): confirm with the user
whether they want (a) their own arbitrary layout (e.g. Dvorak-style remap /
custom XML, selectable as a new layout), or (b) a preset rearrangement
(section 1 suffices). Record that answer as an ADR in this file's successor
build plan. The steps below assume (a).

### 2a. Target-version selection for a user-obtained APK

The APK is obtained by the user themselves (Play / device extraction),
stored **outside the project tree** (APKs never enter the tree). Criteria:

- Exact `versionName` + `versionCode` recorded (no "latest" guessing).
- ABI: `arm64-v8a`.
- File type: single APK (not bundle / split set).
- Prefer a version with preset precedent and a recorded resource-id table:
  **18.6.3.1002251336-release-arm64-v8a** is the first candidate (section 1.1
  target list).

Verify outside the tree, on the build day:

```
aapt2 dump badging <apk>          # package name, versionName/versionCode, sdkVersion, abis
apksigner verify --print-certs <apk>   # expect Google pins 7ce83c1b... / f0fd6c5b...
```

Record the user's phone state (outside the tree, in build notes):

```
adb shell dumpsys package com.google.android.inputmethod.latin
# record: versionName, versionCode, codePath, primaryCpuAbi, targetSdkVersion
# plus phone model, Android version, ABI
```

No apply/build step proceeds on a guessed version or ABI.

### 2b. apktool investigation of layout loading (feasibility gate)

From that user-obtained APK, outside the tree:

1. `apktool decode` the APK outside the tree.
2. Locate keyboard-definition entry points:
   - `res/xml` keyboard layout bodies (letter, symbol, numbers rows),
   - softkey / `key_mapping` definitions,
   - the shared bottom-row layout id (shared across many layouts),
   - symbol-keyboard layout id,
   - language/method registration (manifest + `res/xml` method/inputmethod
     entries, assets),
   - include order behaviour (last include wins; redefinition must be in
     the same view) and the keyboard-def cache (`defcache`) — clear-data
     behaviour per section 1.1.
3. Determine whether a **new selectable** layout is achievable by resource
   patch alone, or whether it also needs language/settings registration
   and decoder/dictionary coupling.

**Feasibility gate (stop-or-replan):** if a new selectable layout entry is
not achievable by resource patch on the investigated build, STOP and
re-plan with fallback scope = preset rearrangement patch (section 1).
Never patch around the gate.

### 2c. Morphe template + fingerprint strategy

- Template: clone MorpheApp/morphe-patches-template on the build day.
  Re-open its README and build files that day and cite URL + date in the
  build notes; never blind-copy task names from earlier notes.
  - Template repo: https://github.com/MorpheApp/morphe-patches-template — checked: 2026-12-11
  - Builder spot-open on 2026-12-11: the README's local-dev section says
    build with `./gradlew buildAndroid` (output
    `patches/build/libs/patches-*.mpp`), and `patches/build.gradle.kts`
    registers a `generatePatchesList` task. The older jasonwu1994 precedent
    used `./gradlew :patches:buildAndroid` + generatePatchesList — treat
    that as precedent only; verify the actual Gradle task names in the
    opened template `README.md` / `patches/build.gradle.kts` on the build
    day and use exactly those. — https://raw.githubusercontent.com/MorpheApp/morphe-patches-template/main/README.md and https://raw.githubusercontent.com/MorpheApp/morphe-patches-template/main/patches/build.gradle.kts — checked: 2026-12-11
  - Patcher docs (patch anatomy / fingerprints):
    https://github.com/MorpheApp/morphe-patcher — checked: 2026-12-11
- Resource-patch layout following the twelvehouse precedent (section 1.1):
  bundled XML under `patches/src/main/resources/<name>/`, per-version
  resource-id table (`ids/<version>-release.txt`, filled from the section
  2b investigation for the exact target version), and dependencies
  equivalent to `signatureCheckBypassPatch` + `keyboardDefCacheRefreshPatch`,
  located in the opened bundle sources (their upstream
  MorpheApp/morphe-patches equivalents) on the build day.
- Fingerprints only if a bytecode hook proves necessary: use the patcher
  fingerprint naming convention and keep the patch minimal (patcher docs,
  "patch anatomy / fingerprints" pages). Resource-only is the expected
  path; a fingerprint is a fallback, not the default.
- User-layout shape decision (record as ADR before coding): is the user's
  layout supplied as a patch option at patch time (user-supplied XML/JSON
  validated by the patch), or as a bundled preset generated from the user's
  spec? If patch-time-supplied, define the option schema, validation
  (unknown keys, missing rows => patch fails loudly), and the
  selectable-layout registration discovered in section 2b.

### 2d. Build / sign / install (outside-tree hygiene)

- Build with the template's verified commands (section 2c), e.g. build the
  Android patches file producing `patches-*.mpp`, then generate the patch
  list — exact task names as verified that day, quoted with exit codes in
  the build notes.
- Sign patched output only with a user keystore kept **outside** the
  project tree. Never create, copy, or commit key material (no `.keystore`,
  no `.jks`, no private keys) inside the tree. Morphe signing-key material
  likewise stays outside the tree / in the user's secret store.
- Install side-by-side via renamed package ("Change package name"), enable
  as IME in Android keyboard settings. Stock and patched APKs never enter
  the project tree at any step.

## Section 3: On-device test protocol (no success claimed yet)

Preconditions (record before touching the device):

- Phone model, Android version, ABI (`arm64-v8a` expected).
- Stock Gboard `versionName`/`versionCode` from
  `adb shell dumpsys package com.google.android.inputmethod.latin`.
- Patched build id (bundle version + patch list hash / release tag).
- Fixed test strings defined in advance (below).

Steps:

1. Install the patched build side-by-side; enable it as an IME; open
   Gboard settings and select the custom layout. (Row: layout is
   selectable in settings.)
2. Type fixed test strings covering: lowercase letters, shift/caps,
   numbers row, symbols page, long-press popups, and the custom keys.
   Include a Dvorak-style remap probe string if a Dvorak-style layout is
   the chosen target (e.g. same physical keys producing the expected
   remapped characters).
3. Switch to a stock layout and back; re-verify the custom layout.
4. Force-stop Gboard + clear data (defcache refresh), then re-select the
   custom layout and re-type the fixed strings.
5. Reboot the device; re-select the custom layout; re-type the fixed
   strings.
6. 48h soak: leave the patched build as the active IME, use it normally,
   watch `logcat` for signing self-check crashes (re-signed builds can
   crash days later when Gboard re-verifies its cert).

**PASS only if every row passes:** layout selectable in settings; every
test string types exactly the correct characters; no crash/ANR; survives
reboot and data-clear with defcache refresh; stock layouts unaffected.

**FAIL otherwise:** if any row fails, the result is FAIL — record the
failing row, a logcat excerpt, and the exact version ids. No
partial-success language. A signing self-check crash during the soak is a
FAIL row.

### Skeleton decision

**No skeleton built in this run.** Exact blockers:

1. User APK exact version / ABI unknown (no user-obtained APK recorded yet,
   and APKs are banned from the project tree) — section 2a cannot run
   against a guessed target.
2. New-selectable-layout feasibility unverified until the section 2b
   apktool investigation gate is answered on the real target build.
3. The user's own layout spec is not yet supplied (which arrangement/XML).

**Single first build step:** obtain the user APK outside the tree, run
`aapt2 dump badging` on it, `apktool decode` it outside the tree, fill the
per-version resource-id table (`ids/<version>-release.txt` shape), and
answer the section 2b feasibility gate. Only then clone the template.

Any future skeleton, if built, must be labelled
**prototype-not-for-device** in its README/title and must build via one
documented command exiting 0; it must never be presented as installable or
device-verified.

---

checked: 2026-12-11 — primary URLs are cited inline per claim above.
No on-device evidence in this run; no `.apk`/`.aab` and no key material in
the project tree.
