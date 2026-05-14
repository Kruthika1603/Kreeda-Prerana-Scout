package com.example.talenttrail.ui.components

import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.formatter.ValueFormatter

@Composable
fun PerformanceChart(
    values: List<Double>,
    event: String
) {

    AndroidView(factory = { context ->

        val chart = LineChart(context)

        if (values.size < 2) return@AndroidView chart

        val isSprint = event.contains("m")

        // ✅ REAL VALUES (NO NORMALIZATION)
        val entries = values.mapIndexed { index, value ->
            Entry((index + 1).toFloat(), value.toFloat())
        }

        val dataSet = LineDataSet(entries, "Talent Curve").apply {

            // 🔥 Smooth curve
            mode = LineDataSet.Mode.CUBIC_BEZIER

            // 🎨 Styling (Clean + Pro)
            color = Color.parseColor("#2962FF")
            setCircleColor(Color.parseColor("#FF6D00"))

            lineWidth = 3f
            circleRadius = 5f

            setDrawFilled(true)
            fillColor = Color.parseColor("#BBDEFB")

            setDrawValues(true)
            valueTextColor = Color.BLACK
            valueTextSize = 10f
        }

        chart.data = LineData(dataSet)

        // ✅ X AXIS → Attempts
        chart.xAxis.apply {
            position = XAxis.XAxisPosition.BOTTOM
            granularity = 1f
            textColor = Color.BLACK

            valueFormatter = object : ValueFormatter() {
                override fun getFormattedValue(value: Float): String {
                    return "T${value.toInt()}"
                }
            }
        }

        // ✅ Y AXIS → REAL PERFORMANCE
        chart.axisLeft.apply {
            textColor = Color.BLACK
            setDrawGridLines(true)

            valueFormatter = object : ValueFormatter() {
                override fun getFormattedValue(value: Float): String {
                    return if (isSprint) {
                        String.format("%.2f s", value) // seconds
                    } else {
                        String.format("%.2f m", value) // meters
                    }
                }
            }
        }

        chart.axisRight.isEnabled = false

        // ✅ UX IMPROVEMENTS
        chart.description.isEnabled = false
        chart.legend.isEnabled = false
        chart.setTouchEnabled(true)
        chart.setPinchZoom(true)

        // 🔥 Animations
        chart.animateX(1000)
        chart.animateY(800)

        chart.invalidate()
        chart
    })
}