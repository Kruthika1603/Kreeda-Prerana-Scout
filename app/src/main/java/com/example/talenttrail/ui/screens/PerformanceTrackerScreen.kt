package com.example.talenttrail.ui.screens

import android.os.SystemClock
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timer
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
import kotlinx.coroutines.delay

@Composable
fun PerformanceTrackerScreen(
    vm: AthleteViewModel = viewModel()
) {

    // ================= TIMER =================

    var isRunning by remember {
        mutableStateOf(false)
    }

    var startTime by remember {
        mutableStateOf(0L)
    }

    var elapsedTime by remember {
        mutableStateOf(0L)
    }

    val time = elapsedTime / 1000.0

    // ================= EVENT =================

    var event by remember {
        mutableStateOf("100m")
    }

    val events = listOf(
        "100m",
        "200m",
        "400m",
        "Long Jump",
        "High Jump",
        "Shot Put"
    )

    // ================= DATA =================

    val athletes by vm.athletes.collectAsState()
    val performances by vm.performances.collectAsState()

    var selectedAthleteId by remember {
        mutableStateOf<Int?>(null)
    }

    var athleteDrop by remember {
        mutableStateOf(false)
    }

    var eventDrop by remember {
        mutableStateOf(false)
    }

    // ================= LOAD =================

    LaunchedEffect(Unit) {

        vm.loadAthletes()
        vm.loadPerformances()
    }

    // ================= TIMER LOOP =================

    LaunchedEffect(isRunning) {

        while (isRunning) {

            elapsedTime =
                SystemClock.elapsedRealtime() - startTime

            delay(16)
        }
    }

    // ================= MAIN UI =================

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        // ================= HERO =================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp)
        ) {

            Box(
                modifier = Modifier
                    .background(
                        Brush.linearGradient(
                            listOf(
                                CardGreen,
                                CardBlue,
                                Primary
                            )
                        )
                    )
                    .padding(24.dp)
            ) {

                Column {

                    Text(
                        text = "🏃 Performance Tracker",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "AI-powered athletic performance timing dashboard",
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row {

                        PerformanceChip(
                            "${performances.size} Records",
                            Gold
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        PerformanceChip(
                            if (isRunning) "LIVE" else "READY",
                            Secondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ================= ANALYTICS =================

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            TrackerAnalyticsCard(
                title = "Current Event",
                value = event,
                subtitle = "Selected",
                color = CardBlue,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(12.dp))

            TrackerAnalyticsCard(
                title = "Timer",
                value = "%.2f".format(time),
                subtitle = "Seconds",
                color = CardOrange,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ================= SELECTION CARD =================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Athlete Selection",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                // ================= ATHLETE =================

                Box {

                    Button(
                        onClick = {
                            athleteDrop = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    ) {

                        Text(
                            athletes.firstOrNull {
                                it.id == selectedAthleteId
                            }?.name ?: "Choose Athlete"
                        )
                    }

                    DropdownMenu(
                        expanded = athleteDrop,
                        onDismissRequest = {
                            athleteDrop = false
                        }
                    ) {

                        athletes.forEach { athlete ->

                            DropdownMenuItem(
                                text = {
                                    Text(
                                        "${athlete.name} (${athlete.sport})"
                                    )
                                },
                                onClick = {

                                    selectedAthleteId = athlete.id
                                    athleteDrop = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // ================= EVENT =================

                Box {

                    Button(
                        onClick = {
                            eventDrop = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = CardPurple
                        )
                    ) {

                        Text(event)
                    }

                    DropdownMenu(
                        expanded = eventDrop,
                        onDismissRequest = {
                            eventDrop = false
                        }
                    ) {

                        events.forEach {

                            DropdownMenuItem(
                                text = {
                                    Text(it)
                                },
                                onClick = {

                                    event = it
                                    eventDrop = false
                                }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ================= TIMER =================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp)
        ) {

            Box(
                modifier = Modifier
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF0F172A),
                                Color(0xFF1E293B)
                            )
                        )
                    )
                    .padding(28.dp)
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = null,
                        tint = Gold,
                        modifier = Modifier.size(52.dp)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "%.2f".format(time),
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "SECONDS",
                        color = Color.White.copy(alpha = 0.7f)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // ================= BUTTONS =================

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Button(
                            onClick = {

                                if (!isRunning) {

                                    startTime =
                                        SystemClock.elapsedRealtime() - elapsedTime

                                    isRunning = true
                                }
                            },

                            colors = ButtonDefaults.buttonColors(
                                containerColor = CardGreen
                            )
                        ) {

                            Text("START")
                        }

                        Button(
                            onClick = {
                                isRunning = false
                            },

                            colors = ButtonDefaults.buttonColors(
                                containerColor = CardOrange
                            )
                        ) {

                            Text("STOP")
                        }

                        Button(
                            onClick = {

                                isRunning = false
                                elapsedTime = 0L
                            },

                            colors = ButtonDefaults.buttonColors(
                                containerColor = CardRed
                            )
                        ) {

                            Text("RESET")
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // ================= SAVE =================

                    Button(
                        onClick = {

                            selectedAthleteId?.let {

                                vm.savePerformance(
                                    it,
                                    event,
                                    time
                                )

                                elapsedTime = 0L
                                isRunning = false
                            }
                        },

                        enabled = selectedAthleteId != null,

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(18.dp)
                    ) {

                        Icon(
                            imageVector = Icons.Default.Speed,
                            contentDescription = null
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text("SAVE PERFORMANCE")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ================= HISTORY =================

        Text(
            text = "Performance History",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        LazyColumn(
            modifier = Modifier.height(500.dp)
        ) {

            items(performances) { perf ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),

                    shape = RoundedCornerShape(24.dp)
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
                            .padding(18.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .background(
                                        CardBlue,
                                        RoundedCornerShape(18.dp)
                                    ),

                                contentAlignment = Alignment.Center
                            ) {

                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = null,
                                    tint = Color.White
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = perf.athleteName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = perf.event,
                                    color = TextSecondary
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = getLevel(perf.value),
                                    color = Secondary,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = String.format(
                                    "%.2f sec",
                                    perf.value
                                ),
                                style = MaterialTheme.typography.titleLarge,
                                color = CardBlue,
                                fontWeight = FontWeight.Bold
                            )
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
fun TrackerAnalyticsCard(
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
fun PerformanceChip(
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

fun getLevel(value: Double): String {

    return when {

        value < 11 ->
            "National Potential 🏆"

        value < 13 ->
            "State Level 🥈"

        else ->
            "District Level 🥉"
    }
}