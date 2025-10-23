import com.ivy.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.invoke
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class DiConventionPlugin : Plugin<Project> {
  override fun apply(target: Project) = with(target) {
    apply(plugin = "dev.zacsweers.metro")
    configure<KotlinMultiplatformExtension> {
      sourceSets {
        wasmJsMain.dependencies {
          implementation(libs.findLibrary("metro-runtime").get())
        }
      }
    }
  }
}
