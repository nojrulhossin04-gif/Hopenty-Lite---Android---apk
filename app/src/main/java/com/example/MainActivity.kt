package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.navigation.NavGraph
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.HopenityViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: HopenityViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val darkMode by viewModel.darkMode.collectAsState()
            MyApplicationTheme(darkTheme = darkMode) {
                NavGraph(viewModel = viewModel)
            }
        }
    }
}
