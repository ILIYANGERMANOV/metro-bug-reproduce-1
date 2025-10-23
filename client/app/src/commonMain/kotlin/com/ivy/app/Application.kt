package com.ivy.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import com.ivy.app.di.Platform
import com.ivy.onboarding.landing.LandingNavigator
import dev.zacsweers.metro.Inject

@Immutable
@Inject
class Application(
  private val platform: Platform,
  private val landingNavigator: LandingNavigator,
) {
  @Composable
  fun Content() {
    LaunchedEffect(Unit) {
      landingNavigator.startOnboarding()
    }
    App(platform = platform)
  }
}