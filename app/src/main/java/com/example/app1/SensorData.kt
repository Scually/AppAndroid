package com.example.app1

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sensores_table")
data class SensorData(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipo: String,
    val valor: String,
    val timestamp: Long = System.currentTimeMillis()
)