package com.example.componentkit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.componentkit.ui.showcase.ComponentShowcaseScreen
import com.example.componentkit.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var dynamicColor by rememberSaveable { mutableStateOf(true) }

            AppTheme(dynamicColor = dynamicColor) {
                ComponentShowcaseScreen(
                    dynamicColor = dynamicColor,
                    onDynamicColorChange = { dynamicColor = it },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
