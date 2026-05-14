package com.example.talenttrail.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.SportsKabaddi
import androidx.compose.material.icons.filled.EmojiEvents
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
fun AthleteListScreen(
    vm: AthleteViewModel = viewModel()
) {

    val athletes by vm.athletes.collectAsState()

    LaunchedEffect(Unit) {
        vm.loadAthletes()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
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
                                CardPurple,
                                CardBlue,
                                Primary
                            )
                        )
                    )
                    .padding(24.dp)
            ) {

                Column {

                    Text(
                        text = "👥 Athlete Database",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Centralized rural sports talent management and athlete intelligence platform.",
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row {

                        AthleteChip(
                            text = "${athletes.size} Athletes",
                            color = Gold
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        AthleteChip(
                            text = "Live Tracking",
                            color = Secondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // ================= ANALYTICS =================

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            AthleteAnalyticsCard(
                title = "Registered",
                value = athletes.size.toString(),
                subtitle = "Athletes",
                color = CardBlue,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(12.dp))

            AthleteAnalyticsCard(
                title = "AI Status",
                value = "Active",
                subtitle = "Monitoring",
                color = CardGreen,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Athlete Profiles",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(14.dp))

        // ================= ATHLETE LIST =================

        LazyColumn {

            items(athletes) { athlete ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable { },

                    shape = RoundedCornerShape(26.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        Color.White,
                                        Color(0xFFF8FAFF)
                                    )
                                )
                            )
                            .padding(20.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            // ================= ICON =================

                            Box(
                                modifier = Modifier
                                    .size(70.dp)
                                    .background(
                                        athleteColor(athlete.sport),
                                        RoundedCornerShape(20.dp)
                                    ),

                                contentAlignment = Alignment.Center
                            ) {

                                Icon(
                                    imageVector = Icons.Default.SportsKabaddi,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(34.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(18.dp))

                            // ================= DETAILS =================

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = athlete.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Age: ${athlete.age}",
                                    color = TextSecondary
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = athlete.sport,
                                    color = athleteColor(athlete.sport),
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            // ================= STATUS =================

                            Column(
                                horizontalAlignment = Alignment.End
                            ) {

                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = null,
                                    tint = Gold,
                                    modifier = Modifier.size(28.dp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Active",
                                    color = Secondary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }
}

@Composable
fun AthleteAnalyticsCard(
    title: String,
    value: String,
    subtitle: String,
    color: Color,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp)
    ) {

        Column(
            modifier = Modifier
                .background(color)
                .padding(18.dp)
        ) {

            Text(
                text = title,
                color = Color.White.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitle,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun AthleteChip(
    text: String,
    color: Color
) {

    Box(
        modifier = Modifier
            .background(
                color,
                RoundedCornerShape(50.dp)
            )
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

fun athleteColor(
    sport: String
): Color {

    return when (sport.lowercase()) {

        "athletics" -> CardBlue

        "kabaddi" -> CardOrange

        "football" -> CardGreen

        "cricket" -> CardPurple

        else -> Primary
    }
}