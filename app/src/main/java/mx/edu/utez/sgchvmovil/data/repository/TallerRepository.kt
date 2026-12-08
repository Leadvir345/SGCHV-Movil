package mx.edu.utez.sgchvmovil.data.repository

import mx.edu.utez.sgchvmovil.data.model.Respuesta
import mx.edu.utez.sgchvmovil.data.network.RetrofitClient

object TallerRepository {
    private val api = RetrofitClient.apiService

    var usuario = ""
    var contrasena = ""
    var nombre = ""
    var rol = ""

    suspend fun login(user: String, pass: String): Respuesta {
        return api.login(user, pass)
    }

    suspend fun getOrdenes(): Respuesta {
        return api.getOrdenes(usuario, contrasena)
    }

    suspend fun enviarFoto(folio: String, nota: String, foto: String): Respuesta {
        return api.enviarFoto(usuario, contrasena, folio, nota, foto)
    }
}
