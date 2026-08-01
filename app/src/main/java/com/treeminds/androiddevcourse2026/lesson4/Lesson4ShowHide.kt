package com.treeminds.androiddevcourse2026.lesson4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

/**
 * Lesson 4.2 — Show / Hide with Boolean state
 *
 * Boolean state is perfect for visibility toggles.
 * if (isVisible) { ... } only draws the UI when true.
 */
// HOME WORK: https://www.figma.com/community/file/1505853580184938911/profile-card
@Composable
fun ShowHideDemo() {
    var shouldShow by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = { shouldShow = !shouldShow }) {
                Text(text = if (shouldShow) "Hide message" else "Show message")
            }

            if (shouldShow) {
                Text(
                    text = "Hello! This Text only appears when isVisible is true.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            } else {
                Text(
                    text = "Message is hidden. State is still working — just showing different UI.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShowHideDemoPreview() {
    AndroidDevCourse2026Theme {
        ShowHideDemo()
    }
}
