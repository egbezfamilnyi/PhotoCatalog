package com.example.photocatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.photocatalog.presentation.navigation.AppNavigation
import com.example.photocatalog.ui.theme.PhotoCatalogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PhotoCatalogTheme {
                AppNavigation()
            }
        }
    }
}