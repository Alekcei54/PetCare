package ua.khai.petcare.ui.auth

import android.util.Patterns

/** Правила перевірки полів реєстрації з вимог до лабораторної роботи. */
object AuthValidator {

    /** Ім'я: не порожнє, лише великі та малі літери; слова розділяє один пробіл. */
    private val NAME_REGEX = Regex("^\\p{L}+( \\p{L}+)*$")

    fun isValidName(name: String): Boolean = NAME_REGEX.matches(name.trim())

    /** Email: не порожній, містить @ і відповідає стандартному шаблону адреси. */
    fun isValidEmail(email: String): Boolean {
        val value = email.trim()
        return value.isNotEmpty() && value.contains('@') &&
            Patterns.EMAIL_ADDRESS.matcher(value).matches()
    }

    /** Пароль: мінімум 6 символів. */
    fun isValidPassword(password: String): Boolean = password.length >= MIN_PASSWORD_LENGTH

    const val MIN_PASSWORD_LENGTH = 6
}
