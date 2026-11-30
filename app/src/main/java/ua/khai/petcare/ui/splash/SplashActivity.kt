package ua.khai.petcare.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.children
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ua.khai.petcare.data.UserPreferences
import ua.khai.petcare.databinding.ActivitySplashBinding
import ua.khai.petcare.ui.auth.WelcomeActivity
import ua.khai.petcare.ui.main.MainActivity
import ua.khai.petcare.ui.onboarding.OnboardingActivity

/**
 * Splash Screen: показується при кожному запуску протягом 1 секунди.
 * Лапи з'являються по черзі, після цього авторизований користувач
 * потрапляє на головний екран, новий - на Onboarding, інший - на Welcome.
 */
@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        animatePaws()

        // Корутина прив'язана до життєвого циклу: якщо екран закрили раніше, перехід скасується
        lifecycleScope.launch {
            delay(SPLASH_DURATION_MS)
            openNextScreen()
        }
    }

    /** Лапи стартують прозорими і проявляються одна за одною. */
    private fun animatePaws() {
        val paws = binding.paws.children.toList()
        val step = SPLASH_DURATION_MS / (paws.size + 1)
        paws.forEachIndexed { index, paw ->
            paw.alpha = 0f
            paw.animate()
                .alpha(1f)
                .setStartDelay(step * index)
                .setDuration(step)
                .start()
        }
    }

    private fun openNextScreen() {
        val prefs = UserPreferences(this)
        val target = when {
            prefs.isLoggedIn -> MainActivity::class.java
            !prefs.isOnboardingSeen -> OnboardingActivity::class.java
            else -> WelcomeActivity::class.java
        }
        startActivity(Intent(this, target))
        finish()
    }

    private companion object {
        const val SPLASH_DURATION_MS = 1000L
    }
}
