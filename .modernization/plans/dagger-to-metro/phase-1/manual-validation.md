# Phase 1 manual validation

State: **manual validation successful; Phase 1 explicitly accepted by the user**. See PLAN A01 (recorded 2026-12-13 17:26:32 IST / 11:56:32 UTC). Approval authority: [PLAN](../PLAN.md). Phase 2 remains unauthorized.

Implementation: native Metro 1.6.1 dispatcher pilot feeding the existing Dagger application component. Verify the installed final Phase 1 build identified in the [automated record](automated-verification.md) and [implementation snapshot](evidence/implementation.patch), preserving existing data. Report any version/checkpoint mismatch before testing.

| ID / plan route | Action | Expected preservation | User result |
| --- | --- | --- | --- |
| P1-M01 / M01 | Relaunch the installed Showly debug app with your existing account/data; inspect the normal starting screen | Normal startup; existing data/settings present; no new graph/initialization failure | Passed — user reports manual validation successful; PLAN A01 |
| P1-M02 / M02 | Discover shows/movies → search for an item → detail → Back | Lists, query, details and back stack work as before; no missing dispatcher/injection failure | Passed — user reports manual validation successful; PLAN A01 |
| P1-M03 / M03 | Change one reversible display preference; relaunch and verify persistence; restore its original value | Normal preference updates and persistence; original value restored | Passed — user reports manual validation successful; PLAN A01 |

Environment/snapshot: accepted P1 implementation, still matching evidence/implementation.patch at recording; installation/runner environment is in automated-verification.md. User statement: “phase 1 approved. manual validation successful.” This records user-reported results for all three checklist routes; no additional automated checks or broader behavior coverage are inferred.

StrictMode disk/TLS violations are pre-existing and out of scope. The intermittent Search-widget/query crash remains unresolved/currently not reproducible with investigation deferred; a passing journey does not establish resolution. If a new failure or recurrence occurs, retain route/stack/snapshot before any separate investigation.

No data clear, uninstall, destructive backup restore, worker scheduling/backend delivery, signed-release runtime or performance claim is required/implied by this checklist.

Explicit Phase 1 acceptance is received in PLAN A01. Phase 2 requires separate authorization; the user explicitly instructed waiting for it.
