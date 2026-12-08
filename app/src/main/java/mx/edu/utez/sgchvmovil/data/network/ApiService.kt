package mx.edu.utez.sgchvmovil.data.network

import mx.edu.utez.sgchvmovil.data.model.Respuesta
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {
    @FormUrlEncoded
    @POST("api/login")
    suspend fun login(
        @Field("usuario") usuario: String,
        @Field("contrasena") contrasena: String
    ): Respuesta

    @FormUrlEncoded
    @POST("api/ordenes")
    suspend fun getOrdenes(
        @Field("usuario") usuario: String,
        @Field("contrasena") contrasena: String
    ): Respuesta

    @FormUrlEncoded
    @POST("api/evidencia")
    suspend fun enviarFoto(
        @Field("usuario") usuario: String,
        @Field("contrasena") contrasena: String,
        @Field("folio") folio: String,
        @Field("nota") nota: String,
        @Field("foto") foto: String
    ): Respuesta
}
