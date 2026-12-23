plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.moxiao.tenetxposedplus"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.moxiao.tenetxposedplus"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions { jvmTarget = "17" }

    packaging {
        resources.merges += "META-INF/xposed/*"
    }
}

dependencies {
    implementation("org.commonmark:commonmark:0.24.0")
    compileOnly("io.github.libxposed:api:102.0.0")
}
