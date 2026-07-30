package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FolderZip
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkObsidian
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.LaserGreen
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.TextSecondary

@Composable
fun RepoGuideScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    var copiedSection by remember { mutableStateOf<String?>(null) }

    fun copyToClipboard(label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
        copiedSection = label
        Toast.makeText(context, "$label copiado al portapapeles!", Toast.LENGTH_SHORT).show()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DarkObsidian)
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        // Title Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "GITHUB REPO & APK EXPORT",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.2.sp
                )
                Text(
                    text = "Guía de compilación, instalación y despliegue Git",
                    fontSize = 12.sp,
                    color = CyberCyan,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(CyberCyan.copy(alpha = 0.2f))
                    .padding(8.dp)
            ) {
                Icon(Icons.Default.Code, contentDescription = null, tint = CyberCyan, modifier = Modifier.size(24.dp))
            }
        }

        // Section 1: How to Build APK
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface),
            border = CardDefaults.outlinedCardBorder().copy(
                brush = Brush.horizontalGradient(
                    listOf(CyberCyan.copy(alpha = 0.5f), LaserGreen.copy(alpha = 0.5f))
                )
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Download, contentDescription = null, tint = LaserGreen, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("1. Compilación del APK (Release & Debug)", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Text(
                    text = "Para generar el archivo APK listo para instalar en tu teléfono o compartir en GitHub Releases:",
                    fontSize = 12.sp,
                    color = TextSecondary
                )

                val buildCommands = """# Opción A: Compilar APK Debug (Rápido)
./gradlew assembleDebug

# Opción B: Compilar APK Release Optimizado
./gradlew assembleRelease"""

                CodeBlock(
                    code = buildCommands,
                    onCopy = { copyToClipboard("Comando de Compilación", buildCommands) },
                    testTag = "copy_build_command"
                )

                Text(
                    text = "Ubicación del APK generado:",
                    fontSize = 11.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "📂 app/build/outputs/apk/release/app-release.apk\n📂 app/build/outputs/apk/debug/app-debug.apk",
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    color = LaserGreen
                )
            }
        }

        // Section 2: GitHub Repository Commands
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Terminal, contentDescription = null, tint = CyberCyan, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("2. Subir Código a tu Repositorio de GitHub", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                val gitCommands = """# 1. Inicializar repositorio Git
git init

# 2. Agregar todos los archivos fuente
git add .

# 3. Guardar commit inicial
git commit -m "Initial commit: Game Space Turbo App"

# 4. Vincular tu repositorio de GitHub
git remote add origin https://github.com/TU_USUARIO/GameSpace.git

# 5. Cambiar a rama principal y subir
git branch -M main
git push -u origin main"""

                CodeBlock(
                    code = gitCommands,
                    onCopy = { copyToClipboard("Comandos Git", gitCommands) },
                    testTag = "copy_git_commands"
                )
            }
        }

        // Section 3: Installation Guide for MIUI / Realme / Samsung / Termux
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Android, contentDescription = null, tint = NeonPurple, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("3. Instalación Perfecta en tu Dispositivo / Termux", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Text(
                    text = "📌 Pasos recomendados para Xiaomi (MIUI/HyperOS), Realme, Samsung y Termux:",
                    fontSize = 12.sp,
                    color = TextSecondary
                )

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BulletPoint("Permitir Fuentes Desconocidas: Ve a Ajustes > Seguridad e Instalación de Fuentes Desconocidas.")
                    BulletPoint("Google Play Protect: Si aparece la advertencia 'Aplicación no verificada', selecciona 'Instalar de todos modos'.")
                    BulletPoint("Instalación mediante ADB o Termux:")
                }

                val termuxAdb = """# Si usas Termux en Android:
pkg install android-tools
adb connect localhost:5555
adb install -r app/build/outputs/apk/debug/app-debug.apk"""

                CodeBlock(
                    code = termuxAdb,
                    onCopy = { copyToClipboard("Comandos Termux ADB", termuxAdb) },
                    testTag = "copy_termux_adb"
                )
            }
        }

        // Section 4: Generator for README.md
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.FolderZip, contentDescription = null, tint = LaserGreen, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("4. Generador de README.md para GitHub", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                val readmeContent = """# 🎮 Game Space Turbo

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
1. Descarga el archivo `app-release.apk` desde los Releases del repositorio.
2. Habilita la instalación desde fuentes desconocidas en Android.
3. Instala y disfruta de la experiencia Game Space.
"""

                Button(
                    onClick = { copyToClipboard("README.md", readmeContent) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("copy_readme_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CyberCyan,
                        contentColor = DarkObsidian
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Copiar README.md Completo", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun CodeBlock(
    code: String,
    onCopy: () -> Unit,
    testTag: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(DarkObsidian)
            .border(1.dp, DarkCardBorder, RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("TERMINAL COMMANDS", fontSize = 9.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
                Box(
                    modifier = Modifier
                        .testTag(testTag)
                        .clip(RoundedCornerShape(6.dp))
                        .background(DarkSurfaceVariant)
                        .clickable { onCopy() }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = CyberCyan, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("COPIAR", fontSize = 10.sp, color = CyberCyan, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = code,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                color = Color(0xFFE2E8F0),
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
private fun BulletPoint(text: String) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .padding(top = 6.dp)
                .size(6.dp)
                .clip(CircleShape)
                .background(LaserGreen)
        )
        Text(text = text, fontSize = 12.sp, color = TextSecondary)
    }
}
