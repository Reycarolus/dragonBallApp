package com.example.dragonballapp.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.dragonballapp.data.DragonBallRepository
import com.example.dragonballapp.model.DragonBallCharacter
import com.example.dragonballapp.DragonBallApplication
import kotlinx.coroutines.launch
import java.io.IOException

// Los 3 estados posibles de tu pantalla
sealed interface DragonBallUiState {
    data class Success(val characters: List<DragonBallCharacter>) : DragonBallUiState
    object Error : DragonBallUiState
    object Loading : DragonBallUiState
}

class DragonBallViewModel(private val repository: DragonBallRepository) : ViewModel() {
    var uiState: DragonBallUiState by mutableStateOf(DragonBallUiState.Loading)
        private set

    init {
        getCharacters()
    }

    fun getCharacters() {
        viewModelScope.launch {
            uiState = DragonBallUiState.Loading
            uiState = try {
                val list = repository.getCharacters()
                DragonBallUiState.Success(list)
            } catch (e: IOException) {
                DragonBallUiState.Error
            }
        }
    }

    // Esto es para que Android sepa cómo crear este ViewModel con el repositorio
    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as DragonBallApplication)
                val repository = application.container.dragonBallRepository
                DragonBallViewModel(repository)
            }
        }
    }
}