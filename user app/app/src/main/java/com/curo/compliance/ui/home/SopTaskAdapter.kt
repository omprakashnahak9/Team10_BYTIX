package com.curo.compliance.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.curo.compliance.databinding.ItemSopTaskBinding

class SopTaskAdapter(private val tasks: List<String>) : RecyclerView.Adapter<SopTaskAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemSopTaskBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSopTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.textTaskTitle.text = tasks[position]
        holder.binding.textTaskTime.text = "10:00 AM" // Mock time
    }

    override fun getItemCount() = tasks.size
}
