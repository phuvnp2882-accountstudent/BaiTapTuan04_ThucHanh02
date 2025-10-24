package com.example.baitaptuan04_thuchanh02

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.baitaptuan04_thuchanh02.navigation.NavGraph
import com.example.baitaptuan04_thuchanh02.ui.theme.BaiTapTuan04_ThucHanh02Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BaiTapTuan04_ThucHanh02Theme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
