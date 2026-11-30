package ua.khai.petcare.ui.main

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import ua.khai.petcare.R
import ua.khai.petcare.data.UserPreferences
import ua.khai.petcare.databinding.ActivityMainBinding
import ua.khai.petcare.ui.auth.WelcomeActivity
import ua.khai.petcare.ui.common.accentText
import ua.khai.petcare.ui.common.applySystemBarsPadding
import ua.khai.petcare.ui.common.openAsNewTask

/** Головний екран: вітання на ім'я користувача з облікового запису. */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        val prefs = UserPreferences(this)
        val firstName = prefs.getUser()?.fullName?.substringBefore(' ').orEmpty()
        binding.tvTitle.text = accentText(
            getString(R.string.home_title_start),
            getString(R.string.home_title_name, firstName),
            ContextCompat.getColor(this, R.color.accent_yellow)
        )

        binding.btnLogout.setOnClickListener {
            prefs.logout()
            openAsNewTask(WelcomeActivity::class.java)
        }
    }
}
