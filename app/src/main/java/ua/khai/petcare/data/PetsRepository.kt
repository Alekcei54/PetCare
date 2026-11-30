package ua.khai.petcare.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Репозиторій улюбленців - єдине джерело даних для екранів My pets і Add pet detail.
 * Тримає список у StateFlow і зберігає кожну зміну через PetsStorage.
 */
class PetsRepository(private val storage: PetsStorage) {

    private val _pets = MutableStateFlow(storage.load() ?: listOf(DEFAULT_PET))
    val pets: StateFlow<List<Pet>> = _pets.asStateFlow()

    /** Наступний вільний id для нової тварини. */
    fun nextId(): Long = (_pets.value.maxOfOrNull { it.id } ?: 0) + 1

    /** Додає улюбленця в кінець списку і зберігає список. */
    fun addPet(pet: Pet) {
        _pets.update { it + pet }
        storage.save(_pets.value)
    }

    private companion object {
        val DEFAULT_PET = Pet(1, "Troy", "Toy terrier", photoRes = PetsStorage.SAMPLE_PHOTO,
            species = "Dog", gender = Pet.Gender.MALE, birthDate = "Feb 25, 2018")
    }
}
