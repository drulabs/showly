// Preserve the existing AGP legacy DSL and locale configuration during syntax migration.
@file:Suppress("DEPRECATION", "DEPRECATION_ERROR")

import java.util.Properties

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.devtools.ksp)
  alias(libs.plugins.metro)
}

metro {
  interop {
    includeDagger()
  }
  enableKClassToClassMapKeyInterop.set(true)
}

android {
  compileOptions {
    isCoreLibraryDesugaringEnabled = true
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
  }

  buildFeatures {
    buildConfig = true
    viewBinding = true
    compose = true
  }

  compileSdk = libs.versions.sdkCompile.get().toInt()

  defaultConfig {
    applicationId = "com.michaldrabik.showly2"
    minSdk = libs.versions.sdkMin.get().toInt()
    targetSdk = libs.versions.sdkTarget.get().toInt()
    versionCode = libs.versions.showlyVersionCode.get().toInt()
    versionName = libs.versions.showlyVersionName.get()

    resourceConfigurations += listOf("en", "ar", "de", "da", "es", "fi", "fr", "it", "pl", "pt", "ro", "ru", "tr", "zh", "uk")
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  signingConfigs {
    val keystoreProperties = Properties().apply {
      rootProject.file("app/keystore.properties").inputStream().use { load(it) }
    }

    create("release") {
      storeFile = file("keystore")
      storePassword = keystoreProperties.getProperty("storePassword")
      keyAlias = keystoreProperties.getProperty("keyAlias")
      keyPassword = keystoreProperties.getProperty("keyPassword")
    }
  }

  buildTypes {
    getByName("debug") {
      applicationIdSuffix = ".debugoss"
      versionNameSuffix = "-debug"
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      manifestPlaceholders.putAll(mapOf(
        "appIcon" to "@mipmap/ic_launcher_gray",
        "appIconRound" to "@mipmap/ic_launcher_round_gray"
      ))
    }
    getByName("release") {
      isMinifyEnabled = true
      isShrinkResources = true
      signingConfig = signingConfigs.getByName("release")
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      manifestPlaceholders.putAll(mapOf(
        "appIcon" to "@mipmap/ic_launcher",
        "appIconRound" to "@mipmap/ic_launcher_round"
      ))
    }
  }

  lint {
    checkReleaseBuilds = false
    disable += setOf(
      "MissingTranslation",
      "ExtraTranslation"
    )
  }

  // https://github.com/michaldrabik/showly-2.0/issues/46#issuecomment-2324619155
  dependenciesInfo {
    // Disables dependency metadata when building APKs.
    includeInApk = false
    // Disables dependency metadata when building Android App Bundles.
    includeInBundle = false
  }

  namespace = "com.michaldrabik.showly2"
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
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
  implementation(project(":repository"))
  implementation(project(":ui-base"))
  implementation(project(":ui-backup"))
  implementation(project(":ui-model"))
  implementation(project(":ui-navigation"))
  implementation(project(":ui-trakt-sync"))
  implementation(project(":ui-discover"))
  implementation(project(":ui-discover-movies"))
  implementation(project(":ui-episodes"))
  implementation(project(":ui-comments"))
  implementation(project(":ui-lists"))
  implementation(project(":ui-show"))
  implementation(project(":ui-movie"))
  implementation(project(":ui-gallery"))
  implementation(project(":ui-my-shows"))
  implementation(project(":ui-my-movies"))
  implementation(project(":ui-search"))
  implementation(project(":ui-statistics"))
  implementation(project(":ui-statistics-movies"))
  implementation(project(":ui-settings"))
  implementation(project(":ui-progress"))
  implementation(project(":ui-progress-movies"))
  implementation(project(":ui-people"))
  implementation(project(":ui-streamings"))
  implementation(project(":ui-premium"))
  implementation(project(":ui-widgets"))

  implementation(libs.dagger)
  ksp(libs.dagger.compiler)

  testImplementation(libs.bundles.testing)
  androidTestImplementation(libs.android.test.runner)
  androidTestImplementation(libs.android.work.testing)

  coreLibraryDesugaring(libs.android.desugar)
}
