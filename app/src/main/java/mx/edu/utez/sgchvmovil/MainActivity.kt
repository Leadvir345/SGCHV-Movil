package mx.edu.utez.sgchvmovil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import mx.edu.utez.sgchvmovil.navigation.AppNavigation
import mx.edu.utez.sgchvmovil.ui.theme.SGCHVMovilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SGCHVMovilTheme {
                AppNavigation()
            }
        }
    }
}
