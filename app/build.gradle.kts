import org.gradle.kotlin.dsl.implementation

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.nomadsoul"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.nomadsoul"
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

    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.gridlayout:gridlayout:1.0.0")

    // Glide for image loading
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation(libs.credentials)
    implementation(libs.credentials.play.services.auth)
    implementation(libs.googleid)
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")

    // Circle ImageView
    implementation("de.hdodenhof:circleimageview:3.1.0")

    // ✅ ADD THIS to get the user's current location
    implementation("com.google.android.gms:play-services-location:21.3.0")

    // ✅ Correct Firebase BOM setup
    implementation(platform("com.google.firebase:firebase-bom:34.4.0"))

    // ✅ These libraries now get their versions from the BOM (no versions needed)
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.android.gms:play-services-tasks")

    // ❌ These conflicting/duplicate lines have been removed:
    // implementation("com.google.firebase:firebase-auth:23.1.0")
    // implementation("com.google.firebase:firebase-firestore:25.1.1")
    // implementation("com.google.android.gms:play-services-tasks:18.2.0")
    // implementation("com.google.firebase:firebase-analytics:22.1.2")

    // Standard libraries
    implementation(libs.appcompat)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Testing libraries
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}