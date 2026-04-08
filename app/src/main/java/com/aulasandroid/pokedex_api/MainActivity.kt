package com.aulasandroid.pokedex_api

import android.R.attr.contentDescription
import android.R.attr.name
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.pokedex_api.ui.theme.PokedexapiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokedexapiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PokeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PokeScreen (modifier: Modifier = Modifier) {

    Row(
        modifier = Modifier.fillMaxWidth()
            .background(Color(0xFFD72525))
            .padding(16.dp),
        horizontalArrangement = Arrangement.Center
    ) {

        Box(
            modifier = Modifier
                .width(60.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                modifier = Modifier
                    .height(60.dp)
                    .padding(top = 20.dp),
                contentDescription = "Pikachu Icon",
                painter = painterResource(id = R.drawable.pokeball),
                alignment = Alignment.Center
            )
        }

        Box(modifier = Modifier
            .padding(top = 20.dp),
            contentAlignment = Alignment.Center
        ){
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Pokédex",
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                color = Color.White
            )

        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {





    }
//        OutlinedTextField(
//            value = "",
//            modifier = Modifier.fillMaxWidth(),
//            label = {Text(text = "Nome ou ID")}
//        )
//
//
//
//                }
    }
