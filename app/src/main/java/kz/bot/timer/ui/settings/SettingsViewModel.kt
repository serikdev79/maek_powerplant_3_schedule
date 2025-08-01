package kz.bot.timer.ui.settings

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import kz.bot.timer.crewName
import java.time.LocalDateTime


class SettingsViewModel : ViewModel() {
    var showScheduleToday by mutableStateOf(true)
    var showScheduleRandom by mutableStateOf(false)

    var showSettings by mutableStateOf(false)
    var showCalendar by mutableStateOf(false)
    var showPumps by mutableStateOf(false)



    var randomDay by mutableIntStateOf(0)


    //crew
    var name = when (crewName) {
        "A" -> "А"
        "B" -> "Б"
        "C" -> "В"
        "D" -> "Г"
        else -> {}
    }
    var crew by mutableStateOf(name)
    val mainDateA: LocalDateTime? = LocalDateTime.of(2025, 1, 1, 0, 0)
    val mainDateB: LocalDateTime? = LocalDateTime.of(2025, 1, 2, 0, 0)
    val mainDateC: LocalDateTime? = LocalDateTime.of(2025, 1, 3, 0, 0)
    val mainDateD: LocalDateTime? = LocalDateTime.of(2025, 1, 4, 0, 0)

    var todayMyCrewWorkIn: String = "" //day of night

    fun getCrewColor(crewName: String): Color {
        return if (crewName == crew) {
            Color.Yellow
        } else
            Color.Transparent
    }


}