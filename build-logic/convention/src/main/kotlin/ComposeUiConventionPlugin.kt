import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.invoke
import org.jetbrains.compose.ComposePlugin
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class ComposeUiConventionPlugin : Plugin<Project> {
  override fun apply(target: Project) = with(target) {
    apply(plugin = "ivy.compose.runtime")

    configure<KotlinMultiplatformExtension> {
      sourceSets {
        val compose = ComposePlugin.Dependencies(project)
        commonMain.dependencies {
          implementation(compose.foundation)
          implementation(compose.ui)
          implementation(compose.material3)
          implementation(compose.components.resources)
          implementation(compose.components.uiToolingPreview)
        }
        jvmMain.dependencies {
          implementation(compose.desktop.currentOs)
        }
      }
    }
  }
}
