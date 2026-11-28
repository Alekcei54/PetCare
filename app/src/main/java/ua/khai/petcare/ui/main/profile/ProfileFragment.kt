package ua.khai.petcare.ui.main.profile

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import ua.khai.petcare.R
import ua.khai.petcare.data.UserPreferences
import ua.khai.petcare.databinding.FragmentProfileBinding
import ua.khai.petcare.ui.auth.WelcomeActivity
import ua.khai.petcare.ui.common.openAsNewTask

/** Фрагмент-заготовка вкладки Profile: назва посередині і кнопка виходу з облікового запису. */
class ProfileFragment : Fragment(R.layout.fragment_profile) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentProfileBinding.bind(view)
        binding.btnLogout.setOnClickListener {
            UserPreferences(requireContext()).logout()
            requireActivity().openAsNewTask(WelcomeActivity::class.java)
        }
    }
}
