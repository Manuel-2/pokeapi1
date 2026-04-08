package com.aojedacs.airportapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aojedacs.airportapp.R

@Composable
fun Button (text:Int, onClick:()-> Unit){
    Box(
        modifier = Modifier
            .width(200.dp) // Ancho del boton
            .height(50.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF3AB295))
            .clickable{onClick},
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier.align(Alignment.Center)
        ){
            BasicText(
                text= stringResource(text),
                style = TextStyle(
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Image(
                painter = painterResource(R.drawable.sign_up),
                modifier = Modifier.size(24.dp),
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimary),
                contentDescription = "button"
            )



        }
    }
}

@Preview( showBackground = true)
@Composable
fun buttonPreview(){
    Button(R.string.button_cancel, {})
}