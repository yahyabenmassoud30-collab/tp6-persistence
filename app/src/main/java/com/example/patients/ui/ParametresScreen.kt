package com.example.patients.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.patients.data.local.Tri

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParametresScreen(
    vm: ParametresViewModel = viewModel(factory = ParametresViewModel.Factory)
) {
    val p by vm.parametres.collectAsStateWithLifecycle()
    val profil by vm.profil.collectAsStateWithLifecycle()

    Column(Modifier.padding(16.dp)) {
        // Partie 3 : profil du soignant (DataStore typé)
        Text("Dr ${profil.nom} — ${profil.specialite}")
        OutlinedTextField(
            value = profil.nom,
            onValueChange = vm::changerNom,
            label = { Text("Nom") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = profil.specialite,
            onValueChange = vm::changerSpecialite,
            label = { Text("Spécialité") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))

        // Partie 2 : préférences
        Text("Trier les patients par")
        Row {
            Tri.entries.forEach { t ->
                FilterChip(
                    selected = p.tri == t,
                    onClick = { vm.choisirTri(t) },
                    label = { Text(t.name) },
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Thème sombre", Modifier.weight(1f))
            Switch(checked = p.themeSombre, onCheckedChange = vm::basculerTheme)
        }
    }
}
