package com.coroutinesdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.coroutinesdemo.presentation.HomeScreen
import com.coroutinesdemo.presentation.HomeViewModel
import com.example.testcomponents.navigation.screens.AppNavigation
import com.example.testcomponents.ui.theme.TestComponentsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val homeViewModel : HomeViewModel = viewModel()

            HomeScreen(viewModel = homeViewModel )
        }
    }
}
