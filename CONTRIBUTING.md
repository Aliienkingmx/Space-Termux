# Guía de contribución

¡Gracias por tu interés en contribuir a Game Space Turbo! 🎮

## Tabla de contenido
- [Código de conducta](#código-de-conducta)
- [Cómo contribuir](#cómo-contribuir)
- [Reportar bugs](#reportar-bugs)
- [Solicitar funciones](#solicitar-funciones)
- [Guía de desarrollo](#guía-de-desarrollo)
- [Estilo de código](#estilo-de-código)
- [Proceso de pull request](#proceso-de-pull-request)

## Código de conducta
Sé respetuoso e inclusivo. Este proyecto sigue el espíritu del [Contributor Covenant](https://www.contributor-covenant.org/). No se tolera el acoso ni el lenguaje ofensivo.

## Cómo contribuir

Hay muchas formas de ayudar:

- 🐛 Reportar bugs
- ✨ Sugerir mejoras o nuevas funciones
- 📝 Mejorar la documentación
- 🧪 Escribir tests
- 💻 Enviar pull requests con código

## Reportar bugs

1. Abre un issue con la plantilla **Bug report**.
2. Incluye:
   - Versión del APK que usas
   - Dispositivo y versión de Android
   - Pasos para reproducir el problema
   - Comportamiento esperado vs. comportamiento real
   - Capturas de pantalla o logcat si es posible

## Solicitar funciones

1. Abre un issue con la plantilla **Feature request**.
2. Describe el problema que resuelve tu propuesta.
3. Explica cómo mejoraría la experiencia de uso.

## Guía de desarrollo

### Requisitos
- JDK 17+
- Android SDK (compileSdk 36)
- Gradle 9.3.1 (via wrapper)

### Compilar

```bash
./gradlew assembleDebug
```

El APK se genera en `app/build/outputs/apk/debug/`.

### Ejecutar tests

```bash
./gradlew test
```

### Estructura del proyecto

```
app/src/main/java/com/example/
├── MainActivity.kt          # Actividad principal
├── data/
│   ├── db/                  # Room (base de datos local)
│   ├── repository/          # Repositorio de datos
│   └── system/              # Monitor de hardware
└── ui/
    ├── components/          # Componentes de Compose
    ├── screens/             # Pantallas
    └── theme/               # Tema Cyberpunk
```

## Estilo de código

- Sigue las convenciones oficiales de [Kotlin](https://kotlinlang.org/docs/coding-conventions.html).
- Usa nombres descriptivos y en inglés para el código.
- No añadas comentarios innecesarios; el código debe ser autoexplicativo.
- Mantén las clases pequeñas y con una única responsabilidad.

## Proceso de pull request

1. Haz un fork del repositorio.
2. Crea una rama descriptiva: `git checkout -b feat/nombre-feature` o `fix/nombre-bug`.
3. Haz commits pequeños y con mensajes claros.
4. Asegúrate de que el proyecto compila: `./gradlew assembleDebug`.
5. Ejecuta los tests: `./gradlew test`.
6. Abre el PR hacia la rama `main` con una descripción clara.
7. El CI verificará automáticamente que compila. Asegúrate de que pase.

¡Esperamos tus contribuciones! 🚀
