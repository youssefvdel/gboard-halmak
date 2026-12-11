# Plan chart — task-mxija52r-1dbc798a

**Verdict scoped:** NONE-FOUND for importable/user-defined selectable layouts.
Preset iOS patches documented as adjacent reuse path. No skeleton this run.

```mermaid
flowchart LR
  A[Pin verdict definition] --> B[Catalog audit<br/>catalog.json 782/33]
  B --> C[Official + community<br/>patches-list scans]
  C --> D[RESEARCH.md<br/>1 verdict token]
  C --> E[Preset reuse path<br/>twelvehouse/GLYPHCHEMY]
  E --> F[Ready-to-build plan<br/>user APK outside tree]
  F --> G[Feasibility gate<br/>apktool investigation]
  G -->|pass| H[Template build<br/>sign outside tree]
  G -->|fail| I[Stop + re-plan<br/>preset fallback]
  H --> J[On-device protocol<br/>PASS/FAIL rows]
  J --> K[Hygiene gate<br/>no apk/key]
```

## Steps

| Step | File | Check |
|---|---|---|
| PLAN-1 Pin definition, one verdict token | `RESEARCH.md` | unique verdict tokens = 1, `checked: 2026-12-11` |
| PLAN-2 Catalog underlying-data audit | `RESEARCH.md` | `data/catalog.json`, 782, package grep |
| PLAN-3 Official + community scans | `RESEARCH.md` | MorpheApp/Dvorak/GitHub greps |
| PLAN-4 Preset reuse (twelvehouse primary) | `PLAN.md` | twelvehouse, GLYPHCHEMY, 18.6.3.1002251336, GPL-3.0 |
| PLAN-5 Target version, APK investigation, architecture | `PLAN.md` | aapt2, apktool, fingerprint, template |
| PLAN-6 Device protocol + skeleton blocker | `PLAN.md` | PASS, prototype-not-for-device, blocker, first build step |
| PLAN-7 Hygiene + acceptance gate | both | ACC-6 find/grep exits 0 |

## Options (road not taken)

- **OPT-1 EXISTING preset verdict** — rejected: fails importable/selectable scope (ACC-2/ACC-4).
- **OPT-2 INCONCLUSIVE, ask first** — rejected: costs a round; question becomes build-phase gate.
- **OPT-3 Scoped NONE-FOUND + preset reuse + ready-to-build** — **chosen**.
- **OPT-4 Skeleton now** — rejected: unknown APK/version/spec (O-02/O-06); unverifiable build.
