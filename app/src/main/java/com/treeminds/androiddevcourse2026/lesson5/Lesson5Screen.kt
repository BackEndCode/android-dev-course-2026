package com.treeminds.androiddevcourse2026.lesson5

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
import com.treeminds.androiddevcourse2026.lesson3.Lesson3SectionTitle
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

@Composable
fun Lesson5Screen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = stringResource(R.string.lesson5_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = stringResource(R.string.lesson5_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Lesson3SectionTitle(title = stringResource(R.string.lesson5_section_basics))
        TextFieldBasicsDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson5_section_password))
        PasswordFieldDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson5_section_validation))
        ValidationDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson5_section_form))
        EditProfileFormDemo()
    }
}

@Preview(showBackground = true)
@Composable
fun Lesson5ScreenPreview() {
    AndroidDevCourse2026Theme {
        Lesson5Screen()
    }
}
