plugins {
    alias(libs.plugins.android.application)
    // Firebase Google Servisleri eklentisini aktif ediyoruz
    id("com.google.gms.google-services")
}

android {
    namespace = "com.bilgi.aquabuddy"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.bilgi.aquabuddy"
        minSdk = 24
        targetSdk = 36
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
}

dependencies {
    // Mevcut kütüphanelerin
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // --- FIREBASE KÜTÜPHANELERİ ---
    // BoM kullanarak versiyon çakışmalarını önlüyoruz
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))

    // 1. Giriş yapma (Authentication) özelliği
    implementation("com.google.firebase:firebase-auth")

    // 2. VERİTABANI EKLEMESİ: Realtime Database (Eksik olan satır buydu)
    implementation("com.google.firebase:firebase-database")

    // --- RECYCLERVIEW (9. Hafta Notu: Liste Görüntüleme İçin) ---
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Test kütüphaneleri
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}