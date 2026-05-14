package com.kreedaankana.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun BottomNav(navController: NavController, currentRoute: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .padding(bottom = 8.dp, top = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .background(Color(0xFF18181B), RoundedCornerShape(24.dp))
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavIcon(Icons.Default.GridView, "KAN", currentRoute == "home") { 
                if (currentRoute != "home") navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                }
            }
            NavIcon(Icons.Default.CalendarMonth, "GROUND", currentRoute == "calendar") { 
                if (currentRoute != "calendar") navController.navigate("calendar") 
            }
            NavIcon(Icons.Default.SportsMartialArts, "ARENA", currentRoute == "challenges") { 
                if (currentRoute != "challenges") navController.navigate("challenges") 
            }
            NavIcon(Icons.Default.History, "SCORES", currentRoute == "scores") { 
                if (currentRoute != "scores") navController.navigate("scores") 
            }
            NavIcon(Icons.Default.Person, "PROFILE", currentRoute == "profile") { 
                if (currentRoute != "profile") navController.navigate("profile") 
            }
        }
    }
}

@Composable
fun NavIcon(icon: ImageVector, label: String, isSelected: Boolean, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 6.dp, horizontal = 8.dp)
    ) {
        Icon(
            icon,
            contentDescription = label,
            tint = if (isSelected) Color(0xFFF97316) else Color(0xFF52525B),
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            label,
            color = if (isSelected) Color(0xFFF97316) else Color(0xFF52525B),
            fontSize = 8.sp,
            fontWeight = FontWeight.Black
        )
    }
}
