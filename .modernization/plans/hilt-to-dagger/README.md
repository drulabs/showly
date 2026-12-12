# Hilt-to-Dagger migration records

- [Migration plan and current status](plan.md)
- [First-attempt skill evaluation notes](evaluation-notes.md)

## Phase 1 — Foundation

- [Phase report and baseline evidence](phase-1/report.md)
- [Discovery and stable source inventory](phase-1/discovery.md)
- [Original Hilt import locations](phase-1/baseline-hilt-imports.txt)

Independent Phase 1 manual acceptance remains unresolved; preserve the checkpoint history.

## Phase 2 — Integration

- [Phase report](phase-2/report.md)
- [Automated verification, commands and limitations](phase-2/verification.md)
- [Manual checklist and approval](phase-2/manual-validation.md)
- [Device-test output](phase-2/device-tests.log)

Done/approved: **2026-12-12 21:29:03 IST** (2026-12-12 15:59:03 UTC). Widgets remain explicitly deferred until after the entire migration. Phase 3 has not started and is not authorized.

## Record structure and retention

Use a `phase-N/` folder for each phase when it starts. Keep migration-wide planning/evaluation here. Verbose Gradle logs and temporary UI dumps were removed at the user's request; their essential commands, outcomes and limitations are preserved in the reports. Keep small, useful test evidence rather than duplicating full dependency trees and compiler warnings. The migration skill is unchanged.
