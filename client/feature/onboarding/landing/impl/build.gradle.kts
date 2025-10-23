plugins {
  alias(libs.plugins.ivy.client.feature)
}

android {
  namespace = "com.ivy.onboarding.landing.impl"
}

kotlin { 
  sourceSets {
    commonMain.dependencies {
      api(projects.client.feature.onboarding.landing.public)
    }
  }
}