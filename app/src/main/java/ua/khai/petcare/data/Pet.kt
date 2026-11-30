package ua.khai.petcare.data

import androidx.annotation.DrawableRes

/**
 * Улюбленець користувача з усіма полями екрана Add pet detail.
 * Фото - або ресурс (тестова тварина), або шлях до файлу, вибраного користувачем.
 */
data class Pet(
    val id: Long,
    val name: String,
    val breed: String,
    @DrawableRes val photoRes: Int? = null,
    val photoPath: String? = null,
    val species: String = "",
    val size: String = "",
    val gender: Gender = Gender.MALE,
    val birthDate: String = "",
    val neutered: Boolean = false,
    val vaccinated: Boolean = false,
    val friendlyWithDogs: Boolean = false,
    val friendlyWithCats: Boolean = false,
    val friendlyWithKidsUnder10: Boolean = false,
    val friendlyWithKidsOver10: Boolean = false,
    val microchipped: Boolean = false,
    val purebred: Boolean = false,
    val nurseryName: String = ""
) {
    enum class Gender { MALE, FEMALE }
}
