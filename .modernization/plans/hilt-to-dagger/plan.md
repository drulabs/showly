# Showly Hilt-to-Dagger migration

Status: Phase 3 review and automated verification complete; user reports manual validation complete at 2026-12-12 23:51:41 IST (18:21:41 UTC); Phase 3 is done/accepted by explicit user approval at 2026-12-12 23:52:30 IST (18:22:30 UTC). Phase 2 remains approved at 2026-12-12 21:29:03 IST. Widgets remain deferred until after the entire migration. Stop before Phase 4/final closeout. See phase-3/report.md and phase-3/manual-validation.md. The skill is unchanged.

## Experiment identity and authorization

First unseen-repository attempt using `.modernization/skills/hilt-to-dagger-migration`, preserved unchanged at commit `26a32b54ca75600fb242ac98e0c1b0a754d093e5`. No skill version field exists; the commit and tracked bundle identify the version. Starting checkout: clean `experiment/pure-dagger` at that commit. Earlier comparable Hilt/XML baseline: `9900dd862cb04cfbe2bf85cfd74c66f805261604`.

User execution prompt: “alright activate that skill and get to work, any phase doc, migration result etc go under that new hilt-to-dagger directory you are gonna create.” Initially interpreted by the agent as full-migration execution; the user subsequently clarified that manual validation and explicit approval are mandatory at every phase boundary. The user first authorized completing Phase 2 only and approved it, then reported committing/pushing and explicitly requested the next phase: “commited and pushed. initate the next phase.” Phase 3 review is now authorized. Phase 4/final closeout and agent commit/push remain unauthorized. All experiment documentation stays here. Keep original skill and first-attempt evidence separate from future skill improvements.

## Scope and invariants

Replace Hilt with ordinary Dagger across all 31 included modules, preserving XML/navigation, ViewModel stores/keys/default arguments/saved state, per-ViewModel case sharing, application singleton identity, persisted worker class names/inputs/scheduling, storage and existing data. No framework/toolchain upgrades, Compose migration, module consolidation, database changes, data clearing or baseline-image regeneration.

## Phase boundaries and current status

- Discovery: recorded in phase-1/discovery.md; all 31 modules assigned.
- Phase 1 — Foundation: two annotations added; the independent manual checkpoint was missed before integration. Preserve that historical loss of regression isolation; do not reconstruct or revert the accepted code. Phase 2 integrated behavior was explicitly approved, and the user authorized Phase 3.
- Phase 2 — Root/feature integration: implemented; debug/unit tests, release compilation/R8, seven device tests and dependency audit passed within documented limits. User reports M01–M08 and M10 passed. M09 (widgets) is explicitly deferred until after the entire migration; carry it to closeout and do not request it again at intermediate phase gates. Phase 2 is done/accepted at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC). The user initially withheld Phase 3, then explicitly authorized it after committing/pushing.
- Phase 3 — Review and concern reconciliation: automated review complete at starting ref 61bf75a21651be78c743eda90bf7783c48c6ebf6; one focused pre-onCreate test added, eight device tests passed. Manual checklist passed per user report; Phase 3 completed/approved at 2026-12-12 23:52:30 IST (18:22:30 UTC); see phase-3/report.md.
- Phase 4/final closeout: not started. Phase 3 is approved; wait for separate authorization to begin Phase 4.

Each phase must leave a runnable app, complete its automated checks, generate its phase report, provide a manual checklist, and stop. Automated success and editor-diff acceptance are not phase acceptance. The current Phase 2 app includes Phase 1, so its checks cannot retroactively isolate Phase 1.

## Baseline evidence so far

- `git status --short --branch && git rev-parse HEAD && git log -1 --format='%h %s'`: success; clean branch and commit above.
- IDE file search found no project AGENTS.md.
- settings.gradle.kts includes 31 modules, no included build. Debug/release build types observed; no app flavors observed.
- Catalog: Dagger/Hilt 2.60.1, AndroidX Hilt 1.4.0, KSP 2.3.6, AGP 9.5.3, Kotlin 2.4.21, lifecycle 2.11.1, WorkManager 2.12.0. Preserve ordinary Dagger runtime/compiler at 2.60.1 and retain KSP for Room and other consumers.
- First combined shell request failed to return a handoff/result after several minutes; orchestration wait terminated. Session listing returned none. No result claimed for that invocation.
- Baseline `./gradlew :app:assembleDebug testDebugUnitTest --console=plain` passed: 1m26s, 941 tasks (801 executed, 140 up-to-date); phase-1/report.md (baseline evidence). After integration the same command passed on the first compile attempt: 2m17s, 858 tasks all executed; phase-2/verification.md. See phase-2/report.md for pending final checks.
- Initial grep exclusion of .modernization did not work; documentation/skill matches must be classified separately. Large searches produced full IDE result files; displayed excerpts are not exhaustive counts.

## Acceptance

Manual validation is a mandatory acceptance gate, followed by explicit user approval before the next phase. Phase 2's automated results are recorded in phase-2/verification.md; user-reported results are recorded in phase-2/manual-validation.md (all passed except widgets, deferred until after the entire migration). Phase 2 is approved with the widget deferral retained. Phase 3 was separately authorized; its manual checklist is complete and explicit approval was received at 2026-12-12 23:52:30 IST (18:22:30 UTC). Stop before Phase 4. The missed independent Phase 1 checkpoint remains historical evidence, not a newly invented blocker to the user's authorized Phase 3. Automated compilation/tests and meaningful factory/lifecycle checks are selected from actual infrastructure. Manual journeys will cover existing-data launch, discovery/search → show/movie detail → back, comments/season arguments, settings persistence, recreation, and background sync/backup paths. Results not observed must remain pending/unverified; build success alone is not runtime acceptance.
