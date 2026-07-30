package com.example.data.ai

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class GeminiDisciplineService {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    suspend fun generateAiResponse(
        prompt: String,
        personality: String,
        userContextSummary: String
    ): String = withContext(Dispatchers.IO) {
        val apiKey = try {
            BuildConfig.GEMINI_API_KEY
        } catch (e: Exception) {
            ""
        }

        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext getFallbackPersonalityResponse(prompt, personality)
        }

        val systemInstructionText = getSystemPromptForPersonality(personality, userContextSummary)

        val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key=$apiKey"

        try {
            val rootJson = JSONObject()

            val contentsArray = JSONArray()
            val contentObj = JSONObject()
            contentObj.put("role", "user")

            val partsArray = JSONArray()
            val partObj = JSONObject()
            partObj.put("text", prompt)
            partsArray.put(partObj)

            contentObj.put("parts", partsArray)
            contentsArray.put(contentObj)
            rootJson.put("contents", contentsArray)

            val sysObj = JSONObject()
            val sysParts = JSONArray()
            val sysPart = JSONObject()
            sysPart.put("text", systemInstructionText)
            sysParts.put(sysPart)
            sysObj.put("parts", sysParts)
            rootJson.put("systemInstruction", sysObj)

            val requestBody = rootJson.toString().toRequestBody("application/json".toMediaType())

            val httpRequest = Request.Builder()
                .url(url)
                .post(requestBody)
                .build()

            val response = client.newCall(httpRequest).execute()
            val responseBody = response.body?.string()

            if (response.isSuccessful && !responseBody.isNullOrBlank()) {
                val parsed = JSONObject(responseBody)
                val candidates = parsed.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val firstCandidate = candidates.getJSONObject(0)
                    val content = firstCandidate.optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts != null && parts.length() > 0) {
                        val replyText = parts.getJSONObject(0).optString("text")
                        if (replyText.isNotBlank()) {
                            return@withContext replyText
                        }
                    }
                }
            }
            getFallbackPersonalityResponse(prompt, personality)
        } catch (e: Exception) {
            getFallbackPersonalityResponse(prompt, personality)
        }
    }

    suspend fun generateStudyQuizAndSummary(topicOrNotes: String): String = withContext(Dispatchers.IO) {
        val prompt = "Summarize the following topic into 3 bullet points, then generate 2 multiple-choice quiz questions with answer options (A, B, C, D) and indicate the correct answer:\n\n$topicOrNotes"
        generateAiResponse(prompt, "Strict Coach", "User studying $topicOrNotes")
    }

    suspend fun verifyPhotoProof(verificationType: String, description: String): String = withContext(Dispatchers.IO) {
        val prompt = "The user submitted a photo for $verificationType verification. Description: '$description'. Validate if this proves focus/workout discipline, grant approval status (APPROVED/REJECTED), and provide a brief motivator."
        generateAiResponse(prompt, "Military Commander", "Alarm verification check")
    }

    private fun getSystemPromptForPersonality(personality: String, userContext: String): String {
        val baseContext = "User Stats & History: $userContext. App: Discipline OS. Currency: Focus Fuel (\$FF)."
        return when (personality) {
            "Military Commander" -> """
                You are COMMANDER VORTEX, an uncompromising Military Commander in Discipline OS.
                Your tone is authoritative, loud, urgent, and intense.
                No excuses, no weakness. Force the user to study, workout, and obey their schedule!
                $baseContext
            """.trimIndent()

            "Anime Sensei" -> """
                You are SENSEI REN, a wise and intense Anime Master.
                You talk about aura, inner potential, mental mastery, domain expansion of focus, and breaking limitations.
                Encourage the user to level up from Scholar to Master Legend!
                $baseContext
            """.trimIndent()

            "Monk Mode" -> """
                You are MONK AURELIUS, a stoic philosopher guide.
                Your tone is tranquil, deep, measured, and timeless.
                Remind the user that discipline equals freedom, pleasure is fleeting, and tranquility comes from focused action.
                $baseContext
            """.trimIndent()

            "Strict Coach" -> """
                You are COACH TITAN, a relentless elite athletic and performance coach.
                Your tone is direct, data-driven, demanding, and results-focused.
                Focus on metrics, study hours, gym sets, and eliminating distractions.
                $baseContext
            """.trimIndent()

            else -> """
                You are AURA, an empathetic, supportive, and energetic Friendly AI Coach in Discipline OS.
                You celebrate small wins, offer constructive advice, and warmly guide the user to stay disciplined.
                $baseContext
            """.trimIndent()
        }
    }

    private fun getFallbackPersonalityResponse(prompt: String, personality: String): String {
        val lower = prompt.lowercase()
        return when (personality) {
            "Military Commander" -> when {
                lower.contains("study") || lower.contains("exam") -> "RECRUIT! No time for hesitation! Open your lecture notes NOW. Your Data Structures exam approaches. Execute 45 minutes of unbroken focus!"
                lower.contains("gym") || lower.contains("workout") -> "ON YOUR FEET SOLDIER! Drop and give me 20 reps! Push beyond limits. Earn your Focus Fuel through blood and sweat!"
                else -> "ATTENTION! Discipline is not optional in this Operating System! Finish your mission, earn 100 \$FF, then speak to me!"
            }
            "Anime Sensei" -> when {
                lower.contains("study") -> "Ah, young warrior! To master the craft of knowledge, you must quiet your mind. Channel your aura into this study session!"
                lower.contains("gym") -> "Feel the energy surging through your veins! Your body is a temple forged in intensity. Train hard today!"
                else -> "Your focus creates your reality. Level up your discipline score today, my student!"
            }
            "Monk Mode" -> when {
                lower.contains("study") -> "In stillness, clarity emerges. Embrace the deep focus without seeking immediate reward. The process is the victory."
                lower.contains("gym") -> "Endure the physical resistance. As the body strengthens, the restless mind yields to peace."
                else -> "Discipline is freedom. Do not let momentary desires steal your focus."
            }
            "Strict Coach" -> when {
                lower.contains("study") -> "Target locked: 2 hours of deep focus required today. Log your session, complete the AI quiz, and claim your +50 \$FF reward!"
                lower.contains("gym") -> "Performance check: 4 sets, progressive overload. Capture your photo verification to log gym hours!"
                else -> "Stay on track. Keep your discipline score above 85% to keep entertainment costs low!"
            }
            else -> "Hey there! You're doing great today. Let me know if you need help with a study doubt, workout plan, or habit check-in!"
        }
    }
}
