package ua.khai.petcare.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** Після перезавантаження телефона заново планує нагадування (AlarmManager їх не зберігає). */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            PetReminderScheduler(context).ensureScheduled()
        }
    }
}
