package com.ivy.app.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn

@DependencyGraph(AppScope::class)
interface AndroidAppGraph : AppGraph {
  @SingleIn(AppScope::class)
  @Provides
  fun providePlatform(): Platform = object : Platform {
    override val name: String = "Android"
  }
}