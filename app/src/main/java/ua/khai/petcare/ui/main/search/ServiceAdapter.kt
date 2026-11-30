package ua.khai.petcare.ui.main.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ua.khai.petcare.databinding.ItemServiceBinding

/** Адаптер сітки послуг (RecyclerView + GridLayoutManager на 3 стовпці). */
class ServiceAdapter(
    private val services: List<Service>,
    private val onClick: (Service) -> Unit
) : RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder>() {

    class ServiceViewHolder(val binding: ItemServiceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val binding = ItemServiceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ServiceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        val service = services[position]
        holder.binding.ivIcon.setImageResource(service.icon)
        holder.binding.tvTitle.setText(service.title)
        holder.binding.root.setOnClickListener { onClick(service) }
    }

    override fun getItemCount(): Int = services.size
}
