package com.example.militaryincident.data

import androidx.room.Entity
import androidx.room.PrimaryKey

import java.io.Serializable

@Entity(tableName = "incidents")
data class Incident(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val type: String,
    val description: String,
    val location: String,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable


