# Phase 4 granularity reassessment — revision 2

Date: 2026-12-13, 15:46 IST (10:16 UTC inspection checkpoint). Documentation/design only; no implementation authorized. Baseline remains fb4c5f8260b60d2eb13333be8dc656215159f500. Working tree has the proposed migration record directory untracked; no application/build/test changes.

## Finding

The original all-UI Phase 4 is **not technically required to be atomic**. The native application/child graphs introduced in Phase 2 can resolve a mixture of native metadata and retained Dagger factories/modules through the pinned release's interop. Phase 3 makes the common/data/repository providers native without removing that interop. A downstream module dependency therefore does not by itself require the caller's and dependency's DI annotations to change together.

This is a source/tag-based feasibility conclusion, not a mixed-build result. No Metro compilation experiment was run because implementation is not authorized. Phase 4's proposed mixed native/legacy production integration must validate the conclusion; material incompatibility returns to plan review.

## Inspected evidence

- All 31 module Gradle scripts read through IDE buffers; declared feature dependency edges extracted from implementation/project calls. Every source-file/registration count remains the existing B0 inventory.
- Original DI source bodies and cross-feature imports examined for factory, constructor, inherited member, scope and map-boundary responsibilities. A declared module dependency may represent arguments, resources or navigation rather than an injected object.
- Native root/extension composition is explicit; the registry facade AndroidMembersInjector contains only inject(Any), so native per-feature injectors can replace adapters without changing unconverted feature adapters.
- GraphViewModelFactory and root/child maps currently expose Class and javax Provider. Keep this one shared representation through Phases 4–9, rather than converting the registry contract alongside the first feature.
- Shared ApplicationContext and ViewModelScoped retain their legacy meta-annotations, and the native graph retains compatibility scope support, until surviving Dagger consumers are gone. This extends recorded T03/T04; it does not introduce a new graph/cache.

Official **1.6.1** sources checked:
- [Interop — Runtime / Dagger and map keys](https://github.com/ZacSweers/metro/blob/1.6.1/docs/interop.md): reuses Dagger-generated constructor/assisted/member/module factories; supports javax Provider/Lazy; Class/KClass map compatibility is explicit and off by default.
- [Bindings — multibindings](https://github.com/ZacSweers/metro/blob/1.6.1/docs/bindings.md): map values can be deferred functions; native aliases/contributions exist.
- [Injection — assisted and members](https://github.com/ZacSweers/metro/blob/1.6.1/docs/injection-types.md): native assisted inputs use names and native MembersInjector calls inject(target).

Interop source was retrieved with bounded curl after web fetch failure. These sources support the mixed architecture; they do not prove this repository's Kotlin/AGP/compiler combination. Existing Phase 1 compatibility gate remains unchanged.

## Actual feature dependency graph

All DI-bearing UI features depend on ui-base/common/repository foundations directly or through the graph; ui-model/ui-navigation carry model/navigation contracts and remain verification-only for DI implementation. Additional declared feature edges:

| Consumer | Additional UI module dependencies |
| --- | --- |
| ui-episodes | ui-comments |
| ui-movie | ui-people, ui-comments, ui-streamings |
| ui-progress | ui-episodes |
| ui-settings | ui-backup |
| ui-show | ui-episodes, ui-comments, ui-streamings, ui-people |
| ui-widgets | ui-episodes, ui-progress, ui-progress-movies |

No cycle among these feature modules was found in the declared graph. In particular:
- ui-base does not depend on a concrete feature. Its native shared classes may feed legacy worker factories: those factories receive dependency providers; they do not need a second production root. Keep its Dagger processor for the three still-legacy assisted workers until Phase 8.
- ui-discover depends on the shared foundations, not details/progress/backup. Its four ViewModels, three child-scoped cases, unscoped phone/tablet ImageTypeProvider and corrected network sheet make a representative real native feature after shared UI conversion.
- ui-movie/ui-show consume comments/people/streamings; ui-show and ui-progress also depend on ui-episodes. A source import of PersonDetailsArgs in the detail ViewModels is an argument contract, not a shared DI owner. These edges determine ordering and repeated detail/back-stack checks, not mandatory atomic annotation changes.
- ui-widgets directly injects CalendarFutureCase/CalendarRecentsCase/ProgressItemsCase from ui-progress and their movie counterparts from ui-progress-movies. Convert those producers first, then verify the widgets still work while legacy, before the widget-specific native checkpoint.
- ui-settings depends on ui-backup; app MainBackupCase calls BackupExportScheduleWorker scheduling and MainTraktCase calls shared worker scheduling. AppWorkerFactory routes all four worker factories. These give the worker/backup/settings/shell checkpoint a concrete integration journey. Static schedule calls, AppLanguage and widget-update calls do not require all participants' injection annotations to change together.

## Revised increments and accounting

Original Phase 4 is replaced by six separately implemented, runnable, verified and accepted checkpoints. Original Phases 1–3 stay intact. Original Phase 5 removal becomes Phase 10. No phase has executed; no historical implemented phase is renumbered.

| Phase | Cohesive behavior / boundary | Modules | ViewModels | Child-scoped case classes | Android registry entries |
| --- | --- | --- | --- | --- | --- |
| 4 | Shared sheets + native Discover shows pilot | ui-base, ui-discover | 12 | 21 | 1 |
| 5 | Detail / episode / comments / people / artwork flow | ui-comments, ui-people, ui-gallery, ui-streamings, ui-episodes, ui-movie, ui-show | 22 | 52 | 1 |
| 6 | Discovery movies / search / collection / list flows | ui-discover-movies, ui-search, ui-my-shows, ui-my-movies, ui-lists | 20 | 42 | 11 |
| 7 | Progress / calendar / statistics producers | ui-progress, ui-progress-movies, ui-statistics, ui-statistics-movies | 9 | 8 | 5 |
| 8 | Workers / backup / settings / app shell | ui-backup, ui-settings, ui-trakt-sync, ui-premium, app; plus deferred ui-base worker classes | 16 | 16 | 5 |
| 9 | Android widgets and services | ui-widgets | 0 | 0 | 10 |
| Total | Original Phase 4 scope | 23 UI modules + app consumers | 79 | 139 | 33 |

Phase 4 excludes three ui-base assisted workers and leaves GraphViewModelFactory's map signature unchanged. Phase 8 converts all four worker assisted factories (three in ui-base, one in ui-backup) plus AppWorkerFactory; no worker counts are implied by the table's constructor/case columns. Direct App injection is additional to the 33 registry entries.

### Why these groups, rather than one phase per module or one whole-UI cutover?

Each group has a distinct production verification route and failure boundary: shared-sheet/native feature interop; detail/back-stack/arguments; collection/filter/search state; progress/calendar calculations feeding still-legacy widgets; worker routing/backup/settings; actual framework widget lifecycle. Supporting leaf modules are grouped with their detail consumers so their smaller changes share one meaningful end-to-end route. Search/collection features share foundation owners but not an SCC; grouping them is an operational review batch, not a technical assertion that all five must change at once. Progress/statistics and widgets have separate gates because producer binding identity and framework dispatch are different risks.

These are six implementation increments, not documentation-only phases or unverified subtasks inside one phase. Splitting further is possible, but no source/tag evidence requires a phase per individual annotation/module. Conversely, the former 79/139/33/four-factory cutover had no dependency-based atomic justification.

## Small coordination boundaries that remain

| Boundary | Minimum coherent edit / reason | What need not change at that checkpoint |
| --- | --- | --- |
| Native feature binding | Constructor/provider/alias, its native container/map contribution and required Metro metadata must resolve together | Other feature contributions, registry API and graph owner |
| Shared registry API (Phase 10) | Root/child accessor types + GraphViewModelFactory + App.injectAndroid lookup + associated tests must agree when switching Class/Provider to KClass/deferred creators | Native feature bodies already accepted; no eager registry and no duplicate parallel registries |
| Feature member adapter | Native member annotation/metadata, corresponding native injector request/call, exact class registration and real first-use hook remain consistent | Other feature adapters can remain Dagger-generated through interop |
| Widget inheritance family (Phase 9) | BaseWidgetProvider injected field plus all four subclass injector routes must retain inherited injection; do not leave a legacy generated injector that misses a newly native parent field | Six services do not share this inheritance constraint; tested in same widget-flow checkpoint for regression localization |
| Worker parameter matching (Phase 8) | Each factory's assisted names/types must match its own constructor; align backup appContext/context with its caller contract | Four unrelated worker classes need not be atomic; grouped because the same AppWorkerFactory dispatch/early-startup test verifies all four |
| Shared qualifier/scope definitions (Phase 10) | Last legacy processor/annotation consumer must be gone before removing recognition of shared legacy meta-annotations/scopes | All UI feature implementation need not change at the same time |
| ui-base mixed contents (Phases 4/8) | Keep worker declarations and their Dagger processor alive while making the rest native; remove processor only after last worker consumer | Entire ui-base module does not have to be converted atomically |

A coordinated boundary means one runnable exit, not permission to relax ownership, ordering, visibility, saved state or diagnostic policies. Parent/child and application binding identity stay authoritative throughout.

## Alternatives assessed

| Alternative | Disposition / concrete reason |
| --- | --- |
| Preserve original whole-UI Phase 4 | Rejected: no feature graph cycle or selected-release limitation requires it; broad shared API conversion had been bundled unnecessarily |
| Convert global maps/providers with first native feature | Rejected: forces root/factory/test endpoints together and obscures feature regressions; retain documented Class/Provider interop until Phase 10 |
| New native/legacy registries or application graphs in parallel | Rejected: unnecessary map-merging/ownership paths; existing interop and stable facade suffice |
| Change shared scope/qualifier meta-annotations early | Rejected: surviving Dagger processors may stop recognizing those responsibilities; keep T04 until last consumer |
| Convert all ui-base declarations including workers in pilot | Rejected: worker lifecycle/assisted behavior is independent of Discover/shared-sheet integration; preserve worker compatibility until dedicated checkpoint |
| One phase per feature module or worker | Feasible but not selected: no independent ownership or failure-timing need found; chosen behavior groups give useful route coverage without a gate for every small leaf |
| Convert widgets before progress producers | Feasible through interop but not selected: producer-first gate tests native cases through legacy widgets, then isolates native inherited member injection |
| Move every Android target into one final framework phase | Rejected: normal feature member injection belongs with that feature; only inherited widget/provider/service risks get their own checkpoint |

## Evidence and approval limits

No source/build/test implementation, Metro compilation, new device journey, signed package, benchmark or test execution occurred in this replan. Existing B0 build/nine-test results remain historical baseline evidence, not validation of revision 2's mixed architecture. Per-phase build/unit/lint/R8/install/focused-device gates remain mandatory, with new targeted coverage where a real migration risk is introduced; manual routes and explicit acceptance are required for every phase.

The intermittent Search-widget/query crash is **unresolved, currently not reproducible; further investigation deferred**. User acceptance of the baseline, injection correction and ordinary widget operation does not establish a crash fix. Investigation remains user-owned for reauthorization/reproduction; capture route/stack/snapshot if it recurs. Do not widen this migration into speculative crash/startup fixes. StrictMode violations remain pre-existing, unchanged and out of scope.

Approval authority: [PLAN revision 2](../PLAN.md). Stop for explicit plan/Phase 1 approval.
