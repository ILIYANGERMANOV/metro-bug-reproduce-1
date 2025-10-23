package com.ivy.buildlogic

import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinBaseExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension


inline fun <reified T : KotlinBaseExtension> Project.configureKotlin() = configure<T> {
  extensions.configure<JavaPluginExtension> {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }
  when (this) {
    is KotlinAndroidProjectExtension -> compilerOptions
    is KotlinJvmProjectExtension -> compilerOptions
    is KotlinMultiplatformExtension -> compilerOptions
    else -> error("Unsupported project extension $this ${T::class}. Try to add it!")
  }.apply {
    jvmToolchain(17)
    freeCompilerArgs.addAll(
      "-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi",
      "-opt-in=kotlin.time.ExperimentalTime",
      "-opt-in=kotlin.uuid.ExperimentalUuidApi",

      "-Xconsistent-data-class-copy-visibility",
      "-Xcontext-parameters",
    )
  }
}
