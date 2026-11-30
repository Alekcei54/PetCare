package ua.khai.petcare.ui.onboarding

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import ua.khai.petcare.R
import ua.khai.petcare.data.UserPreferences
import ua.khai.petcare.databinding.ActivityOnboardingBinding
import ua.khai.petcare.ui.auth.SignInActivity
import ua.khai.petcare.ui.common.applySystemBarsPadding

/**
 * Onboarding: три слайди у ViewPager2. Кнопка Next гортає слайди,
 * на останньому вона стає Get started і завершує Onboarding.
 */
class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    private val pages = listOf(
        OnboardingPage(R.drawable.img_onboarding_1, R.string.onboarding_title_1, R.string.onboarding_text_1),
        OnboardingPage(R.drawable.img_onboarding_2, R.string.onboarding_title_2, R.string.onboarding_text_2),
        OnboardingPage(R.drawable.img_onboarding_3, R.string.onboarding_title_3, R.string.onboarding_text_3)
    )

    private val isLastPage: Boolean
        get() = binding.viewPager.currentItem == pages.lastIndex

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        binding.viewPager.adapter = OnboardingAdapter(pages)
        createDots()

        // При кожній зміні слайда оновлюємо точки і текст кнопки (Next / Get started)
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateDots(position)
                binding.btnNext.setText(if (isLastPage) R.string.get_started else R.string.next)
            }
        })

        binding.btnNext.setOnClickListener {
            if (isLastPage) {
                finishOnboarding()
            } else {
                binding.viewPager.currentItem += 1
            }
        }
        binding.tvSignIn.setOnClickListener { finishOnboarding() }
    }

    /** Запам'ятовуємо, що Onboarding переглянуто, і переходимо на Sign In. */
    private fun finishOnboarding() {
        UserPreferences(this).isOnboardingSeen = true
        startActivity(Intent(this, SignInActivity::class.java))
        finish()
    }

    private fun createDots() {
        val size = resources.getDimensionPixelSize(R.dimen.dot_size)
        repeat(pages.size) {
            val dot = View(this)
            dot.layoutParams = LinearLayout.LayoutParams(size, size).apply { marginStart = size / 2; marginEnd = size / 2 }
            binding.dots.addView(dot)
        }
        updateDots(0)
    }

    /** Активна точка - довга помаранчева, інші - маленькі сірі кружечки. */
    private fun updateDots(selected: Int) {
        val size = resources.getDimensionPixelSize(R.dimen.dot_size)
        for (i in 0 until binding.dots.childCount) {
            val dot = binding.dots.getChildAt(i)
            val active = i == selected
            dot.setBackgroundResource(if (active) R.drawable.dot_active else R.drawable.dot_inactive)
            dot.layoutParams = dot.layoutParams.apply { width = if (active) size * 3 else size }
        }
    }
}
