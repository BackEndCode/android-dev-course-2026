package com.treeminds.androiddevcourse2026

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.treeminds.androiddevcourse2026.lesson3.Lesson3Screen
import com.treeminds.androiddevcourse2026.lesson4.Lesson4Screen
import com.treeminds.androiddevcourse2026.lesson5.Lesson5Screen
import com.treeminds.androiddevcourse2026.lesson6.Lesson6Screen

/**
 * Home = LazyColumn of lessons.
 * Tap a lesson → that lesson's screen.
 * Back (button or system) → home list.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseApp() {
    var selectedLesson by remember { mutableStateOf<CourseLesson?>(null) }

    BackHandler(enabled = selectedLesson != null) {
        selectedLesson = null
    }

    val topBarTitle = when (selectedLesson) {
        null -> stringResource(R.string.home_title)
        CourseLesson.Lesson3 -> stringResource(R.string.lesson3_title)
        CourseLesson.Lesson4 -> stringResource(R.string.lesson4_title)
        CourseLesson.Lesson5 -> stringResource(R.string.lesson5_title)
        CourseLesson.Lesson6 -> stringResource(R.string.lesson6_title)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = topBarTitle) },
                navigationIcon = {
                    if (selectedLesson != null) {
                        TextButton(onClick = { selectedLesson = null }) {
                            Text(text = stringResource(R.string.home_back))
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        key(selectedLesson) {
            when (selectedLesson) {
                null -> LessonListScreen(
                    onLessonClick = { lesson -> selectedLesson = lesson },
                    modifier = Modifier.padding(innerPadding)
                )

                CourseLesson.Lesson3 -> Lesson3Screen(
                    modifier = Modifier.padding(innerPadding)
                )

                CourseLesson.Lesson4 -> Lesson4Screen(
                    modifier = Modifier.padding(innerPadding)
                )

                CourseLesson.Lesson5 -> Lesson5Screen(
                    modifier = Modifier.padding(innerPadding)
                )

                CourseLesson.Lesson6 -> Lesson6Screen(
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}
