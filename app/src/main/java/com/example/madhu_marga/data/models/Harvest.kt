package com.example.madhu_marga.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "harvests")
data class Harvest(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val hiveId: String,
    val quantity: Double, // in kg
    val date: Long = System.currentTimeMillis(),
    val quality: String = "Good"
)
