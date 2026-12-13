plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.metro)
}

metro {
  // Shared qualifier/scope meta-annotations remain javax until Phase 10.
  interop { includeJavax() }
}

android {
  compileOptions {
    isCoreLibraryDesugaringEnabled = true
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
  }

  compileSdk = libs.versions.sdkCompile.get().toInt()

  defaultConfig {
    minSdk = libs.versions.sdkMin.get().toInt()

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildTypes {
    getByName("release") {
      isMinifyEnabled = false
    }
  }

  namespace = "com.michaldrabik.repository"
  lint {
    targetSdk = 36
  }
  testOptions {
    targetSdk = 36
  }
}

dependencies {
  implementation(project(":common"))
  implementation(project(":data-remote"))
  implementation(project(":data-local"))
  implementation(project(":ui-model"))

  implementation(libs.android.core)
  implementation(libs.android.appcompat)
  implementation(libs.timber)
  // Shared preference qualifier keys still serve legacy feature/worker consumers.
  implementation(libs.javax.inject)

  testImplementation(project(":common-test"))
  testImplementation(libs.bundles.testing)
  androidTestImplementation(libs.android.test.runner)

  coreLibraryDesugaring(libs.android.desugar)
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
  }
}
