package com.example.talenttrail.ai

object AIInsightEngine {

    fun generateInsight(
        graphData: List<Float>,
        bestValue: Float,
        event: String
    ): String {

        if (graphData.size < 2) {
            return "Not enough performance data available."
        }

        val first = graphData.first()
        val last = graphData.last()

        val trend = when {

            last < first ->
                "improving"

            last > first ->
                "declining"

            else ->
                "stable"
        }

        return when (trend) {

            "improving" -> {

                when (event) {

                    "100m" ->
                        "Excellent sprint improvement detected. Focus on explosive starts and acceleration drills."

                    "200m" ->
                        "Speed endurance is improving well. Continue curve running practice."

                    "400m" ->
                        "Strong stamina growth observed. Increase interval training intensity."

                    "Long Jump" ->
                        "Jump consistency is improving. Focus on take-off strength."

                    else ->
                        "Performance is improving steadily. Maintain current training intensity."
                }
            }

            "declining" -> {

                when (event) {

                    "100m" ->
                        "Sprint timings are slowing down. Improve recovery and reaction training."

                    "400m" ->
                        "Fatigue may be affecting endurance. Focus on conditioning and recovery."

                    else ->
                        "Performance decline detected. Review training consistency and recovery."
                }
            }

            else -> {

                "Performance is stable. Focus on technique refinement for further improvement."
            }
        }
    }
}