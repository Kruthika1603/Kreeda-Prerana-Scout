package com.example.talenttrail.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.talenttrail.ai.AIInsightEngine
import com.example.talenttrail.data.LeaderboardItem
import com.example.talenttrail.ui.components.PerformanceGraph
import com.example.talenttrail.ui.theme.*
import com.example.talenttrail.ui.viewmodel.AthleteViewModel

@Composable
fun LeaderboardScreen(
    vm: AthleteViewModel = viewModel()
) {

    val leaderboard by vm.leaderboard.collectAsState()
    val graphData by vm.graphData.collectAsState()

    var selectedEvent by remember {
        mutableStateOf("100m")
    }

    var eventDrop by remember {
        mutableStateOf(false)
    }

    var selectedAthlete by remember {
        mutableStateOf<LeaderboardItem?>(null)
    }

    var aiInsight by remember {
        mutableStateOf(
            "Select an athlete to generate AI insights."
        )
    }

    val events = listOf(
        "100m",
        "200m",
        "400m",
        "Long Jump",
        "High Jump",
        "Shot Put"
    )

    LaunchedEffect(Unit) {
        vm.loadAthletes()
    }

    LaunchedEffect(selectedEvent) {
        vm.loadLeaderboard(selectedEvent)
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
            shape = RoundedCornerShape(30.dp)
        ) {

            Box(
                modifier = Modifier
                    .background(
                        Brush.linearGradient(
                            listOf(
                                CardOrange,
                                Primary,
                                CardPurple
                            )
                        )
                    )
                    .padding(24.dp)
            ) {

                Column {

                    Text(
                        text = "🏆 AI Leaderboard",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Real-time athlete rankings and AI-powered performance intelligence.",
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row {

                        LeaderChip(
                            text = "${leaderboard.size} Athletes",
                            color = Gold
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        LeaderChip(
                            text = "AI Ranking Active",
                            color = Secondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // ================= EVENT DROPDOWN =================

        Text(
            text = "Select Event",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(10.dp))

        Box {

            Button(
                onClick = {
                    eventDrop = true
                },

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Primary
                )
            ) {

                Text(
                    text = selectedEvent,
                    color = Color.White
                )
            }

            DropdownMenu(
                expanded = eventDrop,
                onDismissRequest = {
                    eventDrop = false
                }
            ) {

                events.forEach { event ->

                    DropdownMenuItem(
                        text = {
                            Text(event)
                        },
                        onClick = {

                            selectedEvent = event
                            eventDrop = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ================= TOP ATHLETES =================

        Text(
            text = "Top Rankings",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(14.dp))

        LazyColumn(
            modifier = Modifier.height(330.dp)
        ) {

            itemsIndexed(
                leaderboard.take(3)
            ) { index, item ->

                val medal = when (index) {

                    0 -> "🥇"

                    1 -> "🥈"

                    else -> "🥉"
                }

                val gradient = when (index) {

                    0 -> Brush.horizontalGradient(
                        listOf(
                            Color(0xFFFFD54F),
                            Color(0xFFFFB300)
                        )
                    )

                    1 -> Brush.horizontalGradient(
                        listOf(
                            Color(0xFFE0E0E0),
                            Color(0xFFBDBDBD)
                        )
                    )

                    else -> Brush.horizontalGradient(
                        listOf(
                            Color(0xFFD19163),
                            Color(0xFFB87333)
                        )
                    )
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),

                    shape = RoundedCornerShape(28.dp),

                    onClick = {

                        selectedAthlete = item

                        vm.loadGraphData(
                            item.athleteId,
                            selectedEvent
                        )

                        aiInsight =
                            AIInsightEngine.generateInsight(
                                graphData = graphData.map { it.toFloat() },
                                bestValue = item.bestValue.toFloat(),
                                event = selectedEvent
                            )
                    }
                ) {

                    Box(
                        modifier = Modifier
                            .background(gradient)
                            .padding(22.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            // ================= MEDAL =================

                            Box(
                                modifier = Modifier
                                    .size(68.dp)
                                    .clip(CircleShape)
                                    .background(Color.White),

                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    text = medal,
                                    style = MaterialTheme.typography.headlineMedium
                                )
                            }

                            Spacer(modifier = Modifier.width(18.dp))

                            // ================= ATHLETE =================

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = item.athleteName,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Elite Performance Tracking",
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }

                            // ================= SCORE =================

                            Column(
                                horizontalAlignment = Alignment.End
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Speed,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(28.dp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = String.format(
                                        "%.2f",
                                        item.bestValue
                                    ),

                                    style = MaterialTheme.typography.headlineSmall,

                                    color = Color.White,

                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "sec",
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // ================= TALENT CURVE =================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp)
        ) {

            Column(
                modifier = Modifier
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF111827),
                                Color(0xFF1E293B)
                            )
                        )
                    )
                    .padding(20.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.TrendingUp,
                        contentDescription = null,
                        tint = Gold
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = "Talent Curve Analytics",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),

                    contentAlignment = Alignment.Center
                ) {

                    if (graphData.size < 2) {

                        Text(
                            text = "Select athlete to visualize performance progression",
                            color = Color.White.copy(alpha = 0.7f)
                        )

                    } else {

                        PerformanceGraph(
                            values = graphData
                        )
                    }
                }
            }
        }

        // ================= REPORT =================

        if (graphData.isNotEmpty()) {

            Spacer(modifier = Modifier.height(22.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp)
            ) {

                Column(
                    modifier = Modifier
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.White,
                                    Color(0xFFF7FAFC)
                                )
                            )
                        )
                        .padding(22.dp)
                ) {

                    Text(
                        text = "📋 AI Athlete Intelligence Report",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    LeaderMetricCard(
                        title = "Athlete",
                        value = selectedAthlete?.athleteName ?: "N/A",
                        color = CardBlue
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    LeaderMetricCard(
                        title = "Best Performance",
                        value = String.format(
                            "%.2f sec",
                            selectedAthlete?.bestValue ?: 0.0
                        ),
                        color = CardOrange
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    LeaderMetricCard(
                        title = "Current Rank",
                        value = "#${leaderboard.indexOf(selectedAthlete) + 1}",
                        color = CardPurple
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    val trend =
                        if (
                            graphData.lastOrNull() ?: 0.0 <
                            graphData.firstOrNull() ?: 0.0
                        ) {
                            "Improving 📈"
                        } else {
                            "Needs Improvement ⚡"
                        }

                    LeaderMetricCard(
                        title = "Performance Trend",
                        value = trend,
                        color = CardGreen
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "🤖 AI Coach Insight",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFF3F7FF)
                        ),

                        shape = RoundedCornerShape(22.dp)
                    ) {

                        Text(
                            text = aiInsight,
                            modifier = Modifier.padding(18.dp),
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    val status = when {

                        (selectedAthlete?.bestValue ?: 999.0) < 12.5 ->
                            "🏅 State Level Potential"

                        (selectedAthlete?.bestValue ?: 999.0) < 14.0 ->
                            "🏆 District Level Ready"

                        else ->
                            "⚡ School Level Athlete"
                    }

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Secondary.copy(alpha = 0.15f)
                        ),

                        shape = RoundedCornerShape(22.dp)
                    ) {

                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = Secondary
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Text(
                                text = status,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun LeaderMetricCard(
    title: String,
    value: String,
    color: Color
) {

    Card(
        shape = RoundedCornerShape(22.dp)
    ) {

        Row(
            modifier = Modifier
                .background(color)
                .fillMaxWidth()
                .padding(18.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {

                Text(
                    text = title,
                    color = Color.White.copy(alpha = 0.85f)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun LeaderChip(
    text: String,
    color: Color
) {

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(color)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {

        Text(
            text = text,
            color = Color.Black,
            fontWeight = FontWeight.Bold
        )
    }
}