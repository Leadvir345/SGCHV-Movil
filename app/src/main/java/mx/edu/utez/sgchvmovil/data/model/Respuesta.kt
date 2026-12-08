package mx.edu.utez.sgchvmovil.data.model

data class Respuesta(
    val ok: Boolean,
    val mensaje: String?,
    val nombre: String?,
    val rol: String?,
    val ordenes: List<Orden>?
)
