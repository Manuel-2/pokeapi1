package com.aojedacs.airportapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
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
fun CustomButton (text:Int, onClick: ()-> Unit){
    Box(
        modifier = Modifier
            .width(200.dp) // Ancho fijo
            .height(50.dp) // Alto
            .clip(RoundedCornerShape(12.dp)) //redondeo de esquinas
            .background(Color(0xFF03A9F4)) // Color de fondo
            .clickable{onClick} ,// funcion para hacer la caja clickeable
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier.align(Alignment.Center)
        ) {
            Image(
                painter = painterResource(R.drawable.password),
                modifier = Modifier.size(24.dp),
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimary),
                contentDescription = "pass"
            )
            BasicText(
                text = stringResource(text),
                style = TextStyle(
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }

    }

}

@Preview(showBackground = true)
@Composable
fun CustomButtonPreview(){
    CustomButton(R.string.button_accept ,{})
}