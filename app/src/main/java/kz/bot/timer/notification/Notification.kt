

package kz.bot.timer.notification

import android.Manifest
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.provider.CalendarContract.EXTRA_EVENT_ID
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import kz.bot.timer.MainActivity
import kz.bot.timer.R

var id = 0
fun sendNotificationPhone(
    context: Context,
    notificationManager: NotificationManager,
    channelId: String
) {
    val notificationBuilder =
        NotificationCompat
            .Builder(
                context,
                channelId
            )
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("My Notification")
            .setContentText("This is a sample notification")


    id++
    notificationManager.notify(id, notificationBuilder.build())
}










