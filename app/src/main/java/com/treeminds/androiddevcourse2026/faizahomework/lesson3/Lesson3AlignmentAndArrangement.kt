package com.treeminds.androiddevcourse2026.faizahomework.lesson3

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
 * Lesson 3.1 — Alignment & Arrangement
 *
 * - alignment controls WHERE children sit inside a Row/Column/Box
 * - arrangement controls HOW children are distributed along the main axis
 */
@Composable
fun AlignmentAndArrangementDemo() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Row with SpaceBetween + CenterVertically",
            style = MaterialTheme.typography.labelMedium
        )
        Row(
            modifier = demoContainerModifier(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DemoChip("Left")
            DemoChip("Center")
            DemoChip("Right")
            DemoChip("Right")
            DemoChip("Right")
        }

        Text(
            text = "Column with CenterHorizontally + SpaceEvenly",
            style = MaterialTheme.typography.labelMedium
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = demoContainerModifier().weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                DemoChip("Top")
                Spacer(Modifier.height(5.dp))
                DemoChip("Middle")
                DemoChip("Bottom")
            }

            Text(
                text = "Box lets us place one child on top of another and align it anywhere.",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .weight(1f)
                    .padding(top = 8.dp)
            )
        }

        Box(
            modifier = Modifier.background(Color(0xFFF3EDF7)).height(76.dp).fillMaxWidth(),
        ) {
            Text(
                text = "abc an there is somehting  there is another",
                modifier = Modifier
                    .background(Color(0xFFE81EF8), RoundedCornerShape(8.dp)),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "some text to show",
                modifier = Modifier.padding(start = 100.dp, top = 10.dp).background(Color(0xFFE8DEF8), RoundedCornerShape(8.dp)),
                style = MaterialTheme.typography.bodyMedium
            )
        }

        //weight concept
        Row() {
            Text(
                text = "abc",
                modifier = Modifier.weight(30F).background(Color(0xFFE8DEF8)),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "abc",
                modifier = Modifier.weight(30F).background(Color(0xFFE8DEF8)),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "abc",
                modifier = Modifier.weight(40F).background(Color(0xFFE8DEF8)),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun DemoChip(label: String) {
    Text(
        text = label,
        modifier = Modifier
            .background(Color(0xFFE8DEF8), RoundedCornerShape(8.dp))
            .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        style = MaterialTheme.typography.bodyMedium
    )
}

private fun demoContainerModifier(): Modifier = Modifier
    .fillMaxWidth()
    .height(72.dp)
    .background(Color(0xFFF3EDF7), RoundedCornerShape(12.dp))
    .padding(8.dp)

@Preview(showBackground = true)
@Composable
fun AlignmentAndArrangementDemoPreview() {
    AndroidDevCourse2026Theme {
        AlignmentAndArrangementDemo()
    }
}
