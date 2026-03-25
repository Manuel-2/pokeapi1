package com.aojedacs.airportapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.aojedacs.airportapp.components.CustomButton
import com.aojedacs.airportapp.components.CustomInput
import com.aojedacs.airportapp.ui.theme.AirportAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AirportAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {


    CustomButton(text = R.string.button_accept, {})
//    CustomInput("Datos", "", "Escribe un texto aqui",{})
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AirportAppTheme {
        Greeting("Android")
    }
}