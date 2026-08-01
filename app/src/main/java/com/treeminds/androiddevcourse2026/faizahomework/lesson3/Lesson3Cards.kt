package com.treeminds.androiddevcourse2026.faizahomework.lesson3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import com.treeminds.androiddevcourse2026.R
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

/**
 * Lesson 3.5 — Cards
 *
 * Card groups related content and gives it elevation + rounded corners.
 * Think of it as a visual container for a small piece of UI.
 */
@Composable
fun CardsDemo() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.lesson3_avatar),
                contentDescription = "Course mascot",
                modifier = Modifier.size(56.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Compose Course",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Cards make grouped content look polished and easy to scan.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF625B71)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardsDemoPreview() {
    AndroidDevCourse2026Theme {
        CardsDemo()
    }
}
