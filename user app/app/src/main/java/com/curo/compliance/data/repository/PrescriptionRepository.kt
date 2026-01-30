package com.curo.compliance.data.repository

import com.curo.compliance.data.model.PrescriptionAnalysis
import com.curo.compliance.data.service.GeminiService

class PrescriptionRepository {
    
    private val geminiService = GeminiService()
    
    suspend fun analyzePrescriptionFromText(medicineText: String): Result<PrescriptionAnalysis> {
        return geminiService.analyzePrescriptionFromText(medicineText)
    }
}
