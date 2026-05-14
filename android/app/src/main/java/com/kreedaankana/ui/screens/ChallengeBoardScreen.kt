package com.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.kreedaankana.ui.components.BottomNav
import com.kreedaankana.data.Challenge
import com.kreedaankana.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChallengeBoardScreen(navController: NavController, viewModel: MainViewModel) {
    val challenges by viewModel.challenges.collectAsState()
    val teamName by viewModel.teamName.collectAsState()
    val teamSport by viewModel.teamSport.collectAsState()
    
    var showAcceptDialog by remember { mutableStateOf<Challenge?>(null) }
    var showPostDialog by remember { mutableStateOf(false) }
    
    var forceOtherTeam by remember { mutableStateOf(false) }
    var customTeamName by remember { mutableStateOf("") }
    
    // Post Challenge States
    var postSport by remember { mutableStateOf(teamSport) }
    var postDate by remember { mutableStateOf("Fri, May 15") }
    var postSlot by remember { mutableStateOf("16:00 - 18:00") }
    var postMessage by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.fetchChallenges()
    }

    Scaffold(
        bottomBar = { BottomNav(navController, "challenges") },
        containerColor = Color.Black
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(20.dp)) {
            // Custom Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "THE ARENA",
                        color = Color(0xFF52525B),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp
                    )
                    Text(
                        "Open Challenges",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Black
                    )
                }
                Surface(
                    onClick = { 
                        postSport = teamSport
                        showPostDialog = true 
                    },
                    modifier = Modifier.size(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFF97316),
                    shadowElevation = 8.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Add, contentDescription = "Post Challenge", tint = Color.Black)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            if (challenges.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(Color(0xFF18181B), RoundedCornerShape(24.dp))
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No active challenges in your area.",
                        color = Color(0xFF3F3F46),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 80.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(challenges) { challenge ->
                        ChallengeCard(
                            challenge = challenge,
                            onDelete = { viewModel.deleteChallenge(challenge.id) },
                            onAcceptSelf = { 
                                showAcceptDialog = challenge
                                forceOtherTeam = false
                                customTeamName = ""
                            },
                            onAcceptOther = {
                                showAcceptDialog = challenge
                                forceOtherTeam = true
                                customTeamName = ""
                            }
                        )
                    }
                }
            }
        }
    }

    if (showAcceptDialog != null) {
        AlertDialog(
            onDismissRequest = { showAcceptDialog = null },
            title = { Text(if (forceOtherTeam) "Accept for Other Team" else "Accept Challenge") },
            text = {
                Column {
                    Text(
                        if (forceOtherTeam) "Enter the name of the team accepting this challenge:" 
                        else "Enter your team name to accept this challenge:",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = customTeamName,
                        onValueChange = { customTeamName = it },
                        placeholder = { Text("Team Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val ch = showAcceptDialog!!
                        viewModel.acceptChallenge(ch.id, customTeamName)
                        showAcceptDialog = null
                    },
                    enabled = customTeamName.isNotBlank()
                ) {
                    Text("Confirm")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAcceptDialog = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showPostDialog) {
        AlertDialog(
            onDismissRequest = { showPostDialog = false },
            containerColor = Color(0xFF18181B),
            title = { Text("Post Challenge", color = Color.White, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = postSport,
                        onValueChange = { postSport = it },
                        label = { Text("Sport", color = Color.Gray) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFF97316),
                            unfocusedBorderColor = Color(0xFF27272A),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = postSlot,
                        onValueChange = { postSlot = it },
                        label = { Text("Time Slot", color = Color.Gray) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFF97316),
                            unfocusedBorderColor = Color(0xFF27272A),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = postMessage,
                        onValueChange = { postMessage = it },
                        label = { Text("Message (Optional)", color = Color.Gray) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFF97316),
                            unfocusedBorderColor = Color(0xFF27272A),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.postChallenge(
                            postSport,
                            postDate,
                            postSlot,
                            postMessage,
                            "team-${System.currentTimeMillis()}",
                            teamName
                        )
                        showPostDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF97316))
                ) {
                    Text("Post")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPostDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            }
        )
    }
}

@Composable
fun ChallengeCard(
    challenge: Challenge,
    onDelete: () -> Unit,
    onAcceptSelf: () -> Unit,
    onAcceptOther: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF18181B)),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF27272A).copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFF27272A)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            challenge.creatorTeamName.take(1).uppercase(),
                            color = Color(0xFFF97316),
                            fontWeight = FontWeight.Black,
                            fontSize = 22.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        challenge.creatorTeamName.lowercase(),
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        fontSize = 20.sp
                    )
                    Text(
                        challenge.sport.uppercase(),
                        color = Color(0xFF52525B),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = Color(0xFFF97316).copy(alpha = 0.2f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            "OPEN",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            color = Color(0xFFF97316),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Delete",
                            tint = Color(0xFF3F3F46),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            // Info Row
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color.Black, RoundedCornerShape(20.dp))
                        .padding(16.dp)
                ) {
                    Column {
                        Text("DATE", color = Color(0xFF3F3F46), fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 0.5.sp)
                        Text(challenge.date, color = Color.White, fontWeight = FontWeight.Black, fontSize = 15.sp)
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color.Black, RoundedCornerShape(20.dp))
                        .padding(16.dp)
                ) {
                    Column {
                        Text("TIME SLOT", color = Color(0xFF3F3F46), fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 0.5.sp)
                        Text(challenge.timeSlot, color = Color.White, fontWeight = FontWeight.Black, fontSize = 15.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Buttons
            Button(
                onClick = onAcceptSelf,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF27272A),
                    contentColor = Color(0xFF52525B)
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Icon(
                    Icons.Default.SportsMartialArts,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = Color(0xFF52525B)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("My Challenge", color = Color(0xFFA1A1AA), fontWeight = FontWeight.Black)
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Button(
                onClick = onAcceptOther,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF27272A).copy(alpha = 0.5f),
                    contentColor = Color(0xFF52525B)
                ),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF27272A))
            ) {
                Icon(
                    Icons.Default.Groups,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = Color(0xFF71717A)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("Accept for Other Team", color = Color(0xFFA1A1AA), fontWeight = FontWeight.Black)
            }
        }
    }
}
