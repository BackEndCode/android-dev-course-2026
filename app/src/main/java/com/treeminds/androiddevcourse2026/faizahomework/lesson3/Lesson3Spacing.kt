package com.treeminds.androiddevcourse2026.faizahomework.lesson3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

/**
 * Lesson 3.2 — Spacing
 *
 * Three common ways to add space in Compose:
 * 1. padding on a modifier
 * 2. Spacer composable
 * 3. Arrangement.spacedBy on Row/Column
 */
@Composable
fun SpacingDemo() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF7F2FA), RoundedCornerShape(12.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Padding creates space inside a component.",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .background(Color.White, RoundedCornerShape(8.dp))
                .padding(12.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SpacingBlock(color = Color(0xFF6650A4), label = "A")
            Spacer(modifier = Modifier.width(16.dp))
            SpacingBlock(color = Color(0xFF7D5260), label = "B")
            Spacer(modifier = Modifier.weight(1f))
            SpacingBlock(color = Color(0xFF625B71), label = "C")
        }

        Text(
            text = "spacedBy adds the same gap between every child automatically.",
            style = MaterialTheme.typography.bodySmall
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SpacingBlock(color = Color(0xFF6650A4), label = "1")
            SpacingBlock(color = Color(0xFF7D5260), label = "2")
            SpacingBlock(color = Color(0xFF625B71), label = "3")
        }
    }
}

@Composable
private fun SpacingBlock(color: Color, label: String) {
    Column(
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(color, RoundedCornerShape(2.dp))
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = label, style = MaterialTheme.typography.labelSmall)
    }
}

@Preview(showBackground = true)
@Composable
fun SpacingDemoPreview() {
    AndroidDevCourse2026Theme {
        SpacingDemo()
    }
}
