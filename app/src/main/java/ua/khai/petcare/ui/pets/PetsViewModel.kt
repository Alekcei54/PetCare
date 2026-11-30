package ua.khai.petcare.ui.pets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.StateFlow
import ua.khai.petcare.PetCareApp
import ua.khai.petcare.data.Pet
import ua.khai.petcare.data.PetsRepository

/** ViewModel екрана My pets: передає список з репозиторію на UI через StateFlow. */
class PetsViewModel(private val repository: PetsRepository) : ViewModel() {

    val pets: StateFlow<List<Pet>> = repository.pets

    fun addAnotherPet() = repository.addSamplePet()

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) as PetCareApp
                PetsViewModel(app.petsRepository)
            }
        }
    }
}
