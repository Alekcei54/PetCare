package ua.khai.petcare.ui.pets

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import ua.khai.petcare.R
import ua.khai.petcare.data.Pet
import ua.khai.petcare.databinding.ItemPetBinding

/**
 * Адаптер карток улюбленців. ListAdapter сам порівнює старий і новий список
 * (DiffUtil) і оновлює лише картки, які змінилися.
 */
class PetsAdapter(
    private val onEdit: (Pet) -> Unit
) : ListAdapter<Pet, PetsAdapter.PetViewHolder>(DIFF) {

    class PetViewHolder(val binding: ItemPetBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetViewHolder {
        val binding = ItemPetBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PetViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PetViewHolder, position: Int) {
        val pet = getItem(position)
        with(holder.binding) {
            when {
                pet.photoRes != null -> ivPhoto.setImageResource(pet.photoRes)
                pet.photoPath != null -> ivPhoto.setImageURI(android.net.Uri.fromFile(java.io.File(pet.photoPath)))
                else -> ivPhoto.setImageResource(R.drawable.img_pet_placeholder)
            }
            tvName.text = pet.name
            tvBreed.text = pet.breed
            tvEdit.setOnClickListener { onEdit(pet) }
        }
    }

    private companion object {
        val DIFF = object : DiffUtil.ItemCallback<Pet>() {
            override fun areItemsTheSame(oldItem: Pet, newItem: Pet) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Pet, newItem: Pet) = oldItem == newItem
        }
    }
}
