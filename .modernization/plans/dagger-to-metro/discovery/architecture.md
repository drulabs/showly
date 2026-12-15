# Baseline architecture and Metro design

Inspected 2026-12-13, clean commit `fb4c5f8260b60d2eb13333be8dc656215159f500` on `experiment/metro`. Settings registers 31 Android modules, no included/convention builds. Main production source plus tests were searched; debug/release build types, no product flavors observed. IDE search found no project AGENTS.md.

| Owner | Existing ownership / creation | Planned Metro representation |
| --- | --- | --- |
| App | Synchronized Kotlin lazy AppComponent; application context bound through factory; inject App after super.onCreate, before settings initialization | One lazy native dependency graph with application scope and factory-supplied qualified Context; same timing |
| ViewModel | Fresh ViewModelComponent per GraphViewModelFactory.create; SavedStateHandle from CreationExtras; AndroidX store/key controls reuse | GraphExtension + factory; same handle and parent graph; 139 case classes retain child scope |
| Android-created objects | 33 exact-class registrations through 13 module facades, plus direct App injection; existing lifecycle hooks | Preserve AndroidGraphOwner and feature visibility; native member injectors/adapters at same hooks |
| Workers | Four handwritten assisted factories, deferred in AppWorkerFactory; unknown class returns null | Native assisted factories and deferred creators, same class names/inputs/scheduling |
| Tests | Ordinary constructor tests; three focused instrumentation classes; no Hilt replacement graph | Preserve assertions and production bootstrap; adapt API representations only |

54 Dagger module declarations include 22 ViewModel modules, 13 Android modules and 19 ordinary/provider/facade modules. AppComponent directly includes 17 ordinary modules plus 13 Android modules; included facades account for the remaining ordinary declarations. Source inventory has 79 ViewModel registrations, 33 Android registrations and 356 files containing an injected constructor; these are source counts, not test counts.

## Toolchain

Gradle 9.6.0; project Kotlin 2.4.21; AGP 9.5.3; KSP 2.3.6; Dagger 2.60.1; Java/Kotlin targets 21. Launcher Oracle JDK 21.0.1; daemon criterion Java 25, vendor unrestricted (actual daemon vendor/patch not captured). Gradle embedded Kotlin 2.3.21 is distinct. macOS 27.0.1 aarch64. App 3.62.0/927; min SDK 24, compile/target 37. Preserve legacy AGP opt-outs and all toolchain versions. Compose is enabled only where previously configured; XML/navigation stay intact.

## Selected release and evidence

Proposed Metro **1.6.1**, stable release/tag shown on the official [release page](https://github.com/ZacSweers/metro/releases/tag/1.6.1). Use this version for plugin/runtime throughout.

- [Tagged installation](https://github.com/ZacSweers/metro/blob/1.6.1/docs/installation.md): Gradle plugin supplies compiler/runtime.
- [Tagged compatibility](https://github.com/ZacSweers/metro/blob/1.6.1/docs/compatibility.md): Kotlin 2.4.20 is tested; 2.4.21 is not explicitly listed. Forward patch compatibility is a hypothesis requiring Phase 1 compilation, not an observed pass.
- [Tagged interop](https://github.com/ZacSweers/metro/blob/1.6.1/docs/interop.md): Dagger can consume Metro accessors; Metro can reuse generated Dagger factories/modules/injectors.
- [Tagged graphs](https://github.com/ZacSweers/metro/blob/1.6.1/docs/dependency-graphs.md): explicit graphs, binding containers and graph extensions.
- [Tagged injection](https://github.com/ZacSweers/metro/blob/1.6.1/docs/injection-types.md): member injection and assisted parameters matched by name.
- [Tagged scopes](https://github.com/ZacSweers/metro/blob/1.6.1/docs/scopes.md) and [bindings](https://github.com/ZacSweers/metro/blob/1.6.1/docs/bindings.md): graph-local caches, native aliases and deferred map values.

Tagged interop/scopes were retrieved through bounded curl after web fetch failures; other tagged pages were read through web tooling. At discovery, Metro had not been applied/resolved/compiled. Phase 1 now applies Metro only to common/app; the pinned release compiled in debug/test/release with the existing Kotlin/AGP/Gradle toolchain, passed R8/lint and eleven device tests. [Phase 1 evidence](../phase-1/automated-verification.md). No version-check suppression or toolchain upgrade was needed; later native-root/mixed-feature compatibility is not implied.

## Revision 2 native integration boundaries

The [granularity assessment](phase-4-granularity.md) replaces the original broad native UI Phase 4 with six runnable checkpoints (4–9), followed by Phase 10 removal. The single parent/child composition retains Class/Provider registries, scope/qualifier recognition and Dagger factory interop while selected features become native. ui-base shared UI converts in Phase 4, its three workers in Phase 8, and its map factory signature in Phase 10. Approved Phase 2 amendment moves all 33 adapters' runtime injector inputs to Metro MembersInjector while preserving legacy multibinding declarations/facade/hooks. MainActivity's existing production contribution compiled successfully before the other 32 changed. Owning feature phases still convert declaration annotations; inherited widget declaration conversion and broad framework verification remain Phase 9. Full Phase 2 automation and successful user manual validation are recorded separately; Phase 2 explicitly accepted (PLAN A02).

## Process and exclusions

App manifest removes WorkManager's default initializer and preserves Configuration.Provider. Project manifest search found no explicit android:process declaration; ProcessPhoenix's existing process check remains unchanged. Merged third-party process behavior is not independently proven by source-manifest search. Six widget services and four inherited-injection providers require the same entry hooks; SearchWidgetProvider has no injected members and is intentionally outside the injector map.

Removal means no project-owned Dagger declarations, processors, bootstrap APIs or temporary Metro-Dagger interop at completion. Trace any retained SDK/tooling injection artifacts independently rather than excluding required SDK transitives. Preserve Room KSP, existing storage/data, XML UI/navigation, scopes/initialization, diagnostics, signing and module boundaries. StrictMode disk/TLS findings are accepted pre-existing debt and out of scope. The intermittent Search-widget/query crash is unresolved, currently not reproducible, with further investigation deferred. Baseline acceptance and passing smoke checks do not establish a verified cause or fix.

## Phase 3 implementation checkpoint — accepted

Native conversion covers data-local/data-remote/repository constructors, thirteen core/app provider containers and two aliases; common dispatcher bindings were already native. Dagger runtime/compiler declarations are removed from all four core modules; only data-local retains KSP for Room. Pinned toolchain unchanged. App/features remain intentionally mixed; root/bootstrap, Class/Provider registries, child scope and lifecycle hooks remain unchanged. Shared preference javax Named keys and common legacy annotation definitions remain under T04, with explicit javax.inject dependency visibility. Native network qualifiers convert together. Clean core rebuild/full gate and fifteen production device tests passed; no whole-project removal claim. User reports all manual validation complete and explicitly approves Phase 3 (PLAN A03); Phase 4 remains unauthorized. [Report](../phase-3/report.md), [verification](../phase-3/automated-verification.md).

## Phase 4 checkpoint — accepted

Shared ui-base non-worker infrastructure and Discover are now native: twelve ViewModel contributions, twenty-one ViewModelScope cases, eighteen AppScope infrastructure classes and one native Android contribution/member field. Existing ViewModelComponent adds native ViewModelScope while retaining legacy ViewModelScoped on the same owner; no scope-definition or registry API change. Native/legacy Class/Provider keys remain one map under the existing app option. ui-base retains Dagger processing for three legacy workers; ui-discover removes its direct Dagger/compiler/KSP integration. Original provider bodies, unscoped ImageTypeProvider and before-super network-sheet hook are unchanged. [Original-target reconciliation](../phase-4/evidence/target-reconciliation.md), [verification](../phase-4/automated-verification.md), [manual checklist](../phase-4/manual-validation.md). User manual validation complete and Phase 4 explicitly accepted (PLAN A04). [Missing posters](../follow-ups/missing-posters/report.md) remain unresolved; investigation deferred outside migration scope. Phase 5 remains unauthorized.

## Phase 5 checkpoint — accepted

Comments/people/gallery/episodes/movie/show DI is now native; streamings removes unused legacy build integration only. All 83 original source targets and 23 contribution keys reconciled; 22 ViewModels, 52 native child cases, application-owned SeasonsCache and seasons member injection retain original owner/demand/hooks. No graph, shared annotation or map API change. Seven modules remove direct Dagger compiler/runtime and redundant local KSP declarations; five newly apply pinned Metro, ui-show drops local includeDagger, global KSP and Room remain unchanged. Source bodies/unscoped status preserved. [Target reconciliation](../phase-5/evidence/target-reconciliation.md), [verification](../phase-5/automated-verification.md), [manual checklist](../phase-5/manual-validation.md). All seven manual routes passed, user-reported; Phase 5 explicitly accepted (PLAN A05). Phase 6 explicitly withheld; poster/Search/StrictMode findings and deferrals retained.

## Phase 6 checkpoint — accepted

Native movie discovery, Search, show/movie collection and list bindings now compose with remaining legacy producers in the same AppComponent/ViewModelComponent. Twenty more native ViewModel aliases and forty-two child cases preserve original ownership; seven native AppScope helpers retain application identity while originally unscoped helpers remain fresh. Eleven native adapter declarations preserve native MembersInjector inputs/facade and twelve member fields, before-super hooks and shared settings/events identity. Class/Provider map APIs/root/child/bootstrap remain unchanged.

[Reconciliation](../phase-6/evidence/target-reconciliation.md), [report](../phase-6/report.md), [automated verification](../phase-6/automated-verification.md), [completed manual checklist](../phase-6/manual-validation.md). Clean/full gates, 23 device tests and representative installed browsing smoke passed; all seven manual routes passed, user-reported; Phase 6 explicitly accepted (PLAN A06/P6). Historical Search crash/poster deferrals and StrictMode limits retained. Phase 7 not authorized.

## Phase 7 checkpoint — accepted

Native Progress/Calendar/Statistics now compose with remaining legacy bindings in the same root/child. Nine ViewModel aliases, eight native child cases and nineteen AppScope producers/helpers preserve original owner/demand. Five native member declarations/fields retain before-super hooks and facade. Legacy widget declarations and services remain unchanged; device tests verify all seven shared native producer identities through five adapters. No root, map or initialization changes.

[Target reconciliation](../phase-7/evidence/target-reconciliation.md), [report](../phase-7/report.md), [verification](../phase-7/automated-verification.md), [completed manual checklist](../phase-7/manual-validation.md). Clean/full gates, 26 device tests, scoped audits and installed Progress/Calendar/Statistics smoke passed. All seven manual routes passed, user-reported; Phase 7 explicitly accepted (PLAN A07/P7); Phase 8 not authorized. Historical findings/deferrals and verification limits preserved.

## Phase 8 checkpoint — accepted

Native app consumers, backup/settings/Trakt/premium and all four assisted workers now compose in the existing root/child. Sixteen ViewModel contributions/child cases, two backup aliases and three AppScope bindings preserve ownership. Native App/direct and five registered Android targets preserve eleven fields and lifecycle/bootstrap ordering. All four handwritten factories and deferred dispatch signatures unchanged; widgets/shared map/meta-annotations stay at their approved boundaries.

[Original reconciliation](../phase-8/evidence/target-reconciliation.md), [report](../phase-8/report.md), [verification](../phase-8/automated-verification.md), [completed checklist](../phase-8/manual-validation.md). Clean/full gates, 29 device tests, scoped audits and installed settings/premium/backup cancellation smoke passed. All eight manual routes complete, user-reported; Phase 8 explicitly accepted (PLAN A08/P8); Phase 9 not authorized. Historical findings/deferrals and limits retained.

## Phase 9 checkpoint — accepted

Eight widget DI sources now native in the existing graph; one inherited settings field across four providers and thirteen service fields retain ownership and lifecycle hooks. Ten Class/Provider contributions unchanged; no second graph. Concrete providers, factories, Search and framework bodies unchanged.

[Reconciliation](../phase-9/evidence/target-reconciliation.md), [report](../phase-9/report.md), [verification](../phase-9/automated-verification.md), [passed manual routes](../phase-9/manual-validation.md). Clean/full/unit/lint/R8/install gates, 32 device tests and scoped audits passed. Installed launch/background receiver smoke passed; no Showly launcher widgets were bound during automated smoke. Subsequently all eight manual routes passed, user-reported, including actual launcher widget creation/rendering/updates/interactions/background operation; Phase 9 explicitly accepted (PLAN A09/P9). Review patch removed after acceptance-time reverse-check passed. [Watchlist inclusion observation](../follow-ups/watchlist-widget-inclusion/report.md) unresolved, baseline attribution unknown, investigation deferred/non-blocking. Historical findings/limits preserved. Stop; Phase 10 not authorized.

## Phase 10 checkpoint — accepted

Existing application graph/child extension now expose KClass/function creator maps. App lookup, AndroidX factory boundary and worker deferred inputs convert coherently. Shared qualifiers and preference keys native, sole AppScope/ViewModelScope ownership retained; obsolete legacy scope deleted. No extra root/registry or eager creators.

[Reconciliation](../phase-10/evidence/target-reconciliation.md), [report](../phase-10/report.md), [verification](../phase-10/automated-verification.md), [passed manual checklist](../phase-10/manual-validation.md). Full gate, 32 device tests, removal audits and installed detail/Back smoke passed. All nine manual routes passed, user-reported; completion accepted in PLAN A10/P10. Search crash, missing posters, watchlist inclusion and all diagnostic/signing/runtime limitations preserved. All ten phases complete within accepted scope/limits; [overall final report](../final-report.md) generated after A10. No next experiment authorized.
