package com.treeminds.androiddevcourse2026.faizahomework

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.R
import com.treeminds.androiddevcourse2026.faizahomework.lesson4.InteractiveProfileCard
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme


private val CustomSurfaceColor = Color(0xFFA2A9B4) // Off-white card background
private val CustomTextColorDesc = Color(0xFF888888) // Lighter text for description
private val CustomTextColorStats = Color(0xFF555555) // Darker gray for stats
private val CustomFollowButtonColor = Color(0xFFF0F0F0) // Lighter grey for follow button
private val CustomFollowButtonContentColor = Color(0xFF333131) // Dark content on follow button
private val CustomVerifyIconColor = Color(0xFF22CC66) // The specific green color
@Composable
fun UserProfile() {
    var followed by remember { mutableStateOf(false) }
    var followedCount by remember { mutableIntStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    )
    {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.width(280.dp).height(479.dp),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFFFFF)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                        .weight(2f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Profile Image with a border-like frame effect
                    Surface(
                        shape = RoundedCornerShape(20.dp), // rounded frame
                        color = CustomSurfaceColor, // same as card, creates a defined edge
                        modifier = Modifier.width(264.dp).height(284.dp)
                            .weight(
                                1f
                            )// space from content below
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.lesson3_avatar),
                            contentDescription = stringResource(R.string.lesson3_profile_photo),
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.5f)
                            .padding(10.dp)
                            .background(Color(0xFFFFFFFF)),

                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            //text = stringResource(R.string.lesson3_profile_name),
                            text = "Faiza Zubair",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )

                        Text(
                            text = "Android Developer",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        Text(
                            text = stringResource(R.string.lesson4_profile_bio),
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )


                    }

                    // Social Stats Row (Followers and Comments)
                    Spacer(modifier = Modifier.height(0.dp)) // space from desc to stats

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(7.dp)
                            .weight(0.5f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                      //  verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp), // space between icon/text pairs
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatsItem(icon = Icons.Default.Person, text = "$followedCount" )
                            StatsItem(icon = Icons.Default.Call, text = "48")
                            // space from stats to button
                            Button(
                                onClick = {
                                    if (followed) {
                                        followed = true
                                        followedCount++
                                    }
                                },
                                shape = CircleShape, // Fully rounded button
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CustomFollowButtonColor, // light gray
                                    contentColor = CustomFollowButtonContentColor // dark text/icon
                                ),
                                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp), // elevated button
                                modifier = Modifier.fillMaxWidth(0.8f) // button takes 80% width
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Follow",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Spacer(modifier = Modifier.width(6.dp)) // space between text and plus
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Add symbol",
                                        tint = CustomFollowButtonContentColor,
                                        modifier = Modifier.size(16.dp)
                                    )

                                }
                            }
                        }
                    }
                }

            }
        }
    }
}
@Composable
fun StatsItem(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null, // decorative
            tint = CustomTextColorDesc, // matching text desc color, or make it own color
            modifier = Modifier.size(16.dp) // standard icon size in row
        )
        Spacer(modifier = Modifier.width(6.dp)) // space between icon and text
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = CustomTextColorStats,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfilePreview() {
    AndroidDevCourse2026Theme {
        UserProfile()
    }
}