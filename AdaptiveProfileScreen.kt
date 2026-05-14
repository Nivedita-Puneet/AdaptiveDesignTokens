package com.example.adaptivetokendesigns

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.adaptivetokendesigns.ui.theme.AdaptiveTokenDesignsTheme

enum class DensityMode {
    Compact, Comfortable, Expanded
}
@Composable
fun AdaptiveProfileScreen() {
    var densityMode by remember { mutableStateOf(DensityMode.Comfortable) }

    val spacing = when (densityMode) {
        DensityMode.Compact -> CompactSpacing
        DensityMode.Comfortable -> ComfortableSpacing
        DensityMode.Expanded -> ExpandedSpacing
    }

    val typography = when (densityMode) {
        DensityMode.Compact -> CompactTypography
        DensityMode.Comfortable -> ComfortableTypography
        DensityMode.Expanded -> ExpandedTypography
    }

    CompositionLocalProvider(
        LocalAppSpacing provides spacing,
        LocalAppTypography provides typography
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color(0xFFF0F2F5)
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                DensitySelector(
                    selectedMode = densityMode,
                    onModeSelected = { densityMode = it }
                )

                Spacer(modifier = Modifier.height(32.dp))

                ProfileCard()
            }
        }
    }
}

@Composable
private fun DensityOption(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) Color.White else Color.Transparent)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.Black else Color(0xFF6B7280),
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun DensitySelector(
    selectedMode: DensityMode,
    onModeSelected: (DensityMode) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFE5E7EB),
        modifier = Modifier.padding(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            DensityOption("Compact", selectedMode == DensityMode.Compact) { onModeSelected(DensityMode.Compact) }
            DensityOption("Comfortable", selectedMode == DensityMode.Comfortable) { onModeSelected(DensityMode.Comfortable) }
            DensityOption("Expanded", selectedMode == DensityMode.Expanded) { onModeSelected(DensityMode.Expanded) }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileCardPreview() {
    AdaptiveTokenDesignsTheme {
        AdaptiveProfileScreen()
    }
}
