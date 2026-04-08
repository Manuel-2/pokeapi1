package com.aojedacs.airportapp.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aojedacs.airportapp.viewmodel.UserViewModel

@Composable
fun UserScreen (viewModel: UserViewModel = viewModel()){

    var user = viewModel.user

    if (user == null){
        Text("Cargando...")
    } else{

    }
}