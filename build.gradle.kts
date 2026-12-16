import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.android.library) apply false
  alias(libs.plugins.kotlin.android) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.kotlin.parcelize) apply false
  alias(libs.plugins.devtools.ksp) apply false
  alias(libs.plugins.metro) apply false
}

allprojects {
  apply(plugin = "com.google.devtools.ksp")

  plugins.withId("org.jetbrains.kotlin.android") {
    extensions.configure<KotlinAndroidProjectExtension> {
      compilerOptions.moduleName.set(project.name.replace("-", "_"))
    }
  }

  plugins.withId("com.android.application") {
    extensions.configure<com.android.build.api.dsl.ApplicationExtension> {
      lint.disable += setOf("MissingTranslation", "ExtraTranslation")
    }
  }

  plugins.withId("com.android.library") {
    extensions.configure<com.android.build.api.dsl.LibraryExtension> {
      lint.disable += setOf("MissingTranslation", "ExtraTranslation")
    }
  }

  repositories {
    google()
    mavenCentral()
  }
}

tasks.register<Delete>("clean") {
  delete(rootProject.layout.buildDirectory)
}
