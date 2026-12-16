# Phase 6 manual validation — passed; explicitly accepted

Scope: [PLAN P06](../PLAN.md), movie discovery/search/show and movie collections/lists over accepted Phase 5 commit c2293f511b2644ef7ad7f6b15e4d1bc2b1bac20b. Snapshot P6: 97 tracked module files plus new Phase6BrowsingGraphTest; review patch over the base above, removed after explicit acceptance under the user's retention preference. Debug OSS app assembled/installed with pinned tooling; automated device checks on Pixel_10a Android 17, emulator-5554. Clean/full build, lint/R8/unit task set, 23 device tests and representative installed browsing smoke passed; see automated-verification.md. All seven routes passed, user-reported: “all manual tests pass. phase 6 approved.” (PLAN A06, 2026-12-15 IST; exact message time unavailable). User IDE context reports successful app build/run; exact manual device/build not separately supplied.

| ID | Route | Expected preservation | Result |
| --- | --- | --- | --- |
| P6-M01 | Relaunch with existing account/data | Normal startup, preserved settings/data and no new graph exception | Pass — user-reported |
| P6-M02 | Discover Movies feed/genre sheets → search shows/movies → selected details → Back | Correct native creator/arguments, search results/recents and retained browse state | Pass — user-reported |
| P6-M03 | Change a reversible display setting; relaunch; restore original | Normal persistence/presentation | Pass — user-reported |
| P6-M04 | Show collection Network/Genre filters → apply/reopen/clear; movie collection Genre/sort regression | Correct injected icons/settings, filter/sort state and return flow; restore original choices | Pass — user-reported |
| P6-M05 | Show/movie detail → season/episode/comments/people/artwork → Back/recreate using supported flow | Prior native detail and current native browsing owners/arguments/back stack preserved | Pass — user-reported |
| P6-M06 | My Shows/My Movies, watchlist and hidden screens; search/filter/sort/context menus; switch tabs and return | Native collection cases/metadata/helpers and member fields ready, preserved state; avoid collection edits | Pass — user-reported |
| P6-M07 | Lists → existing list/details, sorting/filtering and manage-list sheet; create/edit composer then cancel/back | Correct native list/tips preference ownership, member readiness and navigation; no creation/deletion/backend write required | Pass — user-reported |

User reports all manual tests passed and explicitly approves Phase 6. Acceptance-time review-patch reverse-check passed before cleanup; no application changes made while recording acceptance. Automated evidence retains its original limits.

Search-widget/query crash remains unresolved, currently not reproducible; investigation deferred. Successful queries do not resolve it. Missing posters remain unresolved, attribution unknown and investigation outside migration scope. Pre-existing StrictMode unchanged. No signed-release runtime/full restore/backend delivery/full process-death/performance claim.

Phase 6 complete and explicitly accepted (PLAN A06). Stop; Phase 7 requires separate authorization. No skill edits, commits or pushes.
