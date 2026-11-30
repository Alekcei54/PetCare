package ua.khai.petcare.ui.common

import android.app.Activity
import android.content.Intent
import android.view.View
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import ua.khai.petcare.R

/** Кнопка ще не має функції: показуємо "Coming soon" і робимо її неактивною. */
fun View.disableWithComingSoon() {
    Toast.makeText(context, R.string.coming_soon, Toast.LENGTH_SHORT).show()
    isEnabled = false
    // MaterialButton сама сіріє, а для ImageButton неактивний стан показуємо прозорістю
    if (this !is MaterialButton) alpha = 0.4f
}

/** Відкриває екран як новий стек: попередні екрани (Welcome, Sign In ...) закриваються. */
fun Activity.openAsNewTask(target: Class<out Activity>) {
    startActivity(
        Intent(this, target).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
    )
}
