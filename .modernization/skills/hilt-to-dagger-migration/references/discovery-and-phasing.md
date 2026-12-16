# Discovery and phasing

Use this guide before proposing graph changes or assigning batches. Use the [discovery output guide](../assets/discovery-template.md) in the target record root; gates and ownership are defined in [execution and records](execution-and-records.md). Inventory observed usage, including indirect consumers; do not assume an application has every integration listed here.

## Inspection scope

Record module includes, included convention builds, variants/flavors, source sets, generated-source boundaries and excluded/inaccessible paths. Include test-support libraries whose fake bindings live in main sources. Inspect build logic, catalogs, dependency locks/baselines, manifests, resources, CI, documentation and test bootstraps.

Use indexed searches plus actual file reads. Large or abbreviated results, ignored paths, unsuccessful exclusion filters and editor/file synchronization can invalidate a supposedly exhaustive count. State these limits. Generated Hilt code can explain behavior but is not a handwritten call site.

Start with case-insensitive Hilt searches, then search symbols that do not contain that word:

| Category | Search terms / relationships to inspect |
| --- | --- |
| Bootstrap/framework | HiltAndroidApp, AndroidEntryPoint, generated base-class assumptions, Android lifecycle callbacks, Application/onCreate, attachBaseContext, startup providers/initializers, manifest process attributes. |
| Assembly/lifetimes | dagger.hilt, androidx.hilt, InstallIn, DefineComponent, EntryPoint, EntryPoints, EntryPointAccessors, EarlyEntryPoint/EarlyEntryPoints, CustomInject, OptionalInject, scope aliases, Hilt components/scopes/default bindings. |
| Context/default bindings | ApplicationContext, ActivityContext, Application, Activity, Fragment, SavedStateHandle, SavedStateRegistryOwner, ViewModelLifecycle and injection-site expectations. |
| ViewModels/UI | HiltViewModel, hiltViewModel, assisted creation callbacks, by viewModels, activityViewModels, navGraphViewModels, default factories, Navigation entry owners/keys/arguments and Compose locals. |
| Work/background | HiltWorker, HiltWorkerFactory, worker delegation/lookup, assisted Context/WorkerParameters, Configuration.Provider, WorkManager initializers and persisted requests. |
| Tests | HiltAndroidTest, HiltAndroidRule, HiltTestApplication, CustomTestApplication, TestInstallIn, UninstallModules, BindValue/BindValueIntoSet/BindValueIntoMap, test runners, Robolectric application config and helper activities/manifests. |
| Build/config | Hilt plugin IDs, catalogs/accessor aliases, convention registrations, compiler dependencies in all source sets, Hilt flags, generated-class/R8/coverage filters and dependency baselines. |
| Ordinary Dagger to retain | javax.inject or the project's inject namespace, Module, Inject, Binds, Provides, BindsInstance, Component, Subcomponent, Assisted/AssistedInject/AssistedFactory, Provider, Lazy, qualifiers, scopes, Reusable, MapKey and multibindings. |

Search imports, qualified names and references as well as annotations. Existing helpers may hide entry-point access without Hilt in the caller's filename. Trace a consumer to its generated graph responsibility before proposing its replacement.

## Independent target reconstruction

Prefer syntax-aware declaration/reference tools where available. Inspect multiline annotations, Kotlin field/getter use-site targets, import aliases, fully qualified annotations, inherited injected members, generated superclass responsibilities and indirect framework helpers. Text-only discovery must combine annotation/import searches with class hierarchy, entry-point and actual source reads; record unsupported syntax, index limits and excluded source sets.

Build expected responsibilities from the preserved original sources independently of the migrated registrations or the initial search list. Compare expected targets against actual component injection methods, modules, creators, entry hooks and resolution paths in both directions: missing targets and unintended registrations. Explain legitimate non-1:1 mappings. Do not validate an inventory by repeating its original pattern against itself; another agent using that list is not an independent method.

Reconcile at each phase and final review. Compilation does not detect an uncalled members-injection method; verify the concrete lifecycle hook and first read. Include less-used sheets, filters, backup flows, widgets and services where actually present.

## Counting and stable identity

Use stable inventory IDs. A file-level entry is acceptable only if it lists every matching declaration/call/configuration location in that file and maps each responsibility to a replacement.

Separate:

- Files, declarations, annotation occurrences, API call sites, dependency declarations and affected modules.
- Production, flavor alternatives, shared-test, local-test, instrumented-test and build logic.
- Unique test methods, parameterized cases, executed cases and measured code coverage.
- Historical documentation/news/fixture strings versus active DI/configuration.

State the counting rule and reconcile totals. Do not sum overlapping categories into an invented total. Keep original locations as historical evidence after files move; add current status/new paths instead of renumbering IDs.

## Dependency audit

For each candidate, record coordinates/plugin ID, declaration, catalog key/version reference, every direct or inherited consumer, target source set and safe-removal condition.

Common candidates include Dagger Hilt runtime/core/compiler/testing, the Hilt Android Gradle plugin, AndroidX Hilt ViewModel/Compose/Work integrations and their processors, and project-owned Hilt conventions. Discover actual coordinates rather than copying an assumed catalog.

Check:

- Root apply-false aliases, included builds, buildscript classpaths and generated convention accessors.
- Indirect library dependencies and plugin-injected dependencies.
- Production, local-test, instrumented-test and processor configurations.
- Version keys shared with ordinary Dagger or other libraries. Split a shared key before removal if needed; align ordinary Dagger runtime/compiler.
- Other KSP/KAPT processors. Removing Hilt does not justify removing the processing plugin globally.
- Dependency guards/locks and release shrinker rules. Update only evidence-backed changes using the target repository's mechanism.

Unused catalog entries may not appear in a resolved graph. Conversely, no source imports does not prove a Hilt artifact is absent transitively.

## Reconstruct the graph

Make an owner/lifetime table before choosing components. For each Hilt component actually used, list bindings, scope, parent visibility, Android default values, creation trigger and disposal trigger.

Distinguish application-singleton, configuration-retained, Activity, Fragment, view, service and ViewModel owners. An Activity and its retained ViewModel do not share a lifetime. A parent cannot request a child's bindings. Configuration-retained objects must not retain the destroyed Activity.

Map normal module assembly, flavor selection, entry points, assisted parameters, framework injection and fake test graphs together. Preserve current instance identity and lazy construction where observable. Record the selected Dagger alternative and why it preserves the owner, not just an annotation substitution.

## Initialization contracts

For affected stateful/side-effecting bindings and entry paths, record original versus proposed behavior in discovery/initialization-contracts.md:

| Binding / entry path | First demander / chain | Eager, Provider or Lazy boundary | Scope / owner / disposal | Frequency | Thread / blocking | Required order / failure boundary | Evidence / unknown |
| --- | --- | --- | --- | --- | --- | --- | --- |

Separate component construction, provider creation/resolution, object construction, first data load and actual I/O. An identical provider body does not prove identical demand. Inspect the pinned generated Hilt/Dagger code and library implementation when source-level reasoning leaves timing uncertain; use narrow runtime evidence where necessary. Cover relevant Application/provider, Activity restoration, widget/deep-link, service, worker, test and separate-process paths.

Compare startup critical-path work, not just thread labels: dispatching I/O while blocking Application.onCreate is still blocking initialization. Preserve constructor/provider failure timing as well as successful behavior. Do not introduce blanket preloads, new readiness barriers, caching or dispatcher changes to silence a baseline warning. Record uncertain contracts explicitly; optimizations require separate approval.

## Group modules by migration risk

A useful score is the sum of four observed factors, each 0–2:

| Factor | 0 | 1 | 2 |
| --- | --- | --- | --- |
| Hilt responsibility | None | Binding/qualifier assembly | Lifecycle/factory/entry point/custom integration |
| Graph connectivity | Isolated/verification-only | Several known consumers | Root, widely shared or cross-boundary dependencies |
| Environment variation | One composition | Flavor or test variants | Both, custom runners or multiple fake replacements |
| Runtime state | No new owner/state handling | Scoped object/stateful service | Saved state, retained scope, persisted work or early startup |

Use scores to explain risk, not to force equal batch sizes. Source-file/line counts can inform review size but do not substitute for graph complexity. Record unknown factors as unknown, not zero.

Order by dependency feasibility. Suggested cohorts are foundations, shared services, features and Android/root/test integration, with verification-only modules assigned once. Move a prerequisite earlier when necessary, or define a temporary adapter. Before approving batches, use the root temporary-solution register to compare feasible transitional architectures and reasons for rejecting them. Each implementation phase must be a coherent, independently testable behavior increment with a runnable exit state, prerequisites, module/entry-path scope, verification and rollback strategy. A documentation phase is not an implementation increment.

If transitions cannot safely split a cutover, document concrete graph constraints, alternatives rejected, expanded checks and rollback, and obtain explicit approval of that atomic boundary. A small app may also justify one atomic implementation phase. Do not force bridges or split work merely to increase phase count. Material boundary changes return to plan review.

## Intermediate compatibility and retention

For each converted module still consumed by Hilt, choose:

- Explicit inclusion from the active graph; or
- A narrow Hilt module that installs/includes the ordinary Dagger module in the original component.

Keep replacement-sensitive groups separate: one giant adapter can make a fake data module accidentally replace unrelated bindings. Place replacement targets where tests can reach them without a Gradle dependency cycle.

Do not make one graph return objects from a separately constructed singleton component to simulate sharing. Include the same ordinary bindings in the active graph until its root changes.

Maintain the root [temporary-solution register](../assets/temporary-solution-register-template.md) during planning, before each phase and at closeout. A decision to use none needs feasibility evidence and reasons for rejecting alternatives, not a blank table. Track adapters as new inventory sites. Delete them together with affected TestInstallIn targets when explicit roots are ready; verify graph identity and test replacement after removal. Retained exceptions need explicit acceptance and a follow-up owner.

## Discovery completion

Before implementation, every discovered responsibility needs a replacement or explicit open decision; every module needs an owner batch or verification assignment. The discovery output must state validation limits, behavioral acceptance paths and unresolved decisions.

A plan is concrete enough when another agent can identify the next files, graph boundary, prerequisite, validation commands and completion gate without depending on an unrecorded conversation. Keep later batches provisional where upstream choices are unresolved.
