package com.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kreedaankana.ui.components.BottomNav
import androidx.navigation.NavController

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import com.kreedaankana.viewmodel.MainViewModel

@Composable
fun HomeScreen(navController: NavController, viewModel: MainViewModel) {
    val isTeamVisible by viewModel.isTeamVisible.collectAsState()
    val teamName by viewModel.teamName.collectAsState()
    val teamSport by viewModel.teamSport.collectAsState()
    
    var showCreateDialog by remember { mutableStateOf(false) }
    var tempTeamName by remember { mutableStateOf("") }
    var tempTeamSport by remember { mutableStateOf("Cricket") }

    val scrollState = rememberScrollState()

    if (showCreateDialog) {
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            containerColor = Color(0xFF18181B),
            title = { Text("Create Your Team", color = Color.White, fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    OutlinedTextField(
                        value = tempTeamName,
                        onValueChange = { tempTeamName = it },
                        label = { Text("Team Name", color = Color.Gray) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFF97316),
                            unfocusedBorderColor = Color(0xFF27272A),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Select Sport", color = Color.Gray, fontSize = 12.sp)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Cricket", "Football", "Kabaddi").forEach { sport ->
                            FilterChip(
                                selected = tempTeamSport == sport,
                                onClick = { tempTeamSport = sport },
                                label = { Text(sport) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFFF97316),
                                    selectedLabelColor = Color.White,
                                    labelColor = Color.Gray,
                                    containerColor = Color(0xFF27272A)
                                )
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (tempTeamName.isNotBlank()) {
                            viewModel.updateTeam(tempTeamName, tempTeamSport)
                            showCreateDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF97316))
                ) {
                    Text("Create")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            }
        )
    }
    
    Scaffold(
        bottomBar = { BottomNav(navController, "home") },
        containerColor = Color.Black
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(scrollState)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    modifier = Modifier.size(45.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFF97316)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("KA", color = Color.White, fontWeight = FontWeight.Black, fontSize = 16.sp)
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("KreedaAnkana", color = Color.White, fontWeight = FontWeight.Black, fontSize = 18.sp)
                    Text("SPORTS GROUND ORGANIZER", color = Color(0xFF52525B), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    Icons.Default.ExitToApp,
                    contentDescription = "Logout",
                    tint = Color(0xFF52525B),
                    modifier = Modifier.size(24.dp).clickable { /* Logout logic */ }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Overview Section
            Text(
                "OVERVIEW",
                color = Color(0xFF52525B),
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp
            )
            Text(
                "Captain Harshit",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Black
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Team Card
            if (isTeamVisible) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF18181B))
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFF18181B)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.background(Color(0xFF27272A), RoundedCornerShape(12.dp)).padding(10.dp)
                            ) {
                                Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = Color(0xFFF97316), modifier = Modifier.size(24.dp))
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("MY TEAM", color = Color(0xFF52525B), fontSize = 10.sp, fontWeight = FontWeight.Black)
                            Text(teamName, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(horizontalAlignment = Alignment.End) {
                                Text("SPORT", color = Color(0xFF52525B), fontSize = 10.sp, fontWeight = FontWeight.Black)
                                Text(teamSport, color = Color(0xFFF97316), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            IconButton(
                                onClick = { viewModel.setTeamVisibility(false) },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Delete",
                                    tint = Color(0xFF52525B),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            } else {
                ActionButton(
                    icon = Icons.Default.Add,
                    text = "Create Your Team",
                    onClick = { 
                        tempTeamName = ""
                        tempTeamSport = "Cricket"
                        showCreateDialog = true 
                    }
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Challenges Section
            Text(
                "LIVE CHALLENGES",
                color = Color(0xFF52525B),
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "The arena is quiet... post a challenge!",
                    color = Color(0xFF27272A),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Action Buttons
            ActionButton(
                icon = Icons.Default.CalendarMonth,
                text = "Book Ground Slot",
                onClick = { navController.navigate("calendar") }
            )
            Spacer(modifier = Modifier.height(16.dp))
            ActionButton(
                icon = Icons.Default.SportsMartialArts,
                text = "Post Open Challenge",
                onClick = { navController.navigate("challenges") }
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ActionButton(icon: ImageVector, text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(Color(0xFF18181B), RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF27272A), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = Color(0xFFF97316),
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text,
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 16.sp,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.weight(1f))
            Icon(
                Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = Color(0xFF27272A),
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
