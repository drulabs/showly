# Discovery and phasing

## Establish the starting point

Record branch/revision, working tree state, user changes, requested mode and authorized scope. Read repository instructions and existing migration records. Follow [execution and records](execution-and-records.md) for the user-selected root, gates, snapshots and single acceptance ledger. Use the [discovery output guide](../assets/discovery-template.md).

Determine whether the project actually uses plain Dagger, Hilt, Anvil, generated factories or a mixture. Do not treat Hilt-specific component lifecycles as ordinary Dagger components; inventory their generated behavior before choosing a route.

Record Kotlin, Gradle, AGP where applicable, KSP/kapt, JVM targets and execution JDKs, convention/included builds, plugin resolution and dependency catalogs. Verify the selected Metro release's compatibility and supported interop options from tagged sources.

A plugin artifact's Java requirement, a convention module's bytecode target and Gradle's execution JDK are separate constraints. Do not add the plugin implementation as a convention compile dependency merely to apply a plugin ID. Diagnose variant selection before changing toolchains or suppressing compatibility checks.

## Inventory actual consumers

Search all production/flavor/build-type/test/test-fixture source sets and included builds, excluding generated outputs from editable source counts. Reconcile automated matches with semantic usages.

| Area | Capture |
|---|---|
| Roots | Components, subcomponents, dependencies, builders/factories, instance inputs, accessors and bootstrap calls |
| Bindings | Modules/includes, provider/binds declarations, injectable constructors, members, visibility and source-set selection |
| Lifetime | Scope and qualifier definitions, owners, creation order, child ownership, disposal and coroutine scope use |
| Deferred creation | Lazy/Provider sites, creator maps, side effects and timing requirements |
| Multibindings | Contributions, keys, sets/maps, provider-valued maps and producer/consumer representations |
| Assisted creation | Factory interfaces, parameter types/names/identifiers, callers and generated implementations |
| Framework boundaries | Application/Activity/services, ViewModels, saved state, workers, startup initializers and early access |
| Tests | Alternate roots, fake binding sets, per-test ownership and graph identity assertions |
| Build | Plugin/convention application, direct aliases, processors, generated references and dependency guards |

Include non-Kotlin consumers and Java-facing APIs. Annotation names alone are insufficient: classify each match as active DI, tooling injection, documentation, generated output or unrelated use.

Trace declared dependencies and resolved runtime/compile/processor classpaths separately. Include variants and tests, platform targets, included builds and build logic. Use dependency insight for retained coordinates. Mark unresolved configurations explicitly; a resolution failure cannot prove absence.

## Independent completeness

Use structural declarations/references where available. Combine imports/annotations, semantic usages, actual source reads and owner/caller tracing; include multiline/use-site annotations, import aliases, fully qualified APIs, inherited members and generated factory/superclass responsibilities. A text-only method must state its syntax/index/source-set limitations.

Independently reconstruct expected responsibilities from preserved original sources, not the initial inventory or native registration list. Reconcile in both directions against actual graph/binding/factory/member-injector registrations, lifetimes and lifecycle hooks. Investigate missing and unintended mappings; explain legitimate non-1:1 conversion. A clean Dagger search or another agent repeating the same pattern is not completeness evidence.

Repeat per relevant phase and baseline-to-final. Include less-used framework/external/background paths where present. Compilation cannot detect an injector never called by the real entry point. Automatic-injection tests must attach/create through that entry point without manual test-side injection.

## Initialization contracts

In discovery/initialization-contracts.md compare affected bindings and process entry paths:

| Binding / entry | Original first demand / dependency chain | Eager/Provider/Lazy | Owner/scope/disposal | Frequency | Thread/blocking/order/failure timing | Proposed behavior / evidence / unknown |
| --- | --- | --- | --- | --- | --- | --- |

Separate graph construction, provider-map creation, object instantiation, asynchronous loading and actual I/O. Inspect pinned generated/library code when semantics are unclear, then targeted runtime evidence as needed. Cover actual JVM/application, Android provider/Activity/Fragment/ViewModel/worker/widget/receiver, tests and special-process paths where applicable.

Preserve startup critical-path prerequisites, not just thread labels. No blanket preload, forced resolution, extra blocking, caching or asynchronous-readiness design to silence diagnostics. Record necessary deltas, risks and verification in the plan for explicit separate approval. Existing debt/performance optimization remains outside parity scope.

## Baseline and invariants

Capture representative passing behavior and existing failures with exact task/test identities. Use [verification and closeout](verification-and-closeout.md) for comparable diagnostics, causal classification and selective evidence; do not infer execution from task success.

Agree on relevant checks and exclusions rather than prescribing a fixed list. Typical invariants include:

- Same parent-scoped object shared across consumers; separate child owners receive separate child-scoped instances.
- No Activity, request or session object retained by a longer-lived graph.
- ViewModel owner/key/arguments/extras/saved-state behavior preserved.
- Deferred creators remain deferred; unscoped providers retain repeated-creation behavior.
- Persisted worker names, delegation inputs and scheduling semantics unchanged.
- Test fake compositions stay isolated from production bindings and other tests.
- Existing stored data survives upgrade and relaunch.

Use targeted tests where they resolve a real migration risk; avoid tests that merely restate annotation syntax.

## Phase design

Choose the number of phases from dependency direction, graph boundaries and runnable integration slices. An example sequence is discovery, interop pilot, root cutover, native bindings/integration, removal audit and final verification. Combine or split stages as evidence requires; this is not a mandatory phase count.

Assign every discovered module/site an owner phase, prerequisites, planned replacement, tests and cleanup condition. Each implementation phase needs a coherent independently testable behavior increment, runnable exit and rollback boundary. Documentation/review-only phases do not demonstrate incremental implementation. Update assignments after discovery, not just the summary status.

Before choosing boundaries, assess feasible tagged-release-supported interop/native transitions in the root [temporary register](../assets/temporary-solution-register-template.md), including rejected options and reasons. A no-bridge choice requires graph/ownership/testability evidence, not an empty assessment. Never invent unsupported compatibility or a duplicate singleton graph to split work.

An atomic cutover is allowed when technically necessary or demonstrably safer: record constraints, alternatives rejected, expanded verification, rollback and obtain explicit approval. Do not use file count alone to justify or reject it. Material phase/design changes return to plan review before dependent edits.

A root cutover can require processing or metadata changes in upstream modules. Do not defer necessary integration while declaring a broken graph stage complete. A real pilot must feed an existing consumer and preserve graph ownership; an unused sample graph proves little.

For each phase specify:

1. Concrete changes and scope boundaries.
2. Temporary entries introduced, continued or closed.
3. Exact build/test/runtime gates and baseline exceptions.
4. Application variants and representative startup/interaction evidence.
5. Documentation updates and mandatory explicit user acceptance.

Keep all affected applications buildable, installable and runnable at phase completion. If a gate cannot be verified, record pending/blocked and follow the agreed checkpoint process.

## Maintain records

After each meaningful discovery or completed phase, reconcile the living plan, site/module assignments, source inventory, dependency audit and temporary register. Preserve historical phase IDs and outcomes when replanning.

Phase reports should identify commands, failures/corrections, fresh versus carried evidence and manual results. A final report reconciles removal claims with these records. Use the bundled templates as adaptable outlines; avoid duplicate files that provide no distinct information.

Plan approval and every phase acceptance are mandatory under the execution contract. Do not ask repeatedly for ordinary approved-phase edits, invent user acceptance or proceed from a waiting state.
