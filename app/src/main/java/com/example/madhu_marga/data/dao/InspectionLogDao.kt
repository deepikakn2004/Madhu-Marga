package com.example.madhu_marga.data.dao

import androidx.room.*
import com.example.madhu_marga.data.models.InspectionLog
import kotlinx.coroutines.flow.Flow

@Dao
interface InspectionLogDao {
    @Query("SELECT * FROM inspection_logs WHERE hiveId = :hiveId ORDER BY date DESC")
    fun getLogsForHive(hiveId: String): Flow<List<InspectionLog>>

    @Query("SELECT * FROM inspection_logs ORDER BY date DESC")
    fun getAllLogs(): Flow<List<InspectionLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: InspectionLog)

    @Delete
    suspend fun deleteLog(log: InspectionLog)
}
