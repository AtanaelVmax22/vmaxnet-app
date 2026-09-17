
plugins {
    alias(libs.plugins.android.application)
}

if (file("google-services.json").exists()) {
    apply(plugin = "com.google.gms.google-services")
}

configurations.configureEach {
    // Prevent duplicate classes when both annotation-experimental variants are pulled transitively.
    exclude(group = "androidx.annotation", module = "annotation-experimental-android")
    exclude(group = "androidx.annotation", module = "annotation-experimental-jvm")
}

android {
    namespace = "com.example.vmaxnet"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        val vmaxchatBaseUrl = providers.gradleProperty("VMAXCHAT_BASE_URL")
            .orElse("https://vmaxchat.vmaxnetfibra.com.br")
            .get()
            .trimEnd('/')

        applicationId = "com.example.vmaxnet"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        buildConfigField("String", "VMAXCHAT_BASE_URL", "\"$vmaxchatBaseUrl\"")

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    modules {
        module("androidx.annotation:annotation-experimental-android") {
            replacedBy(
                "androidx.annotation:annotation-experimental",
                "Avoid duplicate androidx.annotation.experimental classes"
            )
        }
        module("androidx.annotation:annotation-experimental-jvm") {
            replacedBy(
                "androidx.annotation:annotation-experimental",
                "Avoid duplicate androidx.annotation.experimental classes"
            )
        }
    }

    implementation("androidx.annotation:annotation-experimental:1.4.1")
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation("androidx.biometric:biometric:1.1.0")
    implementation("androidx.security:security-crypto:1.0.0")
    implementation("androidx.work:work-runtime:2.9.1")
    implementation(platform("com.google.firebase:firebase-bom:33.12.0"))
    implementation("com.google.firebase:firebase-messaging")
    implementation("com.google.zxing:core:3.5.3")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
