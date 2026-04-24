package com.example.lab4mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.lab4mobile.ui.screens.MainScreen
import com.example.lab4mobile.ui.screens.theme.Lab4mobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab4mobileTheme {
                MainScreen()
            }
        }
    }
}