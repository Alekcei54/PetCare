package ua.khai.petcare.ui.pets

import android.app.DatePickerDialog
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ua.khai.petcare.R
import ua.khai.petcare.data.Pet
import ua.khai.petcare.databinding.ActivityAddPetBinding
import ua.khai.petcare.notifications.NotificationHelper
import ua.khai.petcare.ui.common.applySystemBarsPadding
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

/**
 * Add pet detail: користувач вносить усю інформацію про улюбленця.
 * Save показує діалог підтвердження; після "Yes" тварина додається в список My pets.
 */
class AddPetActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPetBinding
    private val viewModel: AddPetViewModel by viewModels { AddPetViewModel.Factory }
    private val dateFormat = SimpleDateFormat("MMM d, yyyy", Locale.US)

    // Системний вибір фото (Photo Picker): дозвіл на читання галереї не потрібен
    private val pickPhoto = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) savePhoto(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        binding = ActivityAddPetBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        // Екран відкрито з повідомлення "Let's do it": прибираємо повідомлення зі шторки
        if (intent.getBooleanExtra(EXTRA_FROM_NOTIFICATION, false)) NotificationHelper.cancel(this)

        viewModel.photoPath?.let { binding.ivPhoto.setImageURI(Uri.fromFile(File(it))) }

        binding.btnBack.setOnClickListener { finish() }
        binding.btnPhoto.setOnClickListener { choosePhoto() }
        binding.ivPhoto.setOnClickListener { choosePhoto() }
        binding.etBirth.setOnClickListener { chooseBirthDate() }
        binding.tilBirth.setEndIconOnClickListener { chooseBirthDate() }
        binding.etName.doAfterTextChanged { binding.tilName.error = null }

        listOf(binding.cardAddEvent, binding.cardMeasles, binding.cardRabies).forEach { card ->
            card.setOnClickListener { Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show() }
        }

        binding.tvSave.setOnClickListener { confirmSave() }
        binding.btnSave.setOnClickListener { confirmSave() }
    }

    private fun choosePhoto() {
        pickPhoto.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
    }

    /** Копіюємо вибране фото у внутрішню пам'ять застосунку, щоб воно не зникло. */
    private fun savePhoto(uri: Uri) {
        lifecycleScope.launch {
            val file = withContext(Dispatchers.IO) {
                val target = File(filesDir, "pet_photos").apply { mkdirs() }
                    .resolve("pet_${System.currentTimeMillis()}.jpg")
                contentResolver.openInputStream(uri)?.use { input ->
                    target.outputStream().use { output -> input.copyTo(output) }
                }
                target
            }
            viewModel.photoPath = file.absolutePath
            binding.ivPhoto.setImageURI(Uri.fromFile(file))
        }
    }

    private fun chooseBirthDate() {
        val calendar = Calendar.getInstance()
        DatePickerDialog(this, { _, year, month, day ->
            calendar.set(year, month, day)
            binding.etBirth.setText(dateFormat.format(calendar.time))
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
    }

    /** Ім'я обов'язкове; далі - діалог "Are you sure all data is correct?". */
    private fun confirmSave() {
        if (binding.etName.text.isNullOrBlank()) {
            binding.tilName.error = getString(R.string.error_pet_name)
            binding.scroll.smoothScrollTo(0, 0)
            return
        }
        MaterialAlertDialogBuilder(this)
            .setMessage(R.string.confirm_pet_data)
            .setNegativeButton(R.string.check_again, null)
            .setPositiveButton(R.string.yes) { _, _ -> savePet() }
            .show()
    }

    private fun savePet() {
        val pet = viewModel.addPet(readForm())
        Toast.makeText(this, getString(R.string.pet_added, pet.name), Toast.LENGTH_SHORT).show()
        finish()
    }

    /** Збирає значення всіх полів форми в об'єкт Pet (id і фото додає ViewModel). */
    private fun readForm() = with(binding) {
        Pet(
            id = 0,
            name = etName.text.toString().trim(),
            breed = etBreed.text.toString().trim(),
            species = etSpecies.text.toString(),
            size = etSize.text.toString(),
            gender = if (toggleGender.checkedButtonId == btnFemale.id) Pet.Gender.FEMALE else Pet.Gender.MALE,
            birthDate = etBirth.text.toString(),
            neutered = swNeutered.isChecked,
            vaccinated = swVaccinated.isChecked,
            friendlyWithDogs = swFriendlyDogs.isChecked,
            friendlyWithCats = swFriendlyCats.isChecked,
            friendlyWithKidsUnder10 = swKidsUnder10.isChecked,
            friendlyWithKidsOver10 = swKidsOver10.isChecked,
            microchipped = swMicrochipped.isChecked,
            purebred = swPurebred.isChecked,
            nurseryName = etNursery.text.toString().trim()
        )
    }

    companion object {
        const val EXTRA_FROM_NOTIFICATION = "from_notification"
    }
}
