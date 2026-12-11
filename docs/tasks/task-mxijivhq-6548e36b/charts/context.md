# Context — custom-gboard research repair 4 (task-mxijivhq-6548e36b, seeds …4bv0/…a52r/…c8c5/…ghsh judge-passed; git HEAD e715d55 main)

checked: 2026-12-11

## System map

```mermaid
flowchart LR
  USER[User phone<br/>stock Gboard APK] -->|user-obtained APK only<br/>never in repo| MORPHE[Morphe Manager<br/>non-root patcher]
  TWELVE[twelvehouse bundle<br/>iOS preset patches] --> MORPHE
  GLYPH[GLYPHCHEMY bundle<br/>121 patches incl iOS] --> MORPHE
  JASON[jasonwu1994 bundle<br/>46 patches no layout-def] --> MORPHE
  OFFICIAL[MorpheApp official<br/>YT/YTM/Reddit only] -.no Gboard.-> MORPHE
  CATALOG[morphe-patches.software<br/>catalog.json 782 bundles] -.index only.-> MORPHE
  MORPHE -->|patched signed APK<br/>side-by-side if renamed| IME[Patched Gboard IME<br/>enable in Android settings]
  N810[n810 standalone mod<br/>apktool Gboard 17.7.5] -.not Morphe.-> IME
```

## Trust boundaries / constraints

- No .apk/.aab or key material in project tree (contract). APK comes from user's own device/Play only.
- Patched build is re-signed: cannot replace Google-signed system Gboard; package-rename side-by-side is the working pattern (twelvehouse Change package name, Flexboard clone, n810 rename).
- Gboard self-checks signing cert periodically; layout patches depend on signature bypass (twelvehouse, Flexboard).
- Gboard caches parsed keyboard defs: layout change may need data clear to appear (twelvehouse source comment).

## What exists (preset, always-on rearrangement)

| Source | Patch | Gboard targets | License | Release evidence |
|---|---|---|---|---|
| twelvehouse/gboard-ios-style-jp-en-morphe-patches | iOS QWERTY layout, iOS flick layout | 18.5.4–18.6.3 arm64-v8a APK, stable | GPL-3.0 | v1.4.0 2026-11-26, pushed 2026-12-02 |
| assc0d3r/GLYPHCHEMY | same iOS patches (identical descriptions) | 18.8.1-beta, 18.8.3-beta/release declared; own README: 81 applied / ~88 failed on 18.8.3-release, no device verification | GPL-3.0 (LICENSE head) | v1.1.0 2026-12-10 |
| n810studios.com/gboard | iOS toggle (standalone apktool, ReVanced .rvp outdated) | Gboard 17.7.5 only | page terms unverified | single-author page, OnePlus 15/Android 16 claim |

## What does NOT exist (searched 2026-12-11)

- No user-importable / arbitrary user-defined Gboard letter layout patch in catalog.json (782 bundles, 33 Gboard) name+description scan, nor in GitHub web searches (terms in explorer F-07).
- Official MorpheApp/morphe-patches: YouTube/YouTube Music/Reddit/Universal only (289 patches, v2.5.0 main).
- Flag unlocks only: Enable split keyboard, Enable accessibility layout (built-in layouts).
- Import exists for themes (ZIP/Rboard), symbols, sounds, hold popups — not key layouts.

## Verdict (pinned by seed plan ADR-1/OPT-3, F-21)

Scoped definition: importable/user-defined selectable layout.

```mermaid
flowchart TD
  Q[RESEARCH.md verdict<br/>scoped definition]
  Q --> N[NONE-FOUND<br/>importable layouts]
  P[Preset iOS patches<br/>adjacent, PLAN.md sec.1] --> R[Reuse twelvehouse<br/>no duplicate build]
  N --> B[PLAN.md sec.2-3<br/>ready-to-build + test protocol]
```

User preset-vs-own-layout choice remains a build-phase decision gate (O-01), not a docs blocker.

## Evidence pointers

- Catalog data: https://morphe-patches.software/data/catalog.json (JS page alone shows 0/0/0)
- Official: https://github.com/MorpheApp/morphe-patches + raw patches-list.json
- twelvehouse: https://github.com/twelvehouse/gboard-ios-style-jp-en-morphe-patches (CC: Constants.kt cert pins, IosQwertyLayoutPatch.kt layout ids 0x7f0e04ef/0x7f170878)
- GLYPHCHEMY: https://github.com/assc0d3r/GLYPHCHEMY README compatibility/apply-run note
- Mechanism: https://n810studios.com/gboard (include-order resolution, shared bottom row ~97 layouts, signature self-check qvi.a, server-flag loss on clones)
- Full facts: ../research/explorer.yaml (F-01..F-30, O-01..O-07; F-27 = review ownership, F-29 = git e715d55/worktree, F-30 = not_run {check,reason,reviewer} format)
- Seed plan+risks: ../../../task-mxijghsh-0bdfc644/plan.yaml + risks.yaml (judge-on-plan PASS — carry verbatim, cmd strings exact)
- Seed review example ONLY (judge-owned, never write review/**): ../../../task-mxijghsh-0bdfc644/review/plan.yaml
- Build location: deliver worktree from HEAD e715d55; builder commits only in worktree branch, never push; source main not advanced by orchestrator
