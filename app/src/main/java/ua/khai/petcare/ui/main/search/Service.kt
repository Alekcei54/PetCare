package ua.khai.petcare.ui.main.search

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/** Послуга на головному екрані: іконка і назва. */
data class Service(
    @DrawableRes val icon: Int,
    @StringRes val title: Int
)
