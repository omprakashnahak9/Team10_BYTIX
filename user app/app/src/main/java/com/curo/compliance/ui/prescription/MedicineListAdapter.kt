package com.curo.compliance.ui.prescription

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.curo.compliance.data.model.MedicineInfo
import com.curo.compliance.databinding.ItemMedicineInfoBinding

class MedicineListAdapter(
    private val medicines: List<MedicineInfo>
) : RecyclerView.Adapter<MedicineListAdapter.MedicineViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicineViewHolder {
        val binding = ItemMedicineInfoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MedicineViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MedicineViewHolder, position: Int) {
        holder.bind(medicines[position])
    }

    override fun getItemCount() = medicines.size

    class MedicineViewHolder(
        private val binding: ItemMedicineInfoBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(medicine: MedicineInfo) {
            binding.tvMedicineName.text = medicine.name
            binding.tvDosage.text = "Dosage: ${medicine.dosage}"
            binding.tvFrequency.text = "Frequency: ${medicine.frequency}"
            binding.tvDuration.text = "Duration: ${medicine.duration}"
            binding.tvTiming.text = "Timing: ${medicine.timing}"
            
            if (!medicine.instructions.isNullOrEmpty()) {
                binding.tvInstructions.text = "Instructions: ${medicine.instructions}"
            }
        }
    }
}
