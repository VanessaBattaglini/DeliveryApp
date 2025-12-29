package com.daniel.fooddelivery.domain.repository

import androidx.lifecycle.LiveData
import com.daniel.fooddelivery.domain.model.BannerModel
import com.daniel.fooddelivery.domain.model.CategoryModel

interface MainRepository {
    fun loadBanner(): LiveData<MutableList<BannerModel>>
    fun loadCategory(): LiveData<MutableList<CategoryModel>>
}