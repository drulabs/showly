# Module-to-phase assignments — revision 2

All 31 settings modules remain assigned. No module is retired/merged. Primary phase is the main entry responsibility, with necessary cross-phase integration below. See [dependency/granularity evidence](phase-4-granularity.md) and [PLAN approval authority](../PLAN.md). Original unimplemented Phase 4 is now phases 4–9; original removal Phase 5 is Phase 10.

Phase 2 amendment (approved): native MembersInjector input types for all 33 Android adapters move into Phase 2 after the successful MainActivity compile probe. Their legacy contribution annotations remain for the owning feature phases. Metro metadata is now applied to data-local/data-remote/repository/ui-base and the thirteen diagnosed feature compilation modules (including ui-discover-movies); see Phase 2 evidence for the exact seventeen-module list. Backup factory name alignment and the inherited-widget marker are metadata prerequisites in Phase 2, not completed native feature conversion.

Indexed source counts retain B0 counting rules (DI-query matching files, not all Kotlin files/test counts). ui-streamings has no matching source import but has Dagger build declarations to clean up. UI phase totals: 79 ViewModels, 139 scoped cases, 33 member registry entries and four assisted workers; direct App injection is additional. Both ui-base and app deliberately span multiple checkpoints.

| Module | DI-query files | ViewModel / Android registrations | Primary phase | Cross-phase work / risk |
| --- | --- | --- | --- | --- |
| :app | 24 | 1 / 1 | 2 | P1 pilot bootstrap; P2 graphs; P3 providers; P8 consumers/workers/member map; P10 registry cleanup |
| :common | 5 | 0 / 0 | 1 | P1 pilot; P2 bridge removal; P3 common bindings; P10 shared annotations |
| :common-test | 0 | 0 / 0 | Verification only | All phase regression checks; no DI implementation expected |
| :data-local | 4 | 0 / 0 | 3 | P2 metadata if required; P3 native providers; P10 resolved audit |
| :data-remote | 15 | 0 / 0 | 3 | P2 metadata if required; P3 native providers; P10 resolved audit |
| :repository | 57 | 0 / 0 | 3 | P2 metadata if required; P3 native providers; P10 resolved audit |
| :ui-backup | 21 | 2 / 2 | 8 | P2 metadata if required; P8 native feature/group; P10 last-consumer interop cleanup |
| :ui-base | 53 | 8 / 0 | 4 | P2 graph metadata; P4 non-worker infrastructure + 8 ViewModels/18 cases; P8 three workers; P10 GraphViewModelFactory map API |
| :ui-comments | 6 | 2 / 0 | 5 | P2 metadata if required; P5 native feature/group; P10 last-consumer interop cleanup |
| :ui-discover | 11 | 4 / 1 | 4 | P2 metadata if required; P4 native feature/group; P10 last-consumer interop cleanup |
| :ui-discover-movies | 7 | 3 / 0 | 6 | P2 metadata if required; P6 native feature/group; P10 last-consumer interop cleanup |
| :ui-episodes | 4 | 1 / 0 | 5 | P2 metadata if required; P5 native feature/group; P10 last-consumer interop cleanup |
| :ui-gallery | 3 | 1 / 0 | 5 | P2 metadata if required; P5 native feature/group; P10 last-consumer interop cleanup |
| :ui-lists | 21 | 4 / 3 | 6 | P2 metadata if required; P6 native feature/group; P10 last-consumer interop cleanup |
| :ui-model | 0 | 0 / 0 | Verification only | All phase regression checks; no DI implementation expected |
| :ui-movie | 24 | 7 / 0 | 5 | P2 metadata if required; P5 native feature/group; P10 last-consumer interop cleanup |
| :ui-my-movies | 23 | 5 / 3 | 6 | P2 metadata if required; P6 native feature/group; P10 last-consumer interop cleanup |
| :ui-my-shows | 30 | 7 / 4 | 6 | P2 metadata if required; P6 native feature/group; P10 last-consumer interop cleanup |
| :ui-navigation | 0 | 0 / 0 | Verification only | All phase regression checks; no DI implementation expected |
| :ui-people | 10 | 3 / 0 | 5 | P2 metadata if required; P5 native feature/group; P10 last-consumer interop cleanup |
| :ui-premium | 2 | 1 / 0 | 8 | P2 metadata if required; P8 native feature/group; P10 last-consumer interop cleanup |
| :ui-progress | 24 | 4 / 3 | 7 | P2 metadata if required; P7 native feature/group; P10 last-consumer interop cleanup |
| :ui-progress-movies | 20 | 3 / 2 | 7 | P2 metadata if required; P7 native feature/group; P10 last-consumer interop cleanup |
| :ui-search | 11 | 1 / 1 | 6 | P2 metadata if required; P6 native feature/group; P10 last-consumer interop cleanup |
| :ui-settings | 23 | 11 / 1 | 8 | P2 metadata if required; P8 native feature/group; P10 last-consumer interop cleanup |
| :ui-show | 36 | 8 / 1 | 5 | P2 metadata if required; P5 native feature/group; P10 last-consumer interop cleanup |
| :ui-statistics | 3 | 1 / 0 | 7 | P2 metadata if required; P7 native feature/group; P10 last-consumer interop cleanup |
| :ui-statistics-movies | 3 | 1 / 0 | 7 | P2 metadata if required; P7 native feature/group; P10 last-consumer interop cleanup |
| :ui-streamings | 0 | 0 / 0 | 5 | P2 metadata if required; P5 native feature/group; P10 last-consumer interop cleanup |
| :ui-trakt-sync | 4 | 1 / 1 | 8 | P2 metadata if required; P8 native feature/group; P10 last-consumer interop cleanup |
| :ui-widgets | 8 | 0 / 10 | 9 | P2 metadata if required; P9 native feature/group; P10 last-consumer interop cleanup |

Shared map types stay Class/Provider through phases 4–9. Per-feature native member injectors retain the AndroidMembersInjector facade, so no whole-registry API conversion is needed alongside individual features. ui-base Dagger processing remains for its three workers until Phase 8 even though its shared UI is native in Phase 4. Module dependencies do not imply atomic DI conversion; original providers/scopes/identity are resolved by the single Metro parent/child composition through retained interop.

Each phase has its own full automated gates, focused manual journeys, runnable exit, scoped rollback and explicit acceptance. Phase 1's dispatcher-only production bridge is implemented and verified; manual validation succeeded and Phase 1 is accepted in PLAN A01. Phase 2 is implemented and explicitly accepted. Phase 3 core/data/provider conversion and automated verification are complete; user manual validation complete and Phase 3 explicitly accepted (PLAN A03). Native feature ViewModel/case conversion remains in Phases 4–9.

Phase 3 removes Dagger processing/runtime declarations from common, data-local, data-remote and repository. data-local retains Room KSP; shared javax qualifier contracts stay under T04. These implementation states supplement the original inventory assignments. [Phase 3 report](../phase-3/report.md), [scoped dependency audit](../phase-3/automated-verification.md).

## Phase 4 checkpoint — accepted

Shared ui-base non-worker infrastructure and Discover are now native: twelve ViewModel contributions, twenty-one ViewModelScope cases, eighteen AppScope infrastructure classes and one native Android contribution/member field. Existing ViewModelComponent adds native ViewModelScope while retaining legacy ViewModelScoped on the same owner; no scope-definition or registry API change. Native/legacy Class/Provider keys remain one map under the existing app option. ui-base retains Dagger processing for three legacy workers; ui-discover removes its direct Dagger/compiler/KSP integration. Original provider bodies, unscoped ImageTypeProvider and before-super network-sheet hook are unchanged. [Original-target reconciliation](../phase-4/evidence/target-reconciliation.md), [verification](../phase-4/automated-verification.md), [manual checklist](../phase-4/manual-validation.md). User manual validation complete and Phase 4 explicitly accepted (PLAN A04). [Missing posters](../follow-ups/missing-posters/report.md) remain unresolved; investigation deferred outside migration scope. Phase 5 remains unauthorized.

## Phase 5 checkpoint — accepted

Comments/people/gallery/episodes/movie/show DI is now native; streamings removes unused legacy build integration only. All 83 original source targets and 23 contribution keys reconciled; 22 ViewModels, 52 native child cases, application-owned SeasonsCache and seasons member injection retain original owner/demand/hooks. No graph, shared annotation or map API change. Seven modules remove direct Dagger compiler/runtime and redundant local KSP declarations; five newly apply pinned Metro, ui-show drops local includeDagger, global KSP and Room remain unchanged. Source bodies/unscoped status preserved. [Target reconciliation](../phase-5/evidence/target-reconciliation.md), [verification](../phase-5/automated-verification.md), [manual checklist](../phase-5/manual-validation.md). All seven manual routes passed, user-reported; Phase 5 explicitly accepted (PLAN A05). Phase 6 explicitly withheld; poster/Search/StrictMode findings and deferrals retained.

## Phase 6 checkpoint — accepted

Phase 6 rows ui-discover-movies/ui-search/ui-my-shows/ui-my-movies/ui-lists are now implemented native (20 ViewModels/42 child cases/11 Android registrations), automated verification passed. Each removes direct Dagger processing/runtime/local KSP declaration; globally applied KSP remains. Movie discovery/list includeJavax is intentional shared-key/annotation compatibility under T04. No Phase 7 producers, Phase 8 workers/app consumers, Phase 9 widget declarations or Phase 10 shared registry/definition cleanup performed.

[Reconciliation](../phase-6/evidence/target-reconciliation.md), [report](../phase-6/report.md), [automated verification](../phase-6/automated-verification.md), [completed manual checklist](../phase-6/manual-validation.md). Clean/full gates, 23 device tests and representative installed browsing smoke passed; all seven manual routes passed, user-reported; Phase 6 explicitly accepted (PLAN A06/P6). Historical Search crash/poster deferrals and StrictMode limits retained. Phase 7 not authorized.

## Phase 7 checkpoint — accepted

ui-progress/ui-progress-movies/ui-statistics/ui-statistics-movies Phase 7 native conversion implemented and automated verification passed. Existing Metro retained in progress modules; pinned alias added to both statistics modules; Dagger/compiler/local KSP removed in all four. No Phase 8 workers/application/backup/settings, Phase 9 widget declarations or Phase 10 shared registry/meta-annotation cleanup performed.

[Target reconciliation](../phase-7/evidence/target-reconciliation.md), [report](../phase-7/report.md), [verification](../phase-7/automated-verification.md), [completed manual checklist](../phase-7/manual-validation.md). Clean/full gates, 26 device tests, scoped audits and installed Progress/Calendar/Statistics smoke passed. All seven manual routes passed, user-reported; Phase 7 explicitly accepted (PLAN A07/P7); Phase 8 not authorized. Historical findings/deferrals and verification limits preserved.

## Phase 8 checkpoint — accepted

Phase 8 app consumers/three ui-base workers/ui-backup/ui-settings/ui-trakt-sync/ui-premium implemented native and verified. Six local Dagger processors/declarations removed after audit. App interop remains for Phase 9 widget declarations and Phase 10 final cleanup. No Phase 9 widget conversion or Phase 10 registry/meta-annotation API work performed.

[Original reconciliation](../phase-8/evidence/target-reconciliation.md), [report](../phase-8/report.md), [verification](../phase-8/automated-verification.md), [completed checklist](../phase-8/manual-validation.md). Clean/full gates, 29 device tests, scoped audits and installed settings/premium/backup cancellation smoke passed. All eight manual routes complete, user-reported; Phase 8 explicitly accepted (PLAN A08/P8); Phase 9 not authorized. Historical findings/deferrals and limits retained.

## Phase 9 checkpoint — accepted

ui-widgets Phase 9 native annotations/container/adapters and scoped build cleanup implemented. App interop and shared registry/qualifier/scope endpoints deliberately retained. Phase 10 not started or authorized.

[Reconciliation](../phase-9/evidence/target-reconciliation.md), [report](../phase-9/report.md), [verification](../phase-9/automated-verification.md), [passed manual routes](../phase-9/manual-validation.md). Clean/full/unit/lint/R8/install gates, 32 device tests and scoped audits passed. Installed launch/background receiver smoke passed; no Showly launcher widgets were bound during automated smoke. Subsequently all eight manual routes passed, user-reported, including actual launcher widget creation/rendering/updates/interactions/background operation; Phase 9 explicitly accepted (PLAN A09/P9). Review patch removed after acceptance-time reverse-check passed. [Watchlist inclusion observation](../follow-ups/watchlist-widget-inclusion/report.md) unresolved, baseline attribution unknown, investigation deferred/non-blocking. Historical findings/limits preserved. Stop; Phase 10 not authorized.

## Phase 10 checkpoint — accepted

Final shared registry/annotation endpoints and eleven Gradle scripts/catalog cleanup implemented. All 31 modules included in build/unit and four-variant processor audits (124 reports). Global KSP/Room/pinned toolchain preserved. T02–T04 removed in implementation; final acceptance pending.

[Reconciliation](../phase-10/evidence/target-reconciliation.md), [report](../phase-10/report.md), [verification](../phase-10/automated-verification.md), [passed manual checklist](../phase-10/manual-validation.md). Full gate, 32 device tests, removal audits and installed detail/Back smoke passed. All nine manual routes passed, user-reported; completion accepted in PLAN A10/P10. Search crash, missing posters, watchlist inclusion and all diagnostic/signing/runtime limitations preserved. All ten phases complete within accepted scope/limits; [overall final report](../final-report.md) generated after A10. No next experiment authorized.
