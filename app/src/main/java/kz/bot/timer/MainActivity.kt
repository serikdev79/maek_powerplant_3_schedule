package kz.bot.timer

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.ActivityInfo
import android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import kz.bot.timer.ui.mainView.MainView
import kz.bot.timer.ui.settings.SettingsViewModel
import java.io.File
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

var pathToSource = ""
var crewName = ""

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // disable landscape orientation
        requestedOrientation = SCREEN_ORIENTATION_PORTRAIT

        //--
        var phoneNotificationManager =
            getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        val phoneChannelId = "Timer"
        val phoneChannelName = "Timer_notification_chanel"
        val importance = NotificationManager.IMPORTANCE_DEFAULT

        val channel = NotificationChannel(phoneChannelId, phoneChannelName, importance)

        phoneNotificationManager.createNotificationChannel(channel)
        //__


        // create settings file
        createFieSettings(this)

        var crew = File("$pathToSource/settings").readText().split("-")
        crewName = crew[1]

        //END_BLOCK




        enableEdgeToEdge()
        setContent {
            val context = applicationContext

            MainView(
                context,
                phoneNotificationManager,
                phoneChannelId,
                settingsViewModel = SettingsViewModel(),
            )
        }

    }

    private fun createFieSettings(context: Context) {
        pathToSource = context.filesDir.path + "/settings"
        if (File("$pathToSource/settings").exists()) {
            return
        }
        File(pathToSource).mkdirs()

        File("$pathToSource/settings").createNewFile()
        File("$pathToSource/settings").writeText("crew-B")
    }




}



