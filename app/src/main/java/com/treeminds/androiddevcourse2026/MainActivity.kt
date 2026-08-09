package com.treeminds.androiddevcourse2026

import com.treeminds.androiddevcourse2026.Areesha.ProfileCard
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.lesson3.AlignmentAndArrangementDemo
import com.treeminds.androiddevcourse2026.lesson3.CardsDemo
import com.treeminds.androiddevcourse2026.lesson3.CompleteProfileCard
import com.treeminds.androiddevcourse2026.lesson3.ImagesDemo
import com.treeminds.androiddevcourse2026.lesson3.Lesson3SectionTitle
import com.treeminds.androiddevcourse2026.lesson3.SpacingDemo
import com.treeminds.androiddevcourse2026.lesson3.TextStylingDemo
import com.treeminds.androiddevcourse2026.lesson4.CounterDemo
import com.treeminds.androiddevcourse2026.lesson4.InteractiveProfileCard
import com.treeminds.androiddevcourse2026.lesson4.LikeToggleDemo
import com.treeminds.androiddevcourse2026.lesson4.ShowHideDemo
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidDevCourse2026Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Lesson4Screen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/**
 * Combines every Lesson 4 composable into one scrollable screen.
 * Students can try each interaction and see how state drives the UI.
 */
@Composable
fun Lesson4Screen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = stringResource(R.string.lesson4_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = stringResource(R.string.lesson4_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Lesson3SectionTitle(title = stringResource(R.string.lesson4_section_counter))
        CounterDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson4_section_show_hide))
        ShowHideDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson4_section_like))
        LikeToggleDemo()

        Lesson3SectionTitle(title = stringResource(R.string.lesson4_section_profile))
        InteractiveProfileCard()
    }
}

/**
 * Lesson 3 screen kept for review — switch MainActivity to Lesson3Screen() if needed.
 */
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
fun Lesson4ScreenPreview() {
    AndroidDevCourse2026Theme {
        Lesson4Screen()
    }
}

@Preview(showBackground = true)
@Composable
fun Lesson3ScreenPreview() {
    AndroidDevCourse2026Theme {
        Lesson3Screen()
    }
}

