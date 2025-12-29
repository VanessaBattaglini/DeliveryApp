package com.daniel.fooddelivery.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.daniel.fooddelivery.domain.model.BannerModel
import com.daniel.fooddelivery.domain.model.CategoryModel
import com.daniel.fooddelivery.data.repository.MainRepositoryImpl

class MainViewModel: ViewModel() {
    private val repository = MainRepositoryImpl()

        fun loadBanner(): LiveData<MutableList<BannerModel>> {

            return repository.loadBanner()
        }

    fun loadCategory(): LiveData<MutableList<CategoryModel>> {

        return repository.loadCategory()
    }
}