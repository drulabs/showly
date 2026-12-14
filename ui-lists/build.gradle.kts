plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.metro)
}

metro {
  // Shared qualifier contracts remain javax until Phase 10.
  interop { includeJavax() }
}

android {
  compileOptions {
    isCoreLibraryDesugaringEnabled = true
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
  }

  buildFeatures {
    viewBinding = true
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

  namespace = "com.michaldrabik.ui_lists"
  lint {
    targetSdk = 36
  }
  testOptions {
    targetSdk = 36
  }
}

dependencies {
  implementation(project(":common"))
  implementation(project(":data-local"))
  implementation(project(":data-remote"))
  implementation(project(":ui-base"))
  implementation(project(":repository"))
  implementation(project(":ui-model"))
  implementation(project(":ui-navigation"))

  // Shared preference qualifier remains javax until Phase 10.
  implementation(libs.javax.inject)

  coreLibraryDesugaring(libs.android.desugar)
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
  }
}
