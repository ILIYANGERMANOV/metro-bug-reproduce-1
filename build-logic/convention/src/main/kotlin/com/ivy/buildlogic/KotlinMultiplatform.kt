package com.ivy.buildlogic

import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

fun Project.configureAllTargets() {
  configureJvmTarget()
  configureAndroidTarget()
  configureIosTarget()
  configureWasmTarget()
}

fun Project.configureJvmTarget() {
  configure<KotlinMultiplatformExtension> {
    jvm()
  }
}

fun Project.configureIosTarget() {
  configure<KotlinMultiplatformExtension> {
    listOf(
      iosX64(),
      iosArm64(),
      iosSimulatorArm64()
    ).forEach { iosTarget ->
      iosTarget.binaries.framework {
        baseName = "ComposeApp"
        isStatic = true
      }
    }
  }
}

fun Project.configureAndroidTarget() {
  configure<KotlinMultiplatformExtension> {
    androidTarget {
      @OptIn(ExperimentalKotlinGradlePluginApi::class)
      compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
      }
    }
  }
}

fun Project.configureWasmTarget() {
  configure<KotlinMultiplatformExtension> {
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
      browser {
        commonWebpackConfig {
          outputFileName = "composeApp.js"
        }
      }
      binaries.executable()
    }
  }
}