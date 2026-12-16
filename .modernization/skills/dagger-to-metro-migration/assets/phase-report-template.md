# Phase {{N}}: {{name}}

**State:** {{implemented_verifying_awaiting_acceptance_or_explicitly_accepted}}
**Approved plan / scope:** {{ledger_link_and_revision}}
**Baseline / implementation snapshot:** {{snapshot_links_including_relevant_uncommitted_changes}}

## Outcome and implementation

{{concrete_behavior_increment_before_after_owners_bindings_factories_and_preserved_contracts}}

| Action | Complete affected path list / inventory IDs | Purpose / primary or cross-phase justification |
| --- | --- | --- |
| {{created_modified_deleted}} | {{path}} | {{reason}} |

Distinguish pre-existing user edits from phase changes. Link module assignments, initialization-contract comparison and temporary-register changes.

## Reconciliation and concerns

| Concern / inventory / temporary ID | Evidence / decision | Current status / owner / follow-up |
| --- | --- | --- |
| {{ID}} | {{actual_source_or_result}} | {{resolved_pending_baseline_or_approved_exception}} |

Summarize independent original-target versus replacement reconciliation, source/build match classification and declared/resolved dependency audit; link detailed observed results. Include actual lifecycle hooks, unexpected/missing registrations and explained non-1:1 mappings.

## Verification and manual review

- Automated evidence: {{link_automated_verification_record}}.
- Manual routes/results and unclaimed coverage: {{link_manual_validation_record}}.
- Approval/state: {{link_authoritative_PLAN_ledger_entry}}.

Do not duplicate command evidence or invent approval in this report. Successful compilation, instrumentation APK assembly and manual-testing completion alone do not accept the phase. If no manual journey applies, explain why in the manual record and still obtain acceptance.

## Runnable targets

| Target / variant | Build/install/launch/changed-path interaction | Observed result or unavailable gate | Evidence / provenance |
| --- | --- | --- | --- |
| {{application}} | {{actual_operations}} | {{result}} | {{automated_or_manual_record_link}} |

Compilation alone is insufficient. For documentation-only work, link carried runtime evidence and explain unchanged application/build inputs; do not inherit prior manual acceptance.

## Boundary

{{implementation_status_failed_checks_limits_deferrals_and_exact_next_permitted_action}}

Complete checks/report/checklist, then stop. After explicit acceptance update the ledger and link it here. Keep this phase report even when this is the final-verification phase; overall final-report.md is a separate, later artifact.
