package com.example.talenttrail.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.talenttrail.data.*
import com.example.talenttrail.model.Athlete
import com.example.talenttrail.model.Performance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AthleteViewModel(application: Application) : AndroidViewModel(application) {

    private val db = DatabaseInstance.getDatabase(application)

    private val athleteDao = db.athleteDao()
    private val performanceDao = db.performanceDao()

    // ================= ATHLETES =================

    private val _athletes =
        MutableStateFlow<List<Athlete>>(emptyList())

    val athletes: StateFlow<List<Athlete>> = _athletes

    fun loadAthletes() {

        viewModelScope.launch {

            _athletes.value =
                athleteDao.getAllAthletes()
        }
    }

    fun addAthlete(
        name: String,
        age: Int,
        sport: String
    ) {

        viewModelScope.launch {

            val cleanName = name.trim()
            val cleanSport = sport.trim()

            // ================= DUPLICATE CHECK =================

            val existingAthlete =
                athleteDao.findDuplicateAthlete(
                    cleanName,
                    age,
                    cleanSport
                )

            // ================= INSERT ONLY IF NEW =================

            if (existingAthlete == null) {

                athleteDao.insertAthlete(
                    Athlete(
                        name = cleanName,
                        age = age,
                        sport = cleanSport
                    )
                )

                loadAthletes()
                loadDashboardAnalytics()
            }
        }
    }

    // ================= PERFORMANCE =================

    private val _performances =
        MutableStateFlow<List<AthletePerformance>>(emptyList())

    val performances: StateFlow<List<AthletePerformance>> =
        _performances

    fun loadPerformances() {

        viewModelScope.launch {

            _performances.value =
                performanceDao.getAllPerformances()
        }
    }

    fun savePerformance(
        athleteId: Int,
        event: String,
        value: Double
    ) {

        viewModelScope.launch {

            performanceDao.insertPerformance(
                Performance(
                    athleteId = athleteId,
                    event = event,
                    value = value
                )
            )

            loadPerformances()
            loadDashboardAnalytics()
        }
    }

    // ================= LEADERBOARD =================

    private val _leaderboard =
        MutableStateFlow<List<LeaderboardItem>>(emptyList())

    val leaderboard: StateFlow<List<LeaderboardItem>> =
        _leaderboard

    fun loadLeaderboard(event: String) {

        viewModelScope.launch {

            val all =
                performanceDao.getAllPerformancesRaw()

            val athletesList =
                athleteDao.getAllAthletes()

            val result = all
                .filter {
                    it.event == event
                }
                .groupBy {
                    it.athleteId
                }
                .map { (athleteId, list) ->

                    val best =
                        list.minOf { it.value }

                    val name =
                        athletesList.firstOrNull {
                            it.id == athleteId
                        }?.name ?: "Unknown"

                    LeaderboardItem(
                        athleteId = athleteId,
                        athleteName = name,
                        bestValue = best
                    )
                }
                .sortedBy {
                    it.bestValue
                }

            _leaderboard.value = result
        }
    }

    // ================= GRAPH =================

    private val _graphData =
        MutableStateFlow<List<Double>>(emptyList())

    val graphData: StateFlow<List<Double>> =
        _graphData

    fun loadGraphData(
        athleteId: Int,
        event: String
    ) {

        viewModelScope.launch {

            val all =
                performanceDao.getAllPerformancesRaw()

            val filtered = all
                .filter {
                    it.athleteId == athleteId &&
                            it.event == event
                }
                .sortedBy {
                    it.date
                }

            _graphData.value =
                filtered.map { it.value }
        }
    }

    // ================= DASHBOARD ANALYTICS =================

    private val _totalAthletes =
        MutableStateFlow(0)

    val totalAthletes: StateFlow<Int> =
        _totalAthletes

    private val _totalPerformances =
        MutableStateFlow(0)

    val totalPerformances: StateFlow<Int> =
        _totalPerformances

    private val _districtReadyCount =
        MutableStateFlow(0)

    val districtReadyCount: StateFlow<Int> =
        _districtReadyCount

    private val _topPerformer =
        MutableStateFlow("N/A")

    val topPerformer: StateFlow<String> =
        _topPerformer

    private val _bestPerformance =
        MutableStateFlow(0.0)

    val bestPerformance: StateFlow<Double> =
        _bestPerformance

    fun loadDashboardAnalytics() {

        viewModelScope.launch {

            val athletesList =
                athleteDao.getAllAthletes()

            val performanceList =
                performanceDao.getAllPerformancesRaw()

            _totalAthletes.value =
                athletesList.size

            _totalPerformances.value =
                performanceList.size

            _districtReadyCount.value =
                performanceList.count {
                    it.value < 14.0
                }

            val best =
                performanceList.minByOrNull {
                    it.value
                }

            if (best != null) {

                val athleteName =
                    athletesList.firstOrNull {
                        it.id == best.athleteId
                    }?.name ?: "Unknown"

                _topPerformer.value =
                    athleteName

                _bestPerformance.value =
                    best.value
            }
        }
    }
}