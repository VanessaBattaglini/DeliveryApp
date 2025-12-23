package com.daniel.fooddelivery.Activity.Splash

import android.R.attr.end
import android.R.attr.shape
import android.R.attr.text
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.fooddelivery.R

@Composable
@Preview
fun GetStartedButton(onClick:() -> Unit = {}, modifier : Modifier = Modifier){

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    )
    {
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            shape = RoundedCornerShape(50.dp),
            modifier = modifier
                .padding(end = 16.dp)
                .fillMaxWidth(0.37f)
                .height(50.dp)
                .border(1.dp, color = White, shape = RoundedCornerShape(50.dp) )
        )
        {
            Text(
                text = "Inscribete",
                fontSize = 16.sp,
                color = Color.White
            )
        }
        Button(
            onClick = { onClick()},
            colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.orange)),
            shape = RoundedCornerShape(50.dp),
            modifier = modifier
                .fillMaxWidth()
                .height(50.dp)
        )
        {
            Text(
                text = "Empecemos",
                fontSize = 16.sp,
                color = Color.White
            )
        }
    }

}