package com.example.militaryincident.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface IncidentDao {
    @Insert
    suspend fun insertIncident(incident: Incident)

    @Query("SELECT * FROM incidents ORDER BY timestamp DESC")
    suspend fun getAllIncidents(): List<Incident>

    @Delete
    suspend fun deleteIncident(incident: Incident)

    @Update
    suspend fun updateIncident(incident: Incident)

}


