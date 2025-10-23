pluginManagement {
  includeBuild("build-logic")
  repositories {
    google {
      mavenContent {
        includeGroupAndSubgroups("androidx")
        includeGroupAndSubgroups("com.android")
        includeGroupAndSubgroups("com.google")
      }
    }
    mavenCentral()
    gradlePluginPortal()
  }
}

dependencyResolutionManagement {
  repositories {
    google {
      mavenContent {
        includeGroupAndSubgroups("androidx")
        includeGroupAndSubgroups("com.android")
        includeGroupAndSubgroups("com.google")
      }
    }
    mavenCentral()
  }
}

rootProject.name = "MetroBugReproduce1"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
include(":client:app")
include(":client:feature:onboarding:landing:public")
include(":client:feature:onboarding:landing:impl")
include(":backend:app")


check(JavaVersion.current().isCompatibleWith(JavaVersion.VERSION_17)) {
  """
    Ivy Projects require JDK 17+ but it is currently using JDK ${JavaVersion.current()}.
    Java Home: [${System.getProperty("java.home")}]
    https://developer.android.com/build/jdks#jdk-config-in-studio
    """.trimIndent()
}
