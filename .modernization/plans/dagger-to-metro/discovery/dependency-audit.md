# Dependency audit and removal boundary

Baseline B0. Source configuration audit covers all 31 module scripts plus root/settings/catalog; 28 modules declare Dagger runtime/compiler. KSP is applied root-wide; data-local additionally uses Room compiler. No kapt or included build was found in inspected scripts.

| ID | Declaration / consumers | Disposition / safe removal | Baseline resolved evidence |
| --- | --- | --- | --- |
| D01 | catalog dagger 2.60.1, libs.dagger / libs.dagger.compiler; 28 module declaration pairs | Replace/remove only after last project consumer. Native pilot may retain legacy annotation dependency until shared definitions are native | App debug/release runtime contains Dagger 2.60.1; app debug processor contains dagger-compiler/spi 2.60.1 |
| D02 | javax.inject:1 and jakarta.inject-api:2.0.1 | Native project injection APIs at completion; trace retained SDK/tooling transitive origins separately | Both appear under Dagger in baseline debug/release/unit runtime reports |
| D03 | KSP 2.3.6, root-wide application and data-local Room processor | Retain unrelated KSP/Room; do not remove globally when deleting Dagger processor declarations | Existing build processes Room; per-module processor removal audit planned |
| D04 | Metro plugin/runtime 1.6.1 introduced in Phase 1 common/app only | Same pinned version; other source compilations unchanged | Actual debug/test/release compilation and dependencyInsight confirm runtime/runtime-jvm 1.6.1; eleven device tests passed; see phase-1 evidence |
| D05 | Proposed Metro interop-dagger and includeDagger | Temporary T02 through phases 4–9, removed at Phase 10 after native consumers/metadata verified | Not present at B0; tagged Gradle integration adds it when enabled |
| D06 | Proposed class-key interop / javax Provider registries | Temporary T03 retained through feature phases 4–9; shared endpoints convert together at Phase 10 | Root/child/factory/test source sites in inventory |
| D07 | Shared ApplicationContext/ViewModelScoped annotations | Meta-annotations stay legacy while Dagger consumers survive; native at Phase 10 | T04 explicitly owns compatibility, not an unrecorded leftover |

## Revision 2 processor ownership

ui-base remains mixed after Phase 4: native shared UI/containers/constructors plus three legacy assisted workers. Its Dagger processor must remain until those worker consumers convert in Phase 8. Other features remove processors only after their own actual constructor/member/module consumers are gone. Remaining interop/runtime declarations and shared registry Provider requirements persist explicitly until Phase 10. Source module contents, not a native label on the Gradle module, determine removal readiness. See [assessment](phase-4-granularity.md).

## Queries actually resolved

Executed `./gradlew :app:dependencies --configuration <configuration> --console=plain` separately for debugRuntimeClasspath, releaseRuntimeClasspath, debugAndroidTestRuntimeClasspath and debugUnitTestRuntimeClasspath. All exited 0 and full outputs were read; no FAILED marker observed.

- Debug/release app runtime: Dagger 2.60.1 plus javax/jakarta injection transitives.
- Debug unit runtime: same Dagger/injection artifacts.
- Android-test runtime report contains no Dagger coordinate; this report does not independently contain the target app's runtime and must not be interpreted as proof of project removal.
- App kspDebugKotlinProcessorClasspath resolved Dagger compiler/runtime/spi and javax/jakarta dependencies.

The initial attempt repeated :app:dependencies with multiple configurations in one invocation. Gradle executed one task and emitted only the final kspDebugKotlinProcessorClasspath report. It is evidence **only for that processor configuration**, not five audits. Runtime/test reports were therefore queried separately. No unresolved configuration is treated as absence.

## Remaining audit scope

Discovery did not resolve every compile, release-test, plugin or all 28 module processor graph individually. These are explicit phase/final gates, not a baseline zero-artifact claim. Native cleanup must inspect app debug/release compile/runtime, unit/instrumentation compile/runtime, plugin/buildscript resolution and every remaining module's relevant debug/release processor configurations, using actual discovered names. Query tasks separately where Gradle would collapse repeated tasks.

Project-owned declarations/interop must be gone. A required external SDK/tooling injection artifact, if discovered, is a separately attributed boundary; do not exclude it blindly, replace the SDK or upgrade unrelated libraries. No dependency-lock/guard regeneration is authorized by a passing source search.

## Phase 3 implementation checkpoint — accepted

Native conversion covers data-local/data-remote/repository constructors, thirteen core/app provider containers and two aliases; common dispatcher bindings were already native. Dagger runtime/compiler declarations are removed from all four core modules; only data-local retains KSP for Room. Pinned toolchain unchanged. App/features remain intentionally mixed; root/bootstrap, Class/Provider registries, child scope and lifecycle hooks remain unchanged. Shared preference javax Named keys and common legacy annotation definitions remain under T04, with explicit javax.inject dependency visibility. Native network qualifiers convert together. Clean core rebuild/full gate and fifteen production device tests passed; no whole-project removal claim. User reports all manual validation complete and explicitly approves Phase 3 (PLAN A03); Phase 4 remains unauthorized. [Report](../phase-3/report.md), [verification](../phase-3/automated-verification.md).

## Phase 4 checkpoint — accepted

Shared ui-base non-worker infrastructure and Discover are now native: twelve ViewModel contributions, twenty-one ViewModelScope cases, eighteen AppScope infrastructure classes and one native Android contribution/member field. Existing ViewModelComponent adds native ViewModelScope while retaining legacy ViewModelScoped on the same owner; no scope-definition or registry API change. Native/legacy Class/Provider keys remain one map under the existing app option. ui-base retains Dagger processing for three legacy workers; ui-discover removes its direct Dagger/compiler/KSP integration. Original provider bodies, unscoped ImageTypeProvider and before-super network-sheet hook are unchanged. [Original-target reconciliation](../phase-4/evidence/target-reconciliation.md), [verification](../phase-4/automated-verification.md), [manual checklist](../phase-4/manual-validation.md). User manual validation complete and Phase 4 explicitly accepted (PLAN A04). [Missing posters](../follow-ups/missing-posters/report.md) remain unresolved; investigation deferred outside migration scope. Phase 5 remains unauthorized.

## Phase 5 checkpoint — accepted

Comments/people/gallery/episodes/movie/show DI is now native; streamings removes unused legacy build integration only. All 83 original source targets and 23 contribution keys reconciled; 22 ViewModels, 52 native child cases, application-owned SeasonsCache and seasons member injection retain original owner/demand/hooks. No graph, shared annotation or map API change. Seven modules remove direct Dagger compiler/runtime and redundant local KSP declarations; five newly apply pinned Metro, ui-show drops local includeDagger, global KSP and Room remain unchanged. Source bodies/unscoped status preserved. [Target reconciliation](../phase-5/evidence/target-reconciliation.md), [verification](../phase-5/automated-verification.md), [manual checklist](../phase-5/manual-validation.md). All seven manual routes passed, user-reported; Phase 5 explicitly accepted (PLAN A05). Phase 6 explicitly withheld; poster/Search/StrictMode findings and deferrals retained.

## Phase 6 checkpoint — accepted

Five Phase 6 modules remove direct Dagger runtime/compiler and redundant local KSP declarations. Existing Metro plugins retained; local includeDagger removed from search/show+movie collections. ui-discover-movies keeps includeJavax for shared ApplicationContext; ui-lists keeps includeJavax and explicit javax.inject:1 for shared tipsPreferences Named key. All five debug/release compile reports have no Dagger; ten processor reports empty; runtime Dagger 2.60.1/interop-dagger 1.6.1 traced through ui-base's deferred workers. No transitive exclusion. Root global KSP/Room unchanged; T02 shrinks, T03/T04 remain.

[Reconciliation](../phase-6/evidence/target-reconciliation.md), [report](../phase-6/report.md), [automated verification](../phase-6/automated-verification.md), [completed manual checklist](../phase-6/manual-validation.md). Clean/full gates, 23 device tests and representative installed browsing smoke passed; all seven manual routes passed, user-reported; Phase 6 explicitly accepted (PLAN A06/P6). Historical Search crash/poster deferrals and StrictMode limits retained. Phase 7 not authorized.

## Phase 7 checkpoint — accepted

Four modules remove direct Dagger/compiler/local KSP declarations; statistics modules newly apply pinned Metro, progress modules remove local includeDagger. Four-module debug/release compile reports contain no Dagger; eight processor reports empty; runtime Dagger 2.60.1/interop-dagger 1.6.1 traced through ui-base's deferred workers. Root global KSP/Room retained; no required transitive excluded. T02 shrinks; T03/T04 remain.

[Target reconciliation](../phase-7/evidence/target-reconciliation.md), [report](../phase-7/report.md), [verification](../phase-7/automated-verification.md), [completed manual checklist](../phase-7/manual-validation.md). Clean/full gates, 26 device tests, scoped audits and installed Progress/Calendar/Statistics smoke passed. All seven manual routes passed, user-reported; Phase 7 explicitly accepted (PLAN A07/P7); Phase 8 not authorized. Historical findings/deferrals and verification limits preserved.

## Phase 8 checkpoint — accepted

Six modules remove direct Dagger/compiler/local KSP; premium adds pinned Metro. Five libraries have no Dagger debug/release compile/runtime match; app retains Dagger 2.60.1/interop-dagger 1.6.1 via retained app configuration and ui-widgets at runtime. All twelve scoped processor configurations empty; root global KSP/Room untouched. ui-base/backup/Trakt keep includeJavax/explicit javax.inject for retained contracts. T02 now app interop/widget declarations; T03/T04 remain.

[Original reconciliation](../phase-8/evidence/target-reconciliation.md), [report](../phase-8/report.md), [verification](../phase-8/automated-verification.md), [completed checklist](../phase-8/manual-validation.md). Clean/full gates, 29 device tests, scoped audits and installed settings/premium/backup cancellation smoke passed. All eight manual routes complete, user-reported; Phase 8 explicitly accepted (PLAN A08/P8); Phase 9 not authorized. Historical findings/deferrals and limits retained.

## Phase 9 checkpoint — accepted

Widget direct Dagger/compiler/local KSP and includeDagger removed. Widget debug/release compile/runtime reports have no Dagger; app retains Dagger 2.60.1/interop-dagger 1.6.1 through its own configuration. Both scoped processor paths empty. Global KSP/Room unchanged. T02 now final app interop removal; T03/T04 remain for Phase 10.

[Reconciliation](../phase-9/evidence/target-reconciliation.md), [report](../phase-9/report.md), [verification](../phase-9/automated-verification.md), [passed manual routes](../phase-9/manual-validation.md). Clean/full/unit/lint/R8/install gates, 32 device tests and scoped audits passed. Installed launch/background receiver smoke passed; no Showly launcher widgets were bound during automated smoke. Subsequently all eight manual routes passed, user-reported, including actual launcher widget creation/rendering/updates/interactions/background operation; Phase 9 explicitly accepted (PLAN A09/P9). Review patch removed after acceptance-time reverse-check passed. [Watchlist inclusion observation](../follow-ups/watchlist-widget-inclusion/report.md) unresolved, baseline attribution unknown, investigation deferred/non-blocking. Historical findings/limits preserved. Stop; Phase 10 not authorized.

## Phase 10 checkpoint — accepted

Project-owned Dagger/Javax declarations, catalog aliases and interop options/runtime removed. Eight production/test classpaths and 124 module KSP processor reports are clear; Room retained. Four app compiler-plugin reports retain native Metro 1.6.1 without interop. AGP 9.5.3 → bundletool 1.18.3 → Dagger 2.28.3/Javax and AGP sdk-common/builder Javax are required tooling, retained/classified, not app DI. No exclusions/toolchain changes.

[Reconciliation](../phase-10/evidence/target-reconciliation.md), [report](../phase-10/report.md), [verification](../phase-10/automated-verification.md), [passed manual checklist](../phase-10/manual-validation.md). Full gate, 32 device tests, removal audits and installed detail/Back smoke passed. All nine manual routes passed, user-reported; completion accepted in PLAN A10/P10. Search crash, missing posters, watchlist inclusion and all diagnostic/signing/runtime limitations preserved. All ten phases complete within accepted scope/limits; [overall final report](../final-report.md) generated after A10. No next experiment authorized.
