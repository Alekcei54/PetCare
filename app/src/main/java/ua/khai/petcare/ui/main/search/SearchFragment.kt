package ua.khai.petcare.ui.main.search

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import ua.khai.petcare.R
import ua.khai.petcare.data.UserPreferences
import ua.khai.petcare.databinding.FragmentSearchBinding
import ua.khai.petcare.ui.common.accentText
import ua.khai.petcare.ui.common.applySystemBarsPadding

/** Вкладка Search - головний екран: вітання на ім'я користувача і сітка послуг. */
class SearchFragment : Fragment(R.layout.fragment_search) {

    private val services = listOf(
        Service(R.drawable.ic_service_veterinary, R.string.service_veterinary),
        Service(R.drawable.ic_service_grooming, R.string.service_grooming),
        Service(R.drawable.ic_service_boarding, R.string.service_boarding),
        Service(R.drawable.ic_service_adoption, R.string.service_adoption),
        Service(R.drawable.ic_service_walking, R.string.service_walking),
        Service(R.drawable.ic_service_training, R.string.service_training),
        Service(R.drawable.ic_service_taxi, R.string.service_taxi),
        Service(R.drawable.ic_service_date, R.string.service_date),
        Service(R.drawable.ic_service_other, R.string.service_other)
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentSearchBinding.bind(view)
        binding.root.applySystemBarsPadding(bottom = false)

        val firstName = UserPreferences(requireContext()).getUser()?.fullName?.substringBefore(' ').orEmpty()
        binding.tvTitle.text = accentText(
            getString(R.string.home_title_start),
            getString(R.string.home_title_name, firstName),
            ContextCompat.getColor(requireContext(), R.color.accent_yellow)
        )

        binding.rvServices.layoutManager = GridLayoutManager(requireContext(), 3)
        binding.rvServices.adapter = ServiceAdapter(services) { service ->
            val text = getString(R.string.service_coming_soon, getString(service.title))
            Toast.makeText(requireContext(), text, Toast.LENGTH_SHORT).show()
        }
        binding.btnSearch.setOnClickListener {
            Toast.makeText(requireContext(), R.string.coming_soon, Toast.LENGTH_SHORT).show()
        }
    }
}
