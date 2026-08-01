import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainLayoutDesignHomeWork() {
    // Outer Box used to layer the overarching soft yellow background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7D6)) // Light yellowish background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {

            // region Header Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Rich Templates",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6D211F) // Deep reddish-brown text
                )
            }
            // endregion

            // region Main Card Container (The white inner sheet)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // Fills remaining vertical space gracefully
                    .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                    .background(Color.White)
                    .padding(horizontal = 16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(modifier = Modifier.height(16.dp))

                    // Header Sub-label
                    Text(
                        text = "✨ Greeting Card ✨",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFE57373)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Search Bar
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        placeholder = { Text("Search Invitations", color = Color.Gray) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.Gray) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0xFFF5F5F5),
                            focusedContainerColor = Color(0xFFF5F5F5),
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = Color.Transparent
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // region Templates Grid (Using Weights for spacing)

                    // Row 1: Full-width Wedding Banner
                    TemplateCard(
                        title = "Wedding",
                        titleColor = Color.White,
                        backgroundColor = Color(0xFFF48FB1), // Soft Pink
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .padding(vertical = 6.dp)
                    )

                    // Row 2: Birthday & Party
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TemplateCard(
                            title = "Birthday",
                            titleColor = Color(0xFFD84315),
                            backgroundColor = Color(0xFFFFCC80),
                            modifier = Modifier.weight(1f).height(110.dp) // Perfect 50% split space distribution
                        )
                        TemplateCard(
                            title = "Party",
                            titleColor = Color(0xFF2E7D32),
                            backgroundColor = Color(0xC5C8E6C9),
                            modifier = Modifier.weight(1f).height(110.dp)
                        )
                    }

                    // Row 3: Upload your own & Baby shower
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TemplateCard(
                            title = "Upload your own",
                            titleColor = Color(0xFFC2185B),
                            backgroundColor = Color(0xFFF8BBD0),
                            modifier = Modifier.weight(1f).height(110.dp)
                        )
                        TemplateCard(
                            title = "Baby shower",
                            titleColor = Color(0xFFFFFFFF),
                            backgroundColor = Color(0xFFCE93D8),
                            modifier = Modifier.weight(1f).height(110.dp)
                        )
                    }

                    // Row 4: Bar Mitzvah & Graduation Party
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TemplateCard(
                            title = "Bar Mitzvah &\nMitzvah",
                            titleColor = Color(0xFF0D47A1),
                            backgroundColor = Color(0xFFBBDEFB),
                            modifier = Modifier.weight(1f).height(110.dp)
                        )
                        TemplateCard(
                            title = "Graduation Party",
                            titleColor = Color.White,
                            backgroundColor = Color(0xFFFFB74D),
                            modifier = Modifier.weight(1f).height(110.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    // endregion
                }
            }
            // endregion

            // region Bottom Navigation Placeholder
            Surface(
                modifier = Modifier.fillMaxWidth(),
                tonalElevation = 8.dp,
                color = Color.White
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Text("Greeting Cards")
                }
            }
            // endregion
        }
    }
}

@Composable
fun TemplateCard(
    title: String,
    titleColor: Color,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    // Nested Box inside individual cards to cleanly stack text layers on top of background visual treatments
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
    ) {
        // Optional: Replace with actual decorative artwork using an Image composable
        /*
        Image(
            painter = painterResource(id = R.drawable.your_card_art),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        */

        Text(
            text = title,
            color = titleColor,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
    }
}

