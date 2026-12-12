package com.michaldrabik.ui_comments.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class UiCommentsViewModelModule {

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_comments.fragment.CommentsViewModel::class)
  internal abstract fun bind0(
    viewModel: com.michaldrabik.ui_comments.fragment.CommentsViewModel,
  ): ViewModel

  @Binds
  @IntoMap
  @ClassKey(com.michaldrabik.ui_comments.post.PostCommentViewModel::class)
  internal abstract fun bind1(
    viewModel: com.michaldrabik.ui_comments.post.PostCommentViewModel,
  ): ViewModel
}
