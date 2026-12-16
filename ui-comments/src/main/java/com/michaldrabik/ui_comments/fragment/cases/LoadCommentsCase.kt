package com.michaldrabik.ui_comments.fragment.cases

import com.michaldrabik.common.Mode
import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.repository.CommentsRepository
import com.michaldrabik.repository.UserTraktManager
import com.michaldrabik.ui_model.Comment
import com.michaldrabik.ui_model.IdTrakt
import com.michaldrabik.common.di.ViewModelScope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.withContext
import dev.zacsweers.metro.Inject

@SingleIn(ViewModelScope::class)
class LoadCommentsCase @Inject constructor(
  private val dispatchers: CoroutineDispatchers,
  private val commentsRepository: CommentsRepository,
  private val userManager: UserTraktManager,
) {

  suspend fun loadComments(
    id: IdTrakt,
    mode: Mode,
  ): List<Comment> =
    withContext(dispatchers.IO) {
      val isSignedIn = userManager.isAuthorized()
      val username = userManager.getUsername()
      val comments = commentsRepository
        .loadComments(id, mode)
        .map {
          it.copy(
            isSignedIn = isSignedIn,
            isMe = it.user.username == username,
          )
        }.partition { it.isMe }

      comments.first + comments.second
    }
}
