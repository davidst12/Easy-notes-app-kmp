import org.gradle.internal.impldep.org.junit.experimental.categories.Categories.CategoryFilter.include
import org.jetbrains.kotlin.cfg.pseudocode.or
import org.jetbrains.kotlin.fir.declarations.builder.buildTypeAlias
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.ksp)
    alias(libs.plugins.androidxRoom)
    id("org.jetbrains.kotlinx.kover") version "0.9.6"
}

kotlin {
    androidTarget {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }
    
    sourceSets {

        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.core.splashscreen)

            implementation(libs.koin.android)
            implementation(libs.koin.androidx.compose)
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtime.compose)
            implementation(libs.androidx.navigation.compose)
            implementation(libs.kotlinx.datetime)
            implementation(libs.androidx.room.runtime)
            implementation(libs.androidx.sqlite.bundled)
            implementation(libs.kstore.file)

            api(libs.datastore.preferences)
            api(libs.datastore)

            // Koin
            api(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.composeVM)
        }
        commonTest.dependencies {
            implementation(libs.junit)
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
            implementation("app.cash.turbine:turbine:1.0.0")
            // implementation(libs.kotlin.test.junit)
            // implementation(libs.androidx.test.junit)
            // implementation(libs.androidx.espresso.core)
        }
        val androidInstrumentedTest by getting {
            dependencies {
                // El motor de tests para Compose en Android
                implementation("androidx.compose.ui:ui-test-junit4-android:1.6.0")

                // Librería estándar de JUnit para Android
                implementation(libs.androidx.test.junit)
                implementation("androidx.test:runner:1.2.1")

                // Opcional: Si usas Koin u otro DI, añade su versión de test aquí
                implementation("io.insert-koin:koin-test:3.6.0-Beta4")

            }
        }
    }

    sourceSets.commonMain{
        kotlin.srcDirs("build/generated/ksp/metadata")
    }
}

android {
    namespace = "com.easyappsdevelopment.easynoteskmp"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    sourceSets["main"].res.srcDirs("src/androidMain/res")
    sourceSets["main"].resources.srcDirs("src/commonMain/resources")

    defaultConfig {
        applicationId = "com.easyappsdevelopment.easynoteskmp2"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 3
        versionName = "1.3"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
        getByName("debug") {
            enableAndroidTestCoverage = true
            enableUnitTestCoverage = true
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
    dependencies {
        debugImplementation(compose.uiTooling)
    }
    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
}

dependencies {
    add("kspCommonMainMetadata", libs.androidx.room.compiler)

    // Necesario para que el emulador pueda lanzar la actividad de test
    debugImplementation("androidx.compose.ui:ui-test-manifest:1.6.0")
}

tasks.withType<org.jetbrains.kotlin.gradle.dsl.KotlinCompile<*>>().configureEach {
    if(name != "kspCommonMainKotlinMetadata"){
        dependsOn("kspCommonMainKotlinMetadata")
    }
}

room {
    schemaDirectory("$projectDir/schemas")
}

kover {
    reports {
        filters {
            excludes {
                annotatedBy("androidx.compose.runtime.Composable")
                packages("com.easyappsdevelopment.easynoteskmp.di")
            }
        }
    }
}

configurations.all {
    resolutionStrategy {
        // Forzamos a que todo use la 1.6.0 para evitar duplicados con la 1.7-alpha
        force("androidx.compose.ui:ui-test-junit4-android:1.6.0")
        force("androidx.compose.ui:ui-test-android:1.6.0")
    }
}
