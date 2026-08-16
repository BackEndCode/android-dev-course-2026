package com.treeminds.androiddevcourse2026.lesson3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.R
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

@Composable
fun Lesson3Screen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = stringResource(R.string.lesson3_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = stringResource(R.string.lesson3_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Lesson3SectionTitle(title = stringResource(R.string.lesson3_section_alignment))
        AlignmentAndArrangementDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson3_section_spacing))
        SpacingDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson3_section_images))
        ImagesDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson3_section_text))
        TextStylingDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson3_section_cards))
        CardsDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson3_section_complete_ui))
        CompleteProfileCard()
    }
}

@Preview(showBackground = true)
@Composable
fun Lesson3ScreenPreview() {
    AndroidDevCourse2026Theme {
        Lesson3Screen()
    }
}
