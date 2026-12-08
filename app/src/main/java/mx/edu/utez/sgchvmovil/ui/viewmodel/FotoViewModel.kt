package mx.edu.utez.sgchvmovil.ui.viewmodel

import android.graphics.Bitmap
import android.util.Base64
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mx.edu.utez.sgchvmovil.data.repository.TallerRepository
import java.io.ByteArrayOutputStream

class FotoViewModel : ViewModel() {
    var foto by mutableStateOf<Bitmap?>(null)
    var nota by mutableStateOf("")
    var mensaje by mutableStateOf("")
    var enviando by mutableStateOf(false)
    var enviada by mutableStateOf(false)
    val esRecepcion = TallerRepository.rol == "ADMIN"

    fun ponerFoto(imagen: Bitmap) {
        if (imagen.width > 1000) {
            val alto = imagen.height * 1000 / imagen.width
            foto = Bitmap.createScaledBitmap(imagen, 1000, alto, true)
        } else {
            foto = imagen
        }
    }

    fun enviarFoto(folio: String) {
        val imagen = foto
        if (imagen == null) {
            mensaje = "Primero toma o elige una foto."
            return
        }
        enviando = true
        viewModelScope.launch {
            try {
                val respuesta = TallerRepository.enviarFoto(folio, nota.trim(), aTexto(imagen))
                if (respuesta.ok) {
                    enviada = true
                } else {
                    mensaje = respuesta.mensaje ?: "No se pudo guardar la foto."
                }
            } catch (e: Exception) {
                mensaje = "No se pudo conectar con el taller."
            }
            enviando = false
        }
    }

    private fun aTexto(imagen: Bitmap): String {
        val bytes = ByteArrayOutputStream()
        imagen.compress(Bitmap.CompressFormat.JPEG, 80, bytes)
        return Base64.encodeToString(bytes.toByteArray(), Base64.NO_WRAP)
    }
}
