package com.example.gymtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.gymtracker.data.GymDatabase
import com.example.gymtracker.navigation.AppNavGraph
import com.example.gymtracker.ui.theme.GymTrackerTheme
import com.example.gymtracker.viewmodel.MemberViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MemberViewModel by viewModels {
        val database = GymDatabase.getDatabase(applicationContext)
        MemberViewModel.Factory(database.memberDao())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GymTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavGraph(viewModel = viewModel)
                }
            }
        }
    }
}
