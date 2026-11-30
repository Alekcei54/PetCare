package ua.khai.petcare.ui.main.profile

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ua.khai.petcare.databinding.ItemProfileMenuBinding

/** Адаптер меню профілю (RecyclerView + LinearLayoutManager). */
class ProfileMenuAdapter(
    private val items: List<ProfileMenuItem>,
    private val onClick: (ProfileMenuItem) -> Unit
) : RecyclerView.Adapter<ProfileMenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(val binding: ItemProfileMenuBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding = ItemProfileMenuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MenuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = items[position]
        holder.binding.ivIcon.setImageResource(item.icon)
        holder.binding.tvTitle.setText(item.title)
        holder.binding.root.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size
}
