package ua.khai.petcare.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import ua.khai.petcare.data.UserPreferences

/**
 * Приймач широкомовних повідомлень:
 * ACTION_SHOW - спрацював будильник AlarmManager, показуємо нагадування;
 * ACTION_LATER - натиснуто "Maybe later", ховаємо повідомлення і переносимо на добу.
 */
class PetReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val scheduler = PetReminderScheduler(context)
        when (intent.action) {
            ACTION_SHOW -> {
                // Нагадування має сенс лише для користувача, який увійшов у застосунок
                if (UserPreferences(context).isLoggedIn) NotificationHelper.showAddPetReminder(context)
                scheduler.scheduleNextMonth()
            }
            ACTION_LATER -> {
                NotificationHelper.cancel(context)
                scheduler.postponeOneDay()
            }
        }
    }

    companion object {
        const val ACTION_SHOW = "ua.khai.petcare.action.SHOW_PET_REMINDER"
        const val ACTION_LATER = "ua.khai.petcare.action.PET_REMINDER_LATER"
    }
}
