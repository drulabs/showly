# Phase 7 manual validation — passed; explicitly accepted

Scope: PLAN P07, native progress/calendar/statistics over accepted Phase 6 user commit e5c73c9cb2d9af3c10b5e10f948d7942bb77d28d. Snapshot P7: 54 tracked source/build files and new Phase7ProgressGraphTest, review patch removed after explicit acceptance under the user's retention preference. Debug OSS app built/installed with pinned tooling; automated device checks on Pixel_10a Android 17 / emulator-5554. Clean/full build, unit task set/lint/release R8, scoped dependency audits, 26 device tests and installed Progress/Calendar/Statistics smoke passed; see automated-verification.md. Record actual manual device/build. All seven routes passed, user-reported: “all manual tests pass. phase 7 approved.” (PLAN A07, 2026-12-15 IST; exact message time unavailable). User IDE context reports successful app build/run; exact manual device/build not separately supplied.

| ID | Route | Expected preservation | Result |
| --- | --- | --- | --- |
| P7-M01 | Relaunch using existing account/data | Normal startup and initial Progress; settings/data preserved; no new graph exception | Pass — user-reported |
| P7-M02 | Discover shows/movies → Search → detail → Back | Correct arguments/content/back stack and retained browse state | Pass — user-reported |
| P7-M03 | Change a reversible display setting; relaunch; restore original | Normal persistence/presentation; no data loss | Pass — user-reported |
| P7-M04 | Show Progress → Calendar future/recents → History; switch Movies → Progress/Calendar; return, scroll and exercise existing sort/filter controls | Correct native producers, grouping/sorting/counts/state and settings injection; restore choices, avoid watched/collection changes | Pass — user-reported |
| P7-M05 | From existing progress/calendar item → show/movie/episode details → ordinary sheets → Back and supported recreation | Correct owner/arguments/return state and no duplicate/missing dependencies; no full process-death claim | Pass — user-reported |
| P7-M06 | Collection Shows → Statistics; Movies → Statistics; inspect summaries/genres/ratings and Back/reopen | Normal native statistics creators, data and ownership; no rating writes required | Pass — user-reported |
| P7-M07 | Existing show/movie Progress and Calendar widgets: refresh/update, open item, return; background/service entry without Activity prerequisite where available | Legacy widget adapters consume the same native application producers; correct content/navigation and no injection failure | Pass — user-reported |

User reports all manual tests passed and explicitly approves Phase 7 (PLAN A07). Acceptance-time patch reverse-check passed before cleanup; no application changes while recording acceptance. Adapter identity tests do not claim actual framework widget launch; attachment tests stop at CREATED and do not cover every rendered/recreated journey. Existing empty data may limit populated progress/statistics/item checks; do not silently mark unavailable routes passed.

Search-widget/query crash unresolved/currently not reproducible/investigation deferred. Missing posters unresolved/baseline attribution unknown/investigation outside migration scope. StrictMode pre-existing and untouched. No signed-release runtime/full restore/backend delivery/full process-death/performance claim.

Phase 7 complete and explicitly accepted. Stop; Phase 8 requires separate authorization. No skill edits, staging/commit/push.
