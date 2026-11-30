package ua.khai.petcare.ui.auth

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import ua.khai.petcare.R
import ua.khai.petcare.databinding.ActivityWelcomeBinding
import ua.khai.petcare.ui.common.accentText
import ua.khai.petcare.ui.common.applySystemBarsPadding
import ua.khai.petcare.ui.common.disableWithComingSoon

/** Welcome: вибір способу входу (Facebook, Google, email) або перехід до Sign In. */
class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        val yellow = ContextCompat.getColor(this, R.color.accent_yellow)
        val white = ContextCompat.getColor(this, R.color.white)
        binding.tvTitle.text = accentText(
            getString(R.string.welcome_title_start), getString(R.string.welcome_title_accent), yellow, bold = false
        )
        binding.tvSignIn.text = accentText(
            getString(R.string.already_have_account), getString(R.string.sign_in_link), white
        )

        // Вхід через соцмережі ще не реалізовано: повідомлення і кнопка стає неактивною
        binding.btnFacebook.setOnClickListener { it.disableWithComingSoon() }
        binding.btnGoogle.setOnClickListener { it.disableWithComingSoon() }

        binding.btnRegister.setOnClickListener {
            startActivity(Intent(this, RegistrationActivity::class.java))
        }
        binding.tvSignIn.setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java))
        }
    }
}
