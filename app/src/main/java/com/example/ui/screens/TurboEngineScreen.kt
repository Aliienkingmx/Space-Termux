package com.example.ui.screens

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
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.BrightnessLow
import androidx.compose.material.icons.filled.DoNotDisturb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.GameEntity
import com.example.data.system.SystemStats
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkObsidian
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.LaserGreen
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.TextSecondary

@Composable
fun TurboEngineScreen(
    systemStats: SystemStats,
    selectedGame: GameEntity?,
    dndModeEnabled: Boolean,
    brightnessLockEnabled: Boolean,
    touchLockEnabled: Boolean,
    overlayBarVisible: Boolean,
    onToggleDnd: () -> Unit,
    onToggleBrightnessLock: () -> Unit,
    onToggleTouchLock: () -> Unit,
    onToggleOverlayBar: () -> Unit,
    onUpdateGameMode: (GameEntity, String) -> Unit,
    onUpdateFps: (GameEntity, Int) -> Unit,
    onUpdateTouchSensitivity: (GameEntity, Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    var activeGlobalMode by remember { mutableStateOf(selectedGame?.performanceMode ?: "TURBO") }
    var selectedFpsTarget by remember { mutableIntStateOf(selectedGame?.targetFps ?: 120) }
    var touchSensitivity by remember { mutableFloatStateOf(selectedGame?.touchSensitivity ?: 2.4f) }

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
                    text = "GAME TURBO ENGINE",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.2.sp
                )
                Text(
                    text = selectedGame?.let { "Tuning profile for: ${it.title}" } ?: "Global Performance Tuning",
                    fontSize = 12.sp,
                    color = CyberCyan,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(LaserGreen.copy(alpha = 0.2f))
                    .border(1.dp, LaserGreen, RoundedCornerShape(12.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "ENGINE ACTIVE",
                    fontSize = 10.sp,
                    color = LaserGreen,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        // Live Hardware Monitoring Gauges
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = Brush.horizontalGradient(listOf(CyberCyan.copy(alpha = 0.4f), NeonPurple.copy(alpha = 0.4f))))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "HARDWARE TELEMETRY & SPECS",
                    fontSize = 11.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    GaugeBox("CPU LOAD", "${(45..78).random()}%", LaserGreen, Icons.Default.Speed)
                    GaugeBox("GPU FREQ", "880 MHz", CyberCyan, Icons.Default.Memory)
                    GaugeBox("BATTERY", "${systemStats.batteryPercent}%", Color.Yellow, Icons.Default.BatteryChargingFull)
                    GaugeBox("TEMP", "${systemStats.batteryTempCelsius.toInt()}°C", if (systemStats.batteryTempCelsius < 40f) LaserGreen else Color(0xFFFF5252), Icons.Default.Thermostat)
                }
            }
        }

        // Performance Mode Selection Cards
        Text(
            text = "PERFORMANCE PROFILES",
            fontSize = 11.sp,
            color = TextSecondary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ModeCard(
                modeName = "TURBO",
                desc = "Max Clock & 120 FPS",
                color = LaserGreen,
                isSelected = activeGlobalMode == "TURBO",
                testTag = "mode_card_turbo",
                onSelect = {
                    activeGlobalMode = "TURBO"
                    selectedFpsTarget = 120
                    selectedGame?.let { onUpdateGameMode(it, "TURBO") }
                },
                modifier = Modifier.weight(1f)
            )

            ModeCard(
                modeName = "BALANCED",
                desc = "60 FPS Stable",
                color = CyberCyan,
                isSelected = activeGlobalMode == "BALANCED",
                testTag = "mode_card_balanced",
                onSelect = {
                    activeGlobalMode = "BALANCED"
                    selectedFpsTarget = 60
                    selectedGame?.let { onUpdateGameMode(it, "BALANCED") }
                },
                modifier = Modifier.weight(1f)
            )

            ModeCard(
                modeName = "POWER SAVER",
                desc = "45 FPS Battery",
                color = NeonPurple,
                isSelected = activeGlobalMode == "SAVER",
                testTag = "mode_card_saver",
                onSelect = {
                    activeGlobalMode = "SAVER"
                    selectedFpsTarget = 45
                    selectedGame?.let { onUpdateGameMode(it, "SAVER") }
                },
                modifier = Modifier.weight(1f)
            )
        }

        // Target FPS Limit & Refresh Rate
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Target Refresh Rate Limit", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("$selectedFpsTarget FPS", color = LaserGreen, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf(45, 60, 90, 120, 144).forEach { fps ->
                        val isFpsSelected = selectedFpsTarget == fps
                        Box(
                            modifier = Modifier
                                .testTag("fps_chip_$fps")
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isFpsSelected) CyberCyan else DarkSurfaceVariant)
                                .clickable {
                                    selectedFpsTarget = fps
                                    selectedGame?.let { onUpdateFps(it, fps) }
                                }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = "${fps}Hz",
                                color = if (isFpsSelected) DarkObsidian else Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }

        // Touch Sensitivity Slider
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.TouchApp, contentDescription = null, tint = CyberCyan, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Touch Response Rate Multiplier", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                    Text("${String.format("%.1f", touchSensitivity)}x", color = CyberCyan, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Slider(
                    value = touchSensitivity,
                    onValueChange = {
                        touchSensitivity = it
                        selectedGame?.let { game -> onUpdateTouchSensitivity(game, it) }
                    },
                    valueRange = 1.0f..3.0f,
                    steps = 20,
                    modifier = Modifier.testTag("touch_sensitivity_slider"),
                    colors = SliderDefaults.colors(
                        thumbColor = CyberCyan,
                        activeTrackColor = CyberCyan,
                        inactiveTrackColor = DarkCardBorder
                    )
                )
            }
        }

        // In-Game Distraction Toggles
        Text(
            text = "IN-GAME DISTRACTION & OVERLAY TOGGLES",
            fontSize = 11.sp,
            color = TextSecondary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                ToggleRow(
                    icon = Icons.Default.DoNotDisturb,
                    title = "Do Not Disturb (Calls/Notifications)",
                    subtitle = "Mute incoming alerts and WhatsApp popups during game",
                    isChecked = dndModeEnabled,
                    testTag = "toggle_dnd",
                    onCheckedChange = { onToggleDnd() }
                )

                ToggleRow(
                    icon = Icons.Default.BrightnessLow,
                    title = "Brightness Lock",
                    subtitle = "Prevent auto-dimming during heavy gameplay scenes",
                    isChecked = brightnessLockEnabled,
                    testTag = "toggle_brightness",
                    onCheckedChange = { onToggleBrightnessLock() }
                )

                ToggleRow(
                    icon = Icons.Default.Lock,
                    title = "Accidental Touch Lock",
                    subtitle = "Disable gesture navigation bar triggers near screen edges",
                    isChecked = touchLockEnabled,
                    testTag = "toggle_touch_lock",
                    onCheckedChange = { onToggleTouchLock() }
                )

                ToggleRow(
                    icon = Icons.Default.RocketLaunch,
                    title = "Floating Sidebar Overlay Widget",
                    subtitle = "Enable swipe-in Game Space bar over active games",
                    isChecked = overlayBarVisible,
                    testTag = "toggle_overlay_bar",
                    onCheckedChange = { onToggleOverlayBar() }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun GaugeBox(label: String, value: String, valueColor: Color, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(DarkSurfaceVariant)
            .padding(vertical = 10.dp, horizontal = 8.dp)
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = valueColor, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = value, fontSize = 13.sp, color = Color.White, fontWeight = FontWeight.Bold)
        Text(text = label, fontSize = 9.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ModeCard(
    modeName: String,
    desc: String,
    color: Color,
    isSelected: Boolean,
    testTag: String,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .testTag(testTag)
            .clip(RoundedCornerShape(16.dp))
            .background(if (isSelected) color.copy(alpha = 0.2f) else DarkCardSurface)
            .border(
                width = if (isSelected) 1.5.dp else 1.dp,
                color = if (isSelected) color else DarkCardBorder,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onSelect() }
            .padding(12.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Text(modeName, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            Text(desc, fontSize = 10.sp, color = TextSecondary)
        }
    }
}

@Composable
private fun ToggleRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    isChecked: Boolean,
    testTag: String,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(CyberCyan.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = CyberCyan, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(text = subtitle, color = TextSecondary, fontSize = 11.sp)
            }
        }

        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag),
            colors = SwitchDefaults.colors(
                checkedThumbColor = DarkObsidian,
                checkedTrackColor = CyberCyan,
                uncheckedThumbColor = TextSecondary,
                uncheckedTrackColor = DarkSurfaceVariant
            )
        )
    }
}
