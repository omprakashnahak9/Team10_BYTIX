package com.curo.compliance.data.service

import com.curo.compliance.data.model.*
import com.google.ai.client.generativeai.GenerativeModel
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException

class GeminiService {
    
    private val apiKey = "AIzaSyAIrYE5ACYAr63QQfs22eJM6BVzZbZoFGY"
    
    private val model = GenerativeModel(
        modelName = "gemini-2.5-flash",  // Stable model for text generation
        apiKey = apiKey
    )
    
    private val gson = Gson()
    
    suspend fun analyzePrescriptionFromText(medicineText: String): Result<PrescriptionAnalysis> {
        return try {
            android.util.Log.d("GeminiService", "=== STARTING ANALYSIS ===")
            android.util.Log.d("GeminiService", "Input text: $medicineText")
            android.util.Log.d("GeminiService", "API Key (first 10 chars): ${apiKey.take(10)}...")
            android.util.Log.d("GeminiService", "Model: gemini-pro")
            
            val prompt = """
You are a medical prescription analyzer. Based on the following medicine information, create a structured medication plan.

Medicine Information:
$medicineText

Return ONLY a JSON object with this exact structure (no other text):

{
  "medicines": [
    {
      "name": "Medicine name",
      "dosage": "Dosage (e.g., 500mg, 10ml)",
      "frequency": "How often (e.g., Once daily, Twice daily, Three times daily)",
      "duration": "Duration (e.g., 7 days, 2 weeks, 1 month)",
      "timing": "When to take (e.g., Before meals, After meals, Morning, Night)",
      "instructions": "Special instructions"
    }
  ],
  "sop": {
    "title": "Medication Schedule",
    "overview": "Brief overview of the treatment plan",
    "schedule": [
      {
        "time": "08:00 AM",
        "medicines": ["Medicine names to take at this time"],
        "instructions": "Instructions for this time slot"
      }
    ],
    "precautions": ["Important precautions"],
    "warnings": ["Warnings or side effects to watch for"]
  }
}

Instructions:
- Parse all medicines from the input text
- Create a realistic daily schedule based on frequency and timing
- Include common precautions for these medicines
- Add relevant warnings about side effects
- Return ONLY the JSON object, no additional text
            """.trimIndent()
            
            android.util.Log.d("GeminiService", "Sending request to Gemini API...")
            
            val response = try {
                model.generateContent(prompt)
            } catch (e: Exception) {
                android.util.Log.e("GeminiService", "API Call Failed", e)
                android.util.Log.e("GeminiService", "Exception type: ${e.javaClass.simpleName}")
                android.util.Log.e("GeminiService", "Exception message: ${e.message}")
                android.util.Log.e("GeminiService", "Stack trace: ${e.stackTraceToString()}")
                throw e
            }
            
            android.util.Log.d("GeminiService", "Got response from API")
            
            val jsonResponse = response.text
            android.util.Log.d("GeminiService", "Response text is null: ${jsonResponse == null}")
            android.util.Log.d("GeminiService", "Response text is empty: ${jsonResponse?.isEmpty()}")
            
            if (jsonResponse.isNullOrEmpty()) {
                android.util.Log.e("GeminiService", "ERROR: Empty response from Gemini API")
                throw Exception("Empty response from Gemini API. Please check your API key and internet connection.")
            }
            
            android.util.Log.d("GeminiService", "=== RAW RESPONSE ===")
            android.util.Log.d("GeminiService", jsonResponse)
            android.util.Log.d("GeminiService", "=== END RAW RESPONSE ===")
            
            // Clean the response
            var cleanJson = jsonResponse.trim()
            android.util.Log.d("GeminiService", "After trim: length=${cleanJson.length}")
            
            // Remove markdown code blocks
            if (cleanJson.startsWith("```")) {
                android.util.Log.d("GeminiService", "Removing markdown code blocks")
                cleanJson = cleanJson
                    .removePrefix("```json")
                    .removePrefix("```")
                    .removeSuffix("```")
                    .trim()
            }
            
            android.util.Log.d("GeminiService", "=== CLEANED JSON ===")
            android.util.Log.d("GeminiService", cleanJson)
            android.util.Log.d("GeminiService", "=== END CLEANED JSON ===")
            
            // Try to parse JSON
            android.util.Log.d("GeminiService", "Attempting to parse JSON...")
            val analysis = try {
                gson.fromJson(cleanJson, PrescriptionAnalysis::class.java)
            } catch (e: JsonSyntaxException) {
                android.util.Log.e("GeminiService", "JSON PARSE ERROR", e)
                android.util.Log.e("GeminiService", "Failed JSON: $cleanJson")
                throw Exception("Could not parse AI response as JSON. The AI returned: ${cleanJson.take(100)}...")
            } catch (e: Exception) {
                android.util.Log.e("GeminiService", "GENERAL PARSE ERROR", e)
                throw Exception("Unexpected error parsing response: ${e.message}")
            }
            
            android.util.Log.d("GeminiService", "Parse successful!")
            android.util.Log.d("GeminiService", "Analysis is null: ${analysis == null}")
            
            if (analysis == null) {
                android.util.Log.e("GeminiService", "ERROR: Parsed analysis is null")
                throw Exception("Failed to parse prescription data - result was null")
            }
            
            android.util.Log.d("GeminiService", "Medicines count: ${analysis.medicines.size}")
            
            if (analysis.medicines.isEmpty()) {
                android.util.Log.e("GeminiService", "ERROR: No medicines found in parsed data")
                throw Exception("No medicines found. Please provide medicine names with dosage information.")
            }
            
            android.util.Log.d("GeminiService", "=== SUCCESS ===")
            android.util.Log.d("GeminiService", "Found ${analysis.medicines.size} medicines")
            analysis.medicines.forEachIndexed { index, medicine ->
                android.util.Log.d("GeminiService", "Medicine $index: ${medicine.name}")
            }
            
            Result.success(analysis)
            
        } catch (e: com.google.ai.client.generativeai.type.GoogleGenerativeAIException) {
            android.util.Log.e("GeminiService", "=== GEMINI API EXCEPTION ===")
            android.util.Log.e("GeminiService", "Type: ${e.javaClass.simpleName}")
            android.util.Log.e("GeminiService", "Message: ${e.message}")
            android.util.Log.e("GeminiService", "Cause: ${e.cause}")
            android.util.Log.e("GeminiService", "Stack trace:", e)
            
            val errorMsg = when {
                e.message?.contains("API key") == true -> "Invalid API key. Please check your Gemini API key."
                e.message?.contains("quota") == true -> "API quota exceeded. Please try again later."
                e.message?.contains("permission") == true -> "API permission denied. Check your API key settings."
                else -> "Gemini API Error: ${e.message}"
            }
            
            Result.failure(Exception(errorMsg))
            
        } catch (e: JsonSyntaxException) {
            android.util.Log.e("GeminiService", "=== JSON SYNTAX ERROR ===")
            android.util.Log.e("GeminiService", "Message: ${e.message}")
            android.util.Log.e("GeminiService", "Stack trace:", e)
            Result.failure(Exception("Failed to parse AI response. The response was not valid JSON."))
            
        } catch (e: Exception) {
            android.util.Log.e("GeminiService", "=== GENERAL ERROR ===")
            android.util.Log.e("GeminiService", "Type: ${e.javaClass.simpleName}")
            android.util.Log.e("GeminiService", "Message: ${e.message}")
            android.util.Log.e("GeminiService", "Stack trace:", e)
            Result.failure(Exception("Analysis failed: ${e.message}"))
        }
    }
}
