plugins { id("com.android.application") } // AGP 9 já inclui o Kotlin

android {
    namespace = "com.exemplo.convidados"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.exemplo.convidados"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes { release { isMinifyEnabled = false } }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.activity:activity-ktx:1.10.1")
    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.webkit:webkit:1.14.0")
}

// Impede gerar um APK sem a página
tasks.named("preBuild") {
    val pagina = file("src/main/assets/Convidados.html")
    doFirst { require(pagina.exists()) { "Copie Convidados.html para app/src/main/assets/" } }
}
