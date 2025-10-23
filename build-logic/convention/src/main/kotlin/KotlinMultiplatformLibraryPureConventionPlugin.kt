import com.android.build.api.dsl.LibraryExtension
import com.ivy.buildlogic.configureAllTargets
import com.ivy.buildlogic.configureKotlin
import com.ivy.buildlogic.findVersionInt
import com.ivy.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension


class KotlinMultiplatformLibraryPureConventionPlugin : Plugin<Project> {
  override fun apply(target: Project): Unit = with(target) {
    apply(plugin = "org.jetbrains.kotlin.multiplatform")
    apply(plugin = "com.android.library")

    configureKotlin<KotlinMultiplatformExtension>()
    configureAllTargets()

    // Android configuration
    extensions.configure<LibraryExtension> {
      defaultConfig.minSdk = libs.findVersionInt("min-sdk")
      val targetSdk = libs.findVersionInt("target-sdk")
      compileSdk = targetSdk
      testOptions.targetSdk = targetSdk
      lint.targetSdk = targetSdk
      testOptions.animationsDisabled = true
    }
  }
}