package com.example.gatos

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gatos.API.ImagenEntidad
import com.example.gatos.API.RazasEntidad
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ViewModelGato @Inject constructor(val gato: InfoGato, val imagen: ImagenGato) : ViewModel() {

    private val _uiState = MutableStateFlow(GatosUiState())
    val uiState: StateFlow<GatosUiState> = _uiState

    fun obtenerRazas(){
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val response = gato()
            withContext (Dispatchers.Main){
                if(response != null){
                    _uiState.update { state ->
                        state.copy(razas = response)
                    }
                    Log.i("LOGIN","SUCCES $response")
                }else{
                    Log.i("LOGIN","ERROR")
                }
                _uiState.update { it.copy(isLoading = false, error = null) }
            }

        }
    }

    fun onSelected(raza: String,limite : Int){
        Log.i("LOGIN","SUCCES ${raza}")
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val response = imagen(raza,limite)
            withContext (Dispatchers.Main){
                if(response != null){
                    _uiState.update { state ->
                        state.copy(imagenes = response)
                    }
                    Log.i("LOGIN","SUCCES $response")
                }else{
                    Log.i("LOGIN","ERROR")
                }
                _uiState.update { it.copy(isLoading = false, error = null) }
            }

        }
    }
}



data class GatosUiState(
    var razas: List<RazasEntidad> = listOf(),
    var imagenes: List<ImagenEntidad> = listOf(),
    val isLoading: Boolean = false,
    val error: String? = null
)