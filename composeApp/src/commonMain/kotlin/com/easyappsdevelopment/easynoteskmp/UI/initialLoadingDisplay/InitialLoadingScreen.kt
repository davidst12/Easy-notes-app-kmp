package com.easyappsdevelopment.easynoteskmp.UI.initialLoadingDisplay

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.init_icon_playstore
import org.jetbrains.compose.resources.imageResource

@Composable
fun InitialLoadingScreen(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0XFF112158)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            imageResource(Res.drawable.init_icon_playstore),
            "",
            modifier = Modifier.size(260.dp)
        )
        Spacer(modifier = Modifier.padding(60.dp))
        CircularProgressIndicator(
            modifier = Modifier
                .width(42.dp),
            color = Color.White,
            strokeWidth = 6.dp,
            strokeCap = StrokeCap.Round
        )
    }
}