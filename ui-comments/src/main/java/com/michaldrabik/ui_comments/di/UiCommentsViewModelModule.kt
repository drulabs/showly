package com.michaldrabik.ui_comments.di

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap

@BindingContainer
abstract class UiCommentsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_comments.fragment.CommentsViewModel::class)
  internal abstract val com.michaldrabik.ui_comments.fragment.CommentsViewModel.bind0: ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_comments.post.PostCommentViewModel::class)
  internal abstract val com.michaldrabik.ui_comments.post.PostCommentViewModel.bind1: ViewModel
}
