# Temporary-solution register

Maintain this root register during planning, before every phase and at closeout. It is an architectural input, not a retrospective list of adapters.

## Transitional architecture assessment

| Candidate boundary / option | Feasibility / graph evidence | Selected or rejected / reason | Phase-plan consequence |
| --- | --- | --- | --- |
| {{tagged_release_supported_Dagger_interop_native_boundary_or_atomic_cutover}} | {{ownership_visibility_test_replacement_cycle_constraints}} | {{decision}} | {{prerequisites_runnable_exit_cleanup}} |

Assess feasible options; do not invent an unnecessary bridge or second singleton graph. If no temporary solutions are selected, explicitly record the considered alternatives, why rejected and how the planned cutover remains runnable/testable. An empty table is not an assessment.

## Active and historical solutions

| ID / state | Files / dependencies / consumers | Reason / risks / identity constraints | Introduction phase / owner | Removal condition / target phase | Verification / disposition / approval |
| --- | --- | --- | --- | --- | --- |
| T001 / {{proposed_active_removed_abandoned_or_approved_retained}} | {{exact_sites}} | {{rationale}} | {{responsible_owner}} | {{condition}} | {{evidence_and_ledger_link}} |

Include compatibility bindings, adapters and temporary dependency retention. Add introduced sites to the inventory. Verify removal with affected production and test composition; keep the historical row. Approved-retained exceptions need explicit scope, owner and follow-up trigger. No temporary requirement silently disappears because its phase ended.

## Permanent retained boundaries

| Decision | Scope / rationale / explicit user approval | Dependency or behavior evidence | Review trigger |
| --- | --- | --- | --- |
| {{ID}} | {{retained_SDK_or_other_boundary}} | {{source}} | {{condition}} |

Permanent boundaries are distinct from temporary solutions. Do not silently reclassify temporary interop as permanent. Preserve failed experiments, never-activated choices and restoration evidence.
