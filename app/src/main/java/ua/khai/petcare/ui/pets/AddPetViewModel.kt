package ua.khai.petcare.ui.pets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import ua.khai.petcare.PetCareApp
import ua.khai.petcare.data.Pet
import ua.khai.petcare.data.PetsRepository

/** ViewModel екрана Add pet detail: зберігає нового улюбленця через репозиторій. */
class AddPetViewModel(private val repository: PetsRepository) : ViewModel() {

    /** Шлях до вибраного фото (переживає поворот екрана разом з ViewModel). */
    var photoPath: String? = null

    /** Створює запис з даних форми і додає його до списку. */
    fun addPet(form: Pet): Pet {
        val pet = form.copy(id = repository.nextId(), photoPath = photoPath)
        repository.addPet(pet)
        return pet
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) as PetCareApp
                AddPetViewModel(app.petsRepository)
            }
        }
    }
}
