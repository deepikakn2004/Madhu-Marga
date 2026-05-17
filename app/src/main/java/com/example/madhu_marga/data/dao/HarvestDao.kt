package com.example.madhu_marga.data.dao

import androidx.room.*
import com.example.madhu_marga.data.models.Harvest
import kotlinx.coroutines.flow.Flow

@Dao
interface HarvestDao {
    @Query("SELECT * FROM harvests ORDER BY date DESC")
    fun getAllHarvests(): Flow<List<Harvest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHarvest(harvest: Harvest)

    @Delete
    suspend fun deleteHarvest(harvest: Harvest)
}
