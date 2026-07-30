package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.DoNotDisturb
import androidx.compose.material.icons.filled.Videocam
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.CrosshairEntity
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkObsidian
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.LaserGreen
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.TextSecondary

@Composable
fun ToolsScreen(
    crosshair: CrosshairEntity,
    onSaveCrosshair: (CrosshairEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    var shape by remember { mutableStateOf(crosshair.shape) }
    var colorHex by remember { mutableStateOf(crosshair.colorHex) }
    var sizeDp by remember { mutableIntStateOf(crosshair.sizeDp) }
    var thicknessDp by remember { mutableIntStateOf(crosshair.thicknessDp) }
    var opacity by remember { mutableFloatStateOf(crosshair.opacity) }
    var dotSizeDp by remember { mutableIntStateOf(crosshair.dotSizeDp) }
    var isEnabled by remember { mutableStateOf(crosshair.isEnabled) }

    fun updateSettings() {
        onSaveCrosshair(
            CrosshairEntity(
                id = 1,
                shape = shape,
                colorHex = colorHex,
                sizeDp = sizeDp,
                thicknessDp = thicknessDp,
                opacity = opacity,
                dotSizeDp = dotSizeDp,
                isEnabled = isEnabled
            )
        )
    }

    val parsedColor = remember(colorHex) {
        try {
            Color(android.graphics.Color.parseColor(colorHex))
        } catch (e: Exception) {
            CyberCyan
        }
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
                    text = "FPS CROSSHAIR BUILDER",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.2.sp
                )
                Text(
                    text = "Custom Aim Overlay for Shooter Games",
                    fontSize = 12.sp,
                    color = CyberCyan,
                    fontWeight = FontWeight.Bold
                )
            }

            Switch(
                checked = isEnabled,
                onCheckedChange = {
                    isEnabled = it
                    updateSettings()
                },
                modifier = Modifier.testTag("toggle_crosshair_enable"),
                colors = SwitchDefaults.colors(
                    checkedThumbColor = DarkObsidian,
                    checkedTrackColor = LaserGreen
                )
            )
        }

        // Live Crosshair Target Preview Box
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface),
            border = CardDefaults.outlinedCardBorder().copy(
                brush = androidx.compose.ui.graphics.Brush.horizontalGradient(
                    listOf(CyberCyan.copy(alpha = 0.5f), LaserGreen.copy(alpha = 0.5f))
                )
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "TARGET DUMMY CANVAS PREVIEW",
                    fontSize = 10.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )

                // Interactive Crosshair Target Canvas
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.8f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(DarkObsidian)
                        .border(1.dp, DarkCardBorder, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    // Draw target rings
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val centerX = size.width / 2f
                        val centerY = size.height / 2f

                        // Target concentric circles
                        drawCircle(Color.White.copy(alpha = 0.05f), radius = 120f, center = Offset(centerX, centerY))
                        drawCircle(Color.White.copy(alpha = 0.08f), radius = 80f, center = Offset(centerX, centerY))
                        drawCircle(Color(0xFFFF2A6D).copy(alpha = 0.2f), radius = 40f, center = Offset(centerX, centerY))

                        if (isEnabled) {
                            val activeColor = parsedColor.copy(alpha = opacity)
                            val crossSize = sizeDp * density
                            val thick = thicknessDp * density
                            val dotR = dotSizeDp * density / 2f

                            when (shape) {
                                "DOT" -> {
                                    drawCircle(activeColor, radius = dotR.coerceAtLeast(3f), center = Offset(centerX, centerY))
                                }
                                "CROSS" -> {
                                    // Horizontal line
                                    drawLine(activeColor, Offset(centerX - crossSize, centerY), Offset(centerX + crossSize, centerY), strokeWidth = thick)
                                    // Vertical line
                                    drawLine(activeColor, Offset(centerX, centerY - crossSize), Offset(centerX, centerY + crossSize), strokeWidth = thick)
                                    if (dotR > 0) drawCircle(activeColor, radius = dotR, center = Offset(centerX, centerY))
                                }
                                "CIRCLE" -> {
                                    drawCircle(activeColor, radius = crossSize, center = Offset(centerX, centerY), style = Stroke(width = thick))
                                    if (dotR > 0) drawCircle(activeColor, radius = dotR, center = Offset(centerX, centerY))
                                }
                                "SNIPER" -> {
                                    drawCircle(activeColor, radius = crossSize, center = Offset(centerX, centerY), style = Stroke(width = thick))
                                    drawLine(activeColor, Offset(centerX - crossSize * 1.5f, centerY), Offset(centerX + crossSize * 1.5f, centerY), strokeWidth = thick / 1.5f)
                                    drawLine(activeColor, Offset(centerX, centerY - crossSize * 1.5f), Offset(centerX, centerY + crossSize * 1.5f), strokeWidth = thick / 1.5f)
                                    drawCircle(activeColor, radius = dotR.coerceAtLeast(4f), center = Offset(centerX, centerY))
                                }
                                "T_SHAPE" -> {
                                    // Left, Right, Down lines (no top line)
                                    drawLine(activeColor, Offset(centerX - crossSize, centerY), Offset(centerX + crossSize, centerY), strokeWidth = thick)
                                    drawLine(activeColor, Offset(centerX, centerY), Offset(centerX, centerY + crossSize), strokeWidth = thick)
                                    if (dotR > 0) drawCircle(activeColor, radius = dotR, center = Offset(centerX, centerY))
                                }
                            }
                        }
                    }

                    if (!isEnabled) {
                        Text(
                            text = "Crosshair Overlay Disabled",
                            color = TextSecondary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Shape Picker
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Crosshair Shape Type", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("CROSS", "DOT", "CIRCLE", "SNIPER", "T_SHAPE").forEach { s ->
                        val isSelected = shape == s
                        Box(
                            modifier = Modifier
                                .testTag("shape_chip_$s")
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isSelected) CyberCyan else DarkSurfaceVariant)
                                .clickable {
                                    shape = s
                                    updateSettings()
                                }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = s,
                                color = if (isSelected) DarkObsidian else Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }

        // Color Picker Row
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ColorLens, contentDescription = null, tint = CyberCyan, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Laser Color Theme", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    listOf("#00F2FE", "#00FF87", "#FF2A6D", "#FFD166", "#9D4EDD", "#FFFFFF").forEach { hex ->
                        val isColorSelected = colorHex.equals(hex, ignoreCase = true)
                        val colorVal = Color(android.graphics.Color.parseColor(hex))

                        Box(
                            modifier = Modifier
                                .testTag("color_pick_$hex")
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(colorVal)
                                .border(
                                    width = if (isColorSelected) 3.dp else 1.dp,
                                    color = if (isColorSelected) Color.White else DarkCardBorder,
                                    shape = CircleShape
                                )
                                .clickable {
                                    colorHex = hex
                                    updateSettings()
                                }
                        )
                    }
                }
            }
        }

        // Dimension Sliders (Size, Thickness, Opacity)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DarkCardSurface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Size Slider
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Crosshair Size", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("${sizeDp}dp", color = CyberCyan, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
                Slider(
                    value = sizeDp.toFloat(),
                    onValueChange = {
                        sizeDp = it.toInt()
                        updateSettings()
                    },
                    valueRange = 10f..50f,
                    colors = SliderDefaults.colors(thumbColor = CyberCyan, activeTrackColor = CyberCyan)
                )

                // Thickness Slider
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Line Thickness", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("${thicknessDp}dp", color = CyberCyan, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
                Slider(
                    value = thicknessDp.toFloat(),
                    onValueChange = {
                        thicknessDp = it.toInt()
                        updateSettings()
                    },
                    valueRange = 1f..8f,
                    colors = SliderDefaults.colors(thumbColor = CyberCyan, activeTrackColor = CyberCyan)
                )

                // Opacity Slider
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Opacity", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("${(opacity * 100).toInt()}%", color = CyberCyan, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
                Slider(
                    value = opacity,
                    onValueChange = {
                        opacity = it
                        updateSettings()
                    },
                    valueRange = 0.2f..1.0f,
                    colors = SliderDefaults.colors(thumbColor = CyberCyan, activeTrackColor = CyberCyan)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
