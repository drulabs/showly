# Phase 6 original-target reconciliation

Expected list independently reconstructed from B0 stable source IDs assigned to the five Phase 6 modules, compared with accepted Phase 5 commit c2293f511b2644ef7ad7f6b15e4d1bc2b1bac20b. Expected 92, actual 92; zero missing/extra. 20 ViewModels, 42 child cases, seven application helpers, 11 framework targets with twelve member fields, ten containers and 31 exact contribution keys (20 ViewModels/11 Android). Five build files and the focused test supplement this source mapping.

Every final source exactly matches its original with only planned imports/annotations, twenty alias method-to-extension-property signatures and the explicit Named constructor-param marker. Bodies, visibility, unscoped status, first-use hooks and initialization code unchanged. List tips retain the shared javax Named key; root/child/map API/shared definitions unchanged. Runtime and manual evidence remain separate from this table. Whole 79/33 key sets are checked by the unchanged Phase2RegistryTest.

| Stable ID | Original path | Native replacement / preserved behavior |
| --- | --- | --- |
| S186 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/DiscoverMoviesViewModel.kt | Native constructor Inject; original unscoped behavior |
| S187 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverFiltersCase.kt | SingleIn(ViewModelScope); same child case |
| S188 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/cases/DiscoverMoviesCase.kt | SingleIn(ViewModelScope); same child case |
| S189 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/DiscoverMoviesModule.kt | Native provider/container; same unscoped phone/tablet choice |
| S190 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/di/UiDiscoverMoviesViewModelModule.kt | Native aliases/container/map declarations; exact keys and unscoped creators |
| S191 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/feed/DiscoverMoviesFiltersFeedViewModel.kt | Native constructor Inject; original unscoped behavior |
| S192 | ui-discover-movies/src/main/java/com/michaldrabik/ui_discover_movies/filters/genres/DiscoverMoviesFiltersGenresViewModel.kt | Native constructor Inject; original unscoped behavior |
| S211 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/CreateListViewModel.kt | Native constructor Inject; original unscoped behavior |
| S212 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/CreateListCase.kt | SingleIn(ViewModelScope); same child case |
| S213 | ui-lists/src/main/java/com/michaldrabik/ui_lists/create/cases/ListDetailsCase.kt | SingleIn(ViewModelScope); same child case |
| S214 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsFragment.kt | Native member Inject; same before-super attachment hook |
| S215 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/ListDetailsViewModel.kt | Native constructor Inject; original unscoped behavior |
| S216 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsItemsCase.kt | SingleIn(ViewModelScope); same child case |
| S217 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsMainCase.kt | SingleIn(ViewModelScope); same child case |
| S218 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsSortCase.kt | SingleIn(ViewModelScope); same child case |
| S219 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTipsCase.kt | SingleIn(ViewModelScope); same child case |
| S220 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/cases/ListDetailsTranslationsCase.kt | SingleIn(ViewModelScope); same child case |
| S221 | ui-lists/src/main/java/com/michaldrabik/ui_lists/details/helpers/ListDetailsSorter.kt | Native constructor Inject; original unscoped behavior |
| S222 | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsAndroidModule.kt | Native contribution/container; same MembersInjector facade/call |
| S223 | ui-lists/src/main/java/com/michaldrabik/ui_lists/di/UiListsViewModelModule.kt | Native aliases/container/map declarations; exact keys and unscoped creators |
| S224 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsFragment.kt | Native member Inject; same before-super attachment hook |
| S225 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/ListsViewModel.kt | Native constructor Inject; original unscoped behavior |
| S226 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/MainListsCase.kt | SingleIn(ViewModelScope); same child case |
| S227 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/cases/SortOrderListsCase.kt | SingleIn(ViewModelScope); same child case |
| S228 | ui-lists/src/main/java/com/michaldrabik/ui_lists/lists/helpers/ListsSorter.kt | SingleIn(AppScope); original application helper |
| S229 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsBottomSheet.kt | Native member Inject; same before-super attachment hook |
| S230 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/ManageListsViewModel.kt | Native constructor Inject; original unscoped behavior |
| S231 | ui-lists/src/main/java/com/michaldrabik/ui_lists/manage/cases/ManageListsCase.kt | SingleIn(ViewModelScope); same child case |
| S256 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/common/helpers/CollectionItemFilter.kt | SingleIn(AppScope); original application helper |
| S257 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/common/helpers/CollectionItemSorter.kt | Native constructor Inject; original unscoped behavior |
| S258 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesAndroidModule.kt | Native contribution/container; same MembersInjector facade/call |
| S259 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/di/UiMyMoviesViewModelModule.kt | Native aliases/container/map declarations; exact keys and unscoped creators |
| S260 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/filters/genre/CollectionFiltersGenreViewModel.kt | Native constructor Inject; original unscoped behavior |
| S261 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenFragment.kt | Native member Inject; same before-super attachment hook |
| S262 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/HiddenViewModel.kt | Native constructor Inject; original unscoped behavior |
| S263 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenLoadMoviesCase.kt | SingleIn(ViewModelScope); same child case |
| S264 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenRatingsCase.kt | SingleIn(ViewModelScope); same child case |
| S265 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/hidden/cases/HiddenSortOrderCase.kt | SingleIn(ViewModelScope); same child case |
| S266 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/main/FollowedMoviesViewModel.kt | Native constructor Inject; original unscoped behavior |
| S267 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesFragment.kt | Native member Inject; same before-super attachment hook |
| S268 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/MyMoviesViewModel.kt | Native constructor Inject; original unscoped behavior |
| S269 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesLoadCase.kt | SingleIn(ViewModelScope); same child case |
| S270 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesRatingsCase.kt | SingleIn(ViewModelScope); same child case |
| S271 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/cases/MyMoviesSortingCase.kt | SingleIn(ViewModelScope); same child case |
| S272 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/mymovies/helpers/MyMoviesSorter.kt | SingleIn(AppScope); original application helper |
| S273 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistFragment.kt | Native member Inject; same before-super attachment hook |
| S274 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/WatchlistViewModel.kt | Native constructor Inject; original unscoped behavior |
| S275 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistFiltersCase.kt | SingleIn(ViewModelScope); same child case |
| S276 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistLoadMoviesCase.kt | SingleIn(ViewModelScope); same child case |
| S277 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistRatingsCase.kt | SingleIn(ViewModelScope); same child case |
| S278 | ui-my-movies/src/main/java/com/michaldrabik/ui_my_movies/watchlist/cases/WatchlistSortOrderCase.kt | SingleIn(ViewModelScope); same child case |
| S279 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/genre/CollectionFiltersGenreViewModel.kt | Native constructor Inject; original unscoped behavior |
| S280 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkBottomSheet.kt | Native member Inject; same before-super attachment hook |
| S281 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/common/filters/network/CollectionFiltersNetworkViewModel.kt | Native constructor Inject; original unscoped behavior |
| S282 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsAndroidModule.kt | Native contribution/container; same MembersInjector facade/call |
| S283 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/di/UiMyShowsViewModelModule.kt | Native aliases/container/map declarations; exact keys and unscoped creators |
| S284 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenFragment.kt | Native member Inject; same before-super attachment hook |
| S285 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/HiddenViewModel.kt | Native constructor Inject; original unscoped behavior |
| S286 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenLoadShowsCase.kt | SingleIn(ViewModelScope); same child case |
| S287 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenRatingsCase.kt | SingleIn(ViewModelScope); same child case |
| S288 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenSortOrderCase.kt | SingleIn(ViewModelScope); same child case |
| S289 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/cases/HiddenTranslationsCase.kt | SingleIn(ViewModelScope); same child case |
| S290 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/hidden/helpers/HiddenItemSorter.kt | SingleIn(AppScope); original application helper |
| S291 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/main/FollowedShowsViewModel.kt | Native constructor Inject; original unscoped behavior |
| S292 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsFragment.kt | Native member Inject; same before-super attachment hook |
| S293 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/MyShowsViewModel.kt | Native constructor Inject; original unscoped behavior |
| S294 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsLoadShowsCase.kt | SingleIn(ViewModelScope); same child case |
| S295 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsRatingsCase.kt | SingleIn(ViewModelScope); same child case |
| S296 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsSortingCase.kt | SingleIn(ViewModelScope); same child case |
| S297 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/cases/MyShowsTranslationsCase.kt | SingleIn(ViewModelScope); same child case |
| S298 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/filters/MyShowsFiltersViewModel.kt | Native constructor Inject; original unscoped behavior |
| S299 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/myshows/helpers/MyShowsItemSorter.kt | SingleIn(AppScope); original application helper |
| S300 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistFragment.kt | Native member Inject; same before-super attachment hook |
| S301 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/WatchlistViewModel.kt | Native constructor Inject; original unscoped behavior |
| S302 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistFiltersCase.kt | SingleIn(ViewModelScope); same child case |
| S303 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistLoadShowsCase.kt | SingleIn(ViewModelScope); same child case |
| S304 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistRatingsCase.kt | SingleIn(ViewModelScope); same child case |
| S305 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistSortOrderCase.kt | SingleIn(ViewModelScope); same child case |
| S306 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/cases/WatchlistTranslationsCase.kt | SingleIn(ViewModelScope); same child case |
| S307 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/helpers/WatchlistItemFilter.kt | SingleIn(AppScope); original application helper |
| S308 | ui-my-shows/src/main/java/com/michaldrabik/ui_my_shows/watchlist/helpers/WatchlistItemSorter.kt | SingleIn(AppScope); original application helper |
| S365 | ui-search/src/main/java/com/michaldrabik/ui_search/SearchFragment.kt | Native member Inject; same before-super attachment hook |
| S366 | ui-search/src/main/java/com/michaldrabik/ui_search/SearchViewModel.kt | Native constructor Inject; original unscoped behavior |
| S367 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchFiltersCase.kt | SingleIn(ViewModelScope); same child case |
| S368 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchInvalidateItemCase.kt | SingleIn(ViewModelScope); same child case |
| S369 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchQueryCase.kt | SingleIn(ViewModelScope); same child case |
| S370 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchRecentsCase.kt | SingleIn(ViewModelScope); same child case |
| S371 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSortingCase.kt | SingleIn(ViewModelScope); same child case |
| S372 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchSuggestionsCase.kt | SingleIn(ViewModelScope); same child case |
| S373 | ui-search/src/main/java/com/michaldrabik/ui_search/cases/SearchTranslationsCase.kt | SingleIn(ViewModelScope); same child case |
| S374 | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchAndroidModule.kt | Native contribution/container; same MembersInjector facade/call |
| S375 | ui-search/src/main/java/com/michaldrabik/ui_search/di/UiSearchViewModelModule.kt | Native aliases/container/map declarations; exact keys and unscoped creators |
