package com.example.talenttrail

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.talenttrail.navigation.AppNavigation
import com.google.firebase.auth.FirebaseAuth
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println(FirebaseAuth.getInstance())

        setContent {
            val navController = rememberNavController()
            AppNavigation(navController)
        }
    }
}