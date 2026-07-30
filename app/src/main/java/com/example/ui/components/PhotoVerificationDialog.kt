package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun PhotoVerificationDialog(
    verificationType: String,
    onDismiss: () -> Unit,
    onSubmitVerification: (String) -> Unit
) {
    var photoDescription by remember {
        mutableStateOf("Photo showing organized study desk with open Data Structures notebook and laptop ready for lecture.")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CameraAlt, contentDescription = null, tint = NeonCyan)
                Spacer(modifier = Modifier.width(8.dp))
                Text("AI PHOTO VERIFICATION PROTOCOL", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Alarm / Mission requirement: Verify physical proof ($verificationType). The AI will analyze the photo to confirm discipline compliance.",
                    fontSize = 11.sp,
                    color = TextSecondaryDark
                )

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(ObsidianBg)
                        .border(1.dp, GlassBorder, RoundedCornerShape(12.dp))
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Verified, contentDescription = null, tint = EmeraldGreen, modifier = Modifier.size(32.dp))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Camera Snapshot Preview Ready", fontSize = 11.sp, color = EmeraldGreen, fontWeight = FontWeight.Bold)
                    }
                }

                OutlinedTextField(
                    value = photoDescription,
                    onValueChange = { photoDescription = it },
                    label = { Text("Photo Description / Scene Proof", fontSize = 11.sp) },
                    modifier = Modifier.fillMaxWidth().testTag("photo_description_input"),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = 12.sp, color = Color.White)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSubmitVerification(photoDescription) },
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen),
                modifier = Modifier.testTag("submit_photo_verification_button")
            ) {
                Text("Verify & Unlock Alarm", fontSize = 11.sp, color = Color.Black, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", fontSize = 11.sp, color = TextSecondaryDark)
            }
        },
        containerColor = SurfaceDark,
        titleContentColor = Color.White
    )
}
