# Phase 4 manual validation — complete and accepted

Scope: [PLAN P04](../PLAN.md), ui-base shared infrastructure/sheets and ui-discover. Automation passed for [accepted snapshot P4](../PLAN.md) over accepted Phase 3 commit 056ee28707b797ea83a862fa3f03465bcbf484c4. Review patch removed after explicit acceptance; acceptance-time reverse-check passed (shell-301); verified app and test APKs installed on emulator-5554 / Pixel_10a Android 17, preserving existing installed data. Seventeen device tests passed. Agent observed launch/Discover/network-sheet/Back smoke without applying filter edits. User reports manual validation complete, nothing out of the ordinary, and explicitly approves Phase 4 (PLAN A04). Specific user device/build and individual route details were not supplied; the automated environment is not inferred to be their manual environment.

| ID | Route | Expected preservation | Result |
| --- | --- | --- | --- |
| P4-M01 | Relaunch with existing installed data/account | Normal startup and preserved settings/data; no new injection exception | Pass — user-reported; poster observation below |
| P4-M02 | Discover shows and movies → search → detail → Back | Normal lists, detail arguments/navigation and retained state through mixed native/legacy creators | Pass — user-reported; poster observation below |
| P4-M03 | Change a reversible display preference; relaunch; restore original | Normal persistence and presentation | Pass — user-reported; poster observation below |
| P4-M04 | Discover Network and Genres/feed sheets; apply/reopen/clear; collection network sheet regression | Native network member readiness/icons and same filter state/return behavior; legacy sheet still works | Pass — user-reported; poster observation below |
| P4-M05 | Detail → season/episode/comments/people/artwork → Back/recreate using normal supported flow | Same owners/arguments/keys/state through unchanged legacy features consuming native shared infrastructure | Pass — user-reported; poster observation below |
| P4-M09 | Discover/collection → show/movie context menu → ordinary rating/date-selection sheet; dismiss/back/reopen | Shared native sheet/case ownership and return state preserved; avoid persistent rating/collection changes, or restore original values | Pass — user-reported; poster observation below |

User manual validation is complete and Phase 4 accepted. A few movies/shows did not load posters; user considers this possibly pre-existing and directs separate investigation outside migration scope. Baseline attribution/cause/fix not established. [Deferred poster observation](../follow-ups/missing-posters/report.md). Approval does not resolve it. Automated Fragment attachment proves only the exercised lifecycle boundary.

Three ui-base workers stay legacy; automated construction tests do not imply scheduling/backend delivery. Signed-release runtime, full restore and complete process death are not claimed. Search-widget/query crash remains unresolved/currently not reproducible, investigation deferred. Pre-existing StrictMode remains untouched and out of scope.

Phase 4 explicitly accepted (PLAN A04), with the poster observation deferred outside scope. Stop; Phase 5 requires separate authorization. No commits/pushes or skill edits.
