package ua.khai.petcare

import android.app.Application
import ua.khai.petcare.data.PetsRepository
import ua.khai.petcare.data.PetsStorage
import ua.khai.petcare.notifications.NotificationHelper
import ua.khai.petcare.notifications.PetReminderScheduler

/**
 * Клас застосунку. Живе весь час, поки працює процес, тому тримає
 * спільні об'єкти шару даних (один репозиторій на весь застосунок).
 */
class PetCareApp : Application() {

    val petsRepository: PetsRepository by lazy { PetsRepository(PetsStorage(this)) }

    override fun onCreate() {
        super.onCreate()
        // Канал повідомлень і щомісячне нагадування (якщо ще не заплановане)
        NotificationHelper.createChannel(this)
        PetReminderScheduler(this).ensureScheduled()
    }
}
