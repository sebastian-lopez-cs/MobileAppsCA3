package com.example.mobileappsca3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.example.mobileappsca3.ui.theme.MobileAppsCA3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val customersViewModel = ViewModelProvider(this)[CustomersViewModel::class.java]

        setContent {
            MobileAppsCA3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CustomersScreen(
                        viewModel = customersViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
