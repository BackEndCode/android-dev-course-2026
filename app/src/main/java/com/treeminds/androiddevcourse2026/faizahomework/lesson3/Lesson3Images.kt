package com.treeminds.androiddevcourse2026.faizahomework.lesson3

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.R
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme

/**
 * Lesson 3.3 — Working with Images
 *
 * - painterResource loads images from res/drawable
 * - contentDescription helps accessibility (always add it!)
 * - ContentScale controls cropping/scaling
 * - clip changes the shape of the image
 */
@Composable
fun ImagesDemo() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.lesson3_avatar),
                contentDescription = "Square profile photo",
                modifier = Modifier.size(72.dp),
                contentScale = ContentScale.Crop
            )
            Text(text = "Default", style = MaterialTheme.typography.labelSmall)
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.lesson3_avatar),
                contentDescription = "Circular profile photo",
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Text(text = "Circle clip", style = MaterialTheme.typography.labelSmall)
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Images live in res/drawable",
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = "Use painterResource(R.drawable.your_image) and always set contentDescription.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ImagesDemoPreview() {
    AndroidDevCourse2026Theme {
        ImagesDemo()
    }
}
