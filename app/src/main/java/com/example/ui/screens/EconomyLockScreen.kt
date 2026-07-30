package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.EntertainmentAppEntity
import com.example.ui.UiState
import com.example.ui.theme.*

@Composable
fun EconomyLockScreen(
    uiState: UiState,
    onBuyPass: (EntertainmentAppEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val stats = uiState.userStats
    val score = stats?.disciplineScore ?: 88
    val fuel = stats?.focusFuelCurrency ?: 420

    // Inflation calculation based on discipline score
    val inflationMultiplier = when {
        score < 50 -> 1.5f
        score >= 80 -> 0.8f
        else -> 1.0f
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Economy Overview Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, CyberGold.copy(alpha = 0.5f), RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("DISCIPLINE CURRENCY ENGINE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Bolt, contentDescription = null, tint = CyberGold, modifier = Modifier.size(32.dp))
                            Text("$${fuel} FF", fontSize = 28.sp, fontWeight = FontWeight.Black, color = CyberGold)
                            Text("Focus Fuel Balance", fontSize = 10.sp, color = TextSecondaryDark)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("${score}%", fontSize = 28.sp, fontWeight = FontWeight.Black, color = NeonCyan)
                            Text("Discipline Score", fontSize = 10.sp, color = TextSecondaryDark)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Dynamic Economy Price Ticker Banner
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (score >= 80) EmeraldGreen.copy(alpha = 0.2f) else CrimsonAlarm.copy(alpha = 0.2f)
                            )
                            .border(
                                1.dp,
                                if (score >= 80) EmeraldGreen else CrimsonAlarm,
                                RoundedCornerShape(12.dp)
                            )
                            .padding(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (score >= 80) Icons.Default.TrendingDown else Icons.Default.TrendingUp,
                                contentDescription = null,
                                tint = if (score >= 80) EmeraldGreen else CrimsonAlarm,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = if (score >= 80) "DISCOUNT ACTIVE: -20% Off Entertainment Passes!" else if (score < 50) "INFLATION PENALTY: +50% Higher Prices!" else "STANDARD PRICING",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (score >= 80) EmeraldGreen else CrimsonAlarm
                                )
                                Text(
                                    text = "Prices adapt dynamically based on your real-time Discipline Score.",
                                    fontSize = 10.sp,
                                    color = TextSecondaryDark
                                )
                            }
                        }
                    }
                }
            }
        }

        // App Lock Store Section
        item {
            Text("ENTERTAINMENT STORE (LOCK CONTROL)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark, letterSpacing = 1.sp)
        }

        items(uiState.entertainmentApps) { app ->
            val finalCost = (app.costPer15Mins * inflationMultiplier).toInt()

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        1.dp,
                        if (app.isLocked) CrimsonAlarm.copy(alpha = 0.3f) else EmeraldGreen.copy(alpha = 0.5f),
                        RoundedCornerShape(16.dp)
                    ),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(if (app.isLocked) CrimsonAlarm.copy(alpha = 0.2f) else EmeraldGreen.copy(alpha = 0.2f))
                        ) {
                            Icon(
                                imageVector = if (app.isLocked) Icons.Default.Lock else Icons.Default.LockOpen,
                                contentDescription = null,
                                tint = if (app.isLocked) CrimsonAlarm else EmeraldGreen,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(app.appName, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Limit: ${app.dailyLimitMins}m/day • Used today: ${app.usedMinsToday}m", fontSize = 11.sp, color = TextSecondaryDark)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("15 Min Pass: $finalCost \$FF", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CyberGold)
                        }
                    }

                    Button(
                        onClick = { onBuyPass(app) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (fuel >= finalCost) CyberGold else SurfaceVariantDark
                        ),
                        modifier = Modifier.testTag("buy_pass_${app.id}")
                    ) {
                        Text("Unlock ($finalCost)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    }
                }
            }
        }

        // Anti-Cheat & Security Safeguards Widget
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, GlassBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("ANTI-CHEAT & SYSTEM SAFEGUARDS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NeonCyan)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("• Accessibility Service Lock: ACTIVE\n• Tamper Detection: ACTIVE\n• Emergency Unlock Penalty: -200 \$FF & Score Reset\n• Friend & Parent Verification: ENABLED", fontSize = 11.sp, color = TextSecondaryDark, lineHeight = 16.sp)
                }
            }
        }
    }
}
