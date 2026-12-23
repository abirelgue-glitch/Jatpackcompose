package com.example.jetpackcompose.composantes


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun Text (txt : String = "", padding : Int = 20 , size : Int = 16 ) {
    Text(txt , Modifier.padding(padding.dp) , frontSize = size.sp , color = Color.Blue
    )

}

