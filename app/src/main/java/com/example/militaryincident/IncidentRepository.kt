package com.example.militaryincident.data

class IncidentRepository(private val dao: IncidentDao) {
    suspend fun addIncident(incident: Incident) {
        dao.insertIncident(incident)
    }

    suspend fun getAllIncidents(): List<Incident> {
        return dao.getAllIncidents()
    }

    suspend fun deleteIncident(incident: Incident) {
        dao.deleteIncident(incident)
    }

    suspend fun updateIncident(incident: Incident) {
        dao.updateIncident(incident)
    }


}
