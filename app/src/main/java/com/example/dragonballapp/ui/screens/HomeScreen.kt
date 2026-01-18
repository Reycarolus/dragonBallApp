package com.example.dragonballapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.dragonballapp.model.DragonBallCharacter

@Composable
fun HomeScreen(viewModel: DragonBallViewModel = viewModel(factory = DragonBallViewModel.Factory)) {
    val uiState = viewModel.uiState

    when (uiState) {
        is DragonBallUiState.Loading -> Text("Cargando Ki...")
        is DragonBallUiState.Success -> CharacterList(uiState.characters)
        is DragonBallUiState.Error -> Text("¡Error! Freezer destruyó el servidor.")
    }
}

@Composable
fun CharacterList(characters: List<DragonBallCharacter>) {
    LazyColumn {
        items(characters) { character ->
            CharacterCard(character)
        }
    }
}

@Composable
fun CharacterCard(character: DragonBallCharacter) {
    Card(
        modifier = Modifier.padding(8.dp).fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // ¡Aquí Coil descarga la imagen!
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(character.image)
                    .crossfade(true)
                    .build(),
                contentDescription = character.name,
                modifier = Modifier.height(200.dp),
                contentScale = ContentScale.Fit
            )
            Text(
                text = character.name,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(text = character.race)
        }
    }
}