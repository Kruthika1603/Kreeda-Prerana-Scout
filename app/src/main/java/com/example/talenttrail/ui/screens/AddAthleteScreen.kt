package com.example.talenttrail.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Sports
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.talenttrail.ui.theme.*
import com.example.talenttrail.ui.viewmodel.AthleteViewModel

@Composable
fun AddAthleteScreen(
    vm: AthleteViewModel = viewModel()
) {

    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var sport by remember { mutableStateOf("") }

    var message by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        // ================= HERO SECTION =================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp)
        ) {

            Box(
                modifier = Modifier
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Primary,
                                CardBlue,
                                Secondary
                            )
                        )
                    )
                    .padding(24.dp)
            ) {

                Column {

                    Text(
                        text = "🏃 Athlete Registration",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Register athletes and monitor future champions using AI-powered talent analytics.",
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row {

                        StatChip(
                            text = "Talent Detection",
                            color = Gold
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        StatChip(
                            text = "AI Enabled",
                            color = Secondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ================= FORM CARD =================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(22.dp)
            ) {

                Text(
                    text = "Athlete Information",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(20.dp))

                // ================= NAME =================

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    label = {
                        Text("Athlete Name")
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = null
                        )
                    },

                    shape = RoundedCornerShape(18.dp),

                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // ================= AGE =================

                OutlinedTextField(
                    value = age,
                    onValueChange = {
                        age = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    label = {
                        Text("Age")
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Tag,
                            contentDescription = null
                        )
                    },

                    shape = RoundedCornerShape(18.dp),

                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // ================= SPORT =================

                OutlinedTextField(
                    value = sport,
                    onValueChange = {
                        sport = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    label = {
                        Text("Primary Sport")
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Sports,
                            contentDescription = null
                        )
                    },

                    shape = RoundedCornerShape(18.dp),

                    singleLine = true
                )

                Spacer(modifier = Modifier.height(26.dp))

                // ================= SAVE BUTTON =================

                Button(
                    onClick = {

                        if (
                            name.isNotBlank() &&
                            age.isNotBlank() &&
                            sport.isNotBlank()
                        ) {

                            vm.addAthlete(
                                name,
                                age.toIntOrNull() ?: 0,
                                sport
                            )

                            message =
                                "✅ Athlete Registered Successfully"

                            name = ""
                            age = ""
                            sport = ""

                        } else {

                            message =
                                "⚠ Please fill all details"
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    shape = RoundedCornerShape(20.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Primary
                    )
                ) {

                    Text(
                        text = "Register Athlete",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                if (message.isNotEmpty()) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Color(0xFFE8F5E9)
                            )
                            .padding(14.dp)
                    ) {

                        Text(
                            text = message,
                            color = Color(0xFF2E7D32),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ================= AI INFO CARD =================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                CardPurple,
                                CardBlue
                            )
                        )
                    )
                    .padding(20.dp)
            ) {

                Text(
                    text = "📊 Talent Intelligence",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Every athlete receives leaderboard tracking, AI performance analysis, and milestone evaluation.",
                    color = Color.White.copy(alpha = 0.9f)
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    MiniStatCard(
                        title = "Tracking",
                        value = "Live"
                    )

                    MiniStatCard(
                        title = "AI",
                        value = "Enabled"
                    )

                    MiniStatCard(
                        title = "Ranking",
                        value = "Active"
                    )
                }
            }
        }
    }
}

@Composable
fun MiniStatCard(
    title: String,
    value: String
) {

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.15f)
        )
    ) {

        Column(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 12.dp
            ),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = value,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = title,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun StatChip(
    text: String,
    color: Color
) {

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(color)
            .padding(
                horizontal = 14.dp,
                vertical = 8.dp
            )
    ) {

        Text(
            text = text,
            color = Color.Black,
            fontWeight = FontWeight.Bold
        )
    }
}