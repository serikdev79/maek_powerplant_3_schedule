package kz.bot.timer.ui.mainView.topRow

import android.app.NotificationManager
import android.content.Context
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.bot.timer.ui.settings.SettingsViewModel
import java.time.LocalDateTime
import java.time.Month

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ShowTopRow(
    context: Context,
    notificationManager: NotificationManager,
    channelId: String,
    settingsViewModel: SettingsViewModel
) {
    // this block for drawing Date as drawText()
    // get Date
    val x = LocalDateTime.now()
    var year = x.year
    var month = x.month

    var myMonth = when (month) {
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
    var day = x.dayOfMonth

    // end block

    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xff112233))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .width(screenWidth)
                .height(85.dp)
                .background(color = Color(0xFF293473)),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // day
            val canvasSize = 50.dp
            Box(
                modifier = Modifier
                    .padding(top = 30.dp, start = 5.dp)
                    .background(color = Color.Transparent)
                    .size(50.dp)
                    .combinedClickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {
                            if (settingsViewModel.showCalendar == false){
                                settingsViewModel.showCalendar = true

                                settingsViewModel.showPumps = false
                                settingsViewModel.showScheduleToday = false
                                settingsViewModel.showScheduleRandom = false
                            }else{
                                settingsViewModel.showCalendar = false
                                settingsViewModel.showPumps = false
                                settingsViewModel.showSettings = false
                                settingsViewModel.showScheduleToday = true
                            }

//                            sendNotificationPhone(context, notificationManager, channelId)
                        },
                        onLongClick = {}
                    ),
                contentAlignment = Alignment.Center

            ) {
                // circle
                Canvas(
                    modifier = Modifier
                        .size(canvasSize)
                        .background(Color.Transparent),

                    ) {
                    drawCircle(
                        color = Color(0xFF0461B4),
                        center = center,
                        radius = 25.dp.toPx()
                    )
                }
                // number
                Text(
                    day.toString(),
                    fontSize = 28.sp,
                    color = Color.White
                )

            }

            // month
            Text(
                myMonth,
                modifier = Modifier
                    .padding(start = 10.dp, top = 40.dp),
                fontSize = 24.sp,
                style = TextStyle(
                    color = Color(0xFF2196F3)
                )
            )

            // settings
            Box(
                modifier = Modifier
                    .padding(top = 30.dp)
//                    .background(color = Color.DarkGray)
            ) {
                settingsViewModel.crew

                Row(

                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        settingsViewModel.crew.toString(),
                        fontSize = 18.sp,
                        color = Color(0xFFFFFFFF)
                    )

                    IconButton(
                        onClick = {
                            if (settingsViewModel.showSettings == false) {
                                settingsViewModel.showSettings = true
                            } else {
                                settingsViewModel.showSettings = false
                            }
                        },
                    ) {
                        Icon(
                            Icons.Rounded.Settings,
                            contentDescription = "",
                            tint = Color.Gray
                        )
                    }
                }
            }
        }

    }
}
