plugins {
    id("com.android.application")
}

android {
    namespace = "com.nirakar"
    compileSdk = 36

    defaultConfig {
	applicationId = "com.nirakar"
	minSdk = 26
	targetSdk = 36
	versionCode = 1
	versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.1")
}
