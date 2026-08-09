package com.treeminds.androiddevcourse2026.lesson6

/**
 * Shared sample data for Lesson 6 list demos.
 * Hardcoded — no network — so students can focus on LazyColumn.
 */
data class Course(
    val id: Int,
    val title: String,
    val instructor: String
)

data class Student(
    val id: Int,
    val name: String,
    val focus: String
)

val sampleCourses = listOf(
    Course(1, "Compose Basics", "Alex Developer"),
    Course(2, "Beautiful UI", "Sam Designer"),
    Course(3, "State & Interactivity", "Alex Developer"),
    Course(4, "Forms & TextField", "Jordan Mentor"),
    Course(5, "Lists with LazyColumn", "Alex Developer"),
    Course(6, "Material 3 Chrome", "Sam Designer"),
    Course(7, "Navigation", "Jordan Mentor"),
    Course(8, "Capstone Project", "Alex Developer")
)

val sampleStudents = listOf(
    Student(1, "Maya Chen", "UI layout"),
    Student(2, "Omar Hassan", "State"),
    Student(3, "Priya Patel", "Forms"),
    Student(4, "Leo Andersson", "Lists"),
    Student(5, "Nora Williams", "Cards & theming"),
    Student(6, "Kai Nakamura", "Navigation")
)
