import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    //alias(libs.plugins.composeHotReload)
    //id("app.cash.sqldelight") version "2.3.1"
    alias(libs.plugins.sqldelight)
    kotlin("plugin.serialization") version "2.3.10"
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }
    
    jvm()
    
    js {
        browser()
        binaries.executable()
    }
    
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.activity.compose)
            // ktor Android
            implementation(libs.ktor.client.okhttp)
            //koin
            implementation(libs.koin.android)
            //SQLDelight
            implementation(libs.android.driver)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.navigation.compose)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kotlinx.datetime)

            // Core Ktor Client Dependencies
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)

            //coil
            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor3)

            // Koin
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)

            //SQLDelight
            implementation(libs.runtime)
            implementation(libs.coroutines.extensions)

            // Add the multiplatform-settings dependency here
            implementation(libs.multiplatform.settings.no.arg)
        }

        iosMain.dependencies {
            // ktor
            implementation(libs.ktor.client.darwin)
            //SQLDelight
            implementation(libs.native.driver)

        }

        jsMain.dependencies {
            // Platform-specific engine for JavaScript targets
            implementation(libs.ktor.client.js)

            //SQLDelight
            //implementation("app.cash.sqldelight:sqljs-driver:2.0.2")
            implementation(libs.web.worker.driver)
            implementation(npm("sql.js", "1.12.0"))
            implementation(npm("@cashapp/sqldelight-sqljs-worker", "2.0.2"))
            implementation(devNpm("copy-webpack-plugin", "9.1.0"))
            implementation(npm("@js-joda/timezone", "2.22.0"))
        }

        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        jvmMain.dependencies {
            implementation(compose.desktop.currentOs)
            //implementation(libs.kotlinx.coroutinesSwing)

            //ktor
            implementation(libs.ktor.client.cio)

            //SQLDelight
            implementation(libs.sqlite.driver)
        }
    }
}

android {
    namespace = "com.ssmalpure.recipeapp"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.ssmalpure.recipeapp"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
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
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    debugImplementation(libs.compose.uiTooling)
}

compose.desktop {
    application {
        mainClass = "com.ssmalpure.recipeapp.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "com.ssmalpure.recipeapp"
            packageVersion = "1.0.0"
        }
    }
}

sqldelight {
    databases {
        create("ReciperAppCmpAppDb") {
            packageName.set("com.ssmalpure.recipeapp")
            generateAsync.set(true)
        }
    }
}