package kz.bot.timer.ui.settings

import android.annotation.SuppressLint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.bot.timer.pathToSource
import java.io.File

@SuppressLint("ConfigurationScreenWidthHeight")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ShowSetting(settingsViewModel: SettingsViewModel) {


    Box(
        modifier = Modifier
            .padding(top = 90.dp)
            .height(255.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(5.dp))
            .border(width = 1.dp, color = Color(0xFFFFFFFF), shape = RoundedCornerShape(5.dp))
            .background(color = Color.Gray)

    ) {

        LazyColumn(
            modifier = Modifier
                .padding(5.dp)

        ) {
            item {

                Box(
                    modifier = Modifier

                ) {
                    Row(
                        modifier = Modifier
                            .padding(top = 10.dp, end = 40.dp)
                            .fillMaxWidth(),

                        horizontalArrangement = Arrangement.SpaceBetween

                    ) {

                        settingsViewModel.crew

                        Text(
                            "смена:",
                            fontSize = 18.sp
                        )

                        // A
                        if (settingsViewModel.crew == "А") {
                            Box(
                                modifier = Modifier
                                    .size(25.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .background(Color.Transparent)
                                ) {
                                    drawCircle(
                                        color = Color.DarkGray,
                                        center = center,
                                        radius = 12.5.dp.toPx()
                                    )
                                }

                                Text(
                                    "А",
                                    fontSize = 18.sp,
                                    color = Color.White
                                )

                            }
                        } else {
                            Text(
                                "A",
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .combinedClickable(
                                        onClick = {},
                                        onLongClick = {
                                            settingsViewModel.crew = "А"
                                            settingsViewModel.showSettings = false
                                            File("$pathToSource/settings").writeText("crew-A")
                                        }
                                    )
                                    .background(settingsViewModel.getCrewColor("А"))
                            )
                        }

                        if (settingsViewModel.crew == "Б") {
                            Box(
                                modifier = Modifier
                                    .size(25.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .background(Color.Transparent)
                                ) {
                                    drawCircle(
                                        color = Color.DarkGray,
                                        center = center,
                                        radius = 12.5.dp.toPx()
                                    )
                                }

                                Text(
                                    "Б",
                                    fontSize = 18.sp,
                                    color = Color.White
                                )

                            }
                        } else {
                            Text(
                                "Б",
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .combinedClickable(
                                        onClick = {},
                                        onLongClick = {
                                            settingsViewModel.crew = "Б"
                                            settingsViewModel.showSettings = false
                                            File("$pathToSource/settings").writeText("crew-B")
                                        }
                                    )
                                    .background(settingsViewModel.getCrewColor("Б"))
                            )
                        }


                        if (settingsViewModel.crew == "В") {
                            Box(
                                modifier = Modifier
                                    .size(25.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .background(Color.Transparent)
                                ) {
                                    drawCircle(
                                        color = Color.DarkGray,
                                        center = center,
                                        radius = 12.5.dp.toPx()
                                    )
                                }

                                Text(
                                    "В",
                                    fontSize = 18.sp,
                                    color = Color.White
                                )

                            }
                        } else {
                            Text(
                                "В",
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .combinedClickable(
                                        onClick = {},
                                        onLongClick = {
                                            settingsViewModel.crew = "В"
                                            settingsViewModel.showSettings = false
                                            File("$pathToSource/settings").writeText("crew-C")
                                        }
                                    )
                                    .background(settingsViewModel.getCrewColor("В"))
                            )
                        }
                        if (settingsViewModel.crew == "Г") {
                            Box(
                                modifier = Modifier
                                    .size(25.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .background(Color.Transparent)
                                ) {
                                    drawCircle(
                                        color = Color.DarkGray,
                                        center = center,
                                        radius = 12.5.dp.toPx()
                                    )
                                }

                                Text(
                                    "Г",
                                    fontSize = 18.sp,
                                    color = Color.White
                                )

                            }
                        } else {
                            Text(
                                "Г",
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .combinedClickable(
                                        onClick = {},
                                        onLongClick = {
                                            settingsViewModel.crew = "Г"
                                            settingsViewModel.showSettings = false
                                            File("$pathToSource/settings").writeText("crew-D")
                                        }
                                    )
                                    .background(settingsViewModel.getCrewColor("Г"))
                            )
                        }
                    }
                }
            }
            item {
                Button(
                    onClick = {
                        if (settingsViewModel.showPumps == false) {
                            settingsViewModel.showPumps = true
                            settingsViewModel.showSettings = false
                            settingsViewModel.showCalendar = false
                            settingsViewModel.showScheduleToday = false
                            settingsViewModel.showScheduleRandom = false
                        }else{
                            settingsViewModel.showPumps = false
                            settingsViewModel.showSettings = false
                            settingsViewModel.showCalendar = false
                            settingsViewModel.showScheduleToday = true
                            settingsViewModel.showScheduleRandom = false
                        }
                    },
                    shape = RoundedCornerShape(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color(0xFF3F51B5)
                    ),
                    modifier = Modifier
                        .padding(top = 15.dp)
                ) {
                    Text("Уставки насосов")
                }
            }
        }
    }

}