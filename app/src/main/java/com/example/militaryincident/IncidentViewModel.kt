package com.example.militaryincident

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.militaryincident.data.Incident
import com.example.militaryincident.data.IncidentDatabase
import com.example.militaryincident.data.IncidentRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

class IncidentViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = IncidentDatabase.getDatabase(application).incidentDao()
    private val repository = IncidentRepository(dao)
    val incidents: SnapshotStateList<Incident> = mutableStateListOf()


    fun loadIncidents() {
        viewModelScope.launch {
            incidents.clear()
            incidents.addAll(repository.getAllIncidents())
        }
    }

    fun addIncident(type: String, desc: String, location: String, onSaved: () -> Unit) {
        viewModelScope.launch {
            val incident = Incident(
                type = type,
                description = desc,
                location = location
            )
            repository.addIncident(incident)
            loadIncidents() // 🟢 Update list after inserting
            onSaved()
        }
    }

    fun deleteIncident(incident: Incident) {
        viewModelScope.launch {
            repository.deleteIncident(incident)
            loadIncidents() // refresh list
        }
    }

    fun updateIncident(updatedIncident: Incident, onDone: () -> Unit) {
        viewModelScope.launch {
            repository.updateIncident(updatedIncident)
            loadIncidents()
            onDone()
        }
    }

    val recentIncidents: SnapshotStateList<Incident> = mutableStateListOf()

    fun loadDashboardData() {
        viewModelScope.launch {
            val all = repository.getAllIncidents()
            incidents.clear()
            incidents.addAll(all)
            recentIncidents.clear()
            recentIncidents.addAll(all.take(3)) // Show top 3
        }
    }




}
