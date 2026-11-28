package ua.khai.petcare

import android.app.Application
import ua.khai.petcare.data.PetsRepository

/**
 * Клас застосунку. Живе весь час, поки працює процес, тому тримає
 * спільні об'єкти шару даних (один репозиторій на весь застосунок).
 */
class PetCareApp : Application() {
    val petsRepository: PetsRepository by lazy { PetsRepository() }
}
