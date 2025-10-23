package com.ivy.onboarding.landing

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject

@ContributesBinding(AppScope::class)
@Inject
class LandingNavigatorImpl : LandingNavigator {
  override fun startOnboarding() {
    println("Landing screen!")
  }
}