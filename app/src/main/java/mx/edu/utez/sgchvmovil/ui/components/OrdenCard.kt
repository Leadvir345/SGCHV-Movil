package mx.edu.utez.sgchvmovil.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import mx.edu.utez.sgchvmovil.data.model.Orden

@Composable
fun OrdenCard(orden: Orden, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(10.dp, 5.dp)
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text("${orden.folio} · ${orden.estado}", fontWeight = FontWeight.Bold)
            Text("${orden.vehiculo} · ${orden.placas}")
            Text("Falla: ${orden.falla}")
        }
    }
}
