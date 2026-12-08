package mx.edu.utez.sgchvmovil.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.utez.sgchvmovil.ui.components.OrdenCard
import mx.edu.utez.sgchvmovil.ui.viewmodel.OrdenesViewModel

@Composable
fun OrdenesScreen(
    onOrdenClick: (String) -> Unit,
    onSalir: () -> Unit,
    viewModel: OrdenesViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.cargarOrdenes()
    }

    Scaffold { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(10.dp)) {
            Text("Hola, ${viewModel.nombre}", style = MaterialTheme.typography.titleLarge)
            if (viewModel.esRecepcion) {
                Text("Elige el auto que acaba de llegar y toma la foto de cómo llegó.")
            } else {
                Text("Elige tu orden y toma la foto de cómo entregas el auto.")
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { viewModel.cargarOrdenes() }) {
                    Text("Actualizar")
                }
                OutlinedButton(onClick = {
                    viewModel.salir()
                    onSalir()
                }) {
                    Text("Salir")
                }
            }
            Text(viewModel.mensaje)
            LazyColumn {
                items(items = viewModel.ordenes, key = { orden -> orden.folio }) { orden ->
                    OrdenCard(orden, { onOrdenClick(orden.folio) })
                }
            }
        }
    }
}
