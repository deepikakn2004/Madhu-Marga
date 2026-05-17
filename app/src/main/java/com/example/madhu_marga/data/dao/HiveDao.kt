package com.example.madhu_marga.data.dao

import androidx.room.*
import com.example.madhu_marga.data.models.Hive
import kotlinx.coroutines.flow.Flow

@Dao
interface HiveDao {
    @Query("SELECT * FROM hives ORDER BY installationDate DESC")
    fun getAllHives(): Flow<List<Hive>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHive(hive: Hive)

    @Delete
    suspend fun deleteHive(hive: Hive)
}
