package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AirplaneTicket
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun WelcomeScreen(
    onLoginSubmit: (String) -> Unit
) {
    var passportInput by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBackground)
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        // Decorative Top National Colours Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
        ) {
            Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFFFF9933))) // Indian Saffron
            Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color.White))
            Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFF138808))) // Indian Green
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Main App Logo & Title Zone
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Circular Logo in Sleek Theme colors (Lavender and Indigo Purple)
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color(0xFFE8DEF8), RoundedCornerShape(50.dp))
                        .border(1.5.dp, SaffronPrimary, RoundedCornerShape(50.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "F",
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontWeight = FontWeight.Black,
                            color = SaffronPrimary
                        )
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "FYATRI",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Black,
                        color = NavyAccent,
                        letterSpacing = 4.sp
                    )
                )

                Text(
                    text = "FOREIGNERS YATRI REGISTRATION INDIA",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = SaffronPrimary,
                        letterSpacing = 1.2.sp
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Ministry of Home Affairs • Govt. of India",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFF49454F),
                        fontWeight = FontWeight.Medium,
                        fontSize = 12.sp
                    )
                )
            }

            // Central Card for Entry - Designed in Sleek White Surface with 24.dp Soft Corners
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, Color(0xFFCAC4D0)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Pre-Arrival Entry Clearance",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = NavyAccent,
                            fontWeight = FontWeight.Bold
                        ),
                        textAlign = TextAlign.Left,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "All foreign nationals must complete mandatory entry registration details prior to arrival.",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF49454F)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp, bottom = 20.dp)
                    )

                    OutlinedTextField(
                        value = passportInput,
                        onValueChange = {
                            passportInput = it
                            if (errorText != null) errorText = null
                        },
                        label = { Text("Passport Number") },
                        placeholder = { Text("e.g. Z9999999") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = NavyAccent,
                            unfocusedTextColor = NavyAccent,
                            focusedLabelColor = SaffronPrimary,
                            unfocusedLabelColor = Color(0xFF49454F),
                            focusedBorderColor = SaffronPrimary,
                            unfocusedBorderColor = Color(0xFFCAC4D0),
                            cursorColor = SaffronPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("passport_input_field"),
                        shape = RoundedCornerShape(12.dp)
                    )

                    if (errorText != null) {
                        Text(
                            text = errorText!!,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            if (passportInput.trim().isEmpty()) {
                                errorText = "Please enter your valid Passport Number."
                            } else if (passportInput.trim().length < 5) {
                                errorText = "Passport Number must be at least 5 characters."
                            } else {
                                onLoginSubmit(passportInput)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SaffronPrimary,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("welcome_submit_button"),
                        shape = RoundedCornerShape(100.dp) // Sleek pill style
                    ) {
                        Icon(
                            Icons.Filled.AirplaneTicket,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Verify Entry & Access",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }

            // Footer features overview - styled cleanly in Sleek layout
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                FeatureSmallBadge(icon = Icons.Filled.Security, title = "National Safety")
                FeatureSmallBadge(icon = Icons.Filled.LocationOn, title = "24/7 Security")
                FeatureSmallBadge(icon = Icons.Filled.AssignmentTurnedIn, title = "Fast Clearance")
            }
        }
    }
}

@Composable
fun FeatureSmallBadge(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(Color(0xFFE8DEF8), RoundedCornerShape(22.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SaffronPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall.copy(
                color = Color(0xFF49454F),
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp
            )
        )
    }
}
