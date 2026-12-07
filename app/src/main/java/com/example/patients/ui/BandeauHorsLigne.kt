package com.example.patients.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Exercice 14 : à placer en haut de l'écran Patients
//   BandeauHorsLigne(state.horsLigne, state.derniereSynchro, onActualiser = vm::rafraichir)
@Composable
fun BandeauHorsLigne(
    horsLigne: Boolean,
    derniereSynchro: Long?,
    onActualiser: () -> Unit
) {
    Column(Modifier.fillMaxWidth()) {
        if (horsLigne) {
            val date = derniereSynchro?.let {
                SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.FRANCE).format(Date(it))
            } ?: "jamais"
            Text(
                "Hors ligne — dernière synchro : $date",
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF57C00))      // orange
                    .padding(12.dp)
            )
        }
        Button(onClick = onActualiser, modifier = Modifier.padding(8.dp)) {
            Text("Actualiser")
        }
    }
}
