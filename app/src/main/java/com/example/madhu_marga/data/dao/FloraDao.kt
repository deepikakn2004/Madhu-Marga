package com.example.madhu_marga.data.dao

import androidx.room.*
import com.example.madhu_marga.data.models.Flora
import kotlinx.coroutines.flow.Flow

@Dao
interface FloraDao {
    @Query("SELECT * FROM flora ORDER BY observationDate DESC")
    fun getAllFlora(): Flow<List<Flora>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFlora(flora: Flora)

    @Delete
    suspend fun deleteFlora(flora: Flora)
}
