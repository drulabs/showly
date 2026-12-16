# Phase 5 original-target reconciliation

Original expected list independently filtered from B0 stable S inventory IDs for the seven Phase 5 modules, compared to actual converted files over accepted Phase 4 user commit 0192f6e003f659d2a8b0263287650e8b6b8fc56a. Expected 83, actual 83; zero missing and zero unintended source targets. ui-streamings has zero original DI source targets and only unused build-integration cleanup. Seven Gradle files and a focused test supplement the responsibility mapping.

All final source content matches original content with only native annotation/import replacements and 22 alias method-to-extension-property signatures. A tool-appended shell-completion notification in one read result was excluded from the comparison; it was never source content. Constructor/provider/business bodies, visibility, unscoped status, persisted routes and lifecycle hooks are unchanged. Exact original/final key sets: 22 ViewModels plus one seasons Android adapter, zero missing/extra. Whole 79/33 reconciliation remains in unchanged Phase2RegistryTest.

75 constructors, one member annotation, 52 native ViewModelScope cases and one native AppScope SeasonsCache. Shared meta-annotation definitions, graph/factory/map/bootstrap APIs unchanged. Real owner/argument/lifecycle behavior requires the accompanying device and manual evidence; this source table is not runtime proof.

| Stable ID | Original source path | Native replacement / preserved behavior |
| --- | --- | --- |
| S180 | ui-comments/src/main/java/com/michaldrabik/ui_comments/di/UiCommentsViewModelModule.kt | Native container/aliases/ClassKey/IntoMap; same unscoped creators and keys |
| S181 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/CommentsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S182 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/DeleteCommentCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S183 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadCommentsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S184 | ui-comments/src/main/java/com/michaldrabik/ui_comments/fragment/cases/LoadRepliesCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S185 | ui-comments/src/main/java/com/michaldrabik/ui_comments/post/PostCommentViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S204 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/EpisodeDetailsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S205 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsSeasonCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S206 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/details/cases/EpisodeDetailsWatchedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S207 | ui-episodes/src/main/java/com/michaldrabik/ui_episodes/di/UiEpisodesViewModelModule.kt | Native container/aliases/ClassKey/IntoMap; same unscoped creators and keys |
| S208 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/di/UiGalleryViewModelModule.kt | Native container/aliases/ClassKey/IntoMap; same unscoped creators and keys |
| S209 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/ArtGalleryViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S210 | ui-gallery/src/main/java/com/michaldrabik/ui_gallery/fanart/cases/ArtLoadImagesCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S232 | ui-movie/src/main/java/com/michaldrabik/ui_movie/MovieDetailsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S233 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsHiddenCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S234 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsListsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S235 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMainCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S236 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsMyMoviesCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S237 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsTranslationCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S238 | ui-movie/src/main/java/com/michaldrabik/ui_movie/cases/MovieDetailsWatchlistCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S239 | ui-movie/src/main/java/com/michaldrabik/ui_movie/di/UiMovieViewModelModule.kt | Native container/aliases/ClassKey/IntoMap; same unscoped creators and keys |
| S240 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/MovieDetailsCollectionViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S241 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionDetailsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S242 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionImagesCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S243 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionMoviesCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S244 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/details/cases/MovieDetailsCollectionTranslationsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S245 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/MovieDetailsCollectionsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S246 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/collections/list/cases/MovieDetailsCollectionsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S247 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/MovieDetailsPeopleViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S248 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/people/cases/MovieDetailsPeopleCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S249 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/MovieDetailsRatingsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S250 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S251 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/ratings/cases/MovieDetailsRatingSpoilersCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S252 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/MovieDetailsRelatedViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S253 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/related/cases/MovieDetailsRelatedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S254 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/MovieDetailsStreamingsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S255 | ui-movie/src/main/java/com/michaldrabik/ui_movie/sections/streamings/cases/MovieDetailsStreamingCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S309 | ui-people/src/main/java/com/michaldrabik/ui_people/details/PersonDetailsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S310 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsCreditsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S311 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsImagesCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S312 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsLoadCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S313 | ui-people/src/main/java/com/michaldrabik/ui_people/details/cases/PersonDetailsTranslationsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S314 | ui-people/src/main/java/com/michaldrabik/ui_people/di/UiPeopleViewModelModule.kt | Native container/aliases/ClassKey/IntoMap; same unscoped creators and keys |
| S315 | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/PersonGalleryViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S316 | ui-people/src/main/java/com/michaldrabik/ui_people/gallery/cases/PersonGalleryImagesCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S317 | ui-people/src/main/java/com/michaldrabik/ui_people/list/PeopleListViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S318 | ui-people/src/main/java/com/michaldrabik/ui_people/list/cases/PeopleListItemsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S399 | ui-show/src/main/java/com/michaldrabik/ui_show/ShowDetailsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S400 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsHiddenCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S401 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsListsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S402 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMainCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S403 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsMyShowsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S404 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsTranslationCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S405 | ui-show/src/main/java/com/michaldrabik/ui_show/cases/ShowDetailsWatchlistCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S406 | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowAndroidModule.kt | Native container/provider/key; same MembersInjector facade and call |
| S407 | ui-show/src/main/java/com/michaldrabik/ui_show/di/UiShowViewModelModule.kt | Native container/aliases/ClassKey/IntoMap; same unscoped creators and keys |
| S408 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/ShowDetailsEpisodesViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S409 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesAnnouncementsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S410 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesLoadShowCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S411 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesMarkWatchedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S412 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesRatingCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S413 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetEpisodeWatchedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S414 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesSetSeasonWatchedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S415 | ui-show/src/main/java/com/michaldrabik/ui_show/episodes/cases/EpisodesTranslationCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S416 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/ShowDetailsNextEpisodeViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S417 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsNextEpisodeCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S418 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsTranslationCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S419 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/nextepisode/cases/ShowDetailsWatchedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S420 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/ShowDetailsPeopleViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S421 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/people/cases/ShowDetailsPeopleCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S422 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/ShowDetailsRatingsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S423 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S424 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/ratings/cases/ShowDetailsRatingSpoilersCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S425 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/ShowDetailsRelatedViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S426 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/related/cases/ShowDetailsRelatedCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S427 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsFragment.kt | Native member Inject; unchanged before-super onAttach |
| S428 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/ShowDetailsSeasonsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S429 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsLoadSeasonsCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S430 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsQuickProgressCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S431 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/cases/ShowDetailsWatchedSeasonCase.kt | SingleIn(ViewModelScope); same child-owned case |
| S432 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/seasons/helpers/SeasonsCache.kt | SingleIn(AppScope); original application-owned cache |
| S433 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/ShowDetailsStreamingsViewModel.kt | Native constructor Inject; original unscoped lifetime |
| S434 | ui-show/src/main/java/com/michaldrabik/ui_show/sections/streamings/cases/ShowDetailsStreamingCase.kt | SingleIn(ViewModelScope); same child-owned case |
