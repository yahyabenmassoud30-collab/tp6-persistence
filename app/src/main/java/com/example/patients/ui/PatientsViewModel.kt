package com.example.patients.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.patients.data.Patient
import com.example.patients.data.PatientRepository
import com.example.patients.data.local.Tri
import com.example.patients.data.local.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class PatientsEcranState(
    val patients: List<Patient> = emptyList(),
    val horsLigne: Boolean = false,
    val derniereSynchro: Long? = null
)

class PatientsViewModel(
    private val repo: PatientRepository,
    prefs: UserPreferencesRepository
) : ViewModel() {

    private val horsLigne = MutableStateFlow(false)

    // combine recalcule l'état dès que l'UNE des trois sources change
    val uiState: StateFlow<PatientsEcranState> = combine(
        repo.observePatients(), prefs.parametres, horsLigne
    ) { patients, p, hl ->
        val tries = when (p.tri) {
            Tri.NOM -> patients.sortedBy { it.nom }
            Tri.AGE -> patients.sortedBy { it.age }
        }
        PatientsEcranState(tries, hl, p.derniereSynchro)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PatientsEcranState())

    init { rafraichir() }

    fun rafraichir() = viewModelScope.launch {
        try {
            repo.refresh()
            horsLigne.value = false
        } catch (e: IOException) {
            horsLigne.value = true      // pas de réseau : on garde Room
        } catch (e: HttpException) {
            horsLigne.value = true      // serveur en erreur : on garde Room
        }
    }
}
