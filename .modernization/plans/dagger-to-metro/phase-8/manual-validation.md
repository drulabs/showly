# Phase 8 manual validation — complete; explicitly accepted

Scope: PLAN P08; workers/backup/settings/Trakt/premium/app consumers over accepted Phase 7 user commit 491a569bc8d794f277ff1bb1f6fc7699836dd80e. Snapshot P8: 77 tracked source/build files plus new Phase8ConsumersGraphTest; review patch removed after explicit acceptance under the user's retention preference over the base above. Pinned debug OSS build installed on Pixel_10a Android 17 / emulator-5554; clean/full build, unit task set/lint/R8, scoped audits and 29 device tests passed, plus installed settings/premium/backup-picker cancellation smoke. Initial new-test Context expectation failure and correction retained in automated-verification.md. All eight routes complete and accepted, user-reported: “All manual tests complete. Phase 8 approved” (PLAN A08, 2026-12-15 IST; exact message time unavailable). User IDE context reports successful app build/run; exact manual device/build not separately supplied.

| ID | Route | Expected preservation | Result |
| --- | --- | --- | --- |
| P8-M01 | Relaunch with existing data/account; normal startup/navigation | App/MainActivity native members ready, no graph exception, same data/settings and startup behavior | Pass — user-reported completion and approval |
| P8-M02 | Discover shows/movies → Search → detail → Back | Same results, arguments and retained browsing state | Pass — user-reported completion and approval |
| P8-M03 | General/display settings: change a reversible preference, relaunch and restore it | Native Main/settings cases preserve persistence and updates | Pass — user-reported completion and approval |
| P8-M04 | Discover/collection Network filters; apply/reopen/clear and restore choices | Existing corrected member injection and icon/filter state preserved | Pass — user-reported completion and approval |
| P8-M05 | Detail → season/episode/comments/people/artwork/ordinary shared sheets → Back and supported recreation | Correct ViewModel/key/argument ownership and return flow; no rating/watched writes needed | Pass — user-reported completion and approval |
| P8-M06 | Settings → Backup export and import screens; open appropriate system file selector then cancel/back | Native backup helpers/read-write fields ready and normal cancellation/navigation; do not import/overwrite user data | Pass — user-reported completion and approval |
| P8-M07 | Visit relevant Notifications/Spoilers/Widgets/Misc settings; ordinary Premium screen then Back where available | Native settings/premium creators and presentation preserved; no cache/account clearing or purchase required | Pass — user-reported completion and approval |
| P8-M08 | Existing Trakt/sync entry in normal workflow, cancel/back/reopen and ordinary app navigation | PKCE/sync member readiness, worker dispatch/scheduling routes preserved; no new account, forced sync or backend delivery claim | Pass — user-reported completion and approval |

Automated worker construction never enqueues/runs work. Framework Fragment attachment stops at CREATED; rendered flows and system picker cancellation remain manual. No destructive restore, new backup schedule or account mutation is required for this checklist. Scheduling/persisted-worker source routes remain identical; complete pre-existing queued-work delivery not inferred.

Search-widget/query crash unresolved/currently not reproducible/investigation deferred. Missing posters unresolved/baseline attribution unknown/investigation outside migration scope. StrictMode pre-existing/untouched. No signed-release runtime/full restore/backend delivery/full process-death/performance claim.

Phase 8 complete and explicitly accepted (PLAN A08). Acceptance-time patch reverse-check passed before cleanup; no application changes while recording acceptance. Stop; Phase 9 requires separate authorization. No skill edits/staging/commit/push.
