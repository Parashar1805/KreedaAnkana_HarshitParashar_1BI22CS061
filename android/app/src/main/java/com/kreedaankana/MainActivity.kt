package com.kreedaankana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kreedaankana.ui.screens.ProfileScreen
import com.kreedaankana.ui.screens.*
import com.kreedaankana.ui.theme.KreedaAnkanaTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kreedaankana.viewmodel.MainViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.kreedaankana.data.ApiService

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KreedaAnkanaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    // Simple Retrofit setup for ViewModel
    val retrofit = Retrofit.Builder()
        .baseUrl("https://ais-dev-l6whb4pk4qiwmme6qqj4tx-723223310555.asia-southeast1.run.app/") // Placeholder URL
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val apiService = retrofit.create(ApiService::class.java)
    val mainViewModel: MainViewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(apiService) as T
        }
    })

    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("home") { HomeScreen(navController, mainViewModel) }
        composable("calendar") { CalendarScreen(navController, mainViewModel) }
        composable("book_slot") { BookSlotScreen(navController) }
        composable("challenges") { ChallengeBoardScreen(navController, mainViewModel) }
        composable("scores") { ScoreWallScreen(navController) }
        composable("profile") { ProfileScreen(navController, mainViewModel) }
    }
}
