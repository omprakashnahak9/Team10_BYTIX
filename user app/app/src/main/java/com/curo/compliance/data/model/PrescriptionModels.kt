package com.curo.compliance.data.model

import com.google.gson.annotations.SerializedName

data class PrescriptionAnalysis(
    val medicines: List<MedicineInfo>,
    val sop: StandardOperatingProcedure,
    val rawText: String? = null
)

data class MedicineInfo(
    val name: String,
    val dosage: String,
    val frequency: String,
    val duration: String,
    val timing: String, // e.g., "Before meals", "After meals", "Morning", "Night"
    val instructions: String? = null
)

data class StandardOperatingProcedure(
    val title: String,
    val overview: String,
    val schedule: List<SOPScheduleItem>,
    val precautions: List<String>,
    val warnings: List<String>
)

data class SOPScheduleItem(
    val time: String, // e.g., "08:00 AM", "02:00 PM", "08:00 PM"
    val medicines: List<String>,
    val instructions: String
)
