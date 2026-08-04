# 🎮 Game Space Turbo

![Android](https://img.shields.io/badge/Platform-Android-green)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue)
![Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-purple)
![License](https://img.shields.io/badge/License-MIT-yellow)

Game Space Turbo es un lanzador y optimizador de rendimiento gamer para Android con tema Cyberpunk, medidores de hardware en tiempo real, limpiador de memoria RAM y creador de mirilla FPS (Crosshair Overlay).

## 🚀 Características
- **Lanzador de Juegos & Detección de Apps**: Detecta aplicaciones instaladas y permite añadir cualquier juego.
- **Game Turbo Engine**: Modos Pro Turbo (120 FPS), Balancer (60 FPS), Battery Saver (45 FPS) y sensibilidad de toque.
- **Monitor de Hardware**: FPS, Ping (ms), Uso de RAM y Temperatura de batería (°C).
- **Herramientas de Mirilla FPS (Crosshair Builder)**: Personalización de formas, tamaño, grosor y colores láser.
- **In-Game Floating Overlay Simulator**: Barra lateral flotante con herramientas rápidas.

## 📥 Instalación (APK)
1. Abre la pestaña **Actions** del repositorio.
2. Entra en la última ejecución del workflow **Build**.
3. Al final de la ejecución, descarga el artefacto **app-debug**.
4. Descomprime el archivo y habilita la instalación desde fuentes desconocidas en Android.
5. Instala y disfruta de la experiencia Game Space.

## 🛠️ Compilar desde el código fuente
Requiere JDK 17+ y Android SDK (compileSdk 36).

```bash
# En Linux/macOS
./gradlew assembleDebug

# En Windows
gradlew.bat assembleDebug
```

El APK generado estará en `app/build/outputs/apk/debug/`.

## 📁 Estructura del proyecto
```
app/
├── src/main/java/com/example/
│   ├── MainActivity.kt          # Actividad principal
│   ├── data/
│   │   ├── db/                  # Room (base de datos local)
│   │   ├── repository/          # Repositorio de datos
│   │   └── system/              # Monitor de hardware
│   └── ui/
│       ├── components/          # Componentes de Compose
│       ├── screens/             # Pantallas (Library, TurboEngine, Tools, RepoGuide)
│       └── theme/               # Tema Cyberpunk
└── build.gradle.kts             # Configuración de la app
```

## 🧱 Tecnologías
- **Kotlin 2.2** + **Jetpack Compose** (Material 3)
- **Room** para base de datos local
- **Retrofit / OkHttp / Moshi** para red
- **Firebase AI** (Gemini API)
- **Roborazzi / Robolectric** para tests

## 📄 Licencia
MIT — ver el archivo [LICENSE](LICENSE).
