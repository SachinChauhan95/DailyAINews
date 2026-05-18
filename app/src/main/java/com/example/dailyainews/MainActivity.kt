package com.example.dailyainews

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.dailyainews.presentation.articles.ArticlesScreen
import com.example.dailyainews.ui.theme.DailyAINewsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DailyAINewsTheme {
                ArticlesScreen(modifier = Modifier.fillMaxSize())
            }
        }
    }
}
