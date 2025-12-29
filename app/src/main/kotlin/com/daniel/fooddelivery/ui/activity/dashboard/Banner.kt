package com.daniel.fooddelivery.ui.activity.dashboard


import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daniel.fooddelivery.domain.model.BannerModel
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.Dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.daniel.fooddelivery.R
import com.google.accompanist.pager.PagerState


@Composable
fun Banner(banners: SnapshotStateList<BannerModel>, showBannerLoading: Boolean) {
    if(showBannerLoading){
        Box(
            modifier = Modifier
                .fillMaxSize()
                .height(200.dp),
            contentAlignment = Alignment.Center
        )
        {
            CircularProgressIndicator()
        }
    } else {
        Banners(banners)
    }
    
}

@OptIn(ExperimentalPagerApi::class)
@Composable
fun Banners(banners: List<BannerModel>) {
    val pagerState = rememberPagerState()

    AutoSlidingCarousel(
        banners = banners,
        pagerState = pagerState
    )
}


@OptIn(ExperimentalPagerApi::class)
@Composable
fun AutoSlidingCarousel(
    banners: List<BannerModel>,
    modifier:Modifier =Modifier,
    pagerState: PagerState
) {
    val isDragged by pagerState.interactionSource.collectIsDraggedAsState()

    Column(
        modifier = modifier
            .fillMaxSize())
    {
        HorizontalPager(
            count = banners.size,
            state = pagerState){
            page -> AsyncImage(
                model = ImageRequest.Builder(LocalContext.current).data(banners[page].image).build(),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .padding(16.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .height(150.dp)
            )}
            DotIndicator(
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .align(Alignment.CenterHorizontally),
                totalDot = banners.size,
                selectedIndex = if(isDragged) pagerState.currentPage else pagerState.currentPage,
                dotsize = 8.dp
            )
    }
}

@Composable
fun DotIndicator(
    modifier: Modifier = Modifier,
    totalDot: Int,
    selectedIndex: Int,
    selectedColor: Color = colorResource(R.color.orange),
    unselectedColor: Color = colorResource(R.color.grey),
    dotsize: Dp
) {
    LazyRow(
        modifier = modifier
            .wrapContentWidth()
            .wrapContentHeight()
    )
    {
        items(totalDot) {
            index -> IndicatorDot(
                color = if(index == selectedIndex) selectedColor else unselectedColor,
                size = dotsize
            )
            if(index != totalDot -1)
                Spacer(modifier = Modifier.padding(horizontal = 2.dp))
        }
    }
}
@Composable
fun IndicatorDot(
    modifier:Modifier = Modifier,
    size: Dp,
    color: Color
){
    Box(modifier = modifier
        .size(size)
        .background(color)

    )
}
