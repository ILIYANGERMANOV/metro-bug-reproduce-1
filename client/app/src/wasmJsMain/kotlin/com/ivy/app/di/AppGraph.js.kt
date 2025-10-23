package com.ivy.app.di

import com.ivy.onboarding.landing.LandingNavigator
import com.ivy.onboarding.landing.LandingNavigatorImpl
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn

@DependencyGraph(AppScope::class)
interface JsAppGraph : AppGraph {
  @SingleIn(AppScope::class)
  @Provides
  fun providePlatform(): Platform = object : Platform {
    override val name: String = "Web"
  }

  // TODO: Workaround Metro shortcomings
  @Binds
  val LandingNavigatorImpl.bind: LandingNavigator
}