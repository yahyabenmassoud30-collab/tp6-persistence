package com.example.patients.data

import com.example.patients.data.local.PatientDao
import com.example.patients.data.local.UserPreferencesRepository
import com.example.patients.data.local.toEntity
import com.example.patients.data.local.toPatient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Nouveau contrat : on garde addPatient / updatePatient / deletePatient du Ch.4
interface PatientRepository {
    fun observePatients(): Flow<List<Patient>>   // lecture : toujours Room
    suspend fun refresh()                          // écriture : API -> Room
    // addPatient, updatePatient, deletePatient du Ch.4 inchangés
}

class OfflinePatientRepository(
    private val api: PatientApiService,          // votre service Retrofit du Ch.4
    private val dao: PatientDao,
    private val prefs: UserPreferencesRepository
) : PatientRepository {

    override fun observePatients(): Flow<List<Patient>> =
        dao.observerTous().map { liste -> liste.map { it.toPatient() } }

    override suspend fun refresh() {
        val distants = api.getPatients()
        // 1) remplacer le contenu de Room   2) enregistrer la date de synchro
        dao.remplacerTout(distants.mapNotNull { it.toEntity() })
        prefs.setDerniereSynchro(System.currentTimeMillis())
    }

    // TODO : recopiez ici addPatient / updatePatient / deletePatient depuis
    // NetworkPatientRepository (Ch.4) : ils appellent toujours l'API.
}
