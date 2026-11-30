package ua.khai.petcare.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.TaskStackBuilder
import androidx.core.content.ContextCompat
import ua.khai.petcare.R
import ua.khai.petcare.ui.main.MainActivity
import ua.khai.petcare.ui.pets.AddPetActivity
import ua.khai.petcare.ui.pets.MyPetsActivity

/** Канал і повідомлення "Add your pet details" через системний NotificationManager. */
object NotificationHelper {

    const val CHANNEL_ID = "pet_reminders"
    const val NOTIFICATION_ID = 100

    private const val REQUEST_OPEN = 1
    private const val REQUEST_LATER = 2

    /** Канал повідомлень (обов'язковий з Android 8). Повторне створення нічого не змінює. */
    fun createChannel(context: Context) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.channel_reminders),
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply { description = context.getString(R.string.channel_reminders_description) }
        context.getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    fun showAddPetReminder(context: Context) {
        // З Android 13 показ повідомлень потребує дозволу POST_NOTIFICATIONS
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) return

        // "Let's do it": відкрити Add pet detail; під ним у стеку будуть головний екран і My pets
        val openIntent = TaskStackBuilder.create(context)
            .addNextIntent(Intent(context, MainActivity::class.java))
            .addNextIntent(Intent(context, MyPetsActivity::class.java))
            .addNextIntent(
                Intent(context, AddPetActivity::class.java).putExtra(AddPetActivity.EXTRA_FROM_NOTIFICATION, true)
            )
            .getPendingIntent(REQUEST_OPEN, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

        // "Maybe later": широкомовне повідомлення нашому BroadcastReceiver
        val laterIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_LATER,
            Intent(context, PetReminderReceiver::class.java).setAction(PetReminderReceiver.ACTION_LATER),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val text = context.getString(R.string.reminder_text)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_paw)
            .setColor(ContextCompat.getColor(context, R.color.primary))
            .setContentTitle(context.getString(R.string.reminder_title))
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setContentIntent(openIntent)
            .setAutoCancel(true)
            .addAction(0, context.getString(R.string.reminder_lets_do_it), openIntent)
            .addAction(0, context.getString(R.string.reminder_maybe_later), laterIntent)
            .build()

        context.getSystemService(NotificationManager::class.java).notify(NOTIFICATION_ID, notification)
    }

    fun cancel(context: Context) {
        context.getSystemService(NotificationManager::class.java).cancel(NOTIFICATION_ID)
    }
}
