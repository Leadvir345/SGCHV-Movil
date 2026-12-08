package mx.edu.utez.sgchvmovil.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mx.edu.utez.sgchvmovil.data.repository.TallerRepository

class LoginViewModel : ViewModel() {
    var usuario by mutableStateOf("")
    var contrasena by mutableStateOf("")
    var mensaje by mutableStateOf("")
    var entro by mutableStateOf(false)

    fun login() {
        mensaje = "Conectando..."
        viewModelScope.launch {
            try {
                val respuesta = TallerRepository.login(usuario.trim(), contrasena)
                if (respuesta.ok) {
                    TallerRepository.usuario = usuario.trim()
                    TallerRepository.contrasena = contrasena
                    TallerRepository.nombre = respuesta.nombre ?: ""
                    TallerRepository.rol = respuesta.rol ?: ""
                    entro = true
                } else {
                    mensaje = respuesta.mensaje ?: "Usuario o contraseña incorrectos."
                }
            } catch (e: Exception) {
                mensaje = "No se pudo conectar con el taller. Revisa que el celular tenga internet."
            }
        }
    }
}
