# Dagger-to-Metro migration plan: {{target}}

**Revision:** {{plan_revision}}
**State:** {{discovery_plan_pending_or_approved}}
**Baseline and existing changes:** {{ref_scoped_diff_and_user_edits}}
**Record contract:** Follow [execution and records](../references/execution-and-records.md); replace this link with the generated index link when copying.

Do not implement until this concrete revision is explicitly approved. No commit is required. Preserve the approved revision and record material amendments.

## Scope and design

{{goals_exclusions_variants_apps_processes_toolchain_DI_versions_and_available_checks}}

Link discovery architecture, target inventory, dependency audit, initialization contracts, decisions, module assignments and verification strategy. Every registered module has one primary phase or verification-only assignment; document necessary cross-phase integration. Record the selected Metro release, tagged compatibility/API evidence and removal definition, including retained SDK/tooling boundaries. Preserve unrelated processors.

## Phases

| Phase | Behavioral increment / runnable exit | Modules / inventory IDs | Prerequisites / temporary IDs | Automated / manual checks | Rollback | State |
| --- | --- | --- | --- | --- | --- | --- |
| {{N}} | {{scope}} | {{assignments}} | {{dependencies}} | {{routes_and_checks}} | {{strategy}} | {{planned}} |

Use graph-driven count/order. For atomic cutover, link feasible transitions considered/rejected, graph constraints, verification expansion and explicit approval. Documentation-only phases are not additional implementation increments.

## Temporary architecture and removal

{{link_root_register_assessment_selected_alternatives_rejection_reasons_and_cleanup_conditions}}

Review the register before each phase. A no-bridge design needs reasons and feasibility evidence.

## Authoritative approval / acceptance ledger

| Entry / timestamp and timezone | Plan revision / phase | Actual user statement / reference | Implementation snapshot | Verification / manual evidence | Deferrals / next permitted action |
| --- | --- | --- | --- | --- | --- |
| {{entry}} | {{scope}} | {{pending_until_explicit}} | {{snapshot_ID}} | {{links}} | {{owner_trigger_and_boundary}} |

### Snapshot {{ID}}

- Baseline ref and inspected time: {{observed}}.
- Accepted scope: {{paths_responsibilities}}.
- Staged / unstaged / untracked / relevant unsaved content: {{status_and_reconstructable_diff_or_content_evidence}}.
- Excluded unrelated edits: {{paths_and_reason}}.
- Digests and available content reference: {{evidence_or_not_needed_if_committed_unchanged}}.
- Limitations / mismatch since user validation: {{unknown_or_confirmed_same_state}}.

HEAD alone must not imply acceptance of the working tree. If user-tested state is unclear, keep acceptance pending. Material implementation changes require affected revalidation and acceptance; retain earlier entries historically.

## Evolution and completion

| Revision | Reason / changed boundary | Evidence affected | Approval / next action |
| --- | --- | --- | --- |
| {{revision}} | {{delta}} | {{checks}} | {{pending_or_actual}} |

Completion requires replaced responsibilities, verified native conversion and agreed interop/Dagger dependency removal, ownership/initialization/persistence evidence, temporary-register dispositions and all explicit phase approvals. Until final acceptance, use the last phase report for pending status; create overall final-report.md afterward.
