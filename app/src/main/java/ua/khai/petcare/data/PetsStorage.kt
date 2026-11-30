package ua.khai.petcare.data

import android.content.Context
import androidx.core.content.edit
import org.json.JSONArray
import org.json.JSONObject

/**
 * Збереження списку улюбленців між запусками: список перетворюється
 * на JSON-рядок і кладеться в SharedPreferences (файл pets_prefs.xml).
 */
class PetsStorage(context: Context) {

    private val prefs = context.applicationContext.getSharedPreferences("pets_prefs", Context.MODE_PRIVATE)

    fun load(): List<Pet>? {
        val json = prefs.getString(KEY_PETS, null) ?: return null
        val array = JSONArray(json)
        return List(array.length()) { i -> array.getJSONObject(i).toPet() }
    }

    fun save(pets: List<Pet>) {
        val array = JSONArray()
        pets.forEach { array.put(it.toJson()) }
        prefs.edit { putString(KEY_PETS, array.toString()) }
    }

    private fun Pet.toJson() = JSONObject()
        .put("id", id).put("name", name).put("breed", breed)
        .put("photoPath", photoPath ?: "").put("species", species).put("size", size)
        .put("gender", gender.name).put("birthDate", birthDate)
        .put("neutered", neutered).put("vaccinated", vaccinated)
        .put("friendlyWithDogs", friendlyWithDogs).put("friendlyWithCats", friendlyWithCats)
        .put("friendlyWithKidsUnder10", friendlyWithKidsUnder10).put("friendlyWithKidsOver10", friendlyWithKidsOver10)
        .put("microchipped", microchipped).put("purebred", purebred).put("nurseryName", nurseryName)
        .put("sample", photoRes != null)

    private fun JSONObject.toPet() = Pet(
        id = getLong("id"),
        name = getString("name"),
        breed = getString("breed"),
        // Ресурси не зберігаємо (їх id змінюються між збірками): тестова тварина отримує фото знову
        photoRes = if (optBoolean("sample")) SAMPLE_PHOTO else null,
        photoPath = optString("photoPath").ifEmpty { null },
        species = optString("species"),
        size = optString("size"),
        gender = Pet.Gender.valueOf(optString("gender", Pet.Gender.MALE.name)),
        birthDate = optString("birthDate"),
        neutered = optBoolean("neutered"),
        vaccinated = optBoolean("vaccinated"),
        friendlyWithDogs = optBoolean("friendlyWithDogs"),
        friendlyWithCats = optBoolean("friendlyWithCats"),
        friendlyWithKidsUnder10 = optBoolean("friendlyWithKidsUnder10"),
        friendlyWithKidsOver10 = optBoolean("friendlyWithKidsOver10"),
        microchipped = optBoolean("microchipped"),
        purebred = optBoolean("purebred"),
        nurseryName = optString("nurseryName")
    )

    companion object {
        private const val KEY_PETS = "pets"
        val SAMPLE_PHOTO = ua.khai.petcare.R.drawable.img_pet_troy
    }
}
