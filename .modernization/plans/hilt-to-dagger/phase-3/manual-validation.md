# Phase 3 manual validation and acceptance

Status: user reports Phase 3 manual validation complete at 2026-12-12 23:51:41 IST (18:21:41 UTC). P3-M01–P3-M03 passed per that report. Phase 3 is completed and explicitly approved at 2026-12-12 23:52:30 IST (18:22:30 UTC). Do not start Phase 4/final closeout.

Phase 3 reviewed the accepted Phase 2 implementation and added one Android test for worker configuration before Application.onCreate. Production Kotlin, build configuration and manifests are unchanged. Eight focused device tests passed. Phase 2's user-approved checklist remains prior evidence, not a newly executed checklist.

The app has been installed/launched on emulator-5554. The target package was absent when this phase's first test run began, so it was installed without an uninstall or data-clearing command. We cannot claim existing-data upgrade coverage from that installation. Use your normal data-bearing installation for any existing-data check.

## Checklist for this phase

| ID | Action | Expected result | User result |
| --- | --- | --- | --- |
| P3-M01 | Launch Showly; open a show and a movie from Discover/Search, then navigate Back | Normal startup, correct items and Back behavior; no injection/factory crash | Pass — user reported |
| P3-M02 | Background/return, then close and relaunch; inspect your normal Collection/preferences on a data-bearing installation | App remains usable; expected content/preferences remain. Note the test emulator's initially absent package when comparing data | Pass — user reported |
| P3-M03 | Read the concern reconciliation in report.md and confirm the carried limitations/follow-ups reflect the agreed scope | Widget check remains deferred to after the entire migration; no claim of signed release, persisted queue delivery, backend retry or recovered independent Phase 1 checkpoint | Pass — user reported |

The early pre-onCreate path is verified by the new automated test; this checklist does not claim to force that path manually. No need to repeat the complete Phase 2 checklist for this test-only change unless you find a regression.

## Deferred work

- Widgets: retain Phase 2 M09. Explicitly deferred by the user until after the entire migration; not requested at this gate.
- Missing release keystore: signed release packaging/runtime remains unverified; no signing changes requested.
- The missed independent Phase 1 manual checkpoint is historical and cannot be reconstructed by these checks. Phase 2 was explicitly accepted and the user authorized Phase 3.
- Real persisted queued-work execution, backend delivery/retry, full backup restore, separate fresh-device setup and process-death restoration remain outside the observed results.

## Acceptance record

- User authorization to execute Phase 3: received (“commited and pushed. initate the next phase.”).
- Automated checks and review: complete within report.md scope.
- Manual checklist results: P3-M01–P3-M03 passed, user reported at 2026-12-12 23:51:41 IST (18:21:41 UTC): “phase 3 manual validation complete.” No additional per-item observations supplied.
- Explicit Phase 3 approval: received at 2026-12-12 23:52:30 IST (18:22:30 UTC). User clarification: “I meant phase 3 completed and approved.”
- Phase 3 status: done/accepted.
- Phase 4/final closeout: not started; wait for separate authorization to begin.

Manual completion and explicit Phase 3 approval are recorded above. Widgets remain deferred. Do not start Phase 4. Editor-diff acceptance alone does not approve the phase.
