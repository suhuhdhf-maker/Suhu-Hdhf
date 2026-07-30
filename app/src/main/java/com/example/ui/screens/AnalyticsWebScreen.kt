package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.ui.UiState
import com.example.ui.theme.*

@Composable
fun AnalyticsWebScreen(
    uiState: UiState,
    onShowSnackbar: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // AI Analytics Hero Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, GlassBorder, RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("AI DISCIPLINE REPORT & HEATMAP", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    Text("Weekly Consistency Score: 92%", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Study Hours +15% vs Last Week • Gym Consistency 100%", fontSize = 11.sp, color = EmeraldGreen)

                    Spacer(modifier = Modifier.height(16.dp))

                    // 7-Day Simulated Heatmap Matrix
                    Text("7-Day Consistency Matrix", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
                        val scores = listOf(85, 90, 88, 95, 92, 80, 88)

                        days.zip(scores).forEach { (day, score) ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (score >= 90) EmeraldGreen else if (score >= 80) NeonCyan else CyberGold
                                        )
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(day, fontSize = 10.sp, color = TextSecondaryDark)
                            }
                        }
                    }
                }
            }
        }

        // Web Dashboard Sync & Cloud Bridge Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, NeonCyan.copy(alpha = 0.4f), RoundedCornerShape(20.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CloudSync, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(24.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text("Website Dashboard Bridge", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                Text("Synced with app.disciplineos.ai", fontSize = 11.sp, color = TextSecondaryDark)
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(EmeraldGreen.copy(alpha = 0.2f))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("LIVE SYNC", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = EmeraldGreen)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { onShowSnackbar("Exporting PDF Summary Report...") },
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("export_pdf_button")
                        ) {
                            Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Export PDF", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = { onShowSnackbar("Exporting Excel Data Sheet...") },
                            colors = ButtonDefaults.buttonColors(containerColor = CyberGold),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("export_excel_button")
                        ) {
                            Icon(Icons.Default.TableChart, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Export Excel", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    }
                }
            }
        }

        // Leaderboard & Social Group Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, GlassBorder, RoundedCornerShape(20.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("GLOBAL DISCIPLINE LEADERBOARD", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberGold)
                    Spacer(modifier = Modifier.height(10.dp))

                    val leaderboard = listOf(
                        Triple("1. Scholar_Rohan", "Score 98%", "1,250 \$FF"),
                        Triple("2. You (Recruit)", "Score 88%", "420 \$FF"),
                        Triple("3. Monk_Aurelius", "Score 85%", "390 \$FF")
                    )

                    leaderboard.forEach { (name, score, fuel) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(name, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("$score • $fuel", fontSize = 12.sp, color = TextSecondaryDark)
                        }
                    }
                }
            }
        }
    }
}
