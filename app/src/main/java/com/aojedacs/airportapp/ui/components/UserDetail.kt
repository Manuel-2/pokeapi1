package com.aojedacs.airportapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aojedacs.airportapp.data.model.User

@Composable
fun UserDetail(user: User){
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Nombre: ${user.nombre}")
    }
}