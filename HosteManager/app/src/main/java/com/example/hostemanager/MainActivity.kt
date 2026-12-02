package com.example.hostemanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.hostemanager.navigation.HostelNavGraph
import com.example.hostemanager.ui.theme.HosteManagerTheme
import com.example.hostemanager.viewmodel.HostelViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: HostelViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HosteManagerTheme {
                HostelNavGraph(viewModel = viewModel)
            }
        }
    }
}
