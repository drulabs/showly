plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.metro)
  alias(libs.plugins.devtools.ksp)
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

  namespace = "com.michaldrabik.data_local"
  lint {
    targetSdk = 36
  }
  testOptions {
    targetSdk = 36
  }
}

dependencies {
  implementation(project(":common"))
  api(libs.android.room.ktx)
  api(libs.android.room.runtime)
  ksp(libs.android.room.compiler)

  implementation(libs.timber)

  testImplementation(libs.junit)
  androidTestImplementation(libs.truth)
  androidTestImplementation(libs.android.test.runner)
  androidTestImplementation(libs.android.test.truth)

  coreLibraryDesugaring(libs.android.desugar)
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
  }
}
