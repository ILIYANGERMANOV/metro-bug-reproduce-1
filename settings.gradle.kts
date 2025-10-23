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

rootProject.name = "IvyKmpProject"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
include(":client:app")
include(":client:core:model")
include(":client:core:model-test")
include(":client:core:common")
include(":client:core:common-test")
include(":client:core:data")
include(":client:core:data-test")
include(":client:core:domain")
include(":client:core:domain-test")
include(":client:core:ui")
include(":client:core:ui-test")
include(":client:feature:home:public")
include(":client:feature:home:impl")
include(":client:feature:onboarding:landing:public")
include(":client:feature:onboarding:landing:impl")
include(":client:feature:settings:public")
include(":client:feature:settings:impl")
include(":core:model")
include(":core:model-test")
include(":backend:app")


check(JavaVersion.current().isCompatibleWith(JavaVersion.VERSION_17)) {
  """
    Ivy Projects require JDK 17+ but it is currently using JDK ${JavaVersion.current()}.
    Java Home: [${System.getProperty("java.home")}]
    https://developer.android.com/build/jdks#jdk-config-in-studio
    """.trimIndent()
}
