package kz.bot.timer.ui.mainView.schedule

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.bot.timer.schedule_data.mainTable
import kz.bot.timer.schedule_data.table1
import kz.bot.timer.schedule_data.table10
import kz.bot.timer.schedule_data.table2
import kz.bot.timer.schedule_data.table3
import kz.bot.timer.schedule_data.table4
import kz.bot.timer.schedule_data.table5
import kz.bot.timer.schedule_data.table6
import kz.bot.timer.schedule_data.table7
import kz.bot.timer.schedule_data.table8
import kz.bot.timer.schedule_data.table9
import kz.bot.timer.ui.settings.SettingsViewModel
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit


@Composable
fun ShowScheduleToday(settingsViewModel: SettingsViewModel) {
    // current date
    var today = LocalDateTime.now().dayOfMonth

    var schedule = mainTable[today]

    var jobs = mutableListOf<List<String>>()
    schedule?.forEach { it ->
        jobs.add(it)
    }

    LazyColumn(
        modifier = Modifier
            .padding(top = 90.dp, bottom = 40.dp)
    ) {

        items(jobs.size) { j ->

            var numberOfTable = jobs[j][0].toInt()
            var itemInTable = jobs[j][1].toInt()
            var value = jobs[j][2]
            var dayOrNight = jobs[j][3]

            var table: Map<Int, List<String>> = when (numberOfTable) {
                1 -> table1
                2 -> table2
                3 -> table3
                4 -> table4
                5 -> table5
                6 -> table6
                7 -> table7
                8 -> table8
                9 -> table9
                10 -> table10
                else -> {
                    mapOf<Int, List<String>>()
                }
            }

            var categoryOfJob = table[0]?.get(0).toString()
            var job = table[itemInTable]?.get(0)
            var proizv = table[itemInTable]?.get(1)
            var rukov = table[itemInTable]?.get(2)
            var prim = table[itemInTable]?.get(3)

            Job(
                categoryOfJob, job.toString(), value, dayOrNight, rukov.toString(),
                proizv.toString(), prim.toString()
            )


        }
    }
}


@Composable
fun Job(
    category: String,
    job: String,
    value: String,
    dayOrNight: String,
    rukov: String,
    proizv: String,
    prim: String
) {
    Box(
        modifier = Modifier
            .padding(5.dp)
            .border(
                width = 1.dp,
                color = Color(0xFF424242),
                shape = RoundedCornerShape(5.dp)
            )
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(5.dp))
            .background(Color(0xFF8B8D8D))
    ) {
        Column(
            modifier = Modifier
                .padding(5.dp)
        ) {
            if (dayOrNight == "d") {
                Row {
                    Icon(
                        Icons.Default.WbSunny,
                        tint = Color.Yellow,
                        contentDescription = ""
                    )
                }

            }
            if (dayOrNight == "n") {
                Row(
//                    modifier = Modifier
//                        .padding(top = 5.dp, start = 5.dp),
//                    horizontalArrangement = Arrangement.End
                ) {
                    Icon(
                        Icons.Default.DarkMode,
                        tint = Color.Black,
                        contentDescription = ""
                    )
                }
            }
            if (dayOrNight == "dn") {
                Row(
//                    modifier = Modifier
//                        .padding(top = 5.dp, start = 5.dp),
//                    horizontalArrangement = Arrangement.End
                ) {
                    Icon(
                        Icons.Default.WbSunny,
                        tint = Color.Yellow,
                        contentDescription = ""
                    )
                    Icon(
                        Icons.Default.DarkMode,
                        tint = Color.Black,
                        contentDescription = ""
                    )
                }
            }


            Text(
                category
            )
            Text(
                job,
                color = Color(0xFF01386E),
                fontSize = 20.sp
            )
            if (value.isNotEmpty()) {
                Text(
                    value,
                    fontSize = 18.sp,
                    color = Color.White
                )
            }
            if (prim.isNotEmpty()) {
                var prims = prim.split(",")


                prims.forEach { it ->
//                    var primValue = table10[it.toInt()].toString()
                    var primValue = table10.getValue(it.toInt()).toString()
                    primValue = primValue.substring(1, primValue.length - 1)

                    Box(
                        modifier = Modifier
                            .padding(top = 3.dp, bottom = 3.dp)
                            .border(
                                1.dp,
                                color = Color.White,
                                shape = RoundedCornerShape(5.dp)
                            )
                    ) {
                        Text(primValue,
                            modifier = Modifier
                                .padding(5.dp)
                        )
                    }
                }


            }

            Text("руководитель:$rukov / производитель:$proizv", fontSize = 12.sp)


        }
    }


}

@Composable
fun ShowScheduleRandom(day: Int, settingsViewModel: SettingsViewModel) {

    // current date
    var today = day


    var schedule = mainTable[today]

    var jobs = mutableListOf<List<String>>()
    schedule?.forEach { it ->
        jobs.add(it)
    }

    Text(
        "График на $day число",
        modifier = Modifier
            .padding(top = 90.dp, bottom = 40.dp, start = 50.dp),
        fontSize = 22.sp,
        color = Color.White
    )


    LazyColumn(
        modifier = Modifier
            .padding(top = 120.dp, bottom = 40.dp)
    ) {

        items(jobs.size) { j ->

            var numberOfTable = jobs[j][0].toInt()
            var itemInTable = jobs[j][1].toInt()
            var value = jobs[j][2]
            var dayOrNight = jobs[j][3]

            var table: Map<Int, List<String>> = when (numberOfTable) {
                1 -> table1
                2 -> table2
                3 -> table3
                4 -> table4
                5 -> table5
                6 -> table6
                7 -> table7
                8 -> table8
                9 -> table9
                10 -> table10
                else -> {
                    mapOf<Int, List<String>>()
                }
            }

            var categoryOfJob = table[0]?.get(0).toString()
            var job = table[itemInTable]?.get(0)
            var proizv = table[itemInTable]?.get(1)
            var rukov = table[itemInTable]?.get(2)
            var prim = table[itemInTable]?.get(3)


            Job(
                categoryOfJob, job.toString(), value, dayOrNight, rukov.toString(),
                proizv.toString(), prim.toString()
            )
        }
    }
}


fun todayMyCrewWorkIn(settingsViewModel: SettingsViewModel) {
    var crew = settingsViewModel.crew

    var mainDate = LocalDateTime.of(2025, 1, 1, 0, 0)
    when (settingsViewModel.crew) {
        "А" -> mainDate = settingsViewModel.mainDateA
        "Б" -> mainDate = settingsViewModel.mainDateB
        "В" -> mainDate = settingsViewModel.mainDateC
        "Г" -> mainDate = settingsViewModel.mainDateD
    }

    // kolichestvo dney mejdu nachalom otscheta i segodneshnim dnem
    var daysBetweenMainDateAndToday: Long =
        ChronoUnit.DAYS.between(mainDate, LocalDateTime.now().plusDays(1)).toLong()

    var ostatotOtDeleniya = daysBetweenMainDateAndToday % 4
    // 0 выходной
    // 1 day
    // 2 night
    // 3 отсыпной
    settingsViewModel.todayMyCrewWorkIn = when (ostatotOtDeleniya.toInt()) {
        0 -> "выходной"
        1 -> "day"
        2 -> "night"
        3 -> "отсыпной"
        else -> ""
    }.toString()

}


//Box(
//modifier = Modifier
//.padding(5.dp)
//.border(
//width = 1.dp,
//color = Color(0xFF424242),
//shape = RoundedCornerShape(5.dp)
//)
//.fillMaxWidth()
//.height(200.dp)
//.clip(shape = RoundedCornerShape(5.dp))
//.background(Color(0xFF8B8D8D))
//) {
//
//
//    if (dayOrNight == "d") {
//        Row(
//            modifier = Modifier
//                .padding(top = 5.dp, start = 5.dp),
//            horizontalArrangement = Arrangement.End
//        ) {
//            Icon(
//                Icons.Default.WbSunny,
//                tint = Color.Yellow,
//                contentDescription = ""
//            )
//        }
//
//    }
//    if (dayOrNight == "n") {
//        Row(
//            modifier = Modifier
//                .padding(top = 5.dp, start = 5.dp),
//            horizontalArrangement = Arrangement.End
//        ) {
//            Icon(
//                Icons.Default.DarkMode,
//                tint = Color.Black,
//                contentDescription = ""
//            )
//        }
//    }
//    if (dayOrNight == "dn") {
//        Row(
//            modifier = Modifier
//                .padding(top = 5.dp, start = 5.dp),
//            horizontalArrangement = Arrangement.End
//        ) {
//            Icon(
//                Icons.Default.WbSunny,
//                tint = Color.Yellow,
//                contentDescription = ""
//            )
//            Icon(
//                Icons.Default.DarkMode,
//                tint = Color.Black,
//                contentDescription = ""
//            )
//        }
//    }
//
////        ////////////////////////////////////////////////
////
//    val textMeasurer = rememberTextMeasurer()
//    val annotatedText = buildAnnotatedString {
//        // category
//        withStyle(
//            style = SpanStyle(
//                fontSize = 14.sp,
//                fontWeight = FontWeight.Normal,
//                color = Color(0xFF000000)
//            )
//        ) { append(category) }
//        withStyle(
//            style = SpanStyle(
//                fontSize = 15.sp,
//                fontWeight = FontWeight.Normal,
//                color = Color.DarkGray
//            )
//        ) { append("\n") }
//
//        // job
//        withStyle(
//            style = SpanStyle(
//                fontSize = 20.sp,
//                fontWeight = FontWeight.Normal,
//                color = Color.Blue
//            )
//        ) { append(job) }
//
//        // -
//        if (value.isNotEmpty()) {
//            withStyle(
//                style = SpanStyle(
//                    fontSize = 20.sp,
//                    fontWeight = FontWeight.Normal,
//                    color = Color.Black
//                )
//            ) { append(" - ") }
//        }
//
//        // value
//        withStyle(
//            style = SpanStyle(
//                fontSize = 20.sp,
//                fontWeight = FontWeight.Normal,
//                color = Color.White
//            )
//        ) { append(value) }
//
//        // prim
//        if (prim.isNotEmpty()) {
//            withStyle(
//                style = SpanStyle(
//                    fontSize = 14.sp,
//                    fontWeight = FontWeight.Normal,
//                    color = Color.DarkGray
//                )
//            ) { append("\nприм:$prim") }
//        }
//
//        // rukov
//        if (prim.isNotEmpty()) {
//            withStyle(
//                style = SpanStyle(
//                    fontSize = 12.sp,
//                    fontWeight = FontWeight.Normal,
//                    color = Color.DarkGray
//                )
//            ) { append("\n\nруководитель:$rukov / производитель:$proizv") }
//        }
//    }
//
//    Canvas(
//        modifier = Modifier
//            .padding(start = 4.dp, top = 30.dp, end = 4.dp)
//            .fillMaxSize()
//    ) {
//
//        drawText(textMeasurer, annotatedText)
//    }
//
//
//}