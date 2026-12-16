# Phase 5 automated verification — passed; Phase 5 accepted

Authorization: user's “committed and pushed. execute next phase.”; PLAN P05. Clean experiment/metro matching origin at Phase 4 user commit 0192f6e003f659d2a8b0263287650e8b6b8fc56a (shell-305/306). No pre-existing delta. Phase 5 only; no Phase 6, skill edits, staging/commit/push.

83 original source targets independently reconstructed from inventory match all 83 actual files: 75 constructors, one member annotation, 52 child cases, one application-scoped SeasonsCache, seven containers, 22 ViewModel contributions and one Android registration. Same native APIs selected and compiled/run in Phase 4; no new API/interop pattern. Five modules newly apply pinned Metro; ui-show already applied it. All seven modules remove direct Dagger runtime/compiler and Dagger-only KSP plugin; ui-show removes its local Dagger interop block. ui-streamings has no DI sources, so unused Dagger cleanup needs no Metro plugin. Scope/qualifier definitions, root/child/map/bootstrap remain unchanged. Room untouched.

shell-307 PASSED, exit 0, 54s, 685 tasks (194 executed/491 up-to-date): ./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :ui-comments:clean :ui-people:clean :ui-gallery:clean :ui-streamings:clean :ui-episodes:clean :ui-movie:clean :ui-show:clean :app:assembleDebug --console=plain

Source audit passed: no Dagger/javax/jakarta DI imports/legacy scope declarations or direct legacy build dependency matches in the seven modules. Independent 83/83 original-target mapping and exact 23 contribution keys retained. Every final source matches its original with only planned annotation/import and 22 alias signature transformations; provider/constructor/business bodies and hooks unchanged. A shell-completion notice appended to one tool read was excluded as tool metadata, never file content. [Reconciliation](evidence/target-reconciliation.md).

Root build.gradle.kts still applies KSP in allprojects, unchanged. Removing each module's redundant explicit KSP plugin declaration and its Dagger compiler dependency leaves globally registered tasks/configurations; actual empty processor paths and SKIPPED tasks, not absence of task names, establish removed processing. Room remains. Five native modules require the Metro plugin newly; ui-streamings does not need one.

shell-308 PASSED, exit 0, 2m; 2148 tasks (309 executed/1839 up-to-date), both debug app and test APKs installed on Pixel_10a(AVD), Android 17. Exact command: ./gradlew --no-daemon -Dorg.gradle.jvmargs='-Xmx4g -XX:MaxMetaspaceSize=1g' --max-workers=2 :app:assembleDebug :app:assembleDebugAndroidTest testDebugUnitTest :app:minifyReleaseWithR8 :app:lintDebug :app:installDebug :app:installDebugAndroidTest --console=plain

App unit task executed; repository/Discover/search/progress-movies/statistics/Trakt-sync unit tasks up-to-date; affected feature unit tasks NO-SOURCE. XML case totals not aggregated. Cached/NO-SOURCE/SKIPPED tasks do not establish fresh test-body execution. R8 is release compile/minification, not signed runtime. Command-local build memory/worker limits unchanged; no pinned toolchain/SDK/target/policy modification. New Phase5DetailsGraphTest adds three focused cases; original seventeen checks unchanged. shell-309 actual device runner PASSED, exit 0, OK (20 tests), 4.05s. [Exact selection/runner output](device-tests.log). New cases prove shared show/movie ratings cases through distinct creators within one child, isolation across children, application-owned SeasonsCache across children/consumers, explicit argument failure only at the selected episodes creator, and real seasons onAttach injection without manual pre-injection. Original 17 whole-key/deferred/store/saved-state/lifecycle/worker checks passed unchanged. Valid argument/detail route and full recreation journeys remain manual; the new failure-boundary assertion does not establish successful loading of every episode.

## Scoped resolved audit

Modules in each command: ui-comments, ui-people, ui-gallery, ui-streamings, ui-episodes, ui-movie, ui-show. One invocation per configuration with seven distinct project tasks; no repeated-task collapse.

For each module: `:<module>:dependencyInsight --configuration <configuration> --dependency dagger`, joined after `./gradlew --no-daemon --max-workers=2` and followed by `--console=plain`.

| Session | Configuration | Result |
| --- | --- | --- |
| shell-310 | debugCompileClasspath | All seven no Dagger match; exit 0, 7s, 7 tasks executed |
| shell-311 | releaseCompileClasspath | All seven no Dagger match; exit 0, 6s, 7 tasks executed |
| shell-312 | debugRuntimeClasspath | All seven retain Dagger 2.60.1/interop-dagger 1.6.1 through ui-base; exit 0, 6s, 7 tasks executed |
| shell-313 | releaseRuntimeClasspath | Same retained ui-base attribution; exit 0, 6s, 7 tasks executed |

shell-314/315: same seven distinct `:<module>:dependencies --configuration <configuration>` tasks, configurations kspDebugKotlinProcessorClasspath and kspReleaseKotlinProcessorClasspath respectively, same Gradle flags. Both passed, exit 0, 6s, seven executed tasks each; all fourteen processor sections empty. Complete reports inspected and runtime paths traced in every module to ui-base (retained three legacy workers). No required transitive excluded. Global root KSP remains; Room untouched. Test/plugin/final all-project removal audit remains Phase 10; this phase claims scoped producer/configuration cleanup only.

## Installed runnable smoke

shell-316: `android run --device=emulator-5554 --apks=/Users/dru/gitbase/showly/app/build/outputs/apk/debug/app-debug.apk --install-options=-r --activity=com.michaldrabik.showly2.ui.main.MainActivity`, exit 0. Forced delta reinstall/restart of unchanged verified APK; installed data retained.

shell-317–337 used `android layout --device=emulator-5554 --no-idle` between observed-coordinate taps, a 600ms swipe and Back keys. All commands/layouts exited 0. Observed route: Progress → Discover Popular → The Pitt detail (correct title/metadata, streaming information, people and seasons rendered) → populated comments → Back → Season 2 episode list → Episode 1 “7:00 A.M.” details (S.02 E.01, runtime/rating/comments count) → Back to episode list → detail → Discover. This positively exercises real supplied comment/season/episode arguments alongside the focused missing-argument failure assertion. No watched/rating/collection controls used, no post/delete, settings/filter edits, data clear or screenshot baseline changes.

shell-338: `adb -s emulator-5554 logcat -d -b crash -t 100`, exit 0, empty crash output after route. This does not resolve historical Search crash/poster observations or establish full recreation/process-death/every detail/manual route.

Full build/install, 20 actual device tests, source/resolved audits and representative native detail/comment/season/episode runnable smoke passed. The then-retained application/build/test review patch covered 90 tracked files plus the new Phase5DetailsGraphTest over 0192f6e003f659d2a8b0263287650e8b6b8fc56a. `git apply --reverse --check .modernization/plans/dagger-to-metro/phase-5/evidence/implementation.patch` passed (shell-341, exit 0); git diff --check passed (shell-342, exit 0). Documentation/Phase 4 committed-reference updates separate. No application changes after passing gates. No skill edits, staging, commit/push or Phase 6 work.

All seven manual routes P5-M01–M04 and P5-M05a–c passed, user-reported; explicit Phase 5 acceptance recorded in PLAN A05. Acceptance-time reverse-check passed (shell-345); review patch removed under the user's retention preference. At acceptance the application delta was uncommitted over the recorded Phase 4 base and Phase 6 was explicitly withheld. The subsequent user commit c2293f511b2644ef7ad7f6b15e4d1bc2b1bac20b preserves it, clean and matching origin before separately authorized Phase 6 (shell-349/350, PLAN P06). Missing posters unresolved, baseline attribution unknown and investigation outside migration scope; intermittent Search-widget/query crash unresolved/currently not reproducible/investigation deferred; pre-existing StrictMode untouched. No signed-release runtime/full restore/backend/full process-death/performance claim.
