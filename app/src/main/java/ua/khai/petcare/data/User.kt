package ua.khai.petcare.data

/** Обліковий запис користувача. Пароль зберігається лише у вигляді хешу SHA-256. */
data class User(
    val fullName: String,
    val email: String,
    val passwordHash: String
)
