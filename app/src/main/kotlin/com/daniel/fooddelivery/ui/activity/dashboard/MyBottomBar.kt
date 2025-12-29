package com.daniel.fooddelivery.ui.activity.dashboard

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.BottomAppBar
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.daniel.fooddelivery.R

@Composable
@Preview
fun MyBottomBar() {

    val bottomMenuItemsList = prepareBottomMenu()
    val context = LocalContext.current
    var selectedItem by remember { mutableStateOf("Home") }

    BottomAppBar(
        backgroundColor = colorResource(R.color.grey),
        elevation = 3.dp
    )
    {
        bottomMenuItemsList.forEach{ bottomMenuItem ->
            BottomNavigationItem(
                selected = (selectedItem == bottomMenuItem.lable),
                onClick =
                {
                    selectedItem = bottomMenuItem.lable
                    if (bottomMenuItem.lable == "Cart") {
                        // TODO: navegar al carrito
                    } else {
                        // TODO: navegar a otra pantalla
                    }

                },
               icon = {
                        Icon(
                            painter = bottomMenuItem.icon,
                            contentDescription = null,
                            modifier = Modifier
                                .padding(top = 8.dp)
                                .size(20.dp)
                        )
               }

        )}
    }
}

data class BottomMenuList(
    val lable : String,
    val icon : Painter
)

@Composable
fun prepareBottomMenu(): List<BottomMenuList>
{
    val bottomMenuItemsList = arrayListOf<BottomMenuList>()
    bottomMenuItemsList.add(BottomMenuList(lable = "Home", icon = painterResource(R.drawable.btn_1)))
    bottomMenuItemsList.add(BottomMenuList(lable = "Cart", icon = painterResource(R.drawable.btn_2)))
    bottomMenuItemsList.add(BottomMenuList(lable = "Favorite", icon = painterResource(R.drawable.btn_3)))
    bottomMenuItemsList.add(BottomMenuList(lable = "Order", icon = painterResource(R.drawable.btn_4)))
    bottomMenuItemsList.add(BottomMenuList(lable = "Profile", icon = painterResource(R.drawable.btn_5)))
    return bottomMenuItemsList
}
