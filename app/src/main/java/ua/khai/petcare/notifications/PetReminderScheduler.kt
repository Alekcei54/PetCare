package ua.khai.petcare.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.content.edit
import java.util.Calendar

/**
 * Планування нагадування через AlarmManager: раз на місяць (1-го числа о 12:00)
 * або через добу, якщо користувач натиснув "Maybe later".
 * Будильник один (той самий PendingIntent), тому нове планування замінює попереднє.
 */
class PetReminderScheduler(private val context: Context) {

    private val alarmManager = context.getSystemService(AlarmManager::class.java)
    private val prefs = context.getSharedPreferences("reminder_prefs", Context.MODE_PRIVATE)

    /** Час наступного показу (мс) або 0, якщо ще не плановано. */
    val nextTriggerTime: Long
        get() = prefs.getLong(KEY_NEXT_TRIGGER, 0L)

    /**
     * Викликається при кожному запуску застосунку і після перезавантаження телефона:
     * будильники AlarmManager губляться після перезавантаження або примусової зупинки.
     */
    fun ensureScheduled(now: Long = System.currentTimeMillis()) {
        val saved = nextTriggerTime
        schedule(if (saved > now) saved else nextMonthly(now))
    }

    /** Після показу повідомлення - наступне через місяць. */
    fun scheduleNextMonth(now: Long = System.currentTimeMillis()) = schedule(nextMonthly(now))

    /** "Maybe later": показати знову через 1 добу від моменту натискання. */
    fun postponeOneDay(now: Long = System.currentTimeMillis()) = schedule(now + DAY_MS)

    private fun schedule(triggerAt: Long) {
        val intent = Intent(context, PetReminderReceiver::class.java).setAction(PetReminderReceiver.ACTION_SHOW)
        val pending = PendingIntent.getBroadcast(
            context, REQUEST_SHOW, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        // RTC_WAKEUP - час за годинником телефона; телефон прокидається, якщо спить.
        // Точний будильник - лише якщо користувач дозволив "Alarms & reminders" (Android 12+),
        // інакше будильник з вікном 15 хвилин, який дозволу не потребує
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()) {
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pending)
        } else {
            alarmManager.setWindow(AlarmManager.RTC_WAKEUP, triggerAt, WINDOW_MS, pending)
        }
        prefs.edit { putLong(KEY_NEXT_TRIGGER, triggerAt) }
    }

    companion object {
        private const val KEY_NEXT_TRIGGER = "next_trigger"
        private const val REQUEST_SHOW = 10
        private const val DAY_MS = 24L * 60 * 60 * 1000
        private const val WINDOW_MS = 15L * 60 * 1000

        /** Найближче 1-ше число місяця о 12:00, яке ще не настало. */
        fun nextMonthly(now: Long): Long {
            val calendar = Calendar.getInstance().apply {
                timeInMillis = now
                set(Calendar.DAY_OF_MONTH, 1)
                set(Calendar.HOUR_OF_DAY, 12)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            if (calendar.timeInMillis <= now) calendar.add(Calendar.MONTH, 1)
            return calendar.timeInMillis
        }
    }
}
