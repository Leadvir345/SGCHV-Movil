package mx.edu.utez.sgchvmovil.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mx.edu.utez.sgchvmovil.data.model.Orden
import mx.edu.utez.sgchvmovil.data.repository.TallerRepository

class OrdenesViewModel : ViewModel() {
    var ordenes by mutableStateOf(listOf<Orden>())
    var mensaje by mutableStateOf("")
    val nombre = TallerRepository.nombre
    val esRecepcion = TallerRepository.rol == "ADMIN"

    fun cargarOrdenes() {
        viewModelScope.launch {
            try {
                val respuesta = TallerRepository.getOrdenes()
                ordenes = respuesta.ordenes ?: listOf()
                if (!respuesta.ok) {
                    mensaje = respuesta.mensaje ?: "No se pudieron cargar las órdenes."
                } else if (ordenes.isEmpty()) {
                    mensaje = "No hay órdenes pendientes de foto."
                } else {
                    mensaje = ""
                }
            } catch (e: Exception) {
                mensaje = "No se pudo conectar con el taller."
            }
        }
    }

    fun salir() {
        TallerRepository.usuario = ""
        TallerRepository.contrasena = ""
    }
}
