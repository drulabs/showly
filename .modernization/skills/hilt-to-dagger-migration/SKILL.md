---
name: hilt-to-dagger-migration
description: Plan, discover, and execute Android Hilt-to-plain-Dagger migrations while preserving graph lifetimes, Android entry points, ViewModel ownership, background work, and test isolation. Use for Hilt removal or an authorized migration phase; not for adopting Hilt or migrating to another DI framework.
---

# Hilt to plain Dagger migration

Replace Hilt's generated Android integration with explicit Dagger graphs while preserving behavior and architecture. Retain useful ordinary Dagger bindings. The bundle is self-contained; no originating project, fixed tool server or separate skill is required.

## Scope and acceptance

Infer advice, discovery, plan-only, named-phase or full-migration scope from the request. Advice does not edit; discovery and planning do not implement application/build/test changes. General migration authorization permits discovery and baseline verification, but **does not approve a subsequently generated plan**.

Before implementation, present a concrete plan and obtain explicit approval. Execute one approved phase at a time. Complete its automated verification, report and manual checklist, then **stop for explicit phase acceptance before starting the next phase**. Tests passing, silence, editor acceptance and broad migration authorization do not accept a phase. A phase with no applicable manual journey still requires approval. Ordinary work inside the approved phase needs no repeated permission.

Read [execution and records](references/execution-and-records.md) before discovery/execution and on resume; it owns the detailed gate, snapshot and artifact contract. Accepted snapshots must identify actual scoped implementation, including relevant uncommitted and unsaved changes; Git HEAD alone does not accept the working tree.

## Load by task

- Discovery/design: [discovery and phasing](references/discovery-and-phasing.md); use the [discovery output guide](assets/discovery-template.md) and [plan template](assets/plan-template.md).
- Graph/factory/framework/build edits: applicable sections of [Dagger replacements](references/dagger-replacements.md).
- Baseline, phase verification or corrective diagnosis: [verification and closeout](references/verification-and-closeout.md).
- Records when needed: [phase report](assets/phase-report-template.md), [verification record](assets/verification-record-template.md), [temporary solutions](assets/temporary-solution-register-template.md), [overall final report](assets/final-report-template.md).
- **Skill maintenance/evaluation only:** [validation scenarios](references/validation-scenarios.md). Do not load these during ordinary migration execution.

## Invariants

1. Preserve graph-local instance identity and actual singleton, retained, Activity, Fragment, view, service and ViewModel ownership. A scope name does not share instances across component instances.
2. Keep one authoritative production graph per intended owner/process. Never simulate sharing with a second singleton graph alongside live Hilt.
3. Preserve initialization demand, order, threading, blocking, frequency and failure boundaries as well as availability before earliest use. Do not replace lazy resolution with preloading or change dispatchers/readiness as a migration shortcut.
4. Preserve AndroidX ViewModel store owners, keys, arguments, CreationExtras, saved state and resource disposal; do not construct ViewModels during ordinary recomposition.
5. Preserve persisted worker identities, input/routing keys, unique-work policy and scheduling behavior.
6. Install test roots before framework launch, with graph-local fake identity and isolation. Production startup needs its own evidence.
7. Keep intermediate states runnable. Consider feasible transitional architectures explicitly; the root temporary-solution register informs phase boundaries and cleanup.
8. Retain ordinary Inject/Module/Binds/Provides, Provider/Lazy, qualifiers, scopes, multibindings, assisted injection and unrelated processors. Preserve compatible pinned tooling.
9. Do not combine unrelated startup, navigation, storage, processing-backend or library redesigns with this migration. Proposed semantic changes require separate approval.
10. Separate implementation, source/configuration cleanup, resolved dependency cleanup, executed verification and user acceptance. Preserve known debt, unresolved symptoms and approved exclusions honestly.

## Execute and close a phase

Read approved scope, inventory IDs, initialization contracts and temporary register. Implement the smallest coherent owner/graph increment with necessary root/test integration. Audit affected and transitive consumers; independently reconcile original responsibilities with actual replacements. Remove only safely disconnected Hilt consumers; record retained requirements.

Use real lifecycle/production entry paths and meaningful regression checks. Compare failures with baseline before correcting them. Record failed attempts and limitations. Present the report and focused manual routes; update the authoritative acceptance ledger and stop at the gate.

Resolve material plan changes before dependent implementation. Do not silently widen scopes, weaken checks or redefine acceptance. After all phases are explicitly accepted, create the overall final report separately from the final phase report. Completion does not authorize a different migration, publication, commit or push.
