import com.ivy.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.invoke
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KotlinMultiplatformLibraryConventionPlugin : Plugin<Project> {
  override fun apply(target: Project): Unit = with(target) {
    apply(plugin = "ivy.kotlin.multiplatform.library.pure")
    apply(plugin = "org.jetbrains.kotlin.plugin.serialization")

    configure<KotlinMultiplatformExtension> {
      sourceSets {
        commonMain.dependencies {
          implementation(libs.findLibrary("kotlin-coroutines-core").get())
          implementation(libs.findLibrary("kotlin-datetime").get())
          implementation(libs.findLibrary("arrow-core").get())
          implementation(libs.findLibrary("arrow-core").get())
        }
        commonTest.dependencies {
          implementation(libs.findLibrary("kotlin-coroutines-test").get())
          implementation(libs.findLibrary("turbine").get())
          implementation(libs.findLibrary("molecule").get())
        }
        jvmTest.dependencies {
          implementation(libs.findLibrary("strikt-core").get())
          implementation(libs.findLibrary("strikt-arrow").get())
          implementation(libs.findLibrary("mockk").get())
          implementation(libs.findLibrary("google-testParameterInjection").get())
        }
      }
    }
  }
}
