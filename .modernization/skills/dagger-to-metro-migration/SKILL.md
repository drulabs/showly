---
name: dagger-to-metro-migration
description: Plan and execute a staged migration from Dagger dependency injection to native Metro in Kotlin JVM or Android projects. Use for dependency graph discovery, temporary Metro Dagger interop, native binding and factory conversion, Dagger removal audits, and migration reports. Not for ordinary Dagger fixes or removing Hilt while retaining Dagger.
---

# Dagger to Metro migration

Preserve the existing DI design, ownership and initialization semantics. Discover the repository before choosing Metro syntax, versions or phase boundaries. Keep unrelated architecture, SDKs, processors and stored data intact.

## Scope and approval

Discussion/planning does not authorize implementation. General migration activation permits discovery and non-invasive baseline checks, then a concrete plan for explicit approval. It does not approve a plan that did not yet exist.

Execute one approved phase at a time. Finish its automated verification, report and focused manual checklist, then stop for explicit phase acceptance before any next-phase implementation or cleanup. Test success, editor acceptance, silence and previous-phase approval are insufficient. A phase without a manual journey still needs approval. Routine work within the approved phase needs no repeated permission.

Read [execution and records](references/execution-and-records.md) before discovery/execution and on resume. It owns the gate, snapshot, background-session and artifact contract. Accepted state includes scoped uncommitted/unsaved content where relevant; HEAD alone does not accept the working tree.

## Load by task

- Discovery/design/phasing: [discovery and phasing](references/discovery-and-phasing.md), [discovery output guide](assets/discovery-template.md) and [plan](assets/plan-template.md).
- Technical edits: applicable [native migration](references/native-migration.md) sections. Check the selected release's tagged sources and compatibility; do not assume latest APIs.
- Baseline/checks/corrections: [verification and closeout](references/verification-and-closeout.md).
- Outputs as needed: [phase report](assets/phase-report-template.md), [verification record](assets/verification-record-template.md), [temporary register](assets/temporary-solution-register-template.md), [final report](assets/final-report-template.md).
- **Maintenance/evaluation only:** [validation scenarios](references/validation-scenarios.md). Ordinary migrations must not load the full evaluation catalog.

## Migration invariants

- Define removal scope: project-owned Dagger DI, processing/build integration and temporary Metro interop versus third-party artifacts. Trace SDK transitives and tooling injection separately; surface conflicts rather than replacing unrelated SDKs or excluding required dependencies.
- Keep one authoritative graph per owner; preserve parent/child identity, visibility, scope, runtime inputs and disposal. Interop does not automatically translate component hierarchies.
- Preserve demand, Provider/Lazy boundaries, order, threading/blocking, frequency and failure timing. Do not add preloads, caches or readiness barriers to silence warnings.
- Preserve native collection keys/deferred creators, assisted parameter identity, Android lifecycle/saved-state ownership, persisted worker routes and fake isolation.
- Keep affected applications buildable, installable and runnable at each phase exit. A pilot must feed a real existing consumer. Evaluate feasible transitions before atomic cutover; the temporary register actively informs planning.
- Remove interop, Dagger processing and obsolete declarations only after their last consumers are gone. Retain unrelated KSP/kapt and tooling. Verify source and resolved runtime/test/processor/included-build classpaths separately.
- Use supported repository tools and protect unsaved changes. Do not clear installed data, overwrite screenshot baselines or relax tests to hide regressions.

## Execute and close

Implement coherent plugin/metadata, root/factory, native-binding and removal increments according to the approved graph-driven plan; these are responsibilities, not a fixed phase count. Independently reconstruct original responsibilities and reconcile actual replacements and lifecycle hooks. Compare diagnostics against baseline before causal corrections.

Record observed task/runner results and limits, update inventory/register and present phase evidence. Stop at acceptance. Only after all phases are explicitly accepted, create the overall final report separately from the final phase report. Preserve unresolved symptoms and baseline debt. Completion does not authorize another migration, commit, push or publication.
