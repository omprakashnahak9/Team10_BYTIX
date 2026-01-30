package com.curo.compliance.ui.medicine

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.curo.compliance.databinding.FragmentMedicineBinding
import com.curo.compliance.databinding.ItemMedicineCategoryBinding
import com.curo.compliance.databinding.ItemBestDealBinding

class MedicineFragment : Fragment() {

    private var _binding: FragmentMedicineBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMedicineBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCategoryRecyclerView()
        setupBestDealsRecyclerView()
    }

    private fun setupCategoryRecyclerView() {
        val categories = listOf(
            MedicineCategory("Fitness Essentials", null, "cat_fitness_essentials"),
            MedicineCategory("Vitamins & Minerals", null, "cat_vitamins_minerals"),
            MedicineCategory("Nutritional Drinks", null, "cat_nutritional_drinks"),
            MedicineCategory("Ayurveda Essentials", null, "cat_ayurveda_essentials"),
            MedicineCategory("Skin Care", null, "cat_skin_care"),
            MedicineCategory("Sexual Wellness", null, "cat_sexual_wellness"),
            MedicineCategory("Oral Care", null, "cat_oral_care"),
            MedicineCategory("Hair Care", null, "cat_hair_care")
        )

        binding.rvCategories.apply {
            layoutManager = GridLayoutManager(requireContext(), 4)
            adapter = MedicineAdapter(categories)
        }
    }

    private fun setupBestDealsRecyclerView() {
        val deals = listOf(
            BestDeal(
                "Health OK Multivitamin & Mu...",
                "30 Tablet Bottle • ₹8.1...",
                "2 hrs 45 mins",
                "₹293",
                "17% off",
                "₹243.19",
                "deal_multivitamin"
            ),
            BestDeal(
                "HealthKart HK Vitals Fish Oil 100...",
                "60 Capsule Bottle • ₹...",
                "By Sun, 01 Feb",
                "₹359",
                "17% off",
                "₹297.97",
                "ic_healthkart_hk_vitals"
            ),
            BestDeal(
                "Swisse Ultivite Men's Multivitamin",
                "30 Tablet Bottle • ...",
                "By Sun, 01 Feb",
                "₹1155.5",
                "18% off",
                "₹947.51",
                null
            )
        )

        binding.rvBestDeals.apply {
            layoutManager = androidx.recyclerview.widget.LinearLayoutManager(
                requireContext(),
                androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = BestDealAdapter(deals)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    data class MedicineCategory(
        val name: String,
        val discount: String?,
        val imageResName: String?
    )

    inner class MedicineAdapter(private val categories: List<MedicineCategory>) :
        androidx.recyclerview.widget.RecyclerView.Adapter<MedicineAdapter.ViewHolder>() {

        inner class ViewHolder(private val itemBinding: ItemMedicineCategoryBinding) :
            androidx.recyclerview.widget.RecyclerView.ViewHolder(itemBinding.root) {
            fun bind(category: MedicineCategory) {
                itemBinding.tvCategoryName.text = category.name
                if (category.discount != null) {
                    itemBinding.tvDiscount.visibility = View.VISIBLE
                    itemBinding.tvDiscount.text = category.discount
                } else {
                    itemBinding.tvDiscount.visibility = View.GONE
                }

                if (category.imageResName != null) {
                    val resId = itemBinding.root.context.resources.getIdentifier(
                        category.imageResName, "drawable", itemBinding.root.context.packageName
                    )
                    if (resId != 0) {
                        itemBinding.ivCategory.setImageResource(resId)
                        itemBinding.ivCategory.setPadding(0, 0, 0, 0)
                        itemBinding.ivCategory.scaleType = android.widget.ImageView.ScaleType.CENTER_CROP
                    }
                } else {
                    itemBinding.ivCategory.setImageResource(com.curo.compliance.R.drawable.ic_anatomy_placeholder)
                    itemBinding.ivCategory.setPadding(32, 32, 32, 32)
                    itemBinding.ivCategory.scaleType = android.widget.ImageView.ScaleType.CENTER_INSIDE
                }
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val itemBinding = ItemMedicineCategoryBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return ViewHolder(itemBinding)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.bind(categories[position])
        }

        override fun getItemCount(): Int = categories.size
    }

    inner class BestDealAdapter(private val deals: List<BestDeal>) :
        androidx.recyclerview.widget.RecyclerView.Adapter<BestDealAdapter.ViewHolder>() {

        inner class ViewHolder(private val itemBinding: ItemBestDealBinding) :
            androidx.recyclerview.widget.RecyclerView.ViewHolder(itemBinding.root) {
            fun bind(deal: BestDeal) {
                itemBinding.tvProductName.text = deal.name
                itemBinding.tvSubtitle.text = deal.subtitle
                itemBinding.tvDelivery.text = deal.delivery
                itemBinding.tvOldPrice.text = deal.oldPrice
                itemBinding.tvDiscountPercent.text = deal.discount
                itemBinding.tvPrice.text = deal.price

                if (deal.imageResName != null) {
                    val resId = itemBinding.root.context.resources.getIdentifier(
                        deal.imageResName, "drawable", itemBinding.root.context.packageName
                    )
                    if (resId != 0) {
                        itemBinding.ivProduct.setImageResource(resId)
                    }
                } else {
                    itemBinding.ivProduct.setImageResource(com.curo.compliance.R.drawable.ic_anatomy_placeholder)
                }
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val itemBinding = ItemBestDealBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return ViewHolder(itemBinding)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.bind(deals[position])
        }

        override fun getItemCount(): Int = deals.size
    }

    data class BestDeal(
        val name: String,
        val subtitle: String,
        val delivery: String,
        val oldPrice: String,
        val discount: String,
        val price: String,
        val imageResName: String?
    )
}
