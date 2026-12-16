package com.michaldrabik.repository.mappers

import dev.zacsweers.metro.Inject
import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.SingleIn

@SingleIn(AppScope::class)
class Mappers @Inject constructor(
  val ids: IdsMapper,
  val image: ImageMapper,
  val show: ShowMapper,
  val movie: MovieMapper,
  val episode: EpisodeMapper,
  val season: SeasonMapper,
  val person: PersonMapper,
  val comment: CommentMapper,
  val settings: SettingsMapper,
  val translation: TranslationMapper,
  val customList: CustomListMapper,
  val ratings: RatingsMapper,
  val userRatings: UserRatingsMapper,
  val streamings: StreamingsMapper,
)
