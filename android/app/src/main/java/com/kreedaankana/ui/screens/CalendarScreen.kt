package com.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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

import com.kreedaankana.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(navController: NavController, viewModel: MainViewModel) {
    val selectedDate by viewModel.selectedDate.collectAsState()
    val bookedSlots by viewModel.bookedSlotsLocal.collectAsState()
    
    val days = listOf(
        "2026-05-13" to "Wed",
        "2026-05-14" to "Thu",
        "2026-05-15" to "Fri",
        "2026-05-16" to "Sat",
        "2026-05-17" to "Sun",
        "2026-05-18" to "Mon",
        "2026-05-19" to "Tue"
    )
    val slots = listOf(
        "06:00 - 08:00",
        "08:00 - 10:00",
        "16:00 - 18:00",
        "18:00 - 20:00",
        "20:00 - 22:00"
    )

    Scaffold(
        bottomBar = { BottomNav(navController, "calendar") },
        containerColor = Color.Black
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(20.dp).fillMaxSize()) {
            Text(
                "AVAILABILITY",
                color = Color(0xFF52525B),
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp
            )
            Text(
                "Ground Schedule",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Black
            )

            Spacer(modifier = Modifier.height(24.dp))
            
            // Horizontal Day Selector
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                days.forEach { (date, day) ->
                    val isSelected = date == selectedDate
                    Box(
                        modifier = Modifier
                            .width(70.dp)
                            .height(90.dp)
                            .background(
                                color = if (isSelected) Color(0xFFF97316) else Color(0xFF18181B),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable { viewModel.setSelectedDate(date) },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                day.uppercase(),
                                color = if (isSelected) Color.Black else Color(0xFF52525B),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                date.split("-").last(),
                                color = if (isSelected) Color.Black else Color.White,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Time Slots
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(slots) { slot ->
                    val isBooked = bookedSlots.contains(slot)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF030712))
                    ) {
                        Row(
                            modifier = Modifier.padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(4.dp)
                                    .height(40.dp)
                                    .background(
                                        color = if (isBooked) Color(0xFFF97316) else Color(0xFF22C55E),
                                        shape = RoundedCornerShape(2.dp)
                                    )
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    slot,
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Black
                                )
                                Text(
                                    if (isBooked) "Booked by YOU" else "AVAILABLE",
                                    color = if (isBooked) Color(0xFFF97316) else Color(0xFF22C55E),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black
                                )
                            }
                            if (isBooked) {
                                Button(
                                    onClick = { viewModel.toggleSlot(slot) },
                                    modifier = Modifier.height(36.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF18181B), contentColor = Color(0xFFEF4444)),
                                    contentPadding = PaddingValues(horizontal = 12.dp)
                                ) {
                                    Text("CANCEL", fontSize = 10.sp, fontWeight = FontWeight.Black)
                                }
                            } else {
                                Button(
                                    onClick = { viewModel.toggleSlot(slot) },
                                    modifier = Modifier.height(36.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF18181B), contentColor = Color.White),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF27272A)),
                                    contentPadding = PaddingValues(horizontal = 12.dp)
                                ) {
                                    Text("BOOK EARLY", fontSize = 10.sp, fontWeight = FontWeight.Black)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
