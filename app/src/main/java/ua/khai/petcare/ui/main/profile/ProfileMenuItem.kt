package ua.khai.petcare.ui.main.profile

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import ua.khai.petcare.R

/** Пункти меню профілю: іконка і назва кожного пункту. */
enum class ProfileMenuItem(@DrawableRes val icon: Int, @StringRes val title: Int) {
    MY_PETS(R.drawable.ic_menu_pets, R.string.my_pets),
    MY_FAVOURITES(R.drawable.ic_menu_favourites, R.string.my_favourites),
    ADD_PET_SERVICE(R.drawable.ic_menu_service, R.string.add_pet_service),
    INVITE_FRIENDS(R.drawable.ic_menu_invite, R.string.invite_friends),
    HELP(R.drawable.ic_menu_help, R.string.help),
    SETTINGS(R.drawable.ic_menu_settings, R.string.settings)
}
