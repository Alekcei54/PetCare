package ua.khai.petcare.data

import androidx.annotation.DrawableRes

/** Улюбленець користувача. photo = null - показується заглушка з лапою. */
data class Pet(
    val id: Long,
    val name: String,
    val breed: String,
    @DrawableRes val photo: Int? = null
)
