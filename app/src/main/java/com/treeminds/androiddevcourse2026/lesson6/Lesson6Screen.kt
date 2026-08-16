package com.treeminds.androiddevcourse2026.lesson6

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.R
import com.treeminds.androiddevcourse2026.lesson3.Lesson3SectionTitle
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

/**
 * Lesson 6 screen — one root LazyColumn (no nested scroll).
 * Course and student rows use unique keys so they never collide.
 */
@Composable
fun Lesson6Screen(modifier: Modifier = Modifier) {
    var selectedStudentId by remember { mutableStateOf<Int?>(null) }
    val selectedStudent = sampleStudents.find { it.id == selectedStudentId }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item(key = "lesson6_header") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = stringResource(R.string.lesson6_title),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.lesson6_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item(key = "lesson6_why") {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Lesson3SectionTitle(title = stringResource(R.string.lesson6_section_why))
                WhyLazyColumnDemo()
            }
        }

        item(key = "lesson6_courses_title") {
            Lesson3SectionTitle(title = stringResource(R.string.lesson6_section_courses))
        }

        items(
            items = sampleCourses,
            key = { course -> "course-${course.id}" }
        ) { course ->
            CourseListItem(course = course)
        }

        item(key = "lesson6_students_title") {
            Lesson3SectionTitle(title = stringResource(R.string.lesson6_section_selectable))
        }

        items(
            items = sampleStudents,
            key = { student -> "student-${student.id}" }
        ) { student ->
            val id = student.id
            StudentListItem(
                student = student,
                isSelected = id == selectedStudentId,
                onClick = { selectedStudentId = id }
            )
        }

        item(key = "lesson6_selection_detail") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = if (selectedStudent == null) {
                        stringResource(R.string.lesson6_select_hint)
                    } else {
                        stringResource(
                            R.string.lesson6_selected_detail,
                            selectedStudent.name,
                            selectedStudent.focus
                        )
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Lesson6ScreenPreview() {
    AndroidDevCourse2026Theme {
        Lesson6Screen()
    }
}
