package ua.khai.petcare.ui.auth

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.widget.doAfterTextChanged
import ua.khai.petcare.R
import ua.khai.petcare.data.UserPreferences
import ua.khai.petcare.databinding.ActivitySignInBinding
import ua.khai.petcare.ui.common.accentText
import ua.khai.petcare.ui.common.applySystemBarsPadding
import ua.khai.petcare.ui.common.disableWithComingSoon
import ua.khai.petcare.ui.common.openAsNewTask
import ua.khai.petcare.ui.main.MainActivity

/** Sign In: перевірка email і пароля зі збереженими в SharedPreferences. */
class SignInActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignInBinding
    private lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.scroll.applySystemBarsPadding()
        userPreferences = UserPreferences(this)

        val primary = ContextCompat.getColor(this, R.color.primary)
        binding.tvRegistration.text = accentText(
            getString(R.string.no_account), getString(R.string.registration_link), primary
        )

        binding.tilEmail.isEndIconVisible = false
        binding.etEmail.doAfterTextChanged {
            binding.tilEmail.isEndIconVisible = AuthValidator.isValidEmail(it.toString())
        }

        binding.btnBack.setOnClickListener { finish() }
        binding.btnSignIn.setOnClickListener { signIn() }
        binding.tvForgot.setOnClickListener {
            Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show()
        }
        binding.btnFacebook.setOnClickListener { it.disableWithComingSoon() }
        binding.btnGoogle.setOnClickListener { it.disableWithComingSoon() }
        binding.tvRegistration.setOnClickListener {
            startActivity(Intent(this, RegistrationActivity::class.java))
            finish()
        }
    }

    private fun signIn() {
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()
        if (userPreferences.checkCredentials(email, password)) {
            userPreferences.isLoggedIn = true
            openAsNewTask(MainActivity::class.java)
        } else {
            Toast.makeText(this, R.string.error_credentials, Toast.LENGTH_SHORT).show()
        }
    }
}
