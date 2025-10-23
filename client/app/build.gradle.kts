plugins {
  alias(libs.plugins.ivy.kotlin.multiplatform.application)
  alias(libs.plugins.ivy.compose.ui)
  alias(libs.plugins.ivy.di)
}

android {
  namespace = "com.ivy.app"
  defaultConfig {
    applicationId = "com.ivy.app"
    versionName = libs.versions.version.name.get()
    versionCode = libs.versions.version.code.get().toInt()
  }
}

kotlin {
  sourceSets {
    commonMain.dependencies {
      implementation(projects.client.feature.onboarding.landing.impl)
    }
  }
}