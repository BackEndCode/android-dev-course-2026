package com.treeminds.androiddevcourse2026.faizahomework.lesson3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme
import com.treeminds.androiddevcourse2026.ui.theme.AppTextBody
import com.treeminds.androiddevcourse2026.ui.theme.AppTextBodyStyle
import com.treeminds.androiddevcourse2026.ui.theme.Some_Color

/**
 * Lesson 3.4 — Styling Text
 *
 * You can style text with:
 * - MaterialTheme.typography (recommended for consistency)
 * - custom TextStyle (fontSize, fontWeight, color, etc.)
 */
@Composable
fun TextStylingDemo() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Some_Color, RoundedCornerShape(12.dp))
            .padding(start = 16.dp, top = 16.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Headline from MaterialTheme",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Custom bold title",
            style = AppTextBodyStyle
        )

        Text(
            text = "Italic subtitle with letter spacing",
            fontSize = 14.sp,
            fontStyle = FontStyle.Italic,
            letterSpacing = 1.sp,
            color = Color(0xFF625B71)
        )

        Text(
            text = "Underlined link style",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary,
            textDecoration = TextDecoration.Underline
        )

        Text(
            text = "Center aligned supporting text that wraps to multiple lines when the container is narrow.",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TextStylingDemoPreview() {
    AndroidDevCourse2026Theme {
        TextStylingDemo()
    }
}
