package com.example.miniweatherapp.ui.theme.mainscreen

import android.os.Bundle
import android.util.Log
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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.example.miniweatherapp.domain.Response
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}


@Composable
fun MainScreen() {
    val viewModel = hiltViewModel<MainScreenViewModel>()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.systemBars.asPaddingValues())
                .padding(vertical = 12.dp, horizontal = 12.dp)
        ) {
            SearchView {
                viewModel.getWeatherByCity(it)
            }
            Spacer(modifier = Modifier.height(20.dp))
            if (viewModel.cityState.collectAsState().value != null) {
                when (viewModel.cityState.collectAsState().value) {
                    is Response.Success -> {
                        LazyColumn {
                            items(viewModel.cityState.value?.data!!) {
                                CardItem(it.name.toString(), it.temp!!, it.main!!, it.icon!!)
                            }
                        }
                    }

                    is Response.Loading -> {
                        CircularProgressIndicator(modifier = Modifier.size(100.dp), color = Color.White)
                    }

                    is Response.Failure ->
                        Text("Failed to get data", fontSize = 50.sp, color = Color.White)

                    null -> {}
                }
            }
        }
    }
}


@Composable
fun CardItem(city: String, temp: Int, weather: String, icon: String) {
    val iconUrl = "https://openweathermap.org/img/wn/${icon}@2x.png"
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(city, fontSize = 35.sp, fontWeight = FontWeight.ExtraBold)
                Image(
                    painter = rememberAsyncImagePainter(
                        ImageRequest.Builder(LocalContext.current)
                            .data(iconUrl)
                            .crossfade(true)
                            .build()
                    ),
                    contentDescription = "Weather icon", modifier = Modifier.size(50.dp)
                )
            }
            Column {
                Text(temp.toString(), fontSize = 35.sp)
                Text(weather, fontSize = 20.sp)
            }

        }
    }
}

@Composable
fun SearchView(onSearchPerformed: (city: String) -> Unit) {
    val text = remember { mutableStateOf("") }

    Row {
        OutlinedTextField(
            value = text.value,
            onValueChange = { text.value = it },
            modifier = Modifier
                .height(70.dp)
                .weight(0.7f),
            shape = RoundedCornerShape(12.dp),
            label = {
                Text("Type your city", color = Color.White)
            },
            textStyle = TextStyle(color = Color.White)
        )
        Spacer(modifier = Modifier.weight(0.1f))
        Button(
            modifier = Modifier
                .height(70.dp)
                .weight(0.2f),
            onClick = { onSearchPerformed(text.value.trimEnd()) }) {
            Icon(imageVector = Icons.Default.Search, contentDescription = null)
        }
    }
}
