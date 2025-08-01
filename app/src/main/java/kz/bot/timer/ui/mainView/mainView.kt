package kz.bot.timer.ui.mainView

import android.annotation.SuppressLint
import android.app.NotificationManager
import android.content.Context
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import kz.bot.timer.ui.mainView.calendar.ShowCalendar
import kz.bot.timer.ui.mainView.topRow.ShowTopRow
import kz.bot.timer.ui.settings.SettingsViewModel
import kz.bot.timer.ui.settings.ShowSetting
import kz.bot.timer.ui.mainView.pumps.ShowPumps
import kz.bot.timer.ui.mainView.schedule.ShowScheduleRandom
import kz.bot.timer.ui.mainView.schedule.ShowScheduleToday


@SuppressLint("MissingPermission")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MainView(
    context: Context,
    notificationManager: NotificationManager,
    channelId: String,
    settingsViewModel: SettingsViewModel
) {
    // mainBox
    Box() {
        settingsViewModel.crew

        // top row
        ShowTopRow(context, notificationManager, channelId, settingsViewModel)

        // show scheduleToday
        if (settingsViewModel.showScheduleToday) {
            ShowScheduleToday(settingsViewModel)
        }

        // show scheduleRandom
        if (settingsViewModel.showScheduleRandom) {
            ShowScheduleRandom(settingsViewModel.randomDay,settingsViewModel)
        }

        // show calendar
        if (settingsViewModel.showCalendar) {
            ShowCalendar(settingsViewModel)
        }

        // Pumps
        if (settingsViewModel.showPumps) {
            ShowPumps(settingsViewModel)
        }

        // overlay for Settings
        if (settingsViewModel.showSettings) {
            ShowSetting(settingsViewModel)
        }
    }
}

