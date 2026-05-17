package com.example.madhu_marga.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hives")
data class Hive(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val hiveId: String,
    val location: String,
    val hiveType: String,
    val queenStatus: String,
    val colonyStrength: String,
    val installationDate: Long = System.currentTimeMillis()
)
