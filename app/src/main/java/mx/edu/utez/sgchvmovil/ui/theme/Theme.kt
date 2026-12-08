package mx.edu.utez.sgchvmovil.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Colores = lightColorScheme(
    primary = Azul,
    onPrimary = Color.White,
    secondary = Naranja,
    onSecondary = Color.White,
    background = Fondo,
    surface = Color.White,
    surfaceVariant = AzulClaro,
    error = Rojo
)

@Composable
fun SGCHVMovilTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Colores,
        typography = Typography,
        content = content
    )
}
