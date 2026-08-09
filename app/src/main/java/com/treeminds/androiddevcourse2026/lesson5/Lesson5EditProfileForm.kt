package com.treeminds.androiddevcourse2026.lesson5

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.R
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

/**
 * Lesson 5.4 — Practice: Edit profile form
 *
 * Draft fields (nameDraft, roleDraft) hold what the user types.
 * Saved fields (displayName, displayRole) update only when Apply is pressed.
 * Name must be non-blank to enable Apply.
 */
@Composable
fun EditProfileFormDemo() {
    var nameDraft by remember { mutableStateOf("Alex Developer") }
    var roleDraft by remember { mutableStateOf("Android Instructor") }
    var displayName by remember { mutableStateOf("Alex Developer") }
    var displayRole by remember { mutableStateOf("Android Instructor") }

    val canApply = nameDraft.isNotBlank()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.lesson3_avatar),
                    contentDescription = stringResource(R.string.lesson3_profile_photo),
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = displayName,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = displayRole,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            OutlinedTextField(
                value = nameDraft,
                onValueChange = { nameDraft = it },
                label = { Text(text = stringResource(R.string.lesson5_label_name)) },
                singleLine = true,
                isError = nameDraft.isBlank(),
                supportingText = {
                    if (nameDraft.isBlank()) {
                        Text(text = stringResource(R.string.lesson5_name_required))
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = roleDraft,
                onValueChange = { roleDraft = it },
                label = { Text(text = stringResource(R.string.lesson5_label_role)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    displayName = nameDraft.trim()
                    displayRole = roleDraft.trim()
                },
                enabled = canApply,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.lesson5_apply))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EditProfileFormDemoPreview() {
    AndroidDevCourse2026Theme {
        EditProfileFormDemo()
    }
}
