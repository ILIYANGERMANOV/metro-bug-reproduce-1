import com.ivy.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.dependencies

class KotlinJvmConventionPlugin : Plugin<Project> {
  override fun apply(target: Project): Unit = with(target) {
    apply(plugin = "ivy.kotlin.jvm.pure")
    apply(plugin = "org.jetbrains.kotlin.plugin.serialization")

    dependencies {
      "implementation"(libs.findLibrary("kotlin-coroutines-core").get())
      "implementation"(libs.findLibrary("kotlin-datetime").get())
      "implementation"(libs.findLibrary("arrow-core").get())
      "implementation"(libs.findLibrary("arrow-core").get())

      "testImplementation"(libs.findLibrary("kotlin-coroutines-test").get())
      "testImplementation"(libs.findLibrary("strikt-core").get())
      "testImplementation"(libs.findLibrary("strikt-arrow").get())
      "testImplementation"(libs.findLibrary("turbine").get())
      "testImplementation"(libs.findLibrary("google-testParameterInjection").get())
      "testImplementation"(libs.findLibrary("mockk").get())
    }
  }
}
