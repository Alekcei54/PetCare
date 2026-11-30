package ua.khai.petcare.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.children
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.launch
import ua.khai.petcare.databinding.ActivitySplashBinding
import ua.khai.petcare.ui.auth.WelcomeActivity
import ua.khai.petcare.ui.main.MainActivity
import ua.khai.petcare.ui.onboarding.OnboardingActivity

/**
 * Splash Screen. Activity лише показує анімацію і виконує перехід,
 * а рішення "куди і коли" приймає SplashViewModel.
 */
@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val viewModel: SplashViewModel by viewModels { SplashViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        animatePaws()

        // Підписка на StateFlow лише поки екран видимий (STARTED)
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.destination.filterNotNull().collect { open(it) }
            }
        }
    }

    /** Лапи стартують прозорими і проявляються одна за одною. */
    private fun animatePaws() {
        val paws = binding.paws.children.toList()
        val step = SplashViewModel.SPLASH_DURATION_MS / (paws.size + 1)
        paws.forEachIndexed { index, paw ->
            paw.alpha = 0f
            paw.animate()
                .alpha(1f)
                .setStartDelay(step * index)
                .setDuration(step)
                .start()
        }
    }

    private fun open(destination: SplashViewModel.Destination) {
        val target = when (destination) {
            SplashViewModel.Destination.MAIN -> MainActivity::class.java
            SplashViewModel.Destination.ONBOARDING -> OnboardingActivity::class.java
            SplashViewModel.Destination.WELCOME -> WelcomeActivity::class.java
        }
        startActivity(Intent(this, target))
        finish()
    }
}
