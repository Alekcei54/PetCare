package ua.khai.petcare.ui.pets

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.launch
import ua.khai.petcare.R
import ua.khai.petcare.databinding.ActivityMyPetsBinding
import ua.khai.petcare.ui.common.applySystemBarsPadding

/** My pets: список улюбленців у вигляді карток. Дані приходять з PetsViewModel. */
class MyPetsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyPetsBinding
    private val viewModel: PetsViewModel by viewModels { PetsViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivityMyPetsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        val adapter = PetsAdapter(onEdit = {
            Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show()
        })
        binding.rvPets.layoutManager = LinearLayoutManager(this)
        binding.rvPets.adapter = adapter

        // Кожна зміна StateFlow у репозиторії потрапляє в адаптер
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.pets.collect { pets ->
                    val added = pets.size > adapter.itemCount && adapter.itemCount > 0
                    adapter.submitList(pets) {
                        if (added) binding.rvPets.smoothScrollToPosition(pets.lastIndex)
                    }
                }
            }
        }

        binding.btnBack.setOnClickListener { finish() }
        // Нова тварина додається на окремому екрані Add pet detail
        binding.btnAdd.setOnClickListener { openAddPet() }
        binding.btnAddAnother.setOnClickListener { openAddPet() }
    }

    private fun openAddPet() {
        startActivity(Intent(this, AddPetActivity::class.java))
    }
}
