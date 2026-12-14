# Phase 7 original-target reconciliation

Independently filter the B0 stable S inventory assigned to Phase 7 and compare current DI source searches in the four modules: expected 50, actual 50, no missing/extra. Compared with accepted Phase 6 commit e5c73c9cb2d9af3c10b5e10f948d7942bb77d28d. Nine ViewModels, eight child cases, nineteen application-scoped producers/helpers, thirty-nine constructors, five framework targets/fields, six containers and fourteen exact keys (nine VM/five Android). Original provider/constructor/business bodies, visibility, unscoped behavior and injection-before-super hooks unchanged. Nine aliases change declaration shape; no runtime bodies altered. Four build files and one new test supplement the mapping. All 54 original/readback files match exact planned transforms; no other root/widget/worker source edits.

| Stable ID | Original path | Native responsibility / preserved behavior |
| --- | --- | --- |
| S321 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesFragment.kt | original unscoped status; native field + unchanged before-super onAttach |
| S322 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/CalendarMoviesViewModel.kt | original unscoped status; native constructor |
| S323 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/cases/items/CalendarMoviesFutureCase.kt | SingleIn(AppScope); native constructor |
| S324 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/cases/items/CalendarMoviesRecentsCase.kt | SingleIn(AppScope); native constructor |
| S325 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/filters/CalendarFutureFilter.kt | SingleIn(AppScope); native constructor |
| S326 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/filters/CalendarRecentsFilter.kt | SingleIn(AppScope); native constructor |
| S327 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/groupers/CalendarFutureGrouper.kt | SingleIn(AppScope); native constructor |
| S328 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/groupers/CalendarRecentsGrouper.kt | SingleIn(AppScope); native constructor |
| S329 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/sorter/CalendarFutureSorter.kt | SingleIn(AppScope); native constructor |
| S330 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/calendar/helpers/sorter/CalendarRecentsSorter.kt | SingleIn(AppScope); native constructor |
| S331 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesAndroidModule.kt | original unscoped status; native adapter/container + original keys/injectMembers |
| S332 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/di/UiProgressMoviesViewModelModule.kt | original unscoped status; native aliases/container + original keys |
| S333 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/helpers/ProgressMoviesItemsSorter.kt | SingleIn(AppScope); native constructor |
| S334 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/ProgressMoviesMainViewModel.kt | original unscoped status; native constructor |
| S335 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/main/cases/ProgressMoviesMainCase.kt | SingleIn(AppScope); native constructor |
| S336 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesFragment.kt | original unscoped status; native field + unchanged before-super onAttach |
| S337 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/ProgressMoviesViewModel.kt | original unscoped status; native constructor |
| S338 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesItemsCase.kt | SingleIn(AppScope); native constructor |
| S339 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesPinnedCase.kt | SingleIn(ViewModelScope); native constructor |
| S340 | ui-progress-movies/src/main/java/com/michaldrabik/ui_progress_movies/progress/cases/ProgressMoviesSortCase.kt | SingleIn(ViewModelScope); native constructor |
| S341 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarFragment.kt | original unscoped status; native field + unchanged before-super onAttach |
| S342 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/CalendarViewModel.kt | original unscoped status; native constructor |
| S343 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/cases/items/CalendarFutureCase.kt | SingleIn(AppScope); native constructor |
| S344 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/cases/items/CalendarRecentsCase.kt | SingleIn(AppScope); native constructor |
| S345 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/WatchlistAppender.kt | original unscoped status; native constructor |
| S346 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/filters/CalendarFutureFilter.kt | SingleIn(AppScope); native constructor |
| S347 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/filters/CalendarRecentsFilter.kt | SingleIn(AppScope); native constructor |
| S348 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/groupers/CalendarFutureGrouper.kt | SingleIn(AppScope); native constructor |
| S349 | ui-progress/src/main/java/com/michaldrabik/ui_progress/calendar/helpers/groupers/CalendarRecentsGrouper.kt | SingleIn(AppScope); native constructor |
| S350 | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressAndroidModule.kt | original unscoped status; native adapter/container + original keys/injectMembers |
| S351 | ui-progress/src/main/java/com/michaldrabik/ui_progress/di/UiProgressViewModelModule.kt | original unscoped status; native aliases/container + original keys |
| S352 | ui-progress/src/main/java/com/michaldrabik/ui_progress/helpers/ProgressItemsSorter.kt | SingleIn(AppScope); native constructor |
| S353 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryFragment.kt | original unscoped status; native field + unchanged before-super onAttach |
| S354 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/HistoryViewModel.kt | original unscoped status; native constructor |
| S355 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/usecases/GetHistoryItemsCase.kt | original unscoped status; native constructor |
| S356 | ui-progress/src/main/java/com/michaldrabik/ui_progress/history/utilities/groupers/HistoryItemsGrouper.kt | original unscoped status; native constructor |
| S357 | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/ProgressMainViewModel.kt | original unscoped status; native constructor |
| S358 | ui-progress/src/main/java/com/michaldrabik/ui_progress/main/cases/ProgressMainEpisodesCase.kt | SingleIn(ViewModelScope); native constructor |
| S359 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressFragment.kt | original unscoped status; native field + unchanged before-super onAttach |
| S360 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/ProgressViewModel.kt | original unscoped status; native constructor |
| S361 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressFiltersCase.kt | SingleIn(ViewModelScope); native constructor |
| S362 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressHeadersCase.kt | SingleIn(ViewModelScope); native constructor |
| S363 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressItemsCase.kt | SingleIn(AppScope); native constructor |
| S364 | ui-progress/src/main/java/com/michaldrabik/ui_progress/progress/cases/ProgressSortOrderCase.kt | SingleIn(ViewModelScope); native constructor |
| S435 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/StatisticsMoviesViewModel.kt | original unscoped status; native constructor |
| S436 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/cases/StatisticsMoviesLoadRatingsCase.kt | SingleIn(ViewModelScope); native constructor |
| S437 | ui-statistics-movies/src/main/java/com/michaldrabik/ui_statistics_movies/di/UiStatisticsMoviesViewModelModule.kt | original unscoped status; native aliases/container + original keys |
| S438 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/StatisticsViewModel.kt | original unscoped status; native constructor |
| S439 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/cases/StatisticsLoadRatingsCase.kt | SingleIn(ViewModelScope); native constructor |
| S440 | ui-statistics/src/main/java/com/michaldrabik/ui_statistics/di/UiStatisticsViewModelModule.kt | original unscoped status; native aliases/container + original keys |
