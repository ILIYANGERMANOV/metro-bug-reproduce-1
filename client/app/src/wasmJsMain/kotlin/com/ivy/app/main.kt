package com.ivy.app

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow
import com.ivy.app.di.JsAppGraph
import dev.zacsweers.metro.createGraph

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
  val graph = createGraph<JsAppGraph>()
  CanvasBasedWindow(
    canvasElementId = "ComposeTarget"
  ) {
    graph.application.Content()
  }
}