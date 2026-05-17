package com.example.madhu_marga.data

import com.example.madhu_marga.data.dao.*
import com.example.madhu_marga.data.models.*
import kotlinx.coroutines.flow.Flow

class MadhuRepository(
    private val hiveDao: HiveDao,
    private val inspectionLogDao: InspectionLogDao,
    private val harvestDao: HarvestDao,
    private val floraDao: FloraDao
) {
    val allHives: Flow<List<Hive>> = hiveDao.getAllHives()
    val allLogs: Flow<List<InspectionLog>> = inspectionLogDao.getAllLogs()
    val allHarvests: Flow<List<Harvest>> = harvestDao.getAllHarvests()
    val allFlora: Flow<List<Flora>> = floraDao.getAllFlora()

    suspend fun insertHive(hive: Hive) = hiveDao.insertHive(hive)
    suspend fun deleteHive(hive: Hive) = hiveDao.deleteHive(hive)

    suspend fun insertLog(log: InspectionLog) = inspectionLogDao.insertLog(log)
    suspend fun deleteLog(log: InspectionLog) = inspectionLogDao.deleteLog(log)

    suspend fun insertHarvest(harvest: Harvest) = harvestDao.insertHarvest(harvest)
    suspend fun deleteHarvest(harvest: Harvest) = harvestDao.deleteHarvest(harvest)

    suspend fun insertFlora(flora: Flora) = floraDao.insertFlora(flora)
    suspend fun deleteFlora(flora: Flora) = floraDao.deleteFlora(flora)

    fun getLogsForHive(hiveId: String): Flow<List<InspectionLog>> = inspectionLogDao.getLogsForHive(hiveId)
}
