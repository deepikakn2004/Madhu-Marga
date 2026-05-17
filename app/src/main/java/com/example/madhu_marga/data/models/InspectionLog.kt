package com.example.madhu_marga.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "inspection_logs")
data class InspectionLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val hiveId: String,
    val date: Long = System.currentTimeMillis(),
    val queenSpotted: Boolean,
    val honeyFlowLevel: Float,
    val beeActivityLevel: Float,
    val pestsObserved: Boolean,
    val notes: String,
    val healthScore: Int
)
