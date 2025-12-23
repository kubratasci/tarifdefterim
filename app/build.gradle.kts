plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.tarifdeftrerim"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.tarifdeftrerim"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation("io.coil-kt:coil-compose:2.5.0")
    // --- TEMEL ANDROID KÜTÜPHANELERİ (KARARLI SÜRÜMLER) ---
    // Sorun çıkaran 1.17.0 yerine 1.15.0 kullanıyoruz:
    implementation("androidx.core:core-ktx:1.15.0")

    // Lifecycle için kararlı sürüm:
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")

    // Sorun çıkaran 1.12.0 yerine 1.9.3 kullanıyoruz:
    implementation("androidx.activity:activity-compose:1.9.3")

    // --- COMPOSE (ARAYÜZ) ---
    // BOM (Bill of Materials) ile uyumlu versiyonları otomatik seçtiriyoruz
    implementation(platform("androidx.compose:compose-bom:2024.11.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // --- NAVİGASYON (SAYFA GEÇİŞLERİ) ---
    // Navigation için en güncel kararlı sürüm
    implementation("androidx.navigation:navigation-compose:2.8.5")

    // --- TEST KÜTÜPHANELERİ ---
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.11.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")

    // Debug araçları
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}