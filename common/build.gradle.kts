plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.metro)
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

  namespace = "com.michaldrabik.common"
  lint {
    targetSdk = 36
  }
  testOptions {
    targetSdk = 36
  }
}

dependencies {
  api(libs.coroutines)
  implementation(libs.retrofit)

  // Legacy qualifier/scope definitions remain until the last Dagger consumer converts.
  api(libs.javax.inject)

  implementation(libs.coroutinesTest)
  coreLibraryDesugaring(libs.android.desugar)
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
  }
}
