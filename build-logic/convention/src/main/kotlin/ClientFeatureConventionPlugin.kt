import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply

class ClientFeatureConventionPlugin : Plugin<Project> {
  override fun apply(target: Project) = with(target) {
    apply(plugin = "ivy.kotlin.multiplatform.library")
    apply(plugin = "ivy.di")
  }
}