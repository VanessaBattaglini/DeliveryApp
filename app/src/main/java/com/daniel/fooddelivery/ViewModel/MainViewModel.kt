package com.daniel.fooddelivery.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.daniel.fooddelivery.Domain.BannerModel
import com.daniel.fooddelivery.Repository.MainRepository

class MainViewModel: ViewModel() {
    private val repository = MainRepository()

        fun loadBanner(): LiveData<MutableList<BannerModel>> {

            return repository.loadBanner()
        }
}