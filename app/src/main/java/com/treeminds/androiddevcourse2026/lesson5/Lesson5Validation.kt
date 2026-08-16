package com.treeminds.androiddevcourse2026.lesson5

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.R
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

/**
 * Lesson 5.3 — Simple validation
 *
 * Beginner rules:
 * - email is invalid if blank or missing '@'
 * - isError + supportingText show feedback
 * - Save stays disabled until the email is valid
 */
@Composable
fun ValidationDemo() {
    var email by remember { mutableStateOf("") }
    var savedMessage by remember { mutableStateOf<String?>(null) }

    val isEmailValid = email.isNotBlank() && email.contains('@')
    val showError = email.isNotEmpty() && !isEmailValid

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    savedMessage = null
                },
                label = { Text(text = stringResource(R.string.lesson5_label_email)) },
                singleLine = true,
                isError = showError,
                supportingText = {
                    if (showError) {
                        Text(text = stringResource(R.string.lesson5_email_error))
                    } else {
                        Text(text = stringResource(R.string.lesson5_email_hint))
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    savedMessage = email
                },
                enabled = isEmailValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.lesson5_save))
            }

            savedMessage?.let { saved ->
                Text(
                    text = stringResource(R.string.lesson5_saved_email, saved),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ValidationDemoPreview() {
    AndroidDevCourse2026Theme {
        ValidationDemo()
    }
}
