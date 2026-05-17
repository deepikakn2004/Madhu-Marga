package com.example.madhu_marga.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.madhu_marga.data.dao.HarvestDao
import com.example.madhu_marga.data.dao.HiveDao
import com.example.madhu_marga.data.dao.InspectionLogDao
import com.example.madhu_marga.data.dao.FloraDao
import com.example.madhu_marga.data.models.Harvest
import com.example.madhu_marga.data.models.Hive
import com.example.madhu_marga.data.models.InspectionLog
import com.example.madhu_marga.data.models.Flora

@Database(entities = [Hive::class, InspectionLog::class, Harvest::class, Flora::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun hiveDao(): HiveDao
    abstract fun inspectionLogDao(): InspectionLogDao
    abstract fun harvestDao(): HarvestDao
    abstract fun floraDao(): FloraDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "madhu_marga_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
