package com.michaldrabik.showly2.compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.michaldrabik.ui_base.compose.ComposeReadinessContent

// Also verifies that the app can consume a composable from ui-base.
@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 320, heightDp = 120)
@Composable
private fun ComposeReadinessPreview() {
  ComposeReadinessContent()
}
