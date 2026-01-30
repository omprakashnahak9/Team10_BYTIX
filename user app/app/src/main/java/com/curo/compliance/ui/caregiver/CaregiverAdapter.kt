package com.curo.compliance.ui.caregiver

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.curo.compliance.R
import com.curo.compliance.databinding.ItemCaregiverBinding

class CaregiverAdapter(private val caregivers: List<String>) : RecyclerView.Adapter<CaregiverAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCaregiverBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCaregiverBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.textCaregiverName.text = caregivers[position]
        
        val imageRes = if (position % 2 == 0) R.drawable.ic_caregiver_1 else R.drawable.ic_caregiver_2
        holder.binding.imageCaregiver.setImageResource(imageRes)

        holder.itemView.setOnClickListener {
            val action = R.id.action_caregiver_to_details
            it.findNavController().navigate(action)
        }
    }

    override fun getItemCount() = caregivers.size
}
