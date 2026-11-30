package ua.khai.petcare.data

import android.content.Context
import androidx.core.content.edit
import java.security.MessageDigest

/**
 * Локальне сховище облікового запису на базі SharedPreferences.
 * Дані лежать у файлі /data/data/ua.khai.petcare/shared_prefs/user_prefs.xml.
 */
class UserPreferences(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    /** Чи авторизувався користувач (прапорець ставиться після Sign Up або Sign In). */
    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_LOGGED_IN, false)
        set(value) = prefs.edit { putBoolean(KEY_LOGGED_IN, value) }

    /** Чи переглянув користувач Onboarding (показується лише один раз). */
    var isOnboardingSeen: Boolean
        get() = prefs.getBoolean(KEY_ONBOARDING_SEEN, false)
        set(value) = prefs.edit { putBoolean(KEY_ONBOARDING_SEEN, value) }

    /** Зберігає новий обліковий запис (попередній, якщо був, замінюється). */
    fun saveUser(fullName: String, email: String, password: String) {
        prefs.edit {
            putString(KEY_FULL_NAME, fullName.trim())
            putString(KEY_EMAIL, email.trim().lowercase())
            putString(KEY_PASSWORD_HASH, hash(password))
        }
    }

    /** Повертає збережений обліковий запис або null, якщо реєстрації ще не було. */
    fun getUser(): User? {
        val email = prefs.getString(KEY_EMAIL, null) ?: return null
        return User(
            fullName = prefs.getString(KEY_FULL_NAME, "").orEmpty(),
            email = email,
            passwordHash = prefs.getString(KEY_PASSWORD_HASH, "").orEmpty()
        )
    }

    /** Перевіряє пару email + пароль зі збереженим обліковим записом. */
    fun checkCredentials(email: String, password: String): Boolean {
        val user = getUser() ?: return false
        return user.email == email.trim().lowercase() && user.passwordHash == hash(password)
    }

    fun logout() {
        isLoggedIn = false
    }

    private fun hash(text: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest(text.toByteArray())
            .joinToString("") { "%02x".format(it) }

    private companion object {
        const val PREFS_NAME = "user_prefs"
        const val KEY_FULL_NAME = "full_name"
        const val KEY_EMAIL = "email"
        const val KEY_PASSWORD_HASH = "password_hash"
        const val KEY_LOGGED_IN = "logged_in"
        const val KEY_ONBOARDING_SEEN = "onboarding_seen"
    }
}
