package com.example.talenttrail.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import androidx.navigation.NavController
import com.example.talenttrail.ui.theme.*
import com.example.talenttrail.ui.viewmodel.AthleteViewModel
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.material.icons.filled.Logout

data class DashboardItem(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val route: String,
    val color: Color
)

@Composable
fun DashboardScreen(
    navController: NavController,
    vm: AthleteViewModel = viewModel()
) {

    val totalAthletes by vm.totalAthletes.collectAsState()
    val totalPerformances by vm.totalPerformances.collectAsState()
    val districtReady by vm.districtReadyCount.collectAsState()
    val topPerformer by vm.topPerformer.collectAsState()
    val bestPerformance by vm.bestPerformance.collectAsState()

    LaunchedEffect(Unit) {
        vm.loadDashboardAnalytics()
    }

    val dashboardItems = listOf(

        DashboardItem(
            "Add Athlete",
            Icons.Default.PersonAdd,
            "add",
            CardBlue
        ),

        DashboardItem(
            "View Athletes",
            Icons.Default.Groups,
            "athletes",
            CardPurple
        ),

        DashboardItem(
            "Performance",
            Icons.Default.Speed,
            "tracker",
            CardGreen
        ),

        DashboardItem(
            "Leaderboard",
            Icons.Default.EmojiEvents,
            "leaderboard",
            CardOrange
        ),

        DashboardItem(
            "Batch Entry",
            Icons.Default.UploadFile,
            "batch",
            CardRed
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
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
                        text = "🏅 Kreeda-Prerana Scout",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "AI-Powered Rural Sports Talent Detection Platform",
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row {

                        StatChip(
                            "$totalAthletes Athletes",
                            Gold
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        StatChip(
                            "$districtReady District Ready",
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

            AnalyticsCard(
                title = "Top Speed",
                value = String.format("%.2f", bestPerformance) + "s",
                subtitle = "$totalPerformances Records",
                color = CardBlue,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(12.dp))

            AnalyticsCard(
                title = "Top Performer",
                value = topPerformer,
                subtitle = "Live Ranking",
                color = CardOrange,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Performance Modules",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ================= GRID =================

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {

            items(dashboardItems) { item ->

                DashboardGridCard(
                    item = item
                ) {
                    navController.navigate(item.route)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ================= LOGOUT =================

        Button(
            onClick = {

                FirebaseAuth.getInstance().signOut()

                navController.navigate("login") {
                    popUpTo("dashboard") {
                        inclusive = true
                    }
                }
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = Primary
            ),

            shape = RoundedCornerShape(18.dp)
        ) {

            Text("Logout")
        }
    }
}

@Composable
fun DashboardGridCard(
    item: DashboardItem,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(28.dp)
    ) {

        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(
                            item.color,
                            item.color.copy(alpha = 0.8f)
                        )
                    )
                )
                .fillMaxSize()
                .padding(18.dp)
        ) {

            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxSize()
            ) {

                Icon(
                    imageVector = item.icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(42.dp)
                )

                Column {

                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Open Module",
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
fun AnalyticsCard(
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
fun StatChip(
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



