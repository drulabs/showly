# Phase 3 manual validation — complete and accepted

Authorization: [PLAN P03 and snapshot P3](../PLAN.md). Automation passed for the accepted Phase 3 application delta (PLAN snapshot P3; review patch removed after approval) over accepted Phase 2 commit 9adfc82f2505e0248d1faae91f16f352b608e499; reverse-check passed. Verified debug app installed and launched on emulator-5554 / Pixel_10a, Android 17, preserving existing installed data. Fifteen device tests passed. Use this build or record your actual device/build below. Prior Phase 2 acceptance does not accept this core/data conversion. User reports: “all manual validation complete. phase 3 approved.” All seven checklist routes are recorded as user-reported Pass; explicit Phase 3 acceptance in PLAN A03. Exact user device/build and individual route observations were not separately supplied; the automated environment above is not inferred to be the user's manual device.

| ID | Route | Expected preservation | Observation |
| --- | --- | --- | --- |
| P3-M01 | Relaunch with existing installed data/account | Original data/settings and normal startup; no new graph exception | Pass — user-reported |
| P3-M02 | Discover shows/movies → search → detail → Back | Lists/network content/detail/back stack behave normally | Pass — user-reported |
| P3-M03 | Change a reversible display preference; relaunch; restore original | Correct named preference and persistence | Pass — user-reported |
| P3-M04 | Discover and collection network filters: apply, reopen, clear | Normal icons/filter state and injected utilities | Pass — user-reported |
| P3-M05 | Detail → seasons/episode/comments/people/artwork → Back/recreate through supported flow | Correct arguments/state/owners and repository behavior | Pass — user-reported |
| P3-M06 | Settings backup export/import screens; cancel/back | Utilities/navigation available; no destructive import required | Pass — user-reported |
| P3-M07 | Existing show/movie Progress/Calendar widgets: refresh/open/return and normal background/service entry | Native core settings/storage dependencies work through unchanged adapters without Activity prerequisite | Pass — user-reported |

Record device/build, actual results and any explicit scoped deferral. M07 is included because the native settings/storage producers feed existing widgets. Automated receive-hook checks do not establish launcher/service journeys.

Search-widget/query crash remains unresolved, currently not reproducible; investigation deferred. Successful checks do not resolve it. Pre-existing StrictMode debt remains out of scope. No signed-release runtime, full restore, backend delivery, full process death or performance claim.

Manual validation complete and Phase 3 explicitly accepted. Stop; Phase 4 requires separate authorization. No commits/pushes or skill edits.
