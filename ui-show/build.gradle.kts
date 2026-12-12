plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.devtools.ksp)
  alias(libs.plugins.kotlin.parcelize)
  alias(libs.plugins.hilt)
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

  namespace = "com.michaldrabik.ui_show"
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
  implementation(project(":repository"))
  implementation(project(":ui-base"))
  implementation(project(":ui-model"))
  implementation(project(":ui-navigation"))
  implementation(project(":ui-episodes"))
  implementation(project(":ui-comments"))
  implementation(project(":ui-streamings"))
  implementation(project(":ui-people"))

  implementation(libs.hilt.android)
  ksp(libs.hilt.compiler)

  coreLibraryDesugaring(libs.android.desugar)
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
  }
}
