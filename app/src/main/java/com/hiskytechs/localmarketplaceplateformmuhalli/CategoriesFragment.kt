package com.hiskytechs.localmarketplaceplateformmuhalli.ui.main.categories

import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseFragment
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.CategoryUiModel
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.FragmentCategoriesBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ItemCategoryCardBinding
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.search.FiltersActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.ui.search.SortOptionsActivity

class CategoriesFragment : BaseFragment() {

    private var _binding: FragmentCategoriesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CategoriesViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentCategoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        applyBottomInsets(binding.rootCategories)
        renderCategories(viewModel.categories)

        binding.filterButton.setOnClickListener {
            startActivity(android.content.Intent(requireContext(), FiltersActivity::class.java))
        }

        binding.sortButton.setOnClickListener {
            startActivity(android.content.Intent(requireContext(), SortOptionsActivity::class.java))
        }
    }

    private fun renderCategories(items: List<CategoryUiModel>) {
        binding.categoryGrid.removeAllViews()
        items.forEach { category ->
            val itemBinding = ItemCategoryCardBinding.inflate(layoutInflater, binding.categoryGrid, false)
            itemBinding.categoryInitials.text = category.initials
            itemBinding.categoryName.text = category.name
            itemBinding.categoryCount.text = getString(R.string.categories_product_count, category.productsCount)
            itemBinding.categoryInitials.background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = resources.getDimension(R.dimen.radius_small)
                setColor(ContextCompat.getColor(requireContext(), category.accentColorRes))
            }
            binding.categoryGrid.addView(itemBinding.root)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class CategoriesViewModel : ViewModel() {
    val categories: List<CategoryUiModel> = MockMarketplaceRepository.categories()
}
