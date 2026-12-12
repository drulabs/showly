plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.kotlin.compose)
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
    compose = true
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

  namespace = "com.michaldrabik.ui_base"
  lint {
    targetSdk = 36
  }
  testOptions {
    targetSdk = 36
  }
}

dependencies {
  implementation(platform(libs.compose.bom))
  implementation(libs.compose.runtime)
  implementation(libs.compose.ui)
  implementation(libs.compose.foundation)
  debugImplementation(libs.compose.ui.tooling.preview)
  debugImplementation(libs.compose.ui.tooling)

  implementation(project(":common"))
  implementation(project(":data-remote"))
  implementation(project(":data-local"))
  implementation(project(":ui-model"))
  implementation(project(":ui-navigation"))
  implementation(project(":repository"))

  api(libs.android.appcompat)
  api(libs.android.core)
  api(libs.bundles.android.lifecycle)
  api(libs.bundles.android.navigation)
  api(libs.android.fragment)
  api(libs.android.recycler)
  api(libs.android.constraintlayout)
  api(libs.android.swiperefresh)
  api(libs.android.work)
  api(libs.android.material)
  api(libs.android.dynamicanimation)
  api(libs.overscrollDecor)
  api(libs.timber)

  api(libs.glide)

  implementation(libs.hilt.android)
  ksp(libs.hilt.compiler)

  implementation(libs.hilt.work)
  ksp(libs.hilt.work.compiler)

  coreLibraryDesugaring(libs.android.desugar)
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
  }
}
