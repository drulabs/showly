# Phase 10 manual validation — passed; accepted

PLAN P10, snapshot P10 over accepted Phase 9 user commit aa18a7e1c912668db09ef0d3a591665e326a2646. Final shared native KClass/function registries and native qualifiers/scopes, Dagger/Javax compatibility removed. Automated full gate and 32 device tests passed; source/resolved removal audits, independent reconciliation, installed detail/Back smoke and 48-path review-patch reverse-check passed. Automated environment Debug OSS / Pixel_10a Android 17 / emulator-5554. All P10-M01–M09 passed, user-reported on 2026-12-15 IST (exact message timestamp unavailable). User: “all manual tests passed, mark it as complete and generate the final report”; completion accepted in PLAN A10. Manual device/build identifiers not separately supplied; IDE context reports two successful app build/runs. Acceptance-time 48-path snapshot reverse-check passed exit 0 before review-patch removal.

| ID | Route | Expected preservation | Result |
| --- | --- | --- | --- |
| P10-M01 | Relaunch with existing data; usual initial screen | Same data/account/settings; normal startup and graph readiness | Pass — user-reported |
| P10-M02 | Discover shows/movies → Search → detail → Back | Lists/details/back stack and retained state preserved; successful query does not resolve historical crash | Pass — user-reported |
| P10-M03 | Change reversible display setting, relaunch, restore original | Persistence and normal updates preserved | Pass — user-reported |
| P10-M04 | Discover/collection network filters: apply/reopen/clear | Correct icons/state; four corrected Fragment injection hooks preserved | Pass — user-reported |
| P10-M05 | Details → season/episode/comments/people/artwork → Back/recreate through supported flow | Arguments/owners/keys/saved-state preserved; no duplicate ViewModels | Pass — user-reported |
| P10-M06 | Settings backup export/import screens; cancel/back normally | Injected utilities/navigation preserved; no destructive restore | Pass — user-reported |
| P10-M07 | Progress/Calendar show/movie widgets: create/update/open/refresh/return and normal background/service entry | Native content/ownership/inherited injection ready without Activity prerequisite | Pass — user-reported |
| P10-M08 | Existing sync entry and Search widget query route in normal workflow | Worker dispatch/navigation preserved; no forced backend operation | Pass — user-reported |
| P10-M09 | Discover/collection shared context menu and rating/date sheets: dismiss/back/reopen | Shared native sheet ownership/state and return flow preserved | Pass — user-reported |

Keep installed data. No destructive import, forced watched/rating/account changes or backend delivery verification required. No route deferral requested; all nine routes reported passed. Source/runtime DI tests do not replace launcher/UI journeys; worker construction/binding does not prove job execution, persisted queued backend delivery, full restore, full process-death or performance parity. Signed-release runtime remains unavailable under the missing-keystore limitation; release R8 is not signed runtime proof.

Search-widget/query crash unresolved/currently not reproducible/investigation deferred. Missing posters unresolved/baseline attribution unknown/investigation outside migration scope. Watchlist widget inclusion unresolved/baseline unknown/investigation deferred/non-blocking. Existing StrictMode pre-existing/untouched; passing these routes does not resolve the findings.

Phase 10 and migration completion accepted (PLAN A10). [Overall final report](../final-report.md) generated after all ten phase acceptances. No skill edits/staging/commit/push or next experiment.
