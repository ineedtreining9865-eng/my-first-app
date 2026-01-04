package com.example.myfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.myfirstapp.ui.theme.MyFirstAppTheme
import com.example.myfirstapp.ui.navigation.NavGraph
import com.example.myfirstapp.viewmodel.MainViewModel

/**
 * Entry point of the app. Sets the content view to the Compose UI and provides the NavGraph.
 */
class MainActivity : ComponentActivity() {
    // Obtain the ViewModel scoped to the Activity
    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyFirstAppTheme {
                // Pass the ViewModel to the NavGraph so that screens can share state
                NavGraph(mainViewModel = mainViewModel)
            }
        }
    }
}
