package ua.khai.petcare.ui.main.profile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import ua.khai.petcare.R
import ua.khai.petcare.data.UserPreferences
import ua.khai.petcare.databinding.FragmentProfileBinding
import ua.khai.petcare.ui.auth.WelcomeActivity
import ua.khai.petcare.ui.common.applySystemBarsPadding
import ua.khai.petcare.ui.common.openAsNewTask
import ua.khai.petcare.ui.pets.MyPetsActivity

/** Вкладка Profile: дані користувача і меню профілю у RecyclerView. */
class ProfileFragment : Fragment(R.layout.fragment_profile) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentProfileBinding.bind(view)
        binding.header.applySystemBarsPadding(bottom = false)

        val prefs = UserPreferences(requireContext())
        binding.tvName.text = prefs.getUser()?.fullName

        // Пункти меню: RecyclerView з LinearLayoutManager (вертикальний список)
        binding.rvMenu.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMenu.adapter = ProfileMenuAdapter(ProfileMenuItem.entries) { item ->
            when (item) {
                ProfileMenuItem.MY_PETS -> startActivity(Intent(requireContext(), MyPetsActivity::class.java))
                ProfileMenuItem.SETTINGS -> confirmLogout(prefs)
                else -> comingSoon()
            }
        }
        binding.tvEdit.setOnClickListener { comingSoon() }
    }

    private fun confirmLogout(prefs: UserPreferences) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.settings)
            .setMessage(R.string.log_out_question)
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.log_out) { _, _ ->
                prefs.logout()
                requireActivity().openAsNewTask(WelcomeActivity::class.java)
            }
            .show()
    }

    private fun comingSoon() {
        Toast.makeText(requireContext(), R.string.coming_soon, Toast.LENGTH_SHORT).show()
    }
}
