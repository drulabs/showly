import java.util.Properties

plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.devtools.ksp)
  alias(libs.plugins.metro)
}

metro {
  interop { includeDagger() }
}

android {
  compileOptions {
    isCoreLibraryDesugaringEnabled = true
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
  }

  compileSdk = libs.versions.sdkCompile.get().toInt()

  buildFeatures {
    buildConfig = true
  }

  defaultConfig {
    minSdk = libs.versions.sdkMin.get().toInt()

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    consumerProguardFiles("consumer-rules.pro")
  }

  val properties = Properties().apply {
    rootProject.file("local.properties").inputStream().use { load(it) }
  }
  fun requiredProperty(name: String): String =
    requireNotNull(properties.getProperty(name)) { "Missing $name in root local.properties" }

  buildTypes.configureEach {

    buildConfigField("String", "TRAKT_CLIENT_ID", requiredProperty("traktClientId"))
    buildConfigField("String", "TMDB_API_KEY", requiredProperty("tmdbApiKey"))
    buildConfigField("String", "VER_NAME", "\"${libs.versions.showlyVersionName.get()}\"")
    buildConfigField("int", "VER_CODE", libs.versions.showlyVersionCode.get())
  }

  buildTypes {
    getByName("debug") {
      isMinifyEnabled = false
    }

    getByName("release") {
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }
  }

  namespace = "com.michaldrabik.data_remote"
  lint {
    targetSdk = 36
  }
  testOptions {
    targetSdk = 36
  }
}

dependencies {
  implementation(project(":common"))
  api(libs.retrofit)
  api(libs.retrofit.moshi)
  api(libs.loggingInterceptor)

  implementation(libs.moshi)
  implementation(libs.coroutines)
  implementation(libs.timber)

  implementation(libs.dagger)
  ksp(libs.dagger.compiler)

  testImplementation(libs.junit)

  coreLibraryDesugaring(libs.android.desugar)
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
  }
}
