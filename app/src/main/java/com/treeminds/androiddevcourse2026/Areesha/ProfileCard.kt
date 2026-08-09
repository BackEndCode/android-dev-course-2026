package com.treeminds.androiddevcourse2026.Areesha

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.background
import com.treeminds.androiddevcourse2026.R
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.treeminds.androiddevcourse2026.Areesha.AreeshaTheme.AndroidDevCourse2026Theme

@Composable
fun ProfileCard() {

    /*
     * val variables cannot be reassigned.
     * These values control the card's percentage-based measurements.
     */
    val cardWidthPercentage = 0.82f
    val cardHeightPercentage = 0.65f

    val imageSectionPercentage = 0.40f
    val informationSectionPercentage = 0.25f

    val contentWidthPercentage = 0.84f

    val userName = "Sophie Bennett"
    val userDescription =
        "Product Designer who focuses\non simplicity & usability."

    val projectCount = 48

    /*
     * var can change.
     *
     * The follower count is remembered when the button is clicked
     * and the composable recomposes.
     */
    var followerCount by remember {
        mutableIntStateOf(312)
    }

    Box(
        modifier = Modifier
            .background(Color.Black)
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth(cardWidthPercentage)
                .fillMaxHeight(cardHeightPercentage),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFCFCFC)
            )
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                /*
                 * -------------------------
                 * Profile image section
                 * -------------------------
                 *
                 * This section uses 57% of the card's height.
                 */
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(imageSectionPercentage),
                    contentAlignment = Alignment.Center
                ) {

                    /*
                     * Inner Card is the temporary profile image.
                     * Replace this later with your real Image.
                     */
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(0.94f)
                            .fillMaxHeight(0.90f)

                    ) {

                        Image(
                            painter = painterResource(id = R.drawable.profile_image),
                            contentDescription = "Profile Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                /*
                 * -------------------------
                 * User information section
                 * -------------------------
                 *
                 * This section uses 43% of the card's height.
                 */
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(informationSectionPercentage),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    /*
                     * Top empty space inside the information section.
                     */

                    /*
                     * User name and verification icon.
                     */
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(contentWidthPercentage)
                            .weight(0.17f),
                        contentAlignment = Alignment.CenterStart
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = userName + " ",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF181818)
                            )

                            Image(
                                painter = painterResource(
                                    id = R.drawable.verification_icon
                                ),
                                contentDescription = "Verified",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }


                    /*
                     * User description.
                     */
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(contentWidthPercentage)
                            .weight(0.10f),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = userDescription,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color(0xFF767676)
                        )
                    }

                    /*
                     * Followers, projects and follow button.
                     */
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(contentWidthPercentage)
                            .weight(0.23f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        /*
                         * Followers section.
                         */
                        Row(
                            modifier = Modifier.weight(0.26f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Image(
                                painter = painterResource(
                                    id = R.drawable.followers_icon
                                ),
                                contentDescription = "Followers",
                                modifier = Modifier.size(18.dp)
                            )

                            Text(
                                text = " " + followerCount.toString(),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF181818)
                            )
                        }

                        /*
                         * Projects section.
                         */
                        Row(
                            modifier = Modifier.weight(0.22f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Image(
                                painter = painterResource(
                                    id = R.drawable.posts_icon
                                ),
                                contentDescription = "Projects",
                                modifier = Modifier.size(18.dp)
                            )

                            Text(
                                text = " " + projectCount.toString(),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF181818)
                            )
                        }


                        /*
                         * Follow button.
                         *
                         * Every button click increases the
                         * follower count by one.
                         */
                        Button(
                            modifier = Modifier
                                .weight(0.36f)
                                .height(44.dp),
                            onClick = {
                                followerCount++
                            },
                            shape = RoundedCornerShape(32.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFEFEFEF)
                            ),
                            border = BorderStroke(
                                1.dp,
                                Color.Black.copy(alpha = 0.03f)
                            )
                        ){

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    text = "Follow",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF181818)
                                )

                                Spacer(
                                    modifier = Modifier.width(4.dp)
                                )

                                Image(
                                    painter = painterResource(
                                        id = R.drawable.plus1
                                    ),
                                    contentDescription = "Plus",
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }



                }
            }
        }
    }
}


@Preview(
    showBackground = true,
    name = "Areesha Profile Card"
)
@Composable
fun ProfileCardPreview() {
    AndroidDevCourse2026Theme {
        ProfileCard()
    }
}

