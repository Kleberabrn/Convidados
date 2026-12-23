# Convidados

App Android (Kotlin + WebView) para a lista de convidados. Funciona offline; os dados ficam no `localStorage` do app.

## Antes de compilar
Copie `Convidados.html` para `app/src/main/assets/Convidados.html`.

## Compilar
Abra a pasta no Android Studio (JDK 17 ou superior, Android SDK 36) ou rode:

    ./gradlew assembleDebug

APK: `app/build/outputs/apk/debug/app-debug.apk`
