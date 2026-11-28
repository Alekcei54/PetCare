package ua.khai.petcare.ui.splash

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import ua.khai.petcare.databinding.ActivitySplashBinding

/**
 * Splash Screen - екран, який відображається одразу після запуску застосунку.
 * Розмітка описана в activity_splash.xml: градієнтний фон і доріжка з лап.
 */
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // Градієнт заходить під системні панелі, як у дизайні; значки панелі світлі
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
