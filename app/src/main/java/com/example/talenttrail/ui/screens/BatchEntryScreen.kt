package com.example.talenttrail.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.PersonAdd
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
import java.io.BufferedReader
import java.io.InputStreamReader

// ================= DATA MODEL =================

data class AthleteInput(
    val name: String = "",
    val age: String = "",
    val sport: String = ""
)

@Composable
fun BatchEntryScreen(
    vm: AthleteViewModel = viewModel()
) {

    var athletes by remember {
        mutableStateOf(List(5) { AthleteInput() })
    }

    var message by remember { mutableStateOf("") }

    val context = androidx.compose.ui.platform.LocalContext.current

    // ================= CSV PICKER =================

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->

        uri?.let {

            try {

                val inputStream =
                    context.contentResolver.openInputStream(it)

                val reader =
                    BufferedReader(InputStreamReader(inputStream))

                val lines = reader.readLines()

                if (lines.size <= 1) {
                    message = "CSV is empty"
                    return@let
                }

                val parsedList = mutableListOf<AthleteInput>()

                lines.drop(1).forEach { line ->

                    val parts = line.split(",")

                    if (parts.size >= 3) {

                        parsedList.add(
                            AthleteInput(
                                name = parts[0].trim(),
                                age = parts[1].trim(),
                                sport = parts[2].trim()
                            )
                        )
                    }
                }

                athletes = parsedList

                message =
                    "✅ CSV Loaded (${parsedList.size} athletes)"

            } catch (e: Exception) {

                message = "❌ Failed to read CSV"
            }
        }
    }

    // ================= UI =================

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
                                CardOrange,
                                CardRed,
                                CardPurple
                            )
                        )
                    )
                    .padding(24.dp)
            ) {

                Column {

                    Text(
                        text = "👥 Batch Athlete Entry",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Mass athlete registration and bulk onboarding platform.",
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row {

                        BatchChip(
                            text = "${athletes.size} Entries",
                            color = Gold
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        BatchChip(
                            text = "CSV Enabled",
                            color = Secondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ================= ATHLETE FORM LIST =================

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            itemsIndexed(athletes) { index, athlete ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),

                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier
                            .background(Color.White)
                            .padding(18.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.PersonAdd,
                                contentDescription = null,
                                tint = CardBlue
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = "Athlete ${index + 1}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = athlete.name,
                            onValueChange = {

                                val updated = athletes.toMutableList()

                                updated[index] =
                                    athlete.copy(name = it)

                                athletes = updated
                            },

                            label = { Text("Athlete Name") },

                            modifier = Modifier.fillMaxWidth(),

                            shape = RoundedCornerShape(18.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = athlete.age,
                            onValueChange = {

                                val updated = athletes.toMutableList()

                                updated[index] =
                                    athlete.copy(age = it)

                                athletes = updated
                            },

                            label = { Text("Age") },

                            modifier = Modifier.fillMaxWidth(),

                            shape = RoundedCornerShape(18.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = athlete.sport,
                            onValueChange = {

                                val updated = athletes.toMutableList()

                                updated[index] =
                                    athlete.copy(sport = it)

                                athletes = updated
                            },

                            label = { Text("Sport") },

                            modifier = Modifier.fillMaxWidth(),

                            shape = RoundedCornerShape(18.dp)
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // ================= ADD MORE =================

        Button(
            onClick = {
                athletes = athletes + AthleteInput()
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = CardBlue
            ),

            shape = RoundedCornerShape(18.dp)
        ) {

            Icon(
                imageVector = Icons.Default.Groups,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Add More Athletes")
        }

        Spacer(modifier = Modifier.height(18.dp))

        // ================= CSV SECTION =================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier
                    .background(Color.White)
                    .padding(18.dp)
            ) {

                Text(
                    text = "📂 Bulk Upload",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Upload athlete CSV sheets for mass registration.",
                    color = TextSecondary
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        launcher.launch("text/*")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = CardOrange
                    ),

                    shape = RoundedCornerShape(18.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.CloudUpload,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text("Upload CSV")
                }

                if (message.isNotEmpty()) {

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = message,
                        color = Secondary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // ================= SAVE BUTTON =================

        Button(
            onClick = {

                val valid = athletes.filter {

                    it.name.isNotBlank() &&
                            it.age.isNotBlank() &&
                            it.sport.isNotBlank()
                }

                valid.forEach {

                    vm.addAthlete(
                        it.name,
                        it.age.toIntOrNull() ?: 0,
                        it.sport
                    )
                }

                message =
                    "✅ ${valid.size} athletes saved successfully"

                athletes = List(5) { AthleteInput() }
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = Primary
            ),

            shape = RoundedCornerShape(20.dp)
        ) {

            Text(
                text = "💾 Save All Athletes",
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
fun BatchChip(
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