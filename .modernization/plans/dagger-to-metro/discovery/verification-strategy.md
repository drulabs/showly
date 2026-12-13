# Verification strategy — revision 2

Baseline results retain their original provenance in [baseline-verification.md](baseline-verification.md). The [granularity assessment](phase-4-granularity.md) is design/source/tag evidence, not a mixed-native build result. No build/device checks were rerun for this documentation-only replan. Every approved phase produces exact invocation/task/runner evidence and a manual checklist; passing automation is not phase acceptance.

## Automated gates retained for every implementation phase

Run the known baseline command after coherent phase changes:
```text
./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug :app:assembleDebugAndroidTest testDebugUnitTest :app:minifyReleaseWithR8 :app:lintDebug --console=plain
```

Command-local memory settings avoid the documented 2 GiB GC-thrashing condition without editing gradle.properties. Preserve existing assertions/screenshot baselines. Select additional affected library checks for actual risk/failure. Record NO-SOURCE/SKIPPED/cache states and runner counts; inspect unit XML when actual counts matter. Cached task success does not establish fresh test-body execution.

Install app/test APKs using installDebug/installDebugAndroidTest without clearing data, then run the same three-class instrumentation selection from B0. Preserve the existing nine-test assertions. Adapt Class/Provider representations only at the Phase 10 contract boundary, unless an earlier demonstrated API constraint is explicitly replanned.

| Phase | Focused evidence beyond the unchanged common gate | Relevant manual routes |
| --- | --- | --- |
| 1 | Real consumer dispatcher identity and deferred provision; no competing Dagger binding | M01–M03 |
| 2 | Native root/child creation, original map keys, deferred creators, parent/child identity, early worker configuration and actual four-Fragment attachment | M01–M07 |
| 3 | Shared native/legacy dependency identity; unscoped provisions stay fresh; no Room/client/preferences preload; Room KSP retained | M01–M06; M07 for affected producer paths |
| 4 | Mixed native shared UI/Discover and legacy other-feature resolution in one graph; native case sharing/isolation; same Class/Provider map; native network-sheet attachment; three legacy ui-base workers still construct | M01–M05, M09 |
| 5 | Native supporting/detail ViewModels resolve arguments and selected creators; unchanged owner/key/extras/handle and season member readiness; legacy other features still work | M01–M05 with episode/comments/people/artwork/back/recreation |
| 6 | Native browsing/collection/list/search creators and exact member adapters; filter persistence and corrected network-sheet lifecycle; no duplicate scoped cases/registry keys | M01–M05, collection/list/search subroutes |
| 7 | Native progress/calendar/statistics producers, scope identity when consumed by still-legacy widget adapters; episode dependencies from Phase 5 remain intact | M01–M05, M07 and statistics/calendar routes |
| 8 | All four assisted worker factories: name/type matching, freshness, fallback, pre-onCreate configuration; backup actual attachment and app-shell member readiness; remove ui-base worker processor only after last consumer audit | M01–M06, M08 |
| 9 | Real inherited widget/provider injection and service first-use readiness with native progress producers; do not manually pre-inject before framework launch; all 33 original responsibilities reconciled | M01–M03, M07–M08 |
| 10 | Coordinated native root/child/factory/App lookup/test registry contract; KClass lookup, deferred creators, explicit missing binding, saved-state/store/key behavior; complete independent B0/native reconciliation and resolved removal audits below | M01–M09 |

Targeted tests must exercise introduced migration risks, not mirror annotations. A broad smoke pass does not replace actual framework attachment/dispatch evidence. Extend coverage where the original nine tests do not cover the changed boundary, particularly inherited widget fields and mixed native/legacy production consumers.

## Phase 10 removal and parity gate

Before requesting final phase acceptance:

1. Verify root/child accessor types, GraphViewModelFactory, App.injectAndroid lookup and test fixtures use one native registry contract. Check every original registration key, selected creator deferral, repeated unscoped creation, parent sharing and child isolation; retain explicit unknown-key failure.
2. Independently reconcile original source IDs/79 ViewModels/139 scoped cases/33 registry entries plus direct App injection/four worker routes with actual native bindings and first-use hooks. Explain legitimate non-1:1 mappings; investigate missing and unintended entries.
3. Audit project source/configuration for Dagger annotations, generated bootstrap references, obsolete modules/processors/plugin/catalog declarations and all temporary interop options/runtime consumers. Keep historical documentation/third-party tooling matches classified separately.
4. Inspect resolved app debug/release compile/runtime, unit/instrumentation compile/runtime, plugin/buildscript graphs and all affected module debug/release processor configurations, using actual discovered names. Query repeated dependency tasks separately. A failed/inaccessible query is an explicit gap, not evidence of absence.
5. Trace any retained SDK/tooling injection coordinate to its actual owner. Do not silently exclude required transitives or remove Room KSP. Close T02/T03/T04 only with corresponding evidence; preserve their historical entries.
6. Run common build/install/device gates and focused native registry/lifecycle/worker checks. Record executed cases, failures/skips, cache states and environmental limits; release compilation/R8 is not signed release runtime proof.
7. Present final-phase report, automated record and M01–M09 manual checklist, then stop for explicit acceptance in PLAN. Create the separate overall final-report.md only after every phase is accepted.

## Manual journeys

IDs M01–M08 retain their original responsibilities; M09 makes the shared-UI pilot route explicit. These are proposed checks, not results. Prior Dagger widget completion is baseline evidence and does not waive checks after Metro changes. Record actual results/deferrals per phase and link the single [PLAN ledger](../PLAN.md).

| ID | Route | Expected preservation | Phase relevance / limit |
| --- | --- | --- | --- |
| M01 | Relaunch with existing app data; visit usual initial screen | Same data/account/settings, normal startup, no new graph exception | Every phase; no data clear/fresh install on current profile |
| M02 | Discover shows/movies → search → detail → Back | Normal lists/details/back stack and retained state | Every phase; successful runs do not resolve the intermittent crash |
| M03 | Change a reversible display setting, relaunch, restore original preference | Normal updates and persistence | Every phase; no unrelated settings redesign |
| M04 | Discover/collection network filters; apply/reopen/clear | Correct icons/filter state; no missing injected field | Root/core checks plus Discover Phase 4, collections Phase 6, final Phase 10; four-Fragment correction retained |
| M05 | Details → season/episode/comments/people/artwork → Back/recreate through supported flow | Correct arguments/owners/keys/saved state; no duplicate ViewModels | Root/core checks and Phases 4–7/10 as affected; no full process-death claim unless exercised |
| M06 | Settings backup export/import screens; cancel/back normally | Injected utility availability and navigation | Phases 2/3/8/10; no destructive import over user data; full restore not implied |
| M07 | Existing Progress/Calendar show/movie widgets; open item/refresh/return and relevant background/service entry | Normal producer identity/content/update and injection without Activity prerequisite | Phase 2, affected Phase 3 paths, Phase 7 legacy adapters, Phase 9 native framework entry, final Phase 10 |
| M08 | Existing sync entry and Search widget query route in normal workflow | Normal worker dispatch/navigation and no newly introduced injection failure | Phases 8/9/10; Phase 6 search route also observed via M02. No backend delivery/old queued-work claim; non-reproduction does not resolve crash |
| M09 | From Discover/collection open shared context menu and ordinary rating/date-selection sheets; dismiss/back/reopen | Shared native sheet ViewModels/cases, state/owner behavior and return flow remain correct | Phase 4 native shared infrastructure plus representative Discover feature; repeat affected routes and final Phase 10 |

## Prior finding M10 and diagnostic disposition

M10 in [migration-decisions.md](migration-decisions.md) records the prior findings. Four-Fragment injection correction and ordinary widget validation remain accepted. The intermittent Search-widget/query crash is **unresolved, currently not reproducible, with further investigation deferred**. Baseline acceptance, a successful query or passing device tests do not establish a verified cause/fix. Investigation is deferred under the user's instruction; capture recurrence route/stack/snapshot and obtain separate investigation authorization. No speculative startup correction is part of this migration.

Existing StrictMode disk/TLS violations remain pre-existing and out of scope. Preserve diagnostic policies; do not suppress warnings or introduce blocking IO preloads. Compare any newly observed failure with B0 before a causal correction.

Every phase ends with reports, focused manual routes and explicit acceptance. Unavailable routes remain pending or explicitly deferred with scope/owner/reason/trigger and the user's actual disposition. Signed release remains unavailable under the historical missing-keystore limit; no performance conclusions are claimed.
