package com.example.a212022_emma_nazatul_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a212022_emma_nazatul_project1.ui.theme.A212022_Emma_Nazatul_Project1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A212022_Emma_Nazatul_Project1Theme() {
                GrocerlystApp()
            }
        }
    }
}
