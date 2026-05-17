package com.example.madhu_marga.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "flora")
data class Flora(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val nectarType: String,
    val bloomingPeriod: String,
    val observationDate: Long = System.currentTimeMillis()
)
