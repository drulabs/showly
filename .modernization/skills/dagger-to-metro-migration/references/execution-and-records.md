# Execution gates and migration records

Runtime migration contract. Read before discovery/execution and on resume. Detailed technical design belongs in the other references.

## State transitions

| State | Permitted work | Required boundary |
| --- | --- | --- |
| Discovery / plan pending | Inspect sources, establish baseline, assess alternatives, write discovery and concrete plan | Present plan; stop before application/build/test implementation |
| Plan approved / phase authorized | Execute only the approved phase and necessary verification | Material scope/design/phase-boundary amendment requires renewed approval |
| Phase implemented / verification incomplete | Complete checks, reports and manual guide; resolve demonstrated regressions in scope | Do not start another phase |
| Awaiting phase acceptance | Record user observations, answer questions, correct report facts | No further implementation or next-phase work without direction |
| Phase accepted | Record exact acceptance; prepare next phase within approved plan and user instructions | Acceptance is not authorization for an unrequested migration |
| All phases accepted | Produce overall final report; reconcile exceptions and register | Stop at the migration boundary |

A general “activate and get to work” request is discovery authorization, not approval of a plan that did not yet exist. An answer must explicitly approve the concrete plan/phase. If feedback says only that manual testing finished, distinguish test results from phase approval; resolve ambiguous acceptance before advancing. Never infer approval from elapsed time, accepted file edits, task success or a prior phase.

For every phase, supply focused manual routes and expected behavior after automated verification. If no manual route applies, explain why and still request acceptance. A user's explicit deferral may satisfy the acceptance contract only for its named scope: record unverified behavior, reason, owner, follow-up trigger and actual approval. Do not turn a deferral into a pass or repeatedly request already waived checks.

At a stop boundary, finish or terminate phase-related background implementation work so it cannot keep mutating the checkout. Record any remaining read-only verification session and its status; do not leave required verification falsely complete. Preserve user-owned processes and work. On resume, read the ledger, reports and actual state first; pending remains pending. Do not perform independent implementation from later phases while waiting.

## Plan and implementation snapshots

Use root PLAN.md as the single authoritative plan/acceptance ledger. Each approval entry identifies:

- Plan revision and phase scope, actual user statement/reference and timestamp with timezone.
- Implementation snapshot ID and baseline commit/ref.
- Scoped changed paths and status: staged, unstaged, untracked and relevant unsaved IDE-buffer content; additions/deletions included.
- Reconstructable scoped diff/content evidence or content digests tied to retained/available content, plus explicit excluded unrelated changes.
- Verification and manual-result links, accepted limitations, deferral owner/follow-up and next permitted action.

Commit identity alone suffices only when the accepted scope is actually committed and confirmed unchanged. Otherwise preserve relevant diff/content evidence, redacting secrets, without requiring a commit, stash or push. A hash alone cannot reconstruct unavailable content. Where sensitive or inaccessible content prevents full identification, state that limit and do not claim acceptance of an unidentified implementation.

Bind approval to the state the user reviewed/tested. If that state is unclear or changed materially since validation, keep acceptance pending and resolve the mismatch. Approval of one scoped diff does not approve unrelated working-tree changes. A new implementation delta invalidates evidence affected by that delta; reverify and obtain acceptance for the changed scope without erasing historical approval.

## Record ownership

Use the user's selected migration root; otherwise use migration/dagger-to-metro/. Reuse existing records and adapt names through an index rather than creating competing plans.

```text
<root>/
  README.md
  PLAN.md
  temporary-solution-register.md
  discovery/
    architecture.md
    target-inventory.md
    dependency-audit.md
    initialization-contracts.md
    migration-decisions.md
    module-phase-assignments.md
    verification-strategy.md
  phase-N/
    report.md
    automated-verification.md
    manual-validation.md
    evidence/                 # optional useful artifacts
  follow-ups/<finding>/
    report.md
    evidence/                 # optional
  final-report.md             # only after all phase acceptance
```

Phase count/order follows graph feasibility; N is not a prescribed count. Discovery topic names may adapt, but responsibilities must remain separated and linked. Do not precreate empty topic pages, unused phases or evidence directories. The root temporary register is deliberately required even when its reasoned architectural assessment selects no temporary solutions.

README.md is navigation and a resume pointer. PLAN.md owns approval and state. Discovery owns baseline/design/inventory; phase reports own implementation outcome; automated-verification.md owns command/test evidence; manual-validation.md owns journeys and observed results. Reports link to the ledger for acceptance instead of copying independent approval histories. Create the automated record from the verification template and the manual record with journey ID, route, expected preservation, observed result, environment/snapshot, limits and ledger link.

Record every phase, including review/documentation-only/final-verification phases. They still have explicit scope and acceptance; they do not disguise a large implementation cutover as multiple tested increments.

## Final and corrective records

Before final acceptance, keep status in the last phase report and ledger; do not create root final-report.md early. After all approvals, produce both the last phase report and a distinct overall report, listing accepted snapshots and remaining debt/exceptions.

A post-acceptance finding belongs in follow-ups/<finding>/report.md: symptom, affected snapshot, baseline comparison, hypotheses, causal evidence, correction or unresolved status, verification and new manual acceptance. Link from index/ledger and mark current completion qualifications. Preserve historical accepted evidence and rejected approaches; never rewrite them as if the later defect or fix had already been validated.
