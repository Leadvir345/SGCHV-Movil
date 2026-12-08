package mx.edu.utez.sgchvmovil.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.utez.sgchvmovil.ui.viewmodel.FotoViewModel

@Composable
fun FotoScreen(
    folio: String,
    onVolver: () -> Unit,
    viewModel: FotoViewModel = viewModel()
) {
    val contexto = LocalContext.current
    var camaraConcedida by remember { mutableStateOf(false) }
    var galeriaConcedida by remember { mutableStateOf(false) }

    val permisoGaleria = if (Build.VERSION.SDK_INT >= 33) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    val permissions = arrayOf(
        Manifest.permission.CAMERA,
        permisoGaleria
    )

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) {
        camaraConcedida = it[Manifest.permission.CAMERA] == true
        galeriaConcedida = it[permisoGaleria] == true
    }

    val camaraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) {
        if (it != null) {
            viewModel.ponerFoto(it)
        }
    }

    val galeriaLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) {
        if (it != null) {
            val entrada = contexto.contentResolver.openInputStream(it)
            val imagen = BitmapFactory.decodeStream(entrada)
            entrada?.close()
            if (imagen != null) {
                viewModel.ponerFoto(imagen)
            }
        }
    }

    LaunchedEffect(Unit) {
        if (ContextCompat.checkSelfPermission(contexto, Manifest.permission.CAMERA) !=
            PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(contexto, permisoGaleria) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(permissions)
        } else {
            camaraConcedida = true
            galeriaConcedida = true
        }
    }

    LaunchedEffect(viewModel.enviada) {
        if (viewModel.enviada) {
            Toast.makeText(contexto, "Foto guardada en la orden $folio", Toast.LENGTH_SHORT).show()
            onVolver()
        }
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            if (viewModel.esRecepcion) {
                Text("Foto de llegada", style = MaterialTheme.typography.headlineSmall)
            } else {
                Text("Foto de entrega", style = MaterialTheme.typography.headlineSmall)
            }
            Text("Orden $folio")

            viewModel.foto?.let { foto ->
                Image(
                    bitmap = foto.asImageBitmap(),
                    contentDescription = "Foto del auto",
                    modifier = Modifier.fillMaxWidth().height(250.dp)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { camaraLauncher.launch(null) }, enabled = camaraConcedida) {
                    Text("Tomar foto")
                }
                Button(onClick = { galeriaLauncher.launch("image/*") }, enabled = galeriaConcedida) {
                    Text("Galería")
                }
            }
            if (!camaraConcedida || !galeriaConcedida) {
                Text("Si negaste un permiso, actívalo en Ajustes > Aplicaciones > SGCHV Móvil > Permisos.")
            }

            OutlinedTextField(
                value = viewModel.nota,
                onValueChange = { if (it.length <= 500) viewModel.nota = it },
                label = {
                    if (viewModel.esRecepcion) {
                        Text("Detalles de cómo llegó (golpes, objetos, etc.)")
                    } else {
                        Text("Lo que se le hizo y cómo se entrega")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            Text(viewModel.mensaje)

            Button(
                onClick = { viewModel.enviarFoto(folio) },
                enabled = viewModel.foto != null && !viewModel.enviando
            ) {
                if (viewModel.enviando) {
                    Text("Enviando...")
                } else {
                    Text("Enviar al taller")
                }
            }
            OutlinedButton(onClick = { onVolver() }) {
                Text("Volver")
            }
        }
    }
}
