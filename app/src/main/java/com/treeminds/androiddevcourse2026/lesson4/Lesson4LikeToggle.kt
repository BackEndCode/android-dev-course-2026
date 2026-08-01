package com.treeminds.androiddevcourse2026.lesson4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme
import com.treeminds.androiddevcourse2026.ui.theme.Pink40
import com.treeminds.androiddevcourse2026.ui.theme.PurpleGrey80

/**
 * Lesson 4.3 — Toggle that updates more than one piece of UI
 *
 * One click can change:
 * - a Boolean (liked / not liked)
 * - a related Int (like count)
 *
 * Both values live in state, so the whole card stays in sync.
 */
@Composable
fun LikeToggleDemo() {
    var isLiked by remember { mutableStateOf(false) }
    var likeCount by remember { mutableIntStateOf(42) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Compose Tips",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "State lets one click update label, color, and numbers together.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = "$likeCount likes",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = if (isLiked) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )

            Button(
                onClick = {
                    if (isLiked) {
                        isLiked = false
                        likeCount -= 1
                    } else {
                        isLiked = true
                        likeCount++
                    }
                },
                colors = if (isLiked) {
                    ButtonDefaults.buttonColors(
                        containerColor = Pink40
                    )
                } else {
                    ButtonDefaults.buttonColors(contentColor = PurpleGrey80)
                }
            ) {
                Text(text = if (isLiked) "Liked" else "Like")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LikeToggleDemoPreview() {
    AndroidDevCourse2026Theme {
        LikeToggleDemo()
    }
}
