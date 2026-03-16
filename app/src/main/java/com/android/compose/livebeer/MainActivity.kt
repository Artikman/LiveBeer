package com.android.compose.livebeer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.compose.livebeer.navigation.NavGraph
import com.android.compose.livebeer.ui.theme.LiveBeerTheme
import com.android.compose.livebeer.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LiveBeerTheme {
                val userViewModel: UserViewModel = viewModel()
                NavGraph(userViewModel = userViewModel)
            }
        }
    }
}