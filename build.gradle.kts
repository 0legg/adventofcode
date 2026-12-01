import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinProjectExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

buildscript {
  repositories {
    mavenCentral()
  }
}

plugins {
  base
  alias(libs.plugins.kotlin.jvm) apply false
  alias(libs.plugins.detekt) apply false
  alias(libs.plugins.dotenv)
}

allprojects {
  group = "net.olegg.aoc"
  version = "2025.0.0"

  repositories {
    mavenCentral()
  }

  apply(plugin = rootProject.libs.plugins.kotlin.jvm.get().pluginId)
  apply(plugin = rootProject.libs.plugins.detekt.get().pluginId)

  tasks.withType<KotlinCompile>().configureEach {
    compilerOptions {
      allWarningsAsErrors.set(true)
      freeCompilerArgs.set(
        listOf(
          "-Xsuppress-version-warnings",
          "-opt-in=kotlin.RequiresOptIn",
          "-opt-in=kotlin.ExperimentalStdlibApi",
          "-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi",
          "-opt-in=kotlinx.coroutines.FlowPreview",
        )
      )
    }
  }

  extensions.configure<KotlinProjectExtension> {
    jvmToolchain(17)
  }

  extensions.configure<DetektExtension> {
    config.from(rootProject.files("detekt.yml"))
    buildUponDefaultConfig = true
    baseline = rootProject.file("detekt-baseline.xml")
    autoCorrect = true
  }

  dependencies {
    val implementation = configurations.getByName("implementation")
    val detektPlugins = configurations.getByName("detektPlugins")
    implementation(rootProject.libs.kotlinx.coroutines.core)
    detektPlugins(rootProject.libs.detekt.formatting)
  }
}
