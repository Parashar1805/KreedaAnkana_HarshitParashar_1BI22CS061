package com.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.kreedaankana.ui.components.BottomNav

data class ScoreRecord(
    val date: String,
    val team1: String,
    val team2: String,
    val score1: Int,
    val score2: Int
)

@Composable
fun ScoreWallScreen(navController: NavController) {
    val scores = listOf(
        ScoreRecord("2026-05-06", "RCB", "CSK", 188, 185),
        ScoreRecord("2026-05-04", "Mumbai", "Delhi", 170, 172),
        ScoreRecord("2026-05-02", "Gujarat", "Lucknow", 210, 195),
        ScoreRecord("2026-05-01", "Kolkata", "Punjab", 165, 168)
    )

    Scaffold(
        bottomBar = { BottomNav(navController, "scores") },
        containerColor = Color.Black
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                "Score Wall",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Black
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            LazyColumn(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                items(scores) { record ->
                    ScoreCard(record)
                }
            }
        }
    }
}

@Composable
fun ScoreCard(record: ScoreRecord) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF09090B))
    ) {
        Column {
            // Header with Date
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF18181B))
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    record.date,
                    color = Color(0xFF52525B),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp
                )
            }
            
            // Score Body
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Team 1
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(record.team1, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(record.score1.toString(), color = Color(0xFFF97316), fontSize = 32.sp, fontWeight = FontWeight.Black)
                }
                
                Text(
                    "VS",
                    color = Color(0xFF27272A),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black
                )
                
                // Team 2
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(record.team2, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(record.score2.toString(), color = Color(0xFFF97316), fontSize = 32.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}
