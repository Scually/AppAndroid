package com.example.app1

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SensorDao {
    @Insert
    fun insert(data: SensorData)

    @Query("SELECT * FROM sensores_table ORDER BY id DESC")
    fun getAll(): List<SensorData>
}