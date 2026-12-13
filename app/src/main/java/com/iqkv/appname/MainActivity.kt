package com.iqkv.appname

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.iqkv.appname.ui.home.HomeScreen
import com.iqkv.appname.ui.theme.AppNameTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNameTheme {
                HomeScreen()
            }
        }
    }
}
