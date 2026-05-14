package com.example.talenttrail.ui.components

import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp

@Composable
fun PerformanceGraph(values: List<Double>) {

    if (values.isEmpty()) {

        Text("No Data Available")
        return
    }

    val max = values.maxOrNull() ?: 1.0
    val min = values.minOrNull() ?: 0.0

    Column {

        // ================= TITLES =================

        Text(
            text = "📈 Performance Trend",
            style = MaterialTheme.typography.titleLarge,
            color = Color(0xFF001F3F)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Y-Axis: Time (seconds)",
            color = Color(0xFF3E5C76)
        )

        Text(
            text = "X-Axis: Attempt Number",
            color = Color(0xFF3E5C76)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ================= GRAPH =================

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .padding(12.dp)
        ) {

            // ================= LIGHT BACKGROUND =================

            drawRect(
                color = Color(0xFFF8FBFF)
            )

            val width = size.width
            val height = size.height

            val padding = 90f

            val usableWidth = width - padding * 2
            val usableHeight = height - padding * 2

            val stepX =
                if (values.size > 1)
                    usableWidth / (values.size - 1)
                else
                    usableWidth

            // ================= AXES =================

            drawLine(
                color = Color(0xFF001F3F),
                start = Offset(padding, height - padding),
                end = Offset(width - padding, height - padding),
                strokeWidth = 4f
            )

            drawLine(
                color = Color(0xFF001F3F),
                start = Offset(padding, padding),
                end = Offset(padding, height - padding),
                strokeWidth = 4f
            )

            // ================= Y-AXIS LABELS =================

            val steps = 5

            for (i in 0..steps) {

                val value = min + (i * (max - min) / steps)

                val y =
                    height - padding - (i * usableHeight / steps)

                // GRID LINE
                drawLine(
                    color = Color(0xFFD6E4F0),
                    start = Offset(padding, y),
                    end = Offset(width - padding, y),
                    strokeWidth = 1.5f
                )

                drawContext.canvas.nativeCanvas.drawText(
                    "%.1f".format(value),
                    25f,
                    y + 10f,

                    Paint().apply {

                        textSize = 34f
                        color =
                            android.graphics.Color.parseColor(
                                "#001F3F"
                            )

                        isFakeBoldText = true
                    }
                )
            }

            // ================= X-AXIS LABELS =================

            values.forEachIndexed { i, _ ->

                val x = padding + i * stepX

                drawContext.canvas.nativeCanvas.drawText(
                    "${i + 1}",
                    x,
                    height - 25f,

                    Paint().apply {

                        textSize = 34f

                        textAlign = Paint.Align.CENTER

                        color =
                            android.graphics.Color.parseColor(
                                "#001F3F"
                            )

                        isFakeBoldText = true
                    }
                )
            }

            // ================= AXIS TITLES =================

            drawContext.canvas.nativeCanvas.drawText(
                "Attempts",
                width / 2,
                height - 5f,

                Paint().apply {

                    textSize = 38f

                    textAlign = Paint.Align.CENTER

                    color =
                        android.graphics.Color.parseColor(
                            "#003566"
                        )

                    isFakeBoldText = true
                }
            )

            drawContext.canvas.nativeCanvas.drawText(
                "Time (s)",
                10f,
                45f,

                Paint().apply {

                    textSize = 38f

                    color =
                        android.graphics.Color.parseColor(
                            "#003566"
                        )

                    isFakeBoldText = true
                }
            )

            // ================= GRAPH LINE =================

            values.forEachIndexed { i, value ->

                val normalized =
                    if (max - min == 0.0)
                        0.5f
                    else
                        ((value - min) / (max - min)).toFloat()

                val x = padding + i * stepX

                val y =
                    height - padding - (normalized * usableHeight)

                // ================= POINT =================

                drawCircle(
                    color = Color(0xFF00C853),
                    radius = 11f,
                    center = Offset(x, y)
                )

                // ================= LINE =================

                if (i > 0) {

                    val prevValue = values[i - 1]

                    val prevNorm =
                        if (max - min == 0.0)
                            0.5f
                        else
                            ((prevValue - min) / (max - min)).toFloat()

                    val prevX =
                        padding + (i - 1) * stepX

                    val prevY =
                        height - padding - (prevNorm * usableHeight)

                    drawLine(
                        color = Color(0xFF1565C0),
                        start = Offset(prevX, prevY),
                        end = Offset(x, y),
                        strokeWidth = 7f
                    )
                }
            }

            // ================= BORDER =================

            drawRect(
                color = Color(0xFFBFD7ED),
                style = Stroke(width = 3f)
            )
        }
    }
}