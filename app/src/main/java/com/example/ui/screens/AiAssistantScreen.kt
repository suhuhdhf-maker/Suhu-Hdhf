package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import com.example.data.AiMessageEntity
import com.example.ui.UiState
import com.example.ui.theme.*

@Composable
fun AiAssistantScreen(
    uiState: UiState,
    onSendMessage: (String) -> Unit,
    onSetPersonality: (String) -> Unit,
    onOpenPhotoVerification: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var textInput by remember { mutableStateOf("") }
    val personalities = listOf(
        "Military Commander" to "🥋",
        "Anime Sensei" to "⛩️",
        "Monk Mode" to "🧘",
        "Strict Coach" to "⚡",
        "Friendly Coach" to "😊"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        // Personality Switcher Header
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, GlassBorder, RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = SurfaceDark)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "AI DISCIPLINE PERSONALITY",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondaryDark,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(personalities) { (pName, emoji) ->
                        val isSelected = uiState.currentAiPersonality == pName
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .testTag("personality_$pName")
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSelected) ElectricViolet else SurfaceVariantDark)
                                .border(
                                    1.dp,
                                    if (isSelected) NeonCyan else Color.Transparent,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { onSetPersonality(pName) }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(emoji, fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = pName,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) Color.White else TextSecondaryDark
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Quick AI Action Shortcuts
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                SuggestionChip(
                    onClick = { onSendMessage("Analyze my study history and give me recommendations for today's revision.") },
                    label = { Text("📊 Analyze Study History", fontSize = 11.sp, color = NeonCyan) },
                    border = SuggestionChipDefaults.suggestionChipBorder(enabled = true, borderColor = GlassBorder)
                )
            }
            item {
                SuggestionChip(
                    onClick = { onSendMessage("Check my gym history and design my next hypertrophy routine.") },
                    label = { Text("🏋️ Gym Workout Plan", fontSize = 11.sp, color = EmeraldGreen) },
                    border = SuggestionChipDefaults.suggestionChipBorder(enabled = true, borderColor = GlassBorder)
                )
            }
            item {
                SuggestionChip(
                    onClick = { onOpenPhotoVerification("PhotoDesk") },
                    label = { Text("📷 Verify Desk Photo", fontSize = 11.sp, color = CyberGold) },
                    border = SuggestionChipDefaults.suggestionChipBorder(enabled = true, borderColor = GlassBorder)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Chat Conversation Feed
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            items(uiState.aiMessages) { msg ->
                AiMessageBubble(message = msg)
            }

            if (uiState.isAiThinking) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(8.dp)
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            color = NeonCyan,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${uiState.currentAiPersonality} is analyzing memory...",
                            fontSize = 11.sp,
                            color = TextSecondaryDark
                        )
                    }
                }
            }
        }

        // Voice + Text Input Box
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, GlassBorder, RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = SurfaceDark)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { onSendMessage("VOICE CONVERSATION MODE: 'Commander, I completed 2 hours of Data Structures study. Give me my fuel!'") },
                    modifier = Modifier.testTag("voice_chat_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Mic,
                        contentDescription = "Voice Conversation",
                        tint = NeonCyan
                    )
                }

                OutlinedTextField(
                    value = textInput,
                    onValueChange = { textInput = it },
                    placeholder = { Text("Ask doubt, log progress, or command...", fontSize = 12.sp, color = TextMutedDark) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_input_field"),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp, color = Color.White),
                    maxLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonCyan,
                        unfocusedBorderColor = Color.Transparent
                    )
                )

                IconButton(
                    onClick = {
                        if (textInput.isNotBlank()) {
                            onSendMessage(textInput)
                            textInput = ""
                        }
                    },
                    modifier = Modifier.testTag("send_ai_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Send",
                        tint = CyberGold
                    )
                }
            }
        }
    }
}

@Composable
fun AiMessageBubble(message: AiMessageEntity) {
    val isUser = message.sender == "User"

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        if (!isUser) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(ElectricViolet, NeonCyan)))
            ) {
                Icon(
                    imageVector = Icons.Default.SmartToy,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Box(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = if (isUser) 16.dp else 4.dp,
                        bottomEnd = if (isUser) 4.dp else 16.dp
                    )
                )
                .background(if (isUser) ElectricViolet else SurfaceVariantDark)
                .border(
                    1.dp,
                    if (isUser) NeonCyan.copy(alpha = 0.4f) else GlassBorder,
                    RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        ) {
            Column {
                if (!isUser) {
                    Text(
                        text = message.personality,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonCyan
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                }
                Text(
                    text = message.content,
                    fontSize = 12.sp,
                    color = TextPrimaryDark,
                    lineHeight = 16.sp
                )
            }
        }
    }
}
