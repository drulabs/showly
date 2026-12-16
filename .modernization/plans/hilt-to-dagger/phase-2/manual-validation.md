# Phase 2 manual validation and acceptance

Status: user reports manual validation complete except widgets. M01–M08 and M10 passed; M09 is explicitly deferred until after the entire migration. Phase 2 is done and explicitly approved by the user at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC), with M09 deferred. Phase 3 is not authorized to start.

The final debug APK was installed on emulator-5554 (API 37), package com.michaldrabik.showly2.debugoss, without uninstalling or clearing data. At the automated handoff it showed Welcome above Discover. The user subsequently reported that the app is running and the manual checklist is complete except widgets.

This installation includes both Phase 1 and Phase 2. These checks cannot independently isolate Phase 1, whose manual acceptance also remains unresolved. No rollback/reconstruction has been attempted.

## Checklist

Results below are recorded from the user's report: “the app is running, manual validation check list complete. except for the widgets, record it, we test it after the entire migration is complete”. No additional per-journey observations were supplied. Widget behavior is not claimed as tested.

| ID  | Manual route and action                                                                                                                                             | Expected preservation                                                                                                                                    | Result  |
|-----|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------|---------|
| M01 | Launch Showly; dismiss Welcome if appropriate; inspect Collection and your existing settings; close and relaunch                                                    | App opens without crash; expected saved collection/preferences remain; no unexpected onboarding reset                                                    | Pass — user reported |
| M02 | Discover → Shows → open a show → Back; switch to Movies and repeat with a movie; open a different item                                                              | Correct title/item on each destination; normal Back behavior; no wrong-item or stale state                                                               | Pass — user reported |
| M03 | Discover → Search → enter a query → open a result → Back; open feed/network/genre filters                                                                           | Search and filter sheets work; expected query/list state is retained through navigation                                                                  | Pass — user reported |
| M04 | Show details → seasons/episodes → select a season; inspect another season/show; open Comments from an available detail screen                                       | Correct show, season and comment arguments; no missing options, duplicate screens or wrong-item content                                                  | Pass — user reported |
| M05 | Visit nested show/movie detail sections (people, ratings, related, streaming links where available); return to the parent; open an item context menu                | Parent and child state stay consistent; sheets open/close normally; no injection/factory crash                                                           | Pass — user reported |
| M06 | With a query/detail open, background and return; recreate the Activity using Android Studio/device controls, then check destination/state                           | Correct destination, item and expected UI state after recreation. Rotation alone may not recreate: the Activity declares orientation/screenSize handling | Pass — user reported |
| M07 | Settings → change one reversible local preference; navigate away, relaunch, verify persistence, then restore its original value                                     | Same preference across screens and restart; restoring it succeeds                                                                                        | Pass — user reported |
| M08 | Collection/Progress → open show and movie tabs, lists and calendar/history views used in your normal workflow                                                       | Existing content and view modes load; scrolling/navigation behave normally; no shared-state regression                                                   | Pass — user reported |
| M09 | Android home → Widgets → Showly → available Progress/Calendar widgets; open an item and refresh a widget                                                            | Widgets render, open correct items and refresh without service/receiver injection failures                                                               | Deferred until after entire migration |
| M10 | If you normally use Trakt/backup, exercise the existing sync and backup paths with your normal account/data; avoid importing over existing data just for this check | Normal scheduling and status behavior; no worker-construction failures. Report account/backup paths not tested explicitly                                | Pass — user reported |

The automated worker tests construct workers only; they do not enqueue or execute sync/backup work. They do not establish backend delivery, retry, existing queued-work execution or restore/import safety. Fresh-install behavior on a separate device/profile, process-death restoration, release runtime and performance remain unverified.

## Approval record

- Phase 1 manual acceptance: not received.
- Phase 2 automated verification: passed within the scope in verification.md.
- Phase 2 manual results: user reports M01–M08 and M10 complete/passed.
- Widget follow-up M09: not tested; explicitly deferred by the user until after the entire migration. Carry this into migration closeout and run the existing M09 steps then; do not mark it passed or repeat the request at intermediate phase gates.
- Phase 2 explicit approval: received at 2026-12-12 21:29:03 IST (2026-12-12 15:59:03 UTC). User: “phase 2 is approved. mark it done with timestamp. do not start phase 3 yet.”
- Phase 2 status: done/accepted with the existing widget deferral.
- Next phase: not authorized to start.

Manual results have been received with the widget deferral above. Phase 2 approval is recorded above. Stop here; Phase 3 must not start until separately authorized. No independent Phase 1 acceptance is inferred from this report.
