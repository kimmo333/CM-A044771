plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.techstore"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.techstore"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    // Retrofit e Gson (para comunicar com a API DummyJSON)
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

// Glide (para carregar as imagens dos produtos)
    implementation("com.github.bumptech.glide:glide:4.16.0")

// Lifecycle (para fazer pedidos à API em segundo plano sem bloquear o ecrã)
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
}