package com.treeminds.androiddevcourse2026

/**
 * Which lesson screen is open. null = home lesson list.
 * Simple state navigation — no Navigation library needed yet.
 */
enum class CourseLesson {
    Lesson3,
    Lesson4,
    Lesson5,
    Lesson6
}

data class LessonMenuItem(
    val lesson: CourseLesson,
    val number: Int,
    val titleRes: Int,
    val subtitleRes: Int
)

val courseLessons = listOf(
    LessonMenuItem(
        lesson = CourseLesson.Lesson3,
        number = 3,
        titleRes = R.string.lesson3_title,
        subtitleRes = R.string.lesson3_subtitle
    ),
    LessonMenuItem(
        lesson = CourseLesson.Lesson4,
        number = 4,
        titleRes = R.string.lesson4_title,
        subtitleRes = R.string.lesson4_subtitle
    ),
    LessonMenuItem(
        lesson = CourseLesson.Lesson5,
        number = 5,
        titleRes = R.string.lesson5_title,
        subtitleRes = R.string.lesson5_subtitle
    ),
    LessonMenuItem(
        lesson = CourseLesson.Lesson6,
        number = 6,
        titleRes = R.string.lesson6_title,
        subtitleRes = R.string.lesson6_subtitle
    )
)
