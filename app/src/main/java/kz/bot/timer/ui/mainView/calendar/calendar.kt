package kz.bot.timer.ui.mainView.calendar

import android.annotation.SuppressLint
import android.icu.util.Calendar
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.bot.timer.ui.settings.SettingsViewModel
import java.time.LocalDateTime
import java.time.Month
import java.time.temporal.ChronoUnit

@SuppressLint("ConfigurationScreenWidthHeight")
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShowCalendar(settingsViewModel: SettingsViewModel) {
    Box(
        modifier = Modifier
            .padding(top = 90.dp, bottom = 40.dp)
            .fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
//                .padding(top = 90.dp)
        ) {
            // current date
            var date = LocalDateTime.now()
            var month = date.month

//            // past
//            item {
//                Box(
//                    modifier = Modifier
//                        .padding(bottom = 5.dp)
//                        .border(
//                            width = 2.dp,
//                            color = Color.White,
//                            shape = RoundedCornerShape(10.dp)
//                        )
//                ) {
//                    ShowMonth(settingsViewModel, month - 1)
//                }
//
//            }

            // present
            item {
                Box(
                    modifier = Modifier
                        .padding(bottom = 5.dp)
                        .border(
                            width = 2.dp,
                            color = Color.White,
                            shape = RoundedCornerShape(10.dp)
                        )
                ) {
                    ShowMonth(settingsViewModel, month)
                }
            }

            // future
            item {
                Box(
                    modifier = Modifier
                        .padding(bottom = 5.dp)
                        .border(
                            width = 2.dp,
                            color = Color.White,
                            shape = RoundedCornerShape(10.dp)
                        )
                ) {
                    ShowMonth(settingsViewModel, month + 1)
                }
            }

//            // future+
//            item {
//                Box(
//                    modifier = Modifier
//                        .padding(bottom = 5.dp)
//                        .border(
//                            width = 2.dp,
//                            color = Color.White,
//                            shape = RoundedCornerShape(10.dp)
//                        )
//                ) {
//                    ShowMonth(settingsViewModel, month + 2)
//                }
//            }
        }
    }
}

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun ShowMonth(settingsViewModel: SettingsViewModel, month: Month) {

    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp
    //-----------------------------------------------------

    val x = LocalDateTime.now()
    x.year
    var year = x.year
//    var month = x.month
    var today = x.dayOfMonth
    var dayOfWeek = x.dayOfWeek

    var isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)

    val daysInMonth = month.length(isLeap)

    val currentMonth = LocalDateTime.of(year, month, 1, 0, 0)
    var firstDayOfMonthAsDayOfWeek = currentMonth.dayOfWeek.value

    //1--------------------------------------
    val itemsToDraw = arrayListOf<Int>()
    if (firstDayOfMonthAsDayOfWeek > 1) {
        for (i in 1..firstDayOfMonthAsDayOfWeek - 1) {
            itemsToDraw.add(0)
        }

        for (d in 1..daysInMonth) {
            itemsToDraw.add(d)
        }
    }// этот блок когда месяц начинается с понедельника
    if (firstDayOfMonthAsDayOfWeek==1){
        for (d in 1..daysInMonth) {
            itemsToDraw.add(d)
        }
    }

    // mainDate - smena A nachalo otscheta (1 января 2025)
    var mainDate = LocalDateTime.of(2025, 1, 1, 0, 0)
    when (settingsViewModel.crew) {
        "А" -> mainDate = settingsViewModel.mainDateA
        "Б" -> mainDate = settingsViewModel.mainDateB
        "В" -> mainDate = settingsViewModel.mainDateC
        "Г" -> mainDate = settingsViewModel.mainDateD
    }

    // firstDayOfCurrentMonth - data pervogo dnya v otobrojaemom mesyace
    var firstDayOfCurrentMonth =
        LocalDateTime.of(LocalDateTime.now().year, month, 1, 0, 0)

    // kolichestvo dney mejdu nachalom otscheta i pervim dnem otobrojaemogo mesaca
    var numberOfDaysFromMainDateBeforeFirstDayOfCurrentMonth: Long =
        ChronoUnit.DAYS.between(mainDate, firstDayOfCurrentMonth).toLong()

    var firstDalyJobInCurrentMont: Long = 1
    while (true) {
        firstDalyJobInCurrentMont += 4
        if (firstDalyJobInCurrentMont > numberOfDaysFromMainDateBeforeFirstDayOfCurrentMonth) {
            break
        }

        if (firstDalyJobInCurrentMont == numberOfDaysFromMainDateBeforeFirstDayOfCurrentMonth) {
            break
        }
    }
    // pervaya dnevnaya smena v otobrojaemom mesace - den po schety ot nachala mesaca
    var offsetFromMonthStart =
        (firstDalyJobInCurrentMont - numberOfDaysFromMainDateBeforeFirstDayOfCurrentMonth).toInt()

    // Month name
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var ruMonth = when (month) {
            Month.JANUARY -> "Январь"
            Month.FEBRUARY -> "Февраль"
            Month.MARCH -> "Март"
            Month.APRIL -> "Апрель"
            Month.MAY -> "Май"
            Month.JUNE -> "Июнь"
            Month.JULY -> "Июль"
            Month.AUGUST -> "Август"
            Month.SEPTEMBER -> "Сентябрь"
            Month.OCTOBER -> "Октябрь"
            Month.NOVEMBER -> "Ноябрь"
            Month.DECEMBER -> "Декабрь"
        }

        Text(
            ruMonth,
            modifier = Modifier
                .padding(top = 5.dp, bottom = 10.dp),
            fontSize = 22.sp,
            color = Color.White
        )

        FlowRow(
            modifier = Modifier
//            .padding(start = 5.dp,  end = 5.dp)
                .fillMaxWidth(),
            maxItemsInEachRow = 7,
//        horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .padding(start = 5.dp, bottom = 5.dp)
                    .width((screenWidth / 7) - 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "ПН",
                    color = Color(0xFFCACBD0)
                )
            }
            Box(
                modifier = Modifier
                    .padding(start = 5.dp, bottom = 5.dp)
                    .width((screenWidth / 7) - 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "ВТ",
                    color = Color(0xFFCACBD0)
                )
            }
            Box(
                modifier = Modifier
                    .padding(start = 5.dp, bottom = 5.dp)
                    .width((screenWidth / 7) - 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "СР",
                    color = Color(0xFFCACBD0)
                )
            }
            Box(
                modifier = Modifier
                    .padding(start = 5.dp, bottom = 5.dp)
                    .width((screenWidth / 7) - 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "ЧТ",
                    color = Color(0xFFCACBD0)
                )
            }
            Box(
                modifier = Modifier
                    .padding(start = 5.dp, bottom = 5.dp)
                    .width((screenWidth / 7) - 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "ПТ",
                    color = Color(0xFFCACBD0)
                )
            }
            Box(
                modifier = Modifier
                    .padding(start = 5.dp, bottom = 5.dp)
                    .width((screenWidth / 7) - 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "СБ",
                    color = Color(0xFFE91E63)
                )
            }
            Box(
                modifier = Modifier
                    .padding(start = 5.dp, bottom = 5.dp)
                    .width((screenWidth / 7) - 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "ВС",
                    color = Color(0xFFE91E63)
                )
            }



            itemsToDraw.forEach { number ->
                // 0 - eto
                // пн вт ср чт пт сб вс
                //  0  0  0  1  2  3  4
                if (number == 0) {
                    Box(
                        modifier = Modifier
                            .padding(start = 5.dp, bottom = 5.dp)
                            .width((screenWidth / 7) - 7.dp)
                            .height((screenWidth / 7) - 7.dp)
                            .background(color = Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(" ", color = Color.Transparent)
                    }

                }

                // today - eto segodnya,tekuchaya data
                // vedelit drugim cvetom
                if (number == today) {

                    var colorToday = Color.Transparent
                    if (month == LocalDateTime.now().month) {
                        colorToday = Color(0xFFFF5722)
                    }
                    var colorDay = Color(0xFF767679)

                    if (number == offsetFromMonthStart) {
                        colorDay = Color(0xFFFFEB3B)
                    }

                    if (number == offsetFromMonthStart + 1) {
                        colorDay = Color(0xFF2196F3)

                        offsetFromMonthStart += 4
                    }
                    Box(
                        modifier = Modifier
                            .padding(start = 5.dp, bottom = 5.dp)
                            .width((screenWidth / 7) - 7.dp)
                            .height((screenWidth / 7) - 7.dp)
                            .background(color = Color.Transparent)
                            .border(
                                width = 2.dp,
                                color = colorToday,
                                shape = RoundedCornerShape(5.dp)
                            )
                            .combinedClickable(
                                onClick = {},
                                onLongClick = {
                                    settingsViewModel.showSettings = false
                                    settingsViewModel.showCalendar = false
                                    settingsViewModel.showPumps = false
                                    settingsViewModel.showScheduleToday = false

                                    settingsViewModel.randomDay = number
                                    settingsViewModel.showScheduleRandom = true

                                }),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(number.toString(), color = colorDay, fontSize = 22.sp)
                    }
                }

                // eto otobrazit dni nedeli belim cvetom
                // potomuchto drugim cvetom videlyaetsa tolko
                // tekuchaya data
                if (number != today && number != 0) {
                    var colorDay = Color(0xFF767679)

                    if (number == offsetFromMonthStart) {
                        colorDay = Color(0xFFFFC107)
                    }

                    if (number == offsetFromMonthStart + 1) {
                        colorDay = Color(0xFF2196F3)
                        offsetFromMonthStart += 4
                    }
                    Box(
                        modifier = Modifier
                            .padding(start = 5.dp, bottom = 5.dp)
                            .width((screenWidth / 7) - 7.dp)
                            .height((screenWidth / 7) - 7.dp)
                            .background(color = Color.Transparent)
                            .combinedClickable(
                                onClick = {},
                                onLongClick = {
                                    settingsViewModel.showSettings = false
                                    settingsViewModel.showCalendar = false
                                    settingsViewModel.showPumps = false
                                    settingsViewModel.showScheduleToday = false

                                    settingsViewModel.randomDay = number
                                    settingsViewModel.showScheduleRandom = true

                                }
                            ),

                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            number.toString(),
                            color = colorDay,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }

}