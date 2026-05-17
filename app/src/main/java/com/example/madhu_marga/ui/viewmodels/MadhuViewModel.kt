package com.example.madhu_marga.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.madhu_marga.data.AppDatabase
import com.example.madhu_marga.data.models.Flora
import com.example.madhu_marga.data.models.Harvest
import com.example.madhu_marga.data.models.Hive
import com.example.madhu_marga.data.models.InspectionLog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class MadhuViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val hiveDao = db.hiveDao()
    private val inspectionLogDao = db.inspectionLogDao()
    private val harvestDao = db.harvestDao()
    private val floraDao = db.floraDao()

    val allHives: Flow<List<Hive>> = hiveDao.getAllHives()
    val allLogs: Flow<List<InspectionLog>> = inspectionLogDao.getAllLogs()
    val allHarvests: Flow<List<Harvest>> = harvestDao.getAllHarvests()
    val allFlora: Flow<List<Flora>> = floraDao.getAllFlora()

    fun insertHive(hive: Hive) {
        viewModelScope.launch {
            hiveDao.insertHive(hive)
        }
    }

    fun deleteHive(hive: Hive) {
        viewModelScope.launch {
            hiveDao.deleteHive(hive)
        }
    }

    fun insertInspectionLog(log: InspectionLog) {
        viewModelScope.launch {
            inspectionLogDao.insertLog(log)
        }
    }

    fun deleteLog(log: InspectionLog) {
        viewModelScope.launch {
            inspectionLogDao.deleteLog(log)
        }
    }

    fun insertHarvest(harvest: Harvest) {
        viewModelScope.launch {
            harvestDao.insertHarvest(harvest)
        }
    }

    fun deleteHarvest(harvest: Harvest) {
        viewModelScope.launch {
            harvestDao.deleteHarvest(harvest)
        }
    }

    fun insertFlora(flora: Flora) {
        viewModelScope.launch {
            floraDao.insertFlora(flora)
        }
    }

    fun deleteFlora(flora: Flora) {
        viewModelScope.launch {
            floraDao.deleteFlora(flora)
        }
    }

    fun getLogsForHive(hiveId: String): Flow<List<InspectionLog>> {
        return inspectionLogDao.getLogsForHive(hiveId)
    }
}
