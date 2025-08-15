package com.example.pokedex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pokedex.screen.PokemonList
import com.example.pokedex.model.PokemonDataSource
import com.example.pokedex.ui.theme.PokedexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokedexTheme {
                Surface(
                    color = MaterialTheme.colorScheme.background,
                    modifier = Modifier.fillMaxSize()
                ) {
                    PokedexApp()
                }
            }
        }
    }
}
@Composable
fun PokedexApp(){
    Scaffold(
        topBar = { PokedexTopAppBar() },
        modifier = Modifier.fillMaxSize()
    ) {
        val pokemonList = PokemonDataSource.pokemonList
        PokemonList(pokemonList = pokemonList , contentPadding = it)
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokedexTopAppBar(){
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        title = {
            Image(
                painter = painterResource(R.drawable.pokemon_logo),
                contentDescription = R.string.logo_description.toString(),
                modifier = Modifier.width(64.dp)
            )
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PokedexTheme {
        PokedexApp()
    }
}