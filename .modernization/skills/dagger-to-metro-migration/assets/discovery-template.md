# Discovery output guide

Use this guide to produce separated records under discovery/ in the chosen migration root. These are output schemas, not one monolithic report. Replace placeholders with facts or explicit unknowns; retain stable IDs and historical locations. Do not create empty pages.

## architecture.md

Record ref plus existing changes, modules/included builds, variants/source sets, JVM/Android/process/test compositions, owner/component hierarchy, default bindings and selected Metro release/tag/toolchain compatibility. Define project-owned Dagger/interop removal versus third-party artifacts.

| Owner | Scope / identity | Creation / disposal | Parent visibility / defaults | Native Metro replacement |
| --- | --- | --- | --- | --- |
| {{owner}} | {{bindings}} | {{triggers}} | {{relationships}} | {{design_and_evidence}} |

## target-inventory.md

State inspection scope, structural tools/complementary searches, excluded/generated/inaccessible paths and counting rules. Separate files, declarations, sites, source methods, executed cases and measured coverage.

| Stable ID | Category / module / source set | Exact original sites | Responsibility / owner | Replacement / actual entry hook | Phase / status / evidence |
| --- | --- | --- | --- | --- | --- |
| S001 | {{category}} | {{all_sites_if_grouped}} | {{contract}} | {{design}} | {{result}} |

Independently reconstruct original expected targets rather than reusing the initial list. Record method/snapshot, expected versus actual replacements, missing/unintended differences and justified non-1:1 mappings. Include aliases, FQNs, use-site/multiline annotations and inherited injection. Classify non-DI/history/generated matches.

## dependency-audit.md

| ID | Declaration / coordinates / catalog/version key | Source set / direct and inherited consumers | Retain/remove/replace and reason | Safe removal / queried configurations / result |
| --- | --- | --- | --- | --- |
| D001 | {{site}} | {{consumers}} | {{decision}} | {{observed_or_pending}} |

Include root/convention/plugin/included-build dependencies, tests/processors, shared keys, guards/locks and temporary Dagger consumers, retained SDK/tooling boundaries and unrelated processors.

## initialization-contracts.md

| Binding / process entry path | Original first demander / dependency chain | Eager/Provider/Lazy | Owner/scope/disposal | Frequency | Thread / blocking / order / failure timing | Proposed behavior / evidence / unknown |
| --- | --- | --- | --- | --- | --- | --- |
| {{binding}} | {{source_generated_or_runtime_evidence}} | {{boundary}} | {{lifetime}} | {{trigger_count}} | {{contract}} | {{parity_or_separate_approval}} |

Distinguish graph/provider/object creation, data loading and I/O. Include startup critical-path work and required readiness without proposing preloading as a default.

## migration-decisions.md

| ID | Question / alternatives | Evidence / uncertainty | Chosen design / rejection reasons | Approval or next action |
| --- | --- | --- | --- | --- |
| {{ID}} | {{options}} | {{facts}} | {{decision}} | {{ledger_link}} |

Link the root temporary-solution register; do not duplicate its authoritative entries. Preserve rejected hypotheses and corrective history.

## module-phase-assignments.md

| Module / source metrics if measured | Responsibilities / consumers / variants/tests | Risk rationale | One primary phase or verification-only | Cross-phase work / prerequisite |
| --- | --- | --- | --- | --- |
| {{module}} | {{observed}} | {{connectivity_state_and_unknowns}} | {{assignment}} | {{reason}} |

Reconcile every registered module, including test/build logic. Retire modules explicitly without rewriting historical totals.

## verification-strategy.md

| Changed responsibility / path | Comparable baseline | Actual automated checks | Manual route / expected preservation | Limits / accepted exclusions |
| --- | --- | --- | --- | --- |
| {{path}} | {{evidence}} | {{tasks_or_unknown}} | {{journey}} | {{scope}} |

Cover production/test roots, lifecycle/state, background entry and relevant diagnostics. Summarize discovery readiness, unresolved decisions and links to concrete plan review. Discovery completion does not authorize implementation.
