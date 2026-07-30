package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.GameSpaceTab
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkObsidian
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.TextSecondary

@Composable
fun GameSpaceBottomBar(
    currentTab: GameSpaceTab,
    onTabSelected: (GameSpaceTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .background(DarkObsidian)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(DarkCardSurface)
                .border(
                    width = 1.dp,
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            CyberCyan.copy(alpha = 0.3f),
                            NeonPurple.copy(alpha = 0.3f)
                        )
                    ),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(vertical = 8.dp, horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavTabItem(
                tab = GameSpaceTab.LIBRARY,
                currentTab = currentTab,
                icon = Icons.Default.Gamepad,
                label = "Library",
                testTag = "nav_tab_library",
                onTabSelected = onTabSelected
            )

            NavTabItem(
                tab = GameSpaceTab.TURBO_ENGINE,
                currentTab = currentTab,
                icon = Icons.Default.RocketLaunch,
                label = "Engine",
                testTag = "nav_tab_engine",
                onTabSelected = onTabSelected
            )

            NavTabItem(
                tab = GameSpaceTab.TOOLS,
                currentTab = currentTab,
                icon = Icons.Default.CenterFocusStrong,
                label = "HUD Tools",
                testTag = "nav_tab_tools",
                onTabSelected = onTabSelected
            )

            NavTabItem(
                tab = GameSpaceTab.REPO_GUIDE,
                currentTab = currentTab,
                icon = Icons.Default.Code,
                label = "Repo & APK",
                testTag = "nav_tab_repo",
                onTabSelected = onTabSelected
            )
        }
    }
}

@Composable
private fun NavTabItem(
    tab: GameSpaceTab,
    currentTab: GameSpaceTab,
    icon: ImageVector,
    label: String,
    testTag: String,
    onTabSelected: (GameSpaceTab) -> Unit
) {
    val isSelected = tab == currentTab

    val backgroundBrush = if (isSelected) {
        Brush.horizontalGradient(
            colors = listOf(CyberCyan.copy(alpha = 0.2f), NeonPurple.copy(alpha = 0.2f))
        )
    } else {
        Brush.horizontalGradient(colors = listOf(Color.Transparent, Color.Transparent))
    }

    val iconColor = if (isSelected) CyberCyan else TextSecondary

    Column(
        modifier = Modifier
            .testTag(testTag)
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundBrush)
            .clickable { onTabSelected(tab) }
            .padding(horizontal = 14.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = iconColor,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Color.White else TextSecondary
        )
    }
}
