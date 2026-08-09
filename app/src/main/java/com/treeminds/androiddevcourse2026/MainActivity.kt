package com.treeminds.androiddevcourse2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Do not call enableEdgeToEdge() here — it can offset touch targets
        // so taps hit the row above the one you see.
        setContent {
            AndroidDevCourse2026Theme {
                CourseApp()
            }
        }
    }
}
