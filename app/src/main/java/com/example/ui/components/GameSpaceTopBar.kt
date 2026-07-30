package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.system.SystemStats
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkObsidian
import com.example.ui.theme.LaserGreen
import com.example.ui.theme.NeonPurple

@Composable
fun GameSpaceTopBar(
    systemStats: SystemStats,
    isCleaningRam: Boolean,
    onRamBoostClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rotateAnim by animateFloatAsState(
        targetValue = if (isCleaningRam) 360f else 0f,
        animationSpec = tween(durationMillis = 800),
        label = "boostRotation"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DarkObsidian,
                        DarkCardSurface
                    )
                )
            )
            .border(
                width = 1.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(CyberCyan.copy(alpha = 0.5f), NeonPurple.copy(alpha = 0.5f))
                ),
                shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
            )
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // Header Title & Boost button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(LaserGreen)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "GAME SPACE TURBO",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                }

                // RAM Booster pill
                Row(
                    modifier = Modifier
                        .testTag("ram_boost_button")
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(CyberCyan, NeonPurple)
                            )
                        )
                        .clickable { onRamBoostClick() }
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Bolt,
                        contentDescription = "RAM Boost",
                        tint = DarkObsidian,
                        modifier = Modifier
                            .size(16.dp)
                            .rotate(rotateAnim)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isCleaningRam) "BOOSTING..." else "BOOST RAM",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DarkObsidian
                    )
                }
            }

            // Quick Hardware Stats Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(DarkObsidian.copy(alpha = 0.6f))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // FPS Indicator
                StatChip(
                    icon = Icons.Default.Speed,
                    label = "FPS",
                    value = "${systemStats.currentFps}",
                    valueColor = CyberCyan
                )

                // Ping Indicator
                StatChip(
                    icon = Icons.Default.Wifi,
                    label = "PING",
                    value = "${systemStats.pingMs}ms",
                    valueColor = if (systemStats.pingMs < 50) LaserGreen else Color.Yellow
                )

                // Temp Indicator
                StatChip(
                    icon = Icons.Default.Thermostat,
                    label = "TEMP",
                    value = "${systemStats.batteryTempCelsius.toInt()}°C",
                    valueColor = if (systemStats.batteryTempCelsius < 40f) LaserGreen else Color(0xFFFF5252)
                )

                // RAM Usage
                StatChip(
                    icon = Icons.Default.Memory,
                    label = "RAM",
                    value = "${systemStats.ramUsagePercent}%",
                    valueColor = NeonPurple
                )
            }
        }
    }
}

@Composable
private fun StatChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    valueColor: Color
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = valueColor,
            modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Column {
            Text(
                text = label,
                fontSize = 9.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = value,
                fontSize = 12.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
