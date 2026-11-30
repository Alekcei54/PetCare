package ua.khai.petcare.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ua.khai.petcare.R

/**
 * Репозиторій улюбленців - єдине джерело даних для екрана My pets.
 * Зберігає список у пам'яті і віддає його назовні як StateFlow.
 */
class PetsRepository {

    private val _pets = MutableStateFlow(listOf(Pet(1, "Troy", "Toy terrier", R.drawable.img_pet_troy)))
    val pets: StateFlow<List<Pet>> = _pets.asStateFlow()

    /** Тестові дані для кнопки "Add another pet" (за умовою їх можна захардкодити). */
    private val samples = listOf(
        "Bella" to "Golden retriever",
        "Max" to "Beagle",
        "Luna" to "British shorthair",
        "Charlie" to "Labrador"
    )

    /** Додає наступну тестову тварину в кінець списку. */
    fun addSamplePet() {
        _pets.update { current ->
            val (name, breed) = samples[(current.size - 1) % samples.size]
            current + Pet(id = (current.maxOfOrNull { it.id } ?: 0) + 1, name = name, breed = breed)
        }
    }
}
