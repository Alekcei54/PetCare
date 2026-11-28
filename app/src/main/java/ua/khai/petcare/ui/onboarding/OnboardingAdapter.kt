package ua.khai.petcare.ui.onboarding

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ua.khai.petcare.databinding.ItemOnboardingPageBinding

/**
 * Адаптер для ViewPager2. ViewPager2 побудований на RecyclerView,
 * тому адаптер - звичайний RecyclerView.Adapter: одна сторінка = один ViewHolder.
 */
class OnboardingAdapter(
    private val pages: List<OnboardingPage>
) : RecyclerView.Adapter<OnboardingAdapter.PageViewHolder>() {

    class PageViewHolder(val binding: ItemOnboardingPageBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageViewHolder {
        val binding = ItemOnboardingPageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PageViewHolder, position: Int) {
        val page = pages[position]
        with(holder.binding) {
            ivImage.setImageResource(page.image)
            tvTitle.setText(page.title)
            tvText.setText(page.text)
        }
    }

    override fun getItemCount(): Int = pages.size
}
