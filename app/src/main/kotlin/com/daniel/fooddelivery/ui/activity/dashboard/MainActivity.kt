package com.daniel.fooddelivery.ui.activity.dashboard

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.daniel.fooddelivery.ui.activity.BaseActivity
import com.daniel.fooddelivery.domain.model.BannerModel
import com.daniel.fooddelivery.domain.model.CategoryModel
import com.daniel.fooddelivery.presentation.viewmodel.MainViewModel


class MainActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           MainScreen(MainViewModel())
            }
        }
    }

@Composable
fun MainScreen(viewModel: MainViewModel) {

    val scaffoldState = rememberScaffoldState()

    val banners = remember { mutableStateListOf<BannerModel>() }
    val categories = remember { mutableStateListOf<CategoryModel>() }

    var showBannerLoading: Boolean by remember { mutableStateOf(true) }
    var showCategoryLoading: Boolean by remember { mutableStateOf(true) }

    LaunchedEffect(Unit){
        with(viewModel) {
            loadBanner().observeForever {
                banners.apply {
                    clear()
                    addAll(it)
                }
                showBannerLoading = false
            }
            loadCategory().observeForever {
                categories.apply {
                    clear()
                    addAll(it)
                }
            }
            showCategoryLoading = false
        }
    }

    Scaffold (
        bottomBar = { MyBottomBar() },
        scaffoldState = scaffoldState
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
        ) {
            item { TopBar() }
            item { Banner(banners, showBannerLoading) }
            item { Search() }
            item { CategorySection(categories, showCategoryLoading)}
        }
    }
}