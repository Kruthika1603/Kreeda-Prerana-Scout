package com.example.talenttrail.ai

import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object GeminiService {

    private const val API_KEY =
        "AIzaSyDj-0B02LVlxkpL06FIdXsBUZFOG2QP5tg"

    private val model = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = API_KEY
    )

    fun generateInsight(
        athleteName: String,
        sport: String,
        performance: String,
        callback: (String) -> Unit
    ) {

        CoroutineScope(Dispatchers.IO).launch {

            try {

                val prompt = """
                    Athlete Name: $athleteName
                    
                    Sport: $sport
                    
                    Performance:
                    $performance
                    
                    Give short athlete coaching insights.
                """.trimIndent()

                val response =
                    model.generateContent(prompt)

                val result =
                    response.text
                        ?: "No AI insights"

                CoroutineScope(Dispatchers.Main).launch {
                    callback(result)
                }

            } catch (e: Exception) {

                CoroutineScope(Dispatchers.Main).launch {
                    callback(
                        "AI Error: ${e.message}"
                    )
                }
            }
        }
    }
}