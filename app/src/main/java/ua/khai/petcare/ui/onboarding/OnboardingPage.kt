package ua.khai.petcare.ui.onboarding

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/** Дані одного слайда Onboarding. */
data class OnboardingPage(
    @DrawableRes val image: Int,
    @StringRes val title: Int,
    @StringRes val text: Int
)
