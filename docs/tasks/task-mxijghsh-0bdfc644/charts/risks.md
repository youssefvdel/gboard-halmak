# Risks chart — task-mxijghsh-0bdfc644

```mermaid
flowchart TD
  R1[R-01 Definition dispute<br/>high/planner] --> M[Mitigated: pinned definition<br/>+ preset path documented]
  R2[R-02 Catalog gaps<br/>medium/builder] --> M2[Named searched sets<br/>residual risk stated]
  R4[R-04 Wrong version/ABI<br/>blocker/user] --> G1[Gate: aapt2 + apksigner<br/>outside tree]
  R7[R-07 Layout infeasible<br/>blocker/builder] --> G2[Gate: apktool feasibility<br/>stop/re-plan fallback]
  R5[R-05 Signing self-check<br/>high/builder] --> T1[48h soak + logcat<br/>crash = FAIL]
  R8[R-08 APK/key in tree<br/>blocker/builder] --> T2[ACC-6 find/grep<br/>exits 0]
```

| Risk | Severity | Owner | Proving check |
|---|---|---|---|
| R-01 Definition dispute (preset vs importable) | high | planner | One verdict token (CHECK-5); definition in RESEARCH.md |
| R-02 Catalog incompleteness | medium | builder | Named searched sets + residual-risk note |
| R-03 GLYPHCHEMY provenance/license | high | builder | THIRD-PARTY-NOTICES + git log gate in PLAN.md |
| R-04 Wrong Gboard version/ABI | blocker | user | `aapt2 dump badging`, `apksigner verify --print-certs` |
| R-05 Signing self-check delayed crash | high | builder | signature bypass dep + 48h logcat soak = FAIL on crash |
| R-06 Defcache staleness | medium | builder | Data-clear step + retype test strings |
| R-07 New selectable layout infeasible | blocker | builder | apktool feasibility gate; stop/re-plan |
| R-08 APK/key material in tree | blocker | builder | ACC-6 find/grep exits 0 (CHECK-4) |
| R-09 Shared bottom-row breakage | medium | builder | Full keyboard test strings + stock regression |
| R-10 Stale/embellished claims | medium | builder | Primary URL + checked date per claim; verify template tasks same-day |
