package com.example.militaryincident

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.militaryincident.data.Incident
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ViewIncidentsScreen(navController: NavController, viewModel: IncidentViewModel) {
    LaunchedEffect(Unit) {
        viewModel.loadIncidents()
    }

    var searchQuery by remember { mutableStateOf("") }
    val fullList = viewModel.incidents

    // Filtered list based on search query
    val filteredList = remember(searchQuery, fullList) {
        if (searchQuery.isBlank()) fullList
        else fullList.filter {
            it.type.contains(searchQuery, ignoreCase = true) ||
                    it.description.contains(searchQuery, ignoreCase = true) ||
                    it.location.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A1A))
            .padding(16.dp)
    ) {
        // Centered Title
        Text(
            text = "Military Incident Logger",
            color = Color(0xFFE0E0E0),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF2E4B2B), RoundedCornerShape(12.dp))
                .padding(16.dp),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Search Field
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0x664CAF50), RoundedCornerShape(8.dp)),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF2C2C2C)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    label = { Text("Search by type, location, or description", color = Color(0xFFE0E0E0)) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color(0x664CAF50),
                        focusedTextColor = Color(0xFFE0E0E0),
                        unfocusedTextColor = Color(0xFFE0E0E0),
                        focusedLabelColor = Color(0xFFE0E0E0),
                        unfocusedLabelColor = Color(0xFFE0E0E0)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Incident List
        LazyColumn {
            items(filteredList) { incident ->
                IncidentCard(
                    incident = incident,
                    viewModel = viewModel,
                    onEdit = { incident ->
                        navController.currentBackStackEntry?.savedStateHandle?.set("editIncident", incident)
                        navController.navigate("editIncident")
                    }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun IncidentCard(
    incident: Incident,
    viewModel: IncidentViewModel,
    onEdit: (Incident) -> Unit
) {
    val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
    val time = dateFormat.format(Date(incident.timestamp))

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0x664CAF50), RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2C2C2C)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Category,
                        contentDescription = "Incident Type",
                        tint = Color(0xFFE0E0E0),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = incident.type,
                        color = Color(0xFFE0E0E0),
                        fontSize = 16.sp
                    )
                }
                Box {
                    IconButton(onClick = { expanded = true }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Options",
                            tint = Color(0xFFE0E0E0)
                        )
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Update", color = Color(0xFFE0E0E0), fontSize = 16.sp) },
                            onClick = {
                                expanded = false
                                onEdit(incident)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Delete", color = Color(0xFFE0E0E0), fontSize = 16.sp) },
                            onClick = {
                                expanded = false
                                viewModel.deleteIncident(incident)
                            }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Description,
                    contentDescription = "Description",
                    tint = Color(0xFFE0E0E0),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = incident.description,
                    color = Color(0xFFE0E0E0),
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = Color(0xFFE0E0E0),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Location: ${incident.location}",
                    color = Color(0xFFE0E0E0),
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.AccessTime,
                    contentDescription = "Logged at",
                    tint = Color(0xFFE0E0E0),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Logged at: $time",
                    color = Color(0xFFB0B0B0),
                    fontSize = 12.sp
                )
            }
        }
    }
}