package mx.edu.utez.sgchvmovil.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.utez.sgchvmovil.ui.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    onEntrar: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    val contexto = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        if (!it) {
            viewModel.mensaje = "Sin el permiso de red local no se puede conectar con el taller. Actívalo en Ajustes > Aplicaciones > SGCHV Móvil > Permisos."
        }
    }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= 37 &&
            ContextCompat.checkSelfPermission(contexto, Manifest.permission.ACCESS_LOCAL_NETWORK) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(Manifest.permission.ACCESS_LOCAL_NETWORK)
        }
    }

    LaunchedEffect(viewModel.entro) {
        if (viewModel.entro) {
            onEntrar()
        }
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("SGCHV Móvil", style = MaterialTheme.typography.headlineMedium)
            Text("Fotos de llegada y de entrega de los autos")
            OutlinedTextField(
                value = viewModel.usuario,
                onValueChange = { viewModel.usuario = it },
                label = { Text("Usuario") },
                singleLine = true
            )
            OutlinedTextField(
                value = viewModel.contrasena,
                onValueChange = { viewModel.contrasena = it },
                label = { Text("Contraseña") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation()
            )
            Button(onClick = { viewModel.login() }) {
                Text("Entrar")
            }
            Text(viewModel.mensaje)
        }
    }
}
