package com.michaldrabik.ui_base.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Debug-only smoke check for Compose; not connected to production screens.
@Composable
fun ComposeReadinessContent() {
  Column(
    modifier = Modifier.padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    BasicText("Showly")
    BasicText("Compose is ready")
  }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 320, heightDp = 120)
@Composable
private fun ComposeReadinessPreview() {
  ComposeReadinessContent()
}
