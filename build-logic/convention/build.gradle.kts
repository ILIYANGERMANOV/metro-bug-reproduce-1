import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
  `kotlin-dsl`
}

group = "com.ivy.buildlogic"

// Configure the build-logic plugins to target JDK 17
// This matches the JDK used to build the project, and is not related to what is running on device.
java {
  sourceCompatibility = JavaVersion.VERSION_17
  targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
  compilerOptions {
    jvmTarget = JvmTarget.JVM_17
    freeCompilerArgs.add("-Xcontext-parameters")
  }
}

dependencies {
  compileOnly(libs.kotlin.gradlePlugin)
  compileOnly(libs.compose.compiler.gradlePlugin)
  compileOnly(libs.compose.multiplatform.gradlePlugin)
  compileOnly(libs.android.gradlePlugin)
  compileOnly(libs.metro.gradlePlugin)
  compileOnly(libs.android.tools.common)
}

gradlePlugin {
  plugins {
    register("kotlinJvmPure") {
      // "base" is not a valid name
      id = libs.plugins.ivy.kotlin.jvm.pure.get().pluginId
      implementationClass = "KotlinJvmPureConventionPlugin"
    }
    register("kotlinJvm") {
      id = libs.plugins.ivy.kotlin.jvm.asProvider().get().pluginId
      implementationClass = "KotlinJvmConventionPlugin"
    }
    register("kotlinMultiplatformLibraryPure") {
      // "base" is not a valid name
      id = libs.plugins.ivy.kotlin.multiplatform.library.pure.get().pluginId
      implementationClass = "KotlinMultiplatformLibraryPureConventionPlugin"
    }
    register("kotlinMultiplatformLibrary") {
      id = libs.plugins.ivy.kotlin.multiplatform.library.asProvider().get().pluginId
      implementationClass = "KotlinMultiplatformLibraryConventionPlugin"
    }
    register("kotlinMultiplatformApplication") {
      id = libs.plugins.ivy.kotlin.multiplatform.application.get().pluginId
      implementationClass = "KotlinMultiplatformApplicationConventionPlugin"
    }
    register("composeRuntime") {
      id = libs.plugins.ivy.compose.runtime.get().pluginId
      implementationClass = "ComposeRuntimeConventionPlugin"
    }
    register("composeUi") {
      id = libs.plugins.ivy.compose.ui.get().pluginId
      implementationClass = "ComposeUiConventionPlugin"
    }
    register("di") {
      id = libs.plugins.ivy.di.get().pluginId
      implementationClass = "DiConventionPlugin"
    }
    register("clientFeature") {
      id = libs.plugins.ivy.client.feature.asProvider().get().pluginId
      implementationClass = "ClientFeatureConventionPlugin"
    }
    register("clientFeaturePublic") {
      id = libs.plugins.ivy.client.feature.public.get().pluginId
      implementationClass = "ClientFeaturePublicConventionPlugin"
    }
  }
}

tasks {
  validatePlugins {
    enableStricterValidation = true
    failOnWarning = true
  }
}