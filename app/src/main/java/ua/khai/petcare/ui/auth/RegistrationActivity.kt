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
import ua.khai.petcare.databinding.ActivityRegistrationBinding
import ua.khai.petcare.ui.common.accentText
import ua.khai.petcare.ui.common.applySystemBarsPadding
import ua.khai.petcare.ui.common.disableWithComingSoon
import ua.khai.petcare.ui.common.openAsNewTask
import ua.khai.petcare.ui.main.MainActivity

/** Registration: створення облікового запису, який зберігається в SharedPreferences. */
class RegistrationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationBinding
    private lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.scroll.applySystemBarsPadding()
        userPreferences = UserPreferences(this)

        val primary = ContextCompat.getColor(this, R.color.primary)
        binding.cbAgree.text = accentText(getString(R.string.agree_with), getString(R.string.the_rules), primary, bold = false)
        binding.tvSignIn.text = accentText(getString(R.string.already_have_account), getString(R.string.sign_in_link), primary)

        binding.btnBack.setOnClickListener { finish() }

        // Кнопка Sign Up активна лише тоді, коли стоїть позначка "I agree with the rules"
        binding.btnSignUp.isEnabled = binding.cbAgree.isChecked
        binding.cbAgree.setOnCheckedChangeListener { _, checked ->
            binding.btnSignUp.isEnabled = checked
        }

        // Зелена позначка біля поля, коли значення вже коректне
        binding.tilFullName.isEndIconVisible = false
        binding.tilEmail.isEndIconVisible = false
        binding.etFullName.doAfterTextChanged {
            binding.tilFullName.isEndIconVisible = AuthValidator.isValidName(it.toString())
        }
        binding.etEmail.doAfterTextChanged {
            binding.tilEmail.isEndIconVisible = AuthValidator.isValidEmail(it.toString())
        }

        binding.btnSignUp.setOnClickListener { signUp() }
        binding.btnFacebook.setOnClickListener { it.disableWithComingSoon() }
        binding.btnGoogle.setOnClickListener { it.disableWithComingSoon() }
        binding.tvSignIn.setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java))
            finish()
        }
    }

    private fun signUp() {
        val name = binding.etFullName.text.toString()
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()

        val valid = AuthValidator.isValidName(name) &&
            AuthValidator.isValidEmail(email) &&
            AuthValidator.isValidPassword(password)
        if (!valid) {
            Toast.makeText(this, R.string.error_incorrect_fields, Toast.LENGTH_SHORT).show()
            return
        }

        userPreferences.saveUser(name, email, password)
        userPreferences.isLoggedIn = true
        Toast.makeText(this, R.string.account_created, Toast.LENGTH_SHORT).show()
        openAsNewTask(MainActivity::class.java)
    }
}
