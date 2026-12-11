# Research: custom keyboard layouts for Gboard via Morphe / ReVanced-derived patches

Package: `com.google.android.inputmethod.latin`
checked: 2026-12-11

## Verdict definition (pinned)

For the single verdict word in this file, "custom keyboard layout" means a
user-importable or arbitrary user-defined letter layout (user supplies own key
arrangement/XML/JSON at patch or runtime, selectable as a new layout in Gboard
settings). Preset always-on rearrangements are documented separately as
adjacent found patches, without using a second verdict token in this file.

## Verdict

NONE-FOUND

Scope of that verdict: no patch or bundle found in the searched sets below
provides a user-importable or arbitrary user-defined letter layout, selectable
as a new layout in Gboard settings. Preset patches present today are
documented in PLAN.md section 1 as an adjacent reuse path; this file carries
only the one verdict line above.

Sources for the pinned definition: plan verdict definition in
`docs/tasks/task-mxijivhq-6548e36b/plan.yaml` — checked: 2026-12-11.
Each factual claim below carries its primary URL and checked: 2026-12-11.

## 1. Catalog audit — morphe-patches.software

### 1.1 Static fetch renders 0/0/0 because the index is JS-loaded

A static fetch on 2026-12-11 of
https://morphe-patches.software/?app=com.google.android.inputmethod.latin
rendered 0 apps / 0 bundles / 0 patches, because the page is a JS-loaded
index. — https://morphe-patches.software/?app=com.google.android.inputmethod.latin
— checked: 2026-12-11

The page HTML references `data/catalog.json`, `data/bundles.json`, and
`data/whats-new.json`; `catalog.json` is the underlying data source fetched
directly for the counts below. — https://morphe-patches.software/ —
checked: 2026-12-11

Builder spot re-verification on 2026-12-11: the static HTML for the
`?app=com.google.android.inputmethod.latin` URL is a JS app shell
(`<div id="app">`-style SPA shell, locales fetched at runtime), consistent
with the 0/0/0 static render. — https://morphe-patches.software/?app=com.google.android.inputmethod.latin
— checked: 2026-12-11

### 1.2 Underlying data: data/catalog.json

Direct fetch on 2026-12-11 of
https://morphe-patches.software/data/catalog.json
yielded **782 bundles** and **3189 compatibilities**, and a store entry for
`com.google.android.inputmethod.latin` (Gboard). — https://morphe-patches.software/data/catalog.json
— checked: 2026-12-11

Builder spot re-verification on 2026-12-11 reproduced the same counts from
the same URL: bundles=782, compatibilities=3189, store contains
`com.google.android.inputmethod.latin`. — https://morphe-patches.software/data/catalog.json
— checked: 2026-12-11

33 bundles target `com.google.android.inputmethod.latin` in that file. —
https://morphe-patches.software/data/catalog.json — checked: 2026-12-11

Residual incompleteness, stated plainly: the catalog is community-submitted
("Missing a bundle? Send us the repository"), so a bundle never submitted to
the catalog would not appear in the 782. — https://morphe-patches.software/data/catalog.json
— checked: 2026-12-11

### 1.3 The 33 Gboard-targeting bundles (by repo)

From https://morphe-patches.software/data/catalog.json — checked: 2026-12-11:

1. abotmaker/gboard-rambler-enhancements
2. Akshayykadam/PixelBoard
3. archivesteak/Quest
4. assc0d3r/GLYPHCHEMY
5. bin0culars/bin0culars-patches
6. eggmasonvalue/gboard-voicefirst
7. encarnian/gboard-enc-patches
8. Entree3k/Morning-Entree-Patches
9. francescobonello88-cell/gboard-patches
10. havaem/Gboard-patches
11. ImNoammm/Noams-Morphe-Patches
12. ineednotitle/Proteus-Patches
13. JacksonJones2003/immersive-keyboard-patches
14. jasonwu1994/Gboard-patches
15. jkennethcarino/adobo
16. johninnld/nl-morphe-patches
17. JZ6/Flexboard
18. kveld9/kveld-morphe-patches
19. leverageinventions/GboardTweaks
20. lokesh-sparrow/loki-patches
21. markpaul099/gboard-gifs-extended
22. Mlkem/Morphe
23. muhib-karim/Rambler-Bangla
24. nanbeimerco/Panta-Morphe
25. richomeless/Gboard-learn-patch
26. smartworldarafath/Gboard_Pro
27. srwi/gintype
28. titandrive/morphe-catppuccin
29. twelvehouse/gboard-ios-style-jp-en-morphe-patches
30. vortexnode/GboardSamsung
31. XTapped/morphe-patches
32. Zioyre/gboard-rambler-custom-endpoint
33. zipzopzippy/gboard-morphe-patch

Builder spot re-verification on 2026-12-11 reproduced the same 33-repo list
from the same catalog URL. — https://morphe-patches.software/data/catalog.json
— checked: 2026-12-11

### 1.4 Exact layout-search regex and hits classified

Regex used over patch names in catalog data on 2026-12-11:

```
layout|qwerty|dvorak|colemak|azerty|qwertz|import.*(key|layout)|custom keyboard|keyboard layout
```

Source: https://morphe-patches.software/data/catalog.json — checked: 2026-12-11

Hits (classified):

| Patch name | Bundle repo | Class |
|---|---|---|
| iOS QWERTY layout | twelvehouse/gboard-ios-style-jp-en-morphe-patches | Preset always-on rearrangement, not user-importable (see PLAN.md section 1) |
| iOS flick layout | twelvehouse/gboard-ios-style-jp-en-morphe-patches | Preset always-on rearrangement, not user-importable |
| iOS QWERTY layout | assc0d3r/GLYPHCHEMY | Preset always-on rearrangement, not user-importable |
| iOS flick layout | assc0d3r/GLYPHCHEMY | Preset always-on rearrangement, not user-importable |
| Enable accessibility layout | jasonwu1994/Gboard-patches, havaem/Gboard-patches, assc0d3r/GLYPHCHEMY, muhib-karim/Rambler-Bangla | Built-in flag unlock, not a new letter layout |
| Enable split keyboard | jasonwu1994/Gboard-patches and others in F-05 set | Built-in flag unlock, not a new letter layout |
| Custom keyboard height | bin0culars/bin0culars-patches | Height setting, not a letter-layout definition |
| English QWERTY Up-Flick Uppercase / English QWERTY Flick Case | havaem/Gboard-patches, assc0d3r/GLYPHCHEMY, jasonwu1994/Gboard-patches, muhib-karim/Rambler-Bangla | Up-flick gesture, not a layout definition |
| Custom layout for Android Auto / Automotive layout | johninnld/nl-morphe-patches | Android Auto app, not Gboard (compatKey is not Gboard) |

Source for the catalog name scan: https://morphe-patches.software/data/catalog.json
— checked: 2026-12-11

No patch name in the 33 Gboard bundles matches importable/user-defined
layout, Dvorak, Colemak, AZERTY, or QWERTZ for Gboard. —
https://morphe-patches.software/data/catalog.json — checked: 2026-12-11

Builder spot re-verification on 2026-12-11 with the same regex over the same
catalog reproduced the iOS, accessibility, height, flick-gesture, and
Android Auto hits above, and no Dvorak/Colemak/AZERTY/QWERTZ/import hit for
Gboard. — https://morphe-patches.software/data/catalog.json — checked: 2026-12-11

## 2. Official MorpheApp audit

Official patches do not include Gboard. The MorpheApp/morphe-patches README
on `main` (v2.5.0, 289 patches) lists only YouTube (133), YouTube Music (67),
Reddit (84), Universal (5), and states PRs are accepted only for
YouTube / YouTube Music / Reddit, with other apps in third-party repos. —
https://github.com/MorpheApp/morphe-patches — checked: 2026-12-11

The raw patches-list for that repo has version 2.5.0 and compatiblePackages
exactly: `com.google.android.youtube`, `com.google.android.apps.youtube.music`,
`com.reddit.frontpage`. — https://raw.githubusercontent.com/MorpheApp/morphe-patches/main/patches-list.json
— checked: 2026-12-11

Builder spot re-verification on 2026-12-11 reproduced version 2.5.0, 289
patches, packages exactly {YouTube, YouTube Music, Reddit} from the same raw
URL. — https://raw.githubusercontent.com/MorpheApp/morphe-patches/main/patches-list.json
— checked: 2026-12-11

GitHub API record on 2026-12-11: license GPL-3.0, pushed 2026-12-11,
latest release v2.6.0-dev.9 (2026-12-10). No Gboard entry in any official
release checked. — https://api.github.com/repos/MorpheApp/morphe-patches —
checked: 2026-12-11

## 3. Web search audit (9 queries, 2026-12-11)

Queries run on 2026-12-11 (verbatim):

1. Morphe patches Gboard com.google.android.inputmethod.latin custom keyboard layout
2. morphe-patches.software Gboard inputmethod latin
3. ReVanced Morphe Gboard custom layout patch GitHub
4. site:github.com Morphe Gboard patch bundle
5. Gboard Morphe patch "custom layout" OR "keyboard layout" OR "import layout"
6. site:github.com "com.google.android.inputmethod.latin" "custom layout" Morphe
7. Gboard Dvorak Colemak custom layout patch Morphe
8. "iOS QWERTY layout" Gboard Morphe patch
9. MorpheApp official patches Gboard supported apps list

Results surfaced the community bundles listed in section 1.3 and no
Dvorak/Colemak/importable-layout Gboard patch; Dvorak/Colemak hits were
unrelated (physical-keyboard/ExKeyMo, desktop forums, stock Gboard
AZERTY/QWERTZ language layouts). — https://morphe-patches.software/data/catalog.json
— checked: 2026-12-11

## 4. Raw patches-list name/description scan over the 33 bundles

Method on 2026-12-11: fetch each Gboard bundle's raw `patches-list.json`
from github.com (`main`, dev fallback) and match patch name OR description
against layout / dvorak / colemak / azerty / qwertz / import-layout /
custom-keyboard. No additional layout-definition patches beyond section 1.4
were found. — https://raw.githubusercontent.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches/main/patches-list.json
— checked: 2026-12-11 (representative raw URL; per-repo raw URLs follow the
pattern `https://raw.githubusercontent.com/<repo>/<branch>/patches-list.json`)

Near-miss table (import-like names that are NOT layout import):

| Near-miss name | What it actually does | Layout import? |
|---|---|---|
| Custom Hold Popups | Long-press popup customization | No |
| Custom Theme (ZIP / Rboard import) | Imports a theme ZIP/Rboard pack | No — theme import, not letter-layout import |
| Custom Symbols | Symbols-tab customization | No |
| Custom Key Sounds | Sound packs for key presses | No |
| Enable split keyboard | Unlocks a built-in Gboard split mode flag | No — built-in flag unlock |
| Enable accessibility layout | Unlocks a built-in Gboard accessibility layout flag | No — built-in flag unlock |

Theme/sound/popup import is not keyboard-layout import. —
https://github.com/jasonwu1994/Gboard-patches — checked: 2026-12-11

## 5. Other notable Gboard bundles (no layout definition found)

### 5.1 jasonwu1994/Gboard-patches

Largest Gboard bundle in the set, GPL-3.0, 46 patches; layout-named entries
are only the flag unlocks "Enable split keyboard" and "Enable accessibility
layout", plus "Custom Theme" (ZIP/Rboard theme import), "Custom Symbols",
and related tweaks. No custom/importable letter-layout patch. —
https://github.com/jasonwu1994/Gboard-patches — checked: 2026-12-11

### 5.2 JZ6/Flexboard

Targets only Gboard 18.0.3.954559732-release-arm64-v8a, 14 patches:
toolbar/haptics/swipe gestures, signature bypass, package clone. No
layout-definition patch. — https://github.com/JZ6/Flexboard — checked: 2026-12-11

### 5.3 ImNoammm/Noams-Morphe-Patches and jkennethcarino/adobo

Noams (v1.6.3, 2026-12-09, GPL-3.0): "Keyboard stays left-to-right",
privacy/no-network, package rename; no layout-definition patch in the
name/description scan. — https://github.com/ImNoammm/Noams-Morphe-Patches —
checked: 2026-12-11

adobo (v2.0.1, 2026-11-21): Gboard "Any" version, 10 patches including
Always-incognito mode; no layout patch. —
https://github.com/jkennethcarino/adobo — checked: 2026-12-11

### 5.4 kveld9/kveld-morphe-patches — OPEN location note

Catalog lists kveld9/kveld-morphe-patches, but the GitHub API returned 404
for that repo on 2026-12-11; search results point to a Forgejo host
(git.kvkdns.org). This item is marked OPEN for its primary location and is
not relied on for any layout claim. —
https://api.github.com/repos/kveld9/kveld-morphe-patches — checked: 2026-12-11

## 6. n810 standalone mod — explicitly NOT a Morphe bundle

n810 GBoard (https://n810studios.com/gboard) is a standalone apktool mod,
NOT a Morphe bundle in catalog.json (it does not appear in the 33-bundle
list in section 1.3). Base: Gboard 17.7.5 arm64-v8a nodpi, package renamed
`com.google.android.inputmethod.latin` -> `com.n810.gboard`, runtime
Preferences toggle for iOS-style letters/symbols pages. The page states a
ReVanced `.rvp` port exists but predates several refinements and needs
re-sync, and the overlay is version-locked to 17.7.5.932364120. —
https://n810studios.com/gboard — checked: 2026-12-11

## 7. Closing definition-gap paragraph

Searched on 2026-12-11: (a) the community catalog underlying data at
https://morphe-patches.software/data/catalog.json (782 bundles, 3189
compatibilities, 33 Gboard-targeting bundles, regex in section 1.4);
(b) the official MorpheApp/morphe-patches v2.5.0 patches-list (289 patches,
YouTube/YouTube Music/Reddit only); (c) the 9 web queries in section 3;
(d) raw patches-list name/description scans over the 33 Gboard bundles
(section 4). Gap against the pinned definition: no source in those sets
provides a user-importable or arbitrary user-defined Gboard letter layout
(user supplies own key arrangement/XML/JSON at patch or runtime, selectable
as a new layout). What is present today is: preset always-on iOS-style
rearrangements (documented in PLAN.md section 1), built-in flag unlocks
(split/accessibility), theme/symbol/sound/popup import, and the standalone
n810 iOS toggle mod (non-Morphe, old version-locked base). That gap is the
basis for the single verdict line at the top of this file. — checked: 2026-12-11

## Open items carried forward (not facts)

- OPEN: user phone model / Android version / ABI / exact obtainable stock
  Gboard version — determines which preset target list applies. Record via
  `adb shell dumpsys package com.google.android.inputmethod.latin` on the
  user phone, outside this project tree.
- OPEN: catalog completeness — community-submitted catalog may miss
  unsubmitted bundles (section 1.2).
- OPEN: kveld9 primary location (section 5.4, GitHub API 404 on 2026-12-11).
- OPEN: on-device apply/test evidence — none in this run; see PLAN.md.

No on-device success is claimed in this file. — checked: 2026-12-11
