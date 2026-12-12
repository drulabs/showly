# Showly Hilt-to-Dagger migration

Status: Phase 2 implementation and automated verification complete; user reports manual validation passed except widgets, which are deferred until after the entire migration; Phase 2 is done/accepted by explicit user approval at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC), with the widget deferral retained. Phase 1 manual acceptance remains unresolved. Next-phase execution is stopped. See phase-2/report.md, phase-2/verification.md and phase-2/manual-validation.md. The skill bundle remains unchanged.

## Experiment identity and authorization

First unseen-repository attempt using `.modernization/skills/hilt-to-dagger-migration`, preserved unchanged at commit `26a32b54ca75600fb242ac98e0c1b0a754d093e5`. No skill version field exists; the commit and tracked bundle identify the version. Starting checkout: clean `experiment/pure-dagger` at that commit. Earlier comparable Hilt/XML baseline: `9900dd862cb04cfbe2bf85cfd74c66f805261604`.

User execution prompt: “alright activate that skill and get to work, any phase doc, migration result etc go under that new hilt-to-dagger directory you are gonna create.” Initially interpreted by the agent as full-migration execution; the user subsequently clarified that manual validation and explicit approval are mandatory at every phase boundary. The user authorized completing pending Phase 2 work only, then stopping. No next phase or commit/push is authorized. All experiment documentation stays here. Keep original skill and first-attempt evidence separate from future skill improvements.

## Scope and invariants

Replace Hilt with ordinary Dagger across all 31 included modules, preserving XML/navigation, ViewModel stores/keys/default arguments/saved state, per-ViewModel case sharing, application singleton identity, persisted worker class names/inputs/scheduling, storage and existing data. No framework/toolchain upgrades, Compose migration, module consolidation, database changes, data clearing or baseline-image regeneration.

## Phase boundaries and current status

- Discovery: recorded in phase-1/discovery.md; all 31 modules assigned.
- Phase 1 — Foundation: two annotations added. Manual acceptance was not obtained before the agent advanced; remains unresolved. Preserve this history and current code; no rollback is authorized.
- Phase 2 — Root/feature integration: implemented; debug/unit tests, release compilation/R8, seven device tests and dependency audit passed within documented limits. User reports M01–M08 and M10 passed. M09 (widgets) is explicitly deferred until after the entire migration; carry it to closeout and do not request it again at intermediate phase gates. Phase 2 is done/accepted at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC). The user explicitly instructed not to start Phase 3.
- Phase 3 and later review/final-verification work: not started. Phase 2 approval does not authorize continuation; the user explicitly instructed not to start Phase 3. Wait for separate authorization.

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

Manual validation is a mandatory acceptance gate, followed by explicit user approval before the next phase. Phase 2's automated results are recorded in phase-2/verification.md; user-reported results are recorded in phase-2/manual-validation.md (all passed except widgets, deferred until after the entire migration). Phase 2 is approved and done with the widget deferral retained. Stop until separate authorization to start Phase 3. Phase 1 remains unaccepted. Automated compilation/tests and meaningful factory/lifecycle checks are selected from actual infrastructure. Manual journeys will cover existing-data launch, discovery/search → show/movie detail → back, comments/season arguments, settings persistence, recreation, and background sync/backup paths. Results not observed must remain pending/unverified; build success alone is not runtime acceptance.
