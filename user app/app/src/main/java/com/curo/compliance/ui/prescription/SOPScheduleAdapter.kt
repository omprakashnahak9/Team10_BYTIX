package com.curo.compliance.ui.prescription

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.curo.compliance.data.model.SOPScheduleItem
import com.curo.compliance.databinding.ItemSopScheduleBinding

class SOPScheduleAdapter(
    private val scheduleItems: List<SOPScheduleItem>
) : RecyclerView.Adapter<SOPScheduleAdapter.ScheduleViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScheduleViewHolder {
        val binding = ItemSopScheduleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ScheduleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ScheduleViewHolder, position: Int) {
        holder.bind(scheduleItems[position])
    }

    override fun getItemCount() = scheduleItems.size

    class ScheduleViewHolder(
        private val binding: ItemSopScheduleBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(scheduleItem: SOPScheduleItem) {
            binding.tvTime.text = scheduleItem.time
            binding.tvMedicines.text = scheduleItem.medicines.joinToString("\n") { "• $it" }
            binding.tvInstructions.text = scheduleItem.instructions
        }
    }
}
